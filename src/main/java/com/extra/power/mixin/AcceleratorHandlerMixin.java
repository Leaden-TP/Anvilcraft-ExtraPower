package com.extra.power.mixin;

import com.extra.power.init.ModMegastructures;
import dev.dubhe.anvilcraft.block.entity.CelestialForgingAnvilBlockEntity;
import dev.dubhe.anvilcraft.block.entity.megastructure.AcceleratorHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 恒星演化加速器演化到后期会摧毁戴森球（{@code AcceleratorHandler#isDysonSphereBuilt} 只认戴森球的两个 id）。
 * 戴森环功能与戴森球一致，因此同样要在演化中被摧毁。
 */
@Mixin(AcceleratorHandler.class)
public abstract class AcceleratorHandlerMixin {
    @Inject(method = "isDysonSphereBuilt", at = @At("RETURN"), cancellable = true)
    private void anvilcraftextrapower$includeDysonRings(
            CelestialForgingAnvilBlockEntity be,
            CallbackInfoReturnable<Boolean> cir
    ) {
        if (cir.getReturnValueZ()) {
            return;
        }
        if (ModMegastructures.isDysonRingsActive(be)) {
            cir.setReturnValue(true);
        }
    }
}
