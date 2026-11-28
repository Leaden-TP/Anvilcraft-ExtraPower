package com.extra.power.item.capacitor;

import com.extra.power.init.ModItems;
import com.extra.power.mixin.CooldownInstanceAccessor;
import com.extra.power.mixin.ItemCooldownsAccessor;
import dev.dubhe.anvilcraft.api.item.IFullCapacitor;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Map;

public class OverloaderItem extends Item implements IFullCapacitor {

    public static final int ENERGY = 30_000_000;
    public static final int TRIGGER_COOLDOWN_TICKS = 20;
    public static final int REDUCED_COOLDOWN_TICKS = 10;

    public OverloaderItem(Properties properties) {
        super(properties);
    }

    // ===== 新增：Tooltip =====
    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context,
                                List<Component> tooltipComponents, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltipComponents, flag);

        // 默认始终显示的说明行
        tooltipComponents.add(Component
                .translatable("tooltip.anvilcraftextrapower.overloader.cooldown_reduction")
                .withStyle(ChatFormatting.GRAY));

        // 按住 Shift 显示详细数值
        if (Screen.hasShiftDown()) {
            tooltipComponents.add(Component
                    .translatable("tooltip.anvilcraftextrapower.overloader.cooldown_reduction.desc",
                            TRIGGER_COOLDOWN_TICKS / 20.0f,      // 1.0
                            REDUCED_COOLDOWN_TICKS / 20.0f,      // 0.5
                            ENERGY)
                    .withStyle(ChatFormatting.DARK_GRAY));
        } else {
            tooltipComponents.add(Component
                    .translatable("tooltip.anvilcraftextrapower.overloader.hold_shift")
                    .withStyle(ChatFormatting.DARK_GRAY));
        }
    }
    @Override
    public boolean overrideStackedOnOther(ItemStack stack, Slot slot, ClickAction clickAction, Player player) {
        return IFullCapacitor.tryForceChargeTarget(this, stack, slot, clickAction, player);
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        super.inventoryTick(stack, level, entity, slotId, isSelected);
        if (!(entity instanceof Player player)) {
            return;
        }
        IFullCapacitor.super.inventoryTick(stack, player);
        if (stack.isEmpty() || level.isClientSide()) {
            return;
        }
        this.tryOverloadCooldown(stack, player);
    }

    public boolean tryOverloadCooldown(ItemStack stack, Player player) {
        ItemCooldowns cooldowns = player.getCooldowns();
        for (InteractionHand hand : InteractionHand.values()) {
            ItemStack held = player.getItemInHand(hand);
            if (held.isEmpty()) {
                continue;
            }
            Item item = held.getItem();
            if (getRemainingCooldownTicks(cooldowns, item) <= TRIGGER_COOLDOWN_TICKS) {
                continue;
            }
            cooldowns.addCooldown(item, REDUCED_COOLDOWN_TICKS);
            stack.shrink(1);
            player.getInventory().placeItemBackInInventory(ModItems.OVERLOADER_EMPTY.asStack(1));
            return true;
        }
        return false;
    }

    public static int getRemainingCooldownTicks(ItemCooldowns cooldowns, Item item) {
        ItemCooldownsAccessor accessor = (ItemCooldownsAccessor) cooldowns;
        Map<Item, Object> entries = accessor.anvilcraftextrapower$getCooldowns();
        Object instance = entries.get(item);
        if (instance == null) {
            return 0;
        }
        int endTime = ((CooldownInstanceAccessor) instance).anvilcraftextrapower$getEndTime();
        return Math.max(0, endTime - accessor.anvilcraftextrapower$getTickCount());
    }

    @Override
    public int getEnergyStored(ItemStack stack) {
        return ENERGY;
    }

    @Override
    public ItemStack getEmpty(ItemStack full) {
        return ModItems.OVERLOADER_EMPTY.asStack(1);
    }
}