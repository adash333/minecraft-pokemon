package com.adash333.minecraftpokemon.item;

import com.adash333.minecraftpokemon.MinecraftPokemonMod;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MinecraftPokemonMod.MOD_ID)
public final class IridiumEquipment {
    private IridiumEquipment() {
    }

    private static Item.Properties properties() {
        return new Item.Properties().fireResistant();
    }

    @SubscribeEvent
    public static void tooltip(ItemTooltipEvent event) {
        if (event.getItemStack().getItem() instanceof IndestructibleIridium) {
            event.getToolTip().add(Component.translatable("item.minecraftpokemon.iridium_equipment.unbreakable"));
        }
    }

    public static final class Sword extends SwordItem implements IndestructibleIridium {
        @Override
        public boolean isEnchantable(ItemStack stack) {
            return true;
        }

        public Sword() {
            super(IridiumMaterial.IRIDIUM, 3, -2.4F, properties());
        }

        @Override
        public boolean canBeHurtBy(DamageSource source) {
            return false;
        }
    }

    public static final class Pickaxe extends PickaxeItem implements IndestructibleIridium {
        @Override
        public boolean isEnchantable(ItemStack stack) {
            return true;
        }

        public Pickaxe() {
            super(IridiumMaterial.IRIDIUM, 1, -2.8F, properties());
        }

        @Override
        public boolean canBeHurtBy(DamageSource source) {
            return false;
        }
    }

    public static final class Axe extends AxeItem implements IndestructibleIridium {
        @Override
        public boolean isEnchantable(ItemStack stack) {
            return true;
        }

        public Axe() {
            super(IridiumMaterial.IRIDIUM, 5, -3.0F, properties());
        }

        @Override
        public boolean canBeHurtBy(DamageSource source) {
            return false;
        }
    }

    public static final class Shovel extends ShovelItem implements IndestructibleIridium {
        @Override
        public boolean isEnchantable(ItemStack stack) {
            return true;
        }

        public Shovel() {
            super(IridiumMaterial.IRIDIUM, 1.5F, -3.0F, properties());
        }

        @Override
        public boolean canBeHurtBy(DamageSource source) {
            return false;
        }
    }

    public static final class Hoe extends HoeItem implements IndestructibleIridium {
        @Override
        public boolean isEnchantable(ItemStack stack) {
            return true;
        }

        public Hoe() {
            super(IridiumMaterial.IRIDIUM, -4, 0.0F, properties());
        }

        @Override
        public boolean canBeHurtBy(DamageSource source) {
            return false;
        }
    }

    public static final class Armor extends ArmorItem implements IndestructibleIridium {
        @Override
        public boolean isEnchantable(ItemStack stack) {
            return true;
        }

        public Armor(Type type) {
            super(IridiumMaterial.IRIDIUM, type, properties());
        }

        @Override
        public boolean canBeHurtBy(DamageSource source) {
            return false;
        }
    }
}
