package com.extra.power.block.blockentity;

import com.extra.power.block.just_block.HydroelectricGeneratorBlock;
import com.extra.power.init.block.ModBlockEntity;
import dev.dubhe.anvilcraft.api.power.IPowerProducer;
import dev.dubhe.anvilcraft.api.power.PowerGrid;
import dev.dubhe.anvilcraft.api.tooltip.providers.IHasAffectRange;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ConduitBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import static com.extra.power.init.AnvilCraftExtrapower.CONFIG;

/** 水轮发电机：通过比较水平 3*3 液面高度变化发电 */
public class HydroelectricGeneratorBlockEntity extends BlockEntity implements IPowerProducer, IHasAffectRange {
    /** 一个发电周期 2 秒 */
    public static final int CYCLE = 20;
    /** 每单位实际电量的转速 */
    public static final float ROTATION_PRE_POWER = 0.05f;
    /** 3x3 环形八格在环面内的坐标（顺时针，0 号为 +b 方向那格） */
    private static final int[][] RING = {{0, 1}, {1, 1}, {1, 0}, {1, -1}, {0, -1}, {-1, -1}, {-1, 0}, {-1, 1}};
    /** 四个面各自的三格，角落格与相邻面共用 */
    private static final int[][] FACE_CELLS = {{7, 0, 1}, {1, 2, 3}, {3, 4, 5}, {5, 6, 7}};
    /** 四个面紧邻发电机的正交邻格 */
    private static final int[] FACE_MID = {0, 2, 4, 6};
    /** 各面顺时针切向在环面内的坐标，由径向 (a, b) 旋转得到 (b, -a) */
    private static final int[][] FACE_TANGENT = {{1, 0}, {0, -1}, {-1, 0}, {0, 1}};
    /** 各轴向下环面的两个基向量，满足 e1 × e2 = 轴向（下标为 Axis 序号） */
    private static final int[][] AXIS_E1 = {{0, 1, 0}, {1, 0, 0}, {1, 0, 0}};
    private static final int[][] AXIS_E2 = {{0, 0, 1}, {0, 0, -1}, {0, 1, 0}};
    /** 原版潮涌核心的框架分档阈值 */
    private static final int FRAMES_FULL = 42;
    private static final int FRAMES_MID = 28;
    private static final int FRAMES_MIN = 16;
    /** 潮涌核心最大影响范围，作为搜索半径 */
    private static final int CONDUIT_SEARCH = 96;
    /** 水的密度系数，即发电量上限的基准 */
    private static final float WATER_DENSITY_FACTOR = 1.0F;

    private final int[] lastLevel = new int[8];
    /** 各格最后已知的液体密度系数，用于液面降到空时仍能计入减少的水量 */
    private final float[] lastDensity = new float[8];
    private final float[] faceChange = new float[4];
    private final boolean[] faceFlowing = new boolean[4];
    private int power = 0;
    /** 本次结算得到的目标发电量，实际发电量每 tick 向其过渡 */
    private int targetPower = 0;
    /** 本周期内四个面的转向投票：1 顺时针、2 逆时针、3 两者都有 */
    private int cycleVotes = 0;
    /** 本周期内在场流体的最高密度系数，用于决定发电量上限，水为 1 */
    private float cycleMaxDensity = WATER_DENSITY_FACTOR;
    /** 周期末本次检测的面数、变化量之和、转向投票与最高密度系数 */
    private int evalFaces = 0;
    private float evalChange = 0;
    private int evalVotes = 0;
    private float evalMaxDensity = WATER_DENSITY_FACTOR;
    /** 缓存的强化潮涌核心位置，失效时才重新搜索附近区块 */
    @Nullable
    private BlockPos cachedConduit = null;
    @Setter
    @Getter
    private PowerGrid grid = null;
    @Getter
    private int time = 0;
    @Getter
    private float rotation = 0;

