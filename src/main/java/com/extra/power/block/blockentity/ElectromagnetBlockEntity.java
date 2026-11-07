package com.extra.power.block.blockentity;

import com.extra.power.init.block.ModBlock;
import com.extra.power.init.block.ModBlockEntity;
import com.extra.power.block.just_block.ElectromagnetBlock;
import com.extra.power.util.ModAdvancementTriggers;
import dev.dubhe.anvilcraft.api.power.IPowerConsumer;
import dev.dubhe.anvilcraft.api.power.PowerGrid;
import dev.dubhe.anvilcraft.init.block.ModBlockTags;
import dev.dubhe.anvilcraft.item.AnvilHammerItem;
import dev.dubhe.anvilcraft.util.TriggerUtil;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import static com.extra.power.block.just_block.ElectromagnetBlock.LIT;


public class ElectromagnetBlockEntity extends BlockEntity implements IPowerConsumer {
    private static final double ACCELERATION = 0.5;
    /**
     * 铁砧下落的最大速度（格/tick，取正值表示向下速度的绝对值）。
     * 超过此速度后不再继续施加加速度，避免下落方块速度过快导致原版移动判定
     * 一次性跨越多个方块、吞掉下落高度（fallDistance 计算错乱）。
     * 原版玩家终端速度约为 3.92，这里保守取 2.0，保证移动 sweep 判定始终可靠。
     */
    private static final double MAX_FALL_SPEED = 2.0;
    private static final int RANGE = 25;
    private int tickCounter = 0;
    @Getter
    private PowerGrid grid;

    public ElectromagnetBlockEntity(BlockPos pos, BlockState state) {
        this(ModBlockEntity.ELECTROMAGNET.get(), pos, state);
    }

    public ElectromagnetBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public static ElectromagnetBlockEntity createBlockEntity(
            BlockEntityType<?> type,
            BlockPos pos,
            BlockState blockState
    ) {
        return new ElectromagnetBlockEntity(type, pos, blockState);
    }

    public void tick(Level level, BlockPos pos, BlockState state, ElectromagnetBlockEntity entity) {
        if (level == null || level.isClientSide()) return;
        this.flushState(level, pos);
        entity.tickCounter++;

        if (state.getValue(LIT) || state.getValue(ElectromagnetBlock.OVERLOAD)) return;
        if (entity.tickCounter % 2 == 0) {
            entity.attract(state, level, pos);
            entity.tickCounter = 0;
        }
        AABB area = new AABB(
                pos.getX(), pos.getY() + 1, pos.getZ(),
                pos.getX() + 1, pos.getY() + RANGE + 1, pos.getZ() + 1);

        AABB downBox = new AABB(
                pos.getX() - 0.5, pos.getY() - RANGE, pos.getZ() - 0.5,
                pos.getX() + 1.5, pos.getY(), pos.getZ() + 1.5);

        List<FallingBlockEntity> fallingBlocks = level.getEntitiesOfClass(
                FallingBlockEntity.class,
                area,
                e -> e.getBlockState().is(BlockTags.ANVIL));

        List<Player> playersUp = level.getEntitiesOfClass(Player.class, area,
                ElectromagnetBlockEntity::isWearingAnvilHammer);

        List<Player> playersDown = level.getEntitiesOfClass(Player.class, downBox,
                ElectromagnetBlockEntity::isWearingAnvilHammer);

        for (FallingBlockEntity falling : fallingBlocks) {
            double vy = falling.getDeltaMovement().y;
            // vy 向下为负；-vy 即当前下落速率。达到或超过上限就不再继续加速，
            // 交给原版重力自行收尾，避免速度过快导致落地判定出错
            if (-vy >= MAX_FALL_SPEED) continue;
            double newY = Math.max(vy - ACCELERATION, -MAX_FALL_SPEED);
            falling.setDeltaMovement(
                    falling.getDeltaMovement().x,
                    newY,
                    falling.getDeltaMovement().z
            );
        }

        for (Player player : playersDown) {
            player.setDeltaMovement(player.getDeltaMovement().add(0, ACCELERATION / 5, 0));
            player.hurtMarked = true;
        }
        for (Player player : playersUp) {
            player.setDeltaMovement(player.getDeltaMovement().add(0, -ACCELERATION / 5, 0));
            player.hurtMarked = true;
        }
    }

    public void attract(BlockState state, Level level, BlockPos magnetPos) {
        if (level.isClientSide()) return;
        if (level.getBlockState(magnetPos.below()).is(BlockTags.ANVIL)) return;
        BlockPos currentPos = magnetPos;
        checkAnvil:
        for (int i = 0; i < RANGE; i++) {
            currentPos = currentPos.below();
            BlockState state1 = level.getBlockState(currentPos);

            if (state1.is(BlockTags.ANVIL) && !state1.is(ModBlockTags.NON_MAGNETIC)) {
                level.destroyBlock(magnetPos.below(), true);
                level.setBlockAndUpdate(magnetPos.below(), state1);
                level.setBlockAndUpdate(currentPos, Blocks.AIR.defaultBlockState());
                TriggerUtil.liftingAnvil(level, currentPos);
                ModAdvancementTriggers.magnetAttractAnvil(level, magnetPos, magnetPos.getY() - currentPos.getY());
                break;
            }
            List<FallingBlockEntity> entities =
                    level.getEntitiesOfClass(FallingBlockEntity.class, new AABB(currentPos));
            for (FallingBlockEntity entity : entities) {
                BlockState state2 = entity.getBlockState();
                if (state2.is(BlockTags.ANVIL) && !state2.is(ModBlockTags.NON_MAGNETIC)) {
                    level.destroyBlock(magnetPos.below(), true);
                    level.setBlockAndUpdate(magnetPos.below(), state2);
                    entity.discard();
                    TriggerUtil.liftingAnvil(level, currentPos);
                    ModAdvancementTriggers.magnetAttractAnvil(level, magnetPos, magnetPos.getY() - currentPos.getY());
                    break checkAnvil;
                }
            }
            BlockState blockState = level.getBlockState(currentPos);
            if (level.isEmptyBlock(currentPos) || blockState.getBlock() instanceof LiquidBlock) {
                continue;
            }
            return;
        }
    }

    @Nullable
    public Level getCurrentLevel() {
        return level;
    }

    public BlockPos getPos() {
        return this.getBlockPos();
    }

    @Override
    public int getInputPower() {
        return 16;
    }

    @Override
    public void setGrid(@Nullable PowerGrid grid) {
        this.grid = grid;
    }

    private static boolean isWearingAnvilHammer(Player player) {
        return player.getMainHandItem().getItem() instanceof AnvilHammerItem;
    }
}