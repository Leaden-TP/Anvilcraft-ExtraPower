package com.extra.power.mixin;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

/**
 * {@link ItemCooldowns} 的冷却表与内部计时都是 private 的，这里取出它们，
 * 以便得知某个物品还剩下多少刻冷却（{@link ItemCooldowns} 本身只公开剩余百分比）。
 */
@Mixin(ItemCooldowns.class)
public interface ItemCooldownsAccessor {
    @Accessor("cooldowns")
    Map<Item, Object> anvilcraftextrapower$getCooldowns();

    @Accessor("tickCount")
    int anvilcraftextrapower$getTickCount();
}
