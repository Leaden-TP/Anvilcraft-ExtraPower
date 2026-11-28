package com.extra.power.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * {@code ItemCooldowns.CooldownInstance} 是包私有的静态内部类，无法直接引用类型，
 * 因此用访问器接口读取它的 {@code endTime}（冷却结束刻）。
 */
@Mixin(targets = "net.minecraft.world.item.ItemCooldowns$CooldownInstance")
public interface CooldownInstanceAccessor {
    @Accessor("endTime")
    int anvilcraftextrapower$getEndTime();
}
