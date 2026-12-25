package com.adash333.minecraftpokemon.item;

import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.extensions.IForgeItem;

public interface IndestructibleIridium extends IForgeItem {
    @Override
    default boolean isDamageable(ItemStack stack) {
        return false;
    }

    @Override
    default int getDamage(ItemStack stack) {
        return 0;
    }

    @Override
    default void setDamage(ItemStack stack, int damage) {
        stack.getOrCreateTag().putInt("Damage", 0);
    }

    @Override
    default int getEntityLifespan(ItemStack stack, Level level) {
        return Integer.MAX_VALUE;
    }

    @Override
    default boolean onEntityItemUpdate(ItemStack stack, ItemEntity entity) {
        return IridiumIngotItem.protectDrop(entity);
    }
}
