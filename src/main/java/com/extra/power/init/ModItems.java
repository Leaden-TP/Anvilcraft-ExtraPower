package com.extra.power.init;

import com.extra.power.init.data.ModItemTags;
import com.extra.power.item.AutomaticCrossbowItem;
import com.extra.power.item.capacitor.CopperZincBatteryItem;
import com.extra.power.item.capacitor.EmptyLeadacidBatteryItem;
import com.extra.power.item.capacitor.EmptyOverloaderItem;
import com.extra.power.item.capacitor.LeadacidBatteryItem;
import com.extra.power.item.capacitor.OverloaderItem;
import dev.anvilcraft.lib.v2.registrum.util.entry.ItemEntry;
import dev.dubhe.anvilcraft.data.AnvilCraftDatagen;
import dev.dubhe.anvilcraft.init.block.ModBlocks;
import dev.dubhe.anvilcraft.recipe.ChargerChargingRecipe;
import dev.dubhe.anvilcraft.util.DataGenUtil;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.extra.power.init.block.ModBlock.*;
import static com.extra.power.init.AnvilCraftExtrapower.MODID;
import static com.extra.power.init.AnvilCraftExtrapower.REGISTRATE;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final ItemEntry<Item> MAGNESIUM_INGOT = REGISTRATE.item("magnesium_ingot", Item::new)
            .lang("Magnesium Ingot")
            .tag(ModItemTags.MAGNESIUM_INGOTS, Tags.Items.INGOTS, ItemTags.BEACON_PAYMENT_ITEMS)
            .recipe((ctx, provider) -> {
                ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ctx.get(), 9)
                        .requires(MAGNESIUM_BLOCK)
                        .group(ctx.getId().toString())
                        .unlockedBy("hasitem", AnvilCraftDatagen.has(ModItems.MAGNESIUM_NUGGET.get()))
                        .unlockedBy("hasitemblock", AnvilCraftDatagen.has(MAGNESIUM_BLOCK))
                        .save(provider, ctx.getId().withSuffix("_from_block"));
                ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ctx.get())
                        .pattern("AAA")
                        .pattern("AAA")
                        .pattern("AAA")
                        .define('A', ModItemTags.MAGNESIUM_NUGGETS)
                        .group(ctx.getId().toString())
                        .unlockedBy("hasitem", AnvilCraftDatagen.has(ModItems.MAGNESIUM_INGOT))
                        .save(provider, ctx.getId().withSuffix("_from_nuggets"));
            })
            .register();

    public static final ItemEntry<Item> MAGNESIUM_NUGGET = REGISTRATE.item("magnesium_nugget", Item::new)
            .lang("Magnesium Nugget")
            .tag(ModItemTags.MAGNESIUM_NUGGETS, Tags.Items.NUGGETS)
            .recipe((ctx, provider) -> {
                ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ctx.get(), 9)
                        .requires(MAGNESIUM_INGOT)
                        .group(ctx.getId().toString())
                        .unlockedBy("hasitem", AnvilCraftDatagen.has(ModItems.MAGNESIUM_INGOT))
                        .unlockedBy("hasitemblock", AnvilCraftDatagen.has(MAGNESIUM_BLOCK))
                        .save(provider);
            })
            .register();

    public static final ItemEntry<Item> SULFUR = REGISTRATE.item("sulfur", Item::new)
            .lang("Sulfur")
            .tag(ModItemTags.SULFUR)
            .recipe((ctx, provider) -> {
                ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ctx.get(), 9)
                        .requires(SULFUR_BLOCK)
                        .group(ctx.getId().toString())
                        .unlockedBy("hasitemblock", AnvilCraftDatagen.has(SULFUR_BLOCK))
                        .save(provider);
            })
            .register();

    public static final ItemEntry<Item> ASHES = REGISTRATE.item("ashes", Item::new)
            .lang("Ashes")
            .register();

    public static final ItemEntry<Item> MAGNESIUM_OXIDE = REGISTRATE.item("magnesium_oxide", Item::new)
            .lang("Magnesium Oxide")
            .register();

    public static final ItemEntry<Item> ACID = REGISTRATE.item("acid", Item::new)
            .lang("Acid Bottle")
            .register();

    // 电池
    public static final ItemEntry<LeadacidBatteryItem> LEAD_ACID_BATTERY = REGISTRATE.item("lead_acid_battery", LeadacidBatteryItem::new)
            .lang("Lead-acid Battery")
            .tag(ModItemTags.CAPACITOR)
            .model(DataGenUtil::noExtraModelOrState)
            .register();

    public static final ItemEntry<EmptyLeadacidBatteryItem> LEAD_ACID_BATTERY_EMPTY = REGISTRATE.item("lead_acid_battery_empty", EmptyLeadacidBatteryItem::new)
            .lang("Lead-acid Battery Empty")
            .tag(ModItemTags.CAPACITOR)
            .recipe((ctx, provider) -> {
                ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ctx.get())
                        .pattern("   ")
                        .pattern("A A")
                        .pattern("RBR")
                        .define('A', dev.dubhe.anvilcraft.init.item.ModItemTags.LEAD_INGOTS)
                        .define('B', ModItems.ACID)
                        .define('R', dev.dubhe.anvilcraft.init.item.ModItems.ROYAL_STEEL_INGOT)
                        .group(ctx.getId().toString())
                        .unlockedBy("hasiteml", AnvilCraftDatagen.has(ModItems.ACID))
                        .unlockedBy("hasitemr", AnvilCraftDatagen.has(dev.dubhe.anvilcraft.init.item.ModItems.ROYAL_STEEL_INGOT))
                        .save(provider);
            })
            .model(DataGenUtil::noExtraModelOrState)
            .register();
    public static final ItemEntry<CopperZincBatteryItem> COPPER_ZINC_BATTERY = REGISTRATE.item("copper_zinc_battery", CopperZincBatteryItem::new)
            .lang("Copper-zinc Battery")
            .tag(ModItemTags.CAPACITOR)
            .recipe((ctx, provider) -> {
                ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ctx.get(), 3)
                        .requires(dev.dubhe.anvilcraft.init.item.ModItemTags.ZINC_PLATES)
                        .requires(dev.dubhe.anvilcraft.init.item.ModItemTags.COPPER_PLATES)
                        .requires(ModItems.ACID, 3)
                        .group(ctx.getId().toString())
                        .unlockedBy("hasiteml", AnvilCraftDatagen.has(dev.dubhe.anvilcraft.init.item.ModItemTags.ZINC_PLATES))
                        .unlockedBy("hasitemr", AnvilCraftDatagen.has(dev.dubhe.anvilcraft.init.item.ModItemTags.COPPER_PLATES))
                        .unlockedBy("hasitema", AnvilCraftDatagen.has(ModItems.ACID))
                        .save(provider);
            })
            .model(DataGenUtil::noExtraModelOrState)
            .register();

    public static final ItemEntry<OverloaderItem> OVERLOADER = REGISTRATE.item("overloader", OverloaderItem::new)
            .lang("Overloader")
            .tag(ModItemTags.CAPACITOR)
            .recipe((ctx, provider) -> ChargerChargingRecipe.builder()
                    .requires(ModItems.OVERLOADER_EMPTY)
                    .result(ctx.get())
                    .power(-1000)
                    .time(20 * 30)
                    .unlockedBy("hasitem", AnvilCraftDatagen.has(ModItems.OVERLOADER_EMPTY))
                    .save(provider, AnvilCraftExtrapower.of("charger_charging/overloader")))
            .model(DataGenUtil::noExtraModelOrState)
            .register();

    public static final ItemEntry<EmptyOverloaderItem> OVERLOADER_EMPTY = REGISTRATE.item("overloader_empty", EmptyOverloaderItem::new)
            .lang("Overloader Empty")
            .tag(ModItemTags.CAPACITOR)
            .model(DataGenUtil::noExtraModelOrState)
            .recipe((ctx, provider) -> {
                ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ctx.get(), 1)
                        .requires(dev.dubhe.anvilcraft.init.item.ModItems.VOID_MATTER, 1)
                        .requires(dev.dubhe.anvilcraft.init.item.ModItems.CIRCUIT_BOARD, 1)
                        .requires(dev.dubhe.anvilcraft.init.item.ModItems.CAPACITOR, 1)
                        .group(ctx.getId().toString())
                        .unlockedBy("hasiteml", AnvilCraftDatagen.has(dev.dubhe.anvilcraft.init.item.ModItems.VOID_MATTER))
                        .unlockedBy("hasitemr", AnvilCraftDatagen.has(dev.dubhe.anvilcraft.init.item.ModItems.CIRCUIT_BOARD))
                        .unlockedBy("hasitema", AnvilCraftDatagen.has(dev.dubhe.anvilcraft.init.item.ModItems.CAPACITOR))
                        .save(provider);
            })
            .register();

    public static final ItemEntry<AutomaticCrossbowItem> AUTOMATIC_CROSSBOW = REGISTRATE.item("automatic_crossbow", AutomaticCrossbowItem::new)
            .lang("Automatic Crossbow")
            .properties(properties -> properties.stacksTo(1))
            .tag(ItemTags.CROSSBOW_ENCHANTABLE, ItemTags.BOW_ENCHANTABLE)
            .model(DataGenUtil::noExtraModelOrState)
            .register();
}