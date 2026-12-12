package com.extra.power.mixin;

import com.extra.power.init.ModMegastructures;
import dev.dubhe.anvilcraft.block.entity.CelestialForgingAnvilBlockEntity;
import dev.dubhe.anvilcraft.block.entity.CfaMegastructureManager;
import dev.dubhe.anvilcraft.block.entity.celestial.CelestialRefactorOption;
import dev.dubhe.anvilcraft.block.entity.megastructure.IMegastructureHandler;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

/**
 * 戴森环（辅助结构）与锻星砧的联动：
 * <ul>
 *     <li>{@code getOutputPower}：AnvilCraft 只统计主结构发电，这里把已建造的戴森环发电量加上；</li>
 *     <li>{@code canBuild}：戴森环与原版戴森球互斥（戴森环在场时不能建戴森球，反之亦然）；</li>
 *     <li>{@code isInfinitePower}：戴森环也算加速阶段的无限电来源。</li>
 * </ul>
 */
@Mixin(CfaMegastructureManager.class)
public abstract class CfaMegastructureManagerMixin {
    @Shadow
    @Final
    private Map<ResourceLocation, IMegastructureHandler> handlers;

    @Inject(method = "getOutputPower", at = @At("RETURN"), cancellable = true)
    private void anvilcraftextrapower$addDysonRingsPower(
            CelestialForgingAnvilBlockEntity be,
            CallbackInfoReturnable<Integer> cir
    ) {
        IMegastructureHandler handler = this.handlers.get(ModMegastructures.DYSON_RINGS_ID);
        if (handler == null || !handler.isAuxiliaryActive(be)) {
            return;
        }
        long total = cir.getReturnValue() + handler.getOutputPower(be);
        cir.setReturnValue((int) Math.min(total, Integer.MAX_VALUE));
    }

    @Inject(method = "canBuild", at = @At("HEAD"), cancellable = true)
    private void anvilcraftextrapower$blockDysonAlternatives(
            CelestialRefactorOption option,
            CelestialForgingAnvilBlockEntity be,
            CallbackInfoReturnable<Boolean> cir
    ) {
        // 戴森环在场时不能建戴森球
        if (ModMegastructures.isDysonSphere(option.id()) && ModMegastructures.isDysonRingsActive(be)) {
            cir.setReturnValue(false);
            return;
        }
        if (ModMegastructures.isEvolution(option.id()) && ModMegastructures.isDysonRingsActive(be)) {
            cir.setReturnValue(false);
            return;
        }
        // 戴森球在场时也不能建戴森环
        if (ModMegastructures.DYSON_RINGS_ID.equals(option.id())
                && ModMegastructures.isDysonSphere(be.getActiveMegastructureId())) {
            cir.setReturnValue(false);
        }
        if (ModMegastructures.DYSON_RINGS_ID.equals(option.id())
                && ModMegastructures.isEvolution(be.getActiveMegastructureId())) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "isInfinitePower", at = @At("RETURN"), cancellable = true)
    private void anvilcraftextrapower$includeDysonRings(
            CelestialForgingAnvilBlockEntity be,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (cir.getReturnValueZ()) {
            return;
        }
        if (!be.isAcceleratorActive() || be.getAcceleratorStage() != 1 || !be.isAmplifierPresent()) {
            return;
        }
        if (ModMegastructures.isDysonRingsActive(be)) {
            cir.setReturnValue(true);
        }
    }
}
