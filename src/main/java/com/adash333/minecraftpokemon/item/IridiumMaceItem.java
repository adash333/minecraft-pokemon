package com.adash333.minecraftpokemon.item;

import com.adash333.minecraftpokemon.MinecraftPokemonMod;
import com.adash333.minecraftpokemon.registry.ModItems;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MinecraftPokemonMod.MOD_ID)
public final class IridiumMaceItem extends SwordItem implements IndestructibleIridium {
    public IridiumMaceItem() {
        super(IridiumMaterial.IRIDIUM, 5, -3.4F, new Properties().fireResistant());
    }

    @Override
    public boolean isEnchantable(ItemStack stack) {
        return true;
    }

    @Override
    public boolean canBeHurtBy(DamageSource source) {
        return false;
    }

    public static float smashBonus(float fallDistance) {
        return Math.min(fallDistance, 3) * 4
                + Math.min(Math.max(fallDistance - 3, 0), 5) * 2
                + Math.max(fallDistance - 8, 0);
    }

    @SubscribeEvent
    public static void smash(LivingHurtEvent event) {
        if (event.getSource().getDirectEntity() instanceof LivingEntity attacker
                && (event.getSource().is(DamageTypes.PLAYER_ATTACK) || event.getSource().is(DamageTypes.MOB_ATTACK))
                && attacker.getMainHandItem().is(ModItems.IRIDIUM_MACE.get())
                && attacker.fallDistance > 1.5F && !attacker.isFallFlying()
                && attacker.getDeltaMovement().y < 0) {
            event.setAmount(event.getAmount() + smashBonus(attacker.fallDistance));
            attacker.resetFallDistance();
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.minecraftpokemon.iridium_mace.smash"));
    }
}
