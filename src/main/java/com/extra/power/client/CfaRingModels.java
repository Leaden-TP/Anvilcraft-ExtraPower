package com.extra.power.client;

import com.extra.power.init.AnvilCraftExtrapower;
import net.minecraft.client.resources.model.ModelResourceLocation;

/** 锻星砧相关的客户端模型常量。 */
public final class CfaRingModels {
    /**
     * 空模型：戴森环激活时用来隐藏默认的第 4 环。
     *
     * <p>在 {@link RegisterAdditionalEventListener} 中登记，在
     * {@code com.extra.power.mixin.CelestialForgingAnvilRendererMixin} 中使用。</p>
     */
    public static final ModelResourceLocation EMPTY_RING =
            ModelResourceLocation.standalone(AnvilCraftExtrapower.of("block/celestial_forging_anvil_dyson_rings_empty"));

    private CfaRingModels() {
    }
}
