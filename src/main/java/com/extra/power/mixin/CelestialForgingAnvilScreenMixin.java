package com.extra.power.mixin;

import dev.dubhe.anvilcraft.block.entity.CelestialForgingAnvilBlockEntity;
import dev.dubhe.anvilcraft.block.entity.celestial.CelestialBodyData;
import dev.dubhe.anvilcraft.block.entity.celestial.CelestialRefactorOption;
import dev.dubhe.anvilcraft.block.entity.celestial.PlanetaryResourceSet;
import dev.dubhe.anvilcraft.client.gui.screen.CelestialForgingAnvilScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.List;

/**
 * 让界面里的“重构选项”列表直接使用 {@code getClientVisibleOptions()}。
 *
 * <p>服务端 {@code buildMegastructure(index)} 也是用这个列表解析下标的，
 * 两边同源才能避免下标错位（显示的是 A，点击却建了 B）。</p>
 *
 * <p>AnvilCraft 1.6.0 起选项在 {@code renderRefactorSection} 里计算（旧版在 {@code render} 里）。</p>
 */
@Mixin(CelestialForgingAnvilScreen.class)
public abstract class CelestialForgingAnvilScreenMixin {
    @Redirect(
            method = "renderRefactorSection",
            at = @At(
                    value = "INVOKE",
                    target = "Ldev/dubhe/anvilcraft/block/entity/celestial/CelestialRefactorRegistry;getOptions("
                            + "Ldev/dubhe/anvilcraft/block/entity/celestial/CelestialBodyData;Z"
                            + "Ldev/dubhe/anvilcraft/block/entity/celestial/PlanetaryResourceSet;)Ljava/util/List;"
            )
    )
    private List<CelestialRefactorOption> anvilcraftextrapower$useServerVisibleOptions(
            CelestialBodyData body,
            boolean amplified,
            PlanetaryResourceSet resources
    ) {
        CelestialForgingAnvilBlockEntity be =
                ((CelestialForgingAnvilScreen) (Object) this).getMenu().getBlockEntity();
        return be.getClientVisibleOptions();
    }
}
