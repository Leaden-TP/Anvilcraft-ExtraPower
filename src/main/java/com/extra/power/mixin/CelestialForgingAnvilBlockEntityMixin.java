package com.extra.power.mixin;

import com.extra.power.init.ModMegastructures;
import dev.dubhe.anvilcraft.block.entity.CelestialForgingAnvilBlockEntity;
import dev.dubhe.anvilcraft.block.entity.celestial.CelestialRefactorOption;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

/**
 * {@code getClientVisibleOptions()} 既是服务端 {@code buildMegastructure(index)} 解析下标用的列表，
 * 也是客户端界面参考的列表。这里在<b>两端</b>统一套用戴森环相关的过滤，
 * 保证客户端显示的下标和服务端解析到的选项一致（否则会“点 A 建 B”）。
 */
@Mixin(CelestialForgingAnvilBlockEntity.class)
public abstract class CelestialForgingAnvilBlockEntityMixin {
    @Inject(method = "getClientVisibleOptions", at = @At("RETURN"), cancellable = true)
    private void anvilcraftextrapower$filterDysonOptions(
            CallbackInfoReturnable<List<CelestialRefactorOption>> cir
    ) {
        List<CelestialRefactorOption> filtered = ModMegastructures.filterOptions(
                (CelestialForgingAnvilBlockEntity) (Object) this,
                cir.getReturnValue()
        );
        cir.setReturnValue(filtered);
    }
}
