package com.extra.power.init;

import com.extra.power.block.blockentity.megastructure.DysonRingsHandler;
import dev.dubhe.anvilcraft.block.entity.CelestialForgingAnvilBlockEntity;
import dev.dubhe.anvilcraft.block.entity.celestial.CelestialBodyClass;
import dev.dubhe.anvilcraft.block.entity.celestial.CelestialBodyData;
import dev.dubhe.anvilcraft.block.entity.celestial.CelestialRefactorOption;
import dev.dubhe.anvilcraft.block.entity.celestial.Megastructure;
import dev.dubhe.anvilcraft.block.entity.celestial.StarData;
import dev.dubhe.anvilcraft.init.item.ModItems;
import dev.dubhe.anvilcraft.init.registry.ModRegistryKeys;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/**
 * 锻星砧（Celestial Forging Anvil）巨构：戴森环。
 *
 * <p>戴森环是一圈围绕恒星的环阵：功能与戴森球一致，但发电量与材料都只有戴森球的一半。
 * 它是<b>辅助结构</b>（{@code auxiliary}），不占用主结构位，因此可以和恒星演化加速器等
 * 其它辅助结构，以及任意环位空闲的主结构同时存在。</p>
 *
 * <p>与戴森球的关系交给特判处理：戴森环在场时不允许再建原版戴森球，反之亦然
 * （见 {@code CfaMegastructureManagerMixin}）。</p>
 */
public final class ModMegastructures {
    /** 巨构名，同时作为 {@code screen.anvilcraft.cfa.megastructure.<name>} 语言键的后缀。 */
    public static final String DYSON_RINGS_NAME = "dyson_rings";

    public static final ResourceLocation DYSON_RINGS_ID = AnvilCraftExtrapower.of(DYSON_RINGS_NAME);

    /** 材料：小戴森球需要 16 个戴森球组件，戴森环取一半。 */
    private static final int MATERIAL_COUNT = 4;

    private static final ResourceLocation RING_MODEL =
            AnvilCraftExtrapower.of("block/celestial_forging_anvil_dyson_rings");

    public static final DeferredRegister<Megastructure> MEGASTRUCTURES =
            DeferredRegister.create(ModRegistryKeys.MEGASTRUCTURE, AnvilCraftExtrapower.MODID);

    public static final DeferredHolder<Megastructure, Megastructure> DYSON_RINGS = MEGASTRUCTURES.register(
            DYSON_RINGS_NAME,
            () -> Megastructure.builder(DYSON_RINGS_ID, DYSON_RINGS_NAME)
                    .prerequisite(ModMegastructures::isOrdinaryStar)
                    .ring(context -> context.body().usesLargeStellarRings() ? 6 : 5)
                    .rotation(ModMegastructures::bodySynchronizedRotation)
                    .model(5, RING_MODEL)
                    .model(6, RING_MODEL)
                    .material(ModItems.DYSON_SPHERE_COMPONENT.get(), MATERIAL_COUNT)
                    .handler(() -> new DysonRingsHandler(DYSON_RINGS_NAME))
                    .auxiliary()
                    .build()
    );

    private ModMegastructures() {
    }

    public static void register(IEventBus modEventBus) {
        MEGASTRUCTURES.register(modEventBus);
    }

    /** 锻星砧当前建造的是否为戴森环（主结构位）。 */
    public static boolean isDysonRingsBase(CelestialForgingAnvilBlockEntity be) {
        return DYSON_RINGS_ID.equals(be.getActiveMegastructureId());
    }

    /**
     * 戴森环当前所在的环位；不存在时返回 -1。
     *
     * <p>主结构位与辅助结构位都会检查，因此以后把戴森环改成辅助结构也不用改这里。</p>
     */
    public static int dysonRingsRing(CelestialForgingAnvilBlockEntity be) {
        CelestialRefactorOption primary = be.getActiveMegastructureOption();
        if (primary != null && DYSON_RINGS_ID.equals(primary.id())) {
            return primary.ring();
        }
        for (int ring = 4; ring <= 6; ring++) {
            CelestialRefactorOption auxiliary = be.getActiveAuxiliaryMegastructureOption(ring);
            if (auxiliary != null && DYSON_RINGS_ID.equals(auxiliary.id())) {
                return ring;
            }
        }
        return -1;
    }

    /** 戴森环是否在场（主结构位或辅助结构位）。 */
    public static boolean isDysonRingsActive(CelestialForgingAnvilBlockEntity be) {
        return dysonRingsRing(be) >= 0;
    }

    /** 是否为原版戴森球（小/大/褐矮星）。戴森环在场时这些结构禁止建造。 */
    public static boolean isDysonSphere(@Nullable ResourceLocation id) {
        if (id == null) {
            return false;
        }
        return id.equals(dev.dubhe.anvilcraft.init.ModMegastructures.DYSON_SPHERE_SMALL.getId())
                || id.equals(dev.dubhe.anvilcraft.init.ModMegastructures.DYSON_SPHERE_LARGE.getId())
                || id.equals(dev.dubhe.anvilcraft.init.ModMegastructures.DYSON_SPHERE_BROWN_DWARF.getId());
    }
    public static boolean isEvolution(@Nullable ResourceLocation id) {
        if (id == null) {
            return false;
        }
        return id.equals(dev.dubhe.anvilcraft.init.ModMegastructures.STELLAR_EVOLUTION_ACCELERATOR.getId());
    }

    /**
     * 过滤锻星砧界面/服务端共用的重构选项列表。
     *
     * <p>必须两边用同一份过滤，否则客户端按钮下标和服务端 {@code buildMegastructure(index)}
     * 解析到的选项会错位（点 A 建 B）。</p>
     *
     * <ul>
     *     <li>戴森环已建造 → 不再显示戴森环选项；</li>
     *     <li>主结构是戴森球 → 不显示戴森环选项（两者互斥）；</li>
     *     <li>戴森环在场 → 不显示原版戴森球选项。</li>
     * </ul>
     */
    public static List<CelestialRefactorOption> filterOptions(
            CelestialForgingAnvilBlockEntity be,
            List<CelestialRefactorOption> options
    ) {
        boolean ringsActive = isDysonRingsActive(be);
        boolean spherePrimary = isDysonSphere(be.getActiveMegastructureId());
        boolean evolutionHere = isEvolution(be.getActiveMegastructureId());
        if (!ringsActive && !spherePrimary && !evolutionHere) {
            return options;
        }
        List<CelestialRefactorOption> filtered = new ArrayList<>(options.size());
        for (CelestialRefactorOption option : options) {
            ResourceLocation id = option.id();
            if (DYSON_RINGS_ID.equals(id)) {
                continue;
            }
            if (ringsActive && isDysonSphere(id)) {
                continue;
            }
            if (ringsActive && isEvolution(id)) {
                continue;
            }
            filtered.add(option);
        }
        return filtered;
    }

    /** 与戴森球相同的资格判定：普通恒星（排除中子星与黑洞；褐矮星不是恒星，自然排除）。 */
    private static boolean isOrdinaryStar(Megastructure.Context context) {
        return context.body() instanceof StarData star
                && star.bodyClass() != CelestialBodyClass.NEUTRON_STAR
                && star.bodyClass() != CelestialBodyClass.BLACK_HOLE;
    }

    /** 与恒星自转同步，和戴森球一致。 */
    private static float bodySynchronizedRotation(Megastructure.RotationContext context) {
        return context.bodyRotation() * CelestialBodyData.getVisualRotationSpeed(context.body().rotationSpeed());
    }
}
