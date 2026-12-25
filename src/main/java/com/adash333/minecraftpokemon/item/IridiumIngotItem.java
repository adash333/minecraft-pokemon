package com.adash333.minecraftpokemon.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;

public final class IridiumIngotItem extends Item {
    private static final String RECOVERY_KEY = "minecraftpokemon:iridium_recovery";

    public IridiumIngotItem() {
        super(new Item.Properties().fireResistant());
    }

    @Override
    public boolean canBeHurtBy(DamageSource source) {
        return false;
    }

    @Override
    public int getEntityLifespan(ItemStack stack, Level level) {
        return Integer.MAX_VALUE;
    }

    @Override
    public boolean onEntityItemUpdate(ItemStack stack, ItemEntity entity) {
        return protectDrop(entity);
    }

    public static boolean protectDrop(ItemEntity entity) {
        if (entity.level() instanceof ServerLevel level) {
            // Refresh forever without setUnlimitedLifetime(), which prevents dropped stacks merging.
            entity.setExtendedLifetime();
            recoverFromVoid(entity, level);
        }
        return false;
    }

    private static void recoverFromVoid(ItemEntity entity, ServerLevel level) {
        CompoundTag data = entity.getPersistentData();
        CompoundTag recovery = data.getCompound(RECOVERY_KEY);
        String dimension = level.dimension().location().toString();
        if (!dimension.equals(recovery.getString("Dimension"))) {
            recovery = new CompoundTag();
        }

        if (entity.getY() >= level.getMinBuildHeight() + 1
                && (!recovery.contains("Y") || entity.onGround())
                && level.noCollision(entity) && !level.containsAnyLiquid(entity.getBoundingBox())) {
            recovery.putString("Dimension", dimension);
            recovery.putDouble("X", entity.getX());
            recovery.putDouble("Y", entity.getY());
            recovery.putDouble("Z", entity.getZ());
            data.put(RECOVERY_KEY, recovery);
        }

        if (entity.getY() < level.getMinBuildHeight()) {
            if (recovery.contains("Y")) {
                entity.teleportTo(recovery.getDouble("X"), recovery.getDouble("Y"), recovery.getDouble("Z"));
            } else {
                // Covers old saves or items first created below the world, with no recovery position yet.
                BlockPos spawn = level.getSharedSpawnPos();
                int surfaceY = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, spawn.getX(), spawn.getZ());
                double y = Math.max(level.getMinBuildHeight() + 1, Math.max(spawn.getY(), surfaceY)) + 0.5;
                entity.teleportTo(spawn.getX() + 0.5, y, spawn.getZ() + 0.5);
            }
            entity.setDeltaMovement(Vec3.ZERO);
            entity.fallDistance = 0;
            entity.setNoGravity(true);
            entity.hurtMarked = true;
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.minecraftpokemon.iridium_ingot.indestructible"));
        tooltip.add(Component.translatable("item.minecraftpokemon.iridium_ingot.persistent"));
    }
}