    public HydroelectricGeneratorBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
    }

    public HydroelectricGeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntity.HYDROELECTRIC_GENERATOR.get(), pos, state);
    }

    public static HydroelectricGeneratorBlockEntity createBlockEntity(
        BlockEntityType<?> type,
        BlockPos pos,
        BlockState blockState
    ) {
        return new HydroelectricGeneratorBlockEntity(type, pos, blockState);
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.power = tag.getInt("power");
        this.targetPower = tag.getInt("targetPower");
    }

    @Override
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("power", this.power);
        tag.putInt("targetPower", this.targetPower);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, HydroelectricGeneratorBlockEntity entity) {
        if (level.isClientSide()) entity.clientTick();
        else entity.serverTick();
    }

    public void clientTick() {
        this.rotation += this.spinDirection() * this.getServerPower() * ROTATION_PRE_POWER;
    }

    private void serverTick() {
        Level level = this.level;
        if (level == null) return;
        this.time++;
        this.sample(level);
        // 竖直整体由世界时间对齐同一周期：先各自结算，再统一应用
        long phase = level.getGameTime() % CYCLE;
        if (phase == 0) this.evaluateCycle();
        else if (phase == 1) this.applyCycle(level);
        this.rampPower(level);
    }

    /** 周期末快照本次检测结果，供整体统一判定 */
    private void evaluateCycle() {
        int faces = 0;
        float change = 0;
        for (int f = 0; f < 4; f++) {
            if (this.faceFlowing[f]) faces++;
            change += this.faceChange[f];
            this.faceFlowing[f] = false;
            this.faceChange[f] = 0;
        }
        this.evalFaces = faces;
        this.evalChange = change;
        this.evalVotes = this.cycleVotes;
        this.evalMaxDensity = this.cycleMaxDensity;
        this.cycleVotes = 0;
        this.cycleMaxDensity = WATER_DENSITY_FACTOR;
    }

    /** 应用本次结算：按有流动水的面数给基本发电量，变化量取绝对值叠加，最后按密度封顶 */
    private void applyCycle(Level level) {
        int newPower = 0;
        if (this.evalVotes != 3) {
            long raw = Math.round(this.evalFaces * (double) CONFIG.hydroelectricGenerator.basePower
                + this.evalChange * CONFIG.hydroelectricGenerator.levelChangeCoefficient);
            long total = raw * this.conduitMultiplier(level);
            newPower = (int) Math.clamp(total, 0L, this.powerCap()+ this.powerCap()*(this.conduitMultiplier(level)-1)*0.5);
        }
        this.syncClockwise(level);
        this.targetPower = newPower;
    }

    /** 发电量上限：以水为基准，按在场流体的最高密度系数放大 */
    private long powerCap() {
        return Math.clamp(
            Math.round(CONFIG.hydroelectricGenerator.maxPower * (double) this.evalMaxDensity),
            0L, Integer.MAX_VALUE);
    }

    /** 发电量变化时由原发电量按每个电网刻固定幅度线性过渡到目标值 */
    private void rampPower(Level level) {
        // 电网每 gridInterval 刻才采样一次，过渡按同一节奏推进才看得出来
        if (level.getGameTime() % PowerGrid.gridInterval() != 0) return;
        if (this.power == this.targetPower) return;
        int rate = Math.max(1, CONFIG.hydroelectricGenerator.powerRampPerGridTick);
        if (this.power < this.targetPower) {
            this.power = (int) Math.min((long) this.power + rate, this.targetPower);
        } else {
            this.power = (int) Math.max((long) this.power - rate, this.targetPower);
        }
        if (this.grid != null) this.grid.markChanged();
    }

    /** 每 tick 采样 3*3 液面高度并与上一 tick 比较 */
    private void sample(Level level) {
        BlockPos.MutableBlockPos mpos = new BlockPos.MutableBlockPos();
        int[] levels = new int[8];
        float[] densities = new float[8];
        boolean[] flowing = new boolean[8];
        FluidState[] fluids = new FluidState[8];
        float divisor = Math.max(1, CONFIG.hydroelectricGenerator.densityDivisor);
        // 横放时环面垂直于叶轮轴，用该轴的两个基向量算出八格的世界偏移
        Direction.Axis axis = this.getBlockState().getValue(HydroelectricGeneratorBlock.AXIS);
        int[] e1 = AXIS_E1[axis.ordinal()];
        int[] e2 = AXIS_E2[axis.ordinal()];
        int[][] offsets = new int[8][3];
        for (int i = 0; i < 8; i++) {
            int a = RING[i][0];
            int b = RING[i][1];
            offsets[i][0] = e1[0] * a + e2[0] * b;
            offsets[i][1] = e1[1] * a + e2[1] * b;
            offsets[i][2] = e1[2] * a + e2[2] * b;
        }
        for (int i = 0; i < 8; i++) {
            mpos.setWithOffset(this.worldPosition, offsets[i][0], offsets[i][1], offsets[i][2]);
            FluidState fluid = level.getFluidState(mpos);
            fluids[i] = fluid;
            if (fluid.hasProperty(FlowingFluid.LEVEL)) {
                levels[i] = fluid.getValue(FlowingFluid.LEVEL);
                flowing[i] = !fluid.isSource();
                float factor = fluid.getFluidType().getDensity() / divisor;
                this.lastDensity[i] = factor;
                // 多种流体同时在场时按最高密度放宽上限
                this.cycleMaxDensity = Math.max(this.cycleMaxDensity, factor);
            }
            // 液面降到空时沿用该格最后已知的密度，否则减少的水量会被乘成 0
            densities[i] = this.lastDensity[i];
        }
        // 顺时针记 1、逆时针记 2，两种同时出现即方向不统一
        int votes = 0;
        for (int f = 0; f < 4; f++) {
            for (int c = 0; c < 3; c++) {
                int i = FACE_CELLS[f][c];
                int diff = Math.abs(levels[i] - this.lastLevel[i]);
                if (diff > 0) this.faceChange[f] += diff * densities[i];
                if (flowing[i]) this.faceFlowing[f] = true;
            }
            int mid = FACE_MID[f];
            if (!flowing[mid]) continue;
            mpos.setWithOffset(this.worldPosition, offsets[mid][0], offsets[mid][1], offsets[mid][2]);
            Vec3 flow = fluids[mid].getFlow(level, mpos);
            // 面的顺时针切向在环面内为 (b, -a)，换算回世界方向
            int[] tangent = FACE_TANGENT[f];
            double dot = flow.x * (e1[0] * tangent[0] + e2[0] * tangent[1])
                + flow.y * (e1[1] * tangent[0] + e2[1] * tangent[1])
                + flow.z * (e1[2] * tangent[0] + e2[2] * tangent[1]);
            if (dot > 1.0E-4) votes |= 1;
            else if (dot < -1.0E-4) votes |= 2;
        }
        this.cycleVotes |= votes;
        System.arraycopy(levels, 0, this.lastLevel, 0, 8);
    }

    /** 把水流方向写入方块状态，供渲染器决定叶轮转向 */
    private void syncClockwise(Level level) {
        if (this.evalVotes != 1 && this.evalVotes != 2) return;
        BlockState state = this.getBlockState();
        boolean clockwise = this.evalVotes == 1;
        if (state.getValue(HydroelectricGeneratorBlock.CLOCKWISE) == clockwise) return;
        level.setBlockAndUpdate(this.worldPosition, state.setValue(HydroelectricGeneratorBlock.CLOCKWISE, clockwise));
    }

    /** 水流是否顺时针 */
    public boolean isClockwise() {
        BlockState state = this.getBlockState();
        return !state.hasProperty(HydroelectricGeneratorBlock.CLOCKWISE)
            || state.getValue(HydroelectricGeneratorBlock.CLOCKWISE);
    }

    /** 叶轮转向：俯视顺时针为 -1，逆时针为 1 */
    public float spinDirection() {
        return this.isClockwise() ? -1.0F : 1.0F;
    }

    /** 影响范围内激活潮涌核心提供的最大发电增幅 */
    private int conduitMultiplier(Level level) {
        // 先复核缓存的核心，失效时才重新搜索附近区块
        if (this.cachedConduit != null) {
            int bonus = this.conduitBonus(level, this.cachedConduit);
            if (bonus > 1) return bonus;
            this.cachedConduit = null;
        }
        int best = 1;
        int chunkRadius = CONDUIT_SEARCH >> 4;
        int cx = this.worldPosition.getX() >> 4;
        int cz = this.worldPosition.getZ() >> 4;
        for (int dx = -chunkRadius; dx <= chunkRadius; dx++) {
            for (int dz = -chunkRadius; dz <= chunkRadius; dz++) {
                if (!level.hasChunk(cx + dx, cz + dz)) continue;
                for (BlockEntity be : level.getChunk(cx + dx, cz + dz).getBlockEntities().values()) {
                    if (!(be instanceof ConduitBlockEntity)) continue;
                    int bonus = this.conduitBonus(level, be.getBlockPos());
                    if (bonus <= best) continue;
                    best = bonus;
                    this.cachedConduit = be.getBlockPos();
                }
            }
        }
        return best;
    }

    /** 该位置潮涌核心对自身的增幅，不满足条件时返回 1 */
    private int conduitBonus(Level level, BlockPos conduitPos) {
        if (!(level.getBlockEntity(conduitPos) instanceof ConduitBlockEntity conduit)) return 1;
        if (!conduit.isActive()) return 1;
        int frames = countConduitFrames(level, conduitPos);
        if (frames < FRAMES_MIN) return 1;
        // 与原版一致，影响范围为 框架数 / 7 * 16 格
        if (!conduitPos.closerThan(this.worldPosition, frames / 7 * 16)) return 1;
        if (frames >= FRAMES_FULL) return CONFIG.hydroelectricGenerator.conduitMultiplierHigh;
        if (frames >= FRAMES_MID) return CONFIG.hydroelectricGenerator.conduitMultiplierMid;
        return CONFIG.hydroelectricGenerator.conduitMultiplierLow;
    }

    /** 复刻原版潮涌核心的框架统计 */
    private static int countConduitFrames(Level level, BlockPos pos) {
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -1; z <= 1; z++) {
                    if (!level.isWaterAt(pos.offset(x, y, z))) return 0;
                }
            }
        }
        int count = 0;
        BlockPos.MutableBlockPos mpos = new BlockPos.MutableBlockPos();
        for (int x = -2; x <= 2; x++) {
            for (int y = -2; y <= 2; y++) {
                for (int z = -2; z <= 2; z++) {
                    int ax = Math.abs(x);
                    int ay = Math.abs(y);
                    int az = Math.abs(z);
                    if (ax <= 1 && ay <= 1 && az <= 1) continue;
                    if (!(x == 0 && (ay == 2 || az == 2) || y == 0 && (ax == 2 || az == 2) || z == 0 && (ax == 2 || ay == 2))) {
                        continue;
                    }
                    mpos.setWithOffset(pos, x, y, z);
                    if (level.getBlockState(mpos).isConduitFrame(level, mpos, pos)) count++;
                }
            }
        }
        return count;
    }

    @Override
    public @Nullable Level getCurrentLevel() {
        return this.level;
    }

    @Override
    public BlockPos getPos() {
        return this.getBlockPos();
    }

    @Override
    public int getOutputPower() {
        return this.power;
    }

    @Override
    public int getRange() {
        return 1;
    }

    @Override
    public AABB shape() {
        return AABB.ofSize(this.getBlockPos().getCenter(), 3, 3, 3);
    }
}
