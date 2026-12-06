package com.extra.power.block.blockentity.megastructure;

import dev.dubhe.anvilcraft.api.power.PowerComponentType;
import dev.dubhe.anvilcraft.block.entity.CelestialForgingAnvilBlockEntity;
import dev.dubhe.anvilcraft.block.entity.celestial.StarData;
import dev.dubhe.anvilcraft.block.entity.megastructure.BaseMegastructureHandler;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.Level;

/**
 * 戴森环的运行时逻辑。
 *
 * <p>与 AnvilCraft 的 {@code DysonSphereHandler} 保持一致：发电公式、原初物质带来的稳定供给增幅、
 * 加速阶段的无限供电都一样，唯一的区别是最终发电量减半（{@link #POWER_DIVISOR}）。
 * 小恒星有原初物质增幅，大恒星没有，这一点也与小/大戴森球一致。</p>
 */
public class DysonRingsHandler extends BaseMegastructureHandler {
    /** 稳定供给需要的连续供料刻数，与戴森球相同。 */
    private static final int STABLE_SUPPLY_TICKS = 40;
    /** 维持稳定供给所需的最低原初物质流量（mB/tick），与戴森球相同。 */
    private static final int REQUIRED_MATTER = 2_000;
    /** 戴森球的发电公式分隔系数，保持相同以得到相同的基准发电量。 */
    private static final int POWER_DENOMINATOR = 800;
    /** 戴森环的发电量 = 戴森球的一半。 */
    private static final int POWER_DIVISOR = 2;
    /** NBT 前缀，避免与戴森球的存档键冲突。 */
    private static final String STATE_PREFIX = "dysonRings_";

    private final String name;
    private int cachedGridConsumption;
    private int stableSupplyTicks;
    /** 辅助结构是否已经建造（辅助巨构必须自己维护并在同步包里带出去）。 */
    private boolean built;

    public DysonRingsHandler(String name) {
        this.name = name;
    }

    @Override
    public String name() {
        return this.name;
    }

    @Override
    public boolean isAuxiliaryActive(CelestialForgingAnvilBlockEntity be) {
        return this.built;
    }

    @Override
    public void onBuild(CelestialForgingAnvilBlockEntity be) {
        this.built = true;
        this.resetState();
        be.setChanged();
    }

    @Override
    public void onClear(CelestialForgingAnvilBlockEntity be) {
        this.built = false;
        this.resetState();
        be.setChanged();
    }

    @Override
    public void serverTick(CelestialForgingAnvilBlockEntity be) {
        Level level = be.getLevel();
        if (level == null || level.isClientSide()) {
            return;
        }
        boolean supplied = this.consumePrimordialMatter(be) >= REQUIRED_MATTER;
        boolean wasStable = this.stableSupplyTicks >= STABLE_SUPPLY_TICKS;
        int ticks = supplied ? Math.min(this.stableSupplyTicks + 1, STABLE_SUPPLY_TICKS) : 0;
        if (ticks == this.stableSupplyTicks) {
            return;
        }
        this.stableSupplyTicks = ticks;
        be.setChanged();
        boolean isStable = ticks >= STABLE_SUPPLY_TICKS;
        if (wasStable != isStable) {
            markPowerStateChanged(be);
        }
    }

    @Override
    public int getOutputPower(CelestialForgingAnvilBlockEntity be) {
        if (!be.isAmplifierPresent()) {
            return 0;
        }
        if (!(be.getCelestialBodyData() instanceof StarData star)) {
            return 0;
        }
        /// 加速阶段与戴森球一样不受限额：输出两倍电网消耗，撑起“无限电”阶段。
        if (be.isAcceleratorActive() && be.getAcceleratorStage() == 1) {
            return Math.max(this.cachedGridConsumption * 2, this.cachedGridConsumption + 1);
        }
        int energy = Math.clamp(star.energy(), 0, 64);
        int radius = Math.clamp(star.size(), 0, 64);
        if (energy <= 0 || radius <= 0) {
            return 0;
        }
        long basePower = ((long) energy * radius * radius / POWER_DENOMINATOR) * 1_000L;
        long boostedPower = this.applySupplyBoost(basePower, star);
        return (int) Math.min(boostedPower / POWER_DIVISOR, Integer.MAX_VALUE);
    }

    /**
     * 原初物质稳定供给带来的增幅：只有小恒星才有，倍率与戴森球相同。
     */
    private long applySupplyBoost(long basePower, StarData star) {
        if (this.stableSupplyTicks < STABLE_SUPPLY_TICKS) {
            return basePower;
        }
        if (star.usesLargeStellarRings()) {
            return basePower;
        }
        return switch (star.bodyClass()) {
            case M_MAIN -> basePower * 2L;
            case K_MAIN -> basePower * 3L / 2L;
            case G_MAIN -> basePower * 5L / 4L;
            default -> basePower;
        };
    }

    @Override
    public PowerComponentType getComponentType() {
        return PowerComponentType.PRODUCER;
    }

    @Override
    public void gridTick(CelestialForgingAnvilBlockEntity be) {
        // 戴森环是辅助结构，未必有主结构，所以只判断加速阶段
        if (be.getGrid() != null && be.isAcceleratorActive() && be.getAcceleratorStage() == 1) {
            this.cachedGridConsumption = be.getGrid().getConsume();
        }
    }

    @Override
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt(statePrefix() + "StableTicks", this.stableSupplyTicks);
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        readState(tag);
    }

    @Override
    public void writeUpdateTag(CompoundTag tag, HolderLookup.Provider registries) {
        super.writeUpdateTag(tag, registries);
        writeState(tag);
    }

    @Override
    public void readUpdateTag(CompoundTag tag, HolderLookup.Provider registries) {
        super.readUpdateTag(tag, registries);
        readState(tag);
    }

    private String statePrefix() {
        return STATE_PREFIX + this.name + "_";
    }

    private void writeState(CompoundTag tag) {
        String prefix = statePrefix();
        tag.putInt(prefix + "StableTicks", this.stableSupplyTicks);
        tag.putBoolean(prefix + "Built", this.built);
    }

    private void readState(CompoundTag tag) {
        String prefix = statePrefix();
        String ticksKey = prefix + "StableTicks";
        this.stableSupplyTicks = tag.contains(ticksKey, Tag.TAG_INT)
                ? Math.clamp(tag.getInt(ticksKey), 0, STABLE_SUPPLY_TICKS)
                : 0;
        this.built = tag.getBoolean(prefix + "Built");
    }

    private void resetState() {
        this.cachedGridConsumption = 0;
        this.stableSupplyTicks = 0;
    }

    private static void markPowerStateChanged(CelestialForgingAnvilBlockEntity be) {
        be.setChanged();
        if (be.getGrid() != null) {
            be.getGrid().markChanged();
        }
        Level level = be.getLevel();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(be.getBlockPos(), be.getBlockState(), be.getBlockState(), 3);
        }
    }
}
