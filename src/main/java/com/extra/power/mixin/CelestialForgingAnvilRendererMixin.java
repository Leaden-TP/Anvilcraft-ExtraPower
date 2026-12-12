package com.extra.power.mixin;

import com.extra.power.client.CfaRingModels;
import com.extra.power.init.ModMegastructures;
import dev.dubhe.anvilcraft.block.entity.CelestialForgingAnvilBlockEntity;
import dev.dubhe.anvilcraft.client.renderer.blockentity.CelestialForgingAnvilBlockEntityRenderer;
import net.minecraft.client.resources.model.ModelResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * 戴森环所在环以外的默认环隐藏。
 * <p>要隐藏别的环时，照同样写法注入 {@code getRing5Model} / {@code getRing6Model} 即可
 * （空模型见 {@link CfaRingModels#EMPTY_RING}）。</p>
 */
@Mixin(CelestialForgingAnvilBlockEntityRenderer.class)
public abstract class CelestialForgingAnvilRendererMixin {
    @Inject(method = "getRing5Model", at = @At("RETURN"), cancellable = true)
    private void anvilcraftextrapower$hideDefaultRing5(
            CelestialForgingAnvilBlockEntity blockEntity,
            CallbackInfoReturnable<ModelResourceLocation> cir
    ) {
        int ring = ModMegastructures.dysonRingsRing(blockEntity);
        if (ring == 6) {
            cir.setReturnValue(CfaRingModels.EMPTY_RING);
        }
    }
}
