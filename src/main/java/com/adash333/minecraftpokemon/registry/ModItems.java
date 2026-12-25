package com.adash333.minecraftpokemon.registry;

import com.adash333.minecraftpokemon.MinecraftPokemonMod;
import com.adash333.minecraftpokemon.item.DrinkItem;
import com.adash333.minecraftpokemon.item.FirearmItem;
import com.adash333.minecraftpokemon.item.IridiumIngotItem;
import com.adash333.minecraftpokemon.item.IridiumEquipment;
import com.adash333.minecraftpokemon.item.IridiumMaceItem;
import com.adash333.minecraftpokemon.item.MonsterBallItem;
import com.adash333.minecraftpokemon.item.NipponMaruItem;
import com.adash333.minecraftpokemon.item.PeachBerryItem;
import com.adash333.minecraftpokemon.item.PlatinumMaterial;
import com.adash333.minecraftpokemon.item.PlatinumSwordItem;
import com.adash333.minecraftpokemon.item.ShurikenItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MinecraftPokemonMod.MOD_ID);

    public static final RegistryObject<Item> UNICORN_SPAWN_EGG = ITEMS.register("unicorn_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.UNICORN, 0xF4F0FF, 0xC89FEF, new Item.Properties()));

    public static final RegistryObject<Item> NIPPON_MARU = ITEMS.register("nippon_maru", NipponMaruItem::new);

    public static final RegistryObject<Item> MONSTER_BALL = ITEMS.register("monster_ball",
            () -> new MonsterBallItem(new Item.Properties().stacksTo(16)));

    public static final RegistryObject<Item> PEACH_BERRY = ITEMS.register("peach_berry",
            () -> new PeachBerryItem(new Item.Properties().stacksTo(64)));

    public static final RegistryObject<Item> RAINBOW_MANGO = ITEMS.register("rainbow_mango",
            () -> new Item(new Item.Properties().stacksTo(64)));

    public static final RegistryObject<Item> HAMBURGER = ITEMS.register("hamburger",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(10)
                    .saturationMod(0.8F)
                    .build())));

    public static final RegistryObject<Item> FRENCH_FRIES = ITEMS.register("french_fries",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationMod(0.5F)
                    .build())));

    public static final RegistryObject<Item> ICE_CREAM = ITEMS.register("ice_cream",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(5)
                    .saturationMod(0.4F)
                    .build())));

    public static final RegistryObject<Item> SALAD = ITEMS.register("salad",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(4)
                    .saturationMod(0.6F)
                    .build())));

    public static final RegistryObject<Item> CREEPER_COLA = ITEMS.register("creeper_cola",
            () -> new DrinkItem(new Item.Properties().stacksTo(16).food(new FoodProperties.Builder()
                    .nutrition(4)
                    .saturationMod(0.3F)
                    .alwaysEat()
                    .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 30 * 20), 1.0F)
                    .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 30 * 20, 3), 1.0F)
                    .build()), true));

    public static final RegistryObject<Item> MELON_PAN = ITEMS.register("melon_pan",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(8)
                    .saturationMod(0.8F)
                    .build())));

    public static final RegistryObject<Item> ALLAY_BREAD = ITEMS.register("allay_bread",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationMod(0.6F)
                    .alwaysEat()
                    .effect(() -> new MobEffectInstance(ModEffects.ALLAY_FORM.get(), -1, 0, false, false, false), 1.0F)
                    .build())));
    public static final RegistryObject<Item> MELON_SODA = ITEMS.register("melon_soda",
            () -> new DrinkItem(new Item.Properties().stacksTo(16).food(new FoodProperties.Builder()
                    .nutrition(4)
                    .saturationMod(0.3F)
                    .alwaysEat()
                    .effect(() -> new MobEffectInstance(MobEffects.JUMP, 30 * 20), 1.0F)
                    .build()), true));

    public static final RegistryObject<Item> WATER = ITEMS.register("water",
            () -> drink(1, 0.1F));

    public static final RegistryObject<Item> HONEY_LEMON = ITEMS.register("honey_lemon",
            () -> drink(4, 0.5F));

    public static final RegistryObject<Item> CHOCOLATE_DRINK = ITEMS.register("chocolate_drink",
            () -> drink(6, 0.7F));

    public static final RegistryObject<Item> ORANGE_JUICE = ITEMS.register("orange_juice",
            () -> drink(4, 0.4F));

    public static final RegistryObject<Item> APPLE_JUICE = ITEMS.register("apple_juice",
            () -> drink(4, 0.4F));

    public static final RegistryObject<Item> GRAPE_JUICE = ITEMS.register("grape_juice",
            () -> drink(4, 0.4F));

    public static final RegistryObject<Item> COFFEE = ITEMS.register("coffee",
            () -> new DrinkItem(new Item.Properties().stacksTo(16).food(new FoodProperties.Builder()
                    .nutrition(2)
                    .saturationMod(0.2F)
                    .alwaysEat()
                    .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 30 * 20), 1.0F)
                    .build()), false));

    public static final RegistryObject<Item> MP_ACE = ITEMS.register("mp_ace", FirearmItem::new);
    public static final RegistryObject<Item> AK_47 = ITEMS.register("ak_47", FirearmItem::new);
    public static final RegistryObject<Item> SHURIKEN = ITEMS.register("shuriken", ShurikenItem::new);
    public static final RegistryObject<Item> PLATINUM_SWORD = ITEMS.register("platinum_sword", PlatinumSwordItem::new);
    public static final RegistryObject<Item> PLATINUM_HELMET = ITEMS.register("platinum_helmet",
            () -> platinumArmor(ArmorItem.Type.HELMET));
    public static final RegistryObject<Item> PLATINUM_CHESTPLATE = ITEMS.register("platinum_chestplate",
            () -> platinumArmor(ArmorItem.Type.CHESTPLATE));
    public static final RegistryObject<Item> PLATINUM_LEGGINGS = ITEMS.register("platinum_leggings",
            () -> platinumArmor(ArmorItem.Type.LEGGINGS));
    public static final RegistryObject<Item> PLATINUM_BOOTS = ITEMS.register("platinum_boots",
            () -> platinumArmor(ArmorItem.Type.BOOTS));
    public static final RegistryObject<Item> PLATINUM_INGOT = ITEMS.register("platinum_ingot",
            () -> new Item(new Item.Properties().fireResistant()));
    public static final RegistryObject<Item> IRIDIUM_INGOT = ITEMS.register("iridium_ingot", IridiumIngotItem::new);
    public static final RegistryObject<Item> RAW_IRIDIUM = ITEMS.register("raw_iridium", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> IRIDIUM_SWORD = ITEMS.register("iridium_sword", IridiumEquipment.Sword::new);
    public static final RegistryObject<Item> IRIDIUM_PICKAXE = ITEMS.register("iridium_pickaxe", IridiumEquipment.Pickaxe::new);
    public static final RegistryObject<Item> IRIDIUM_AXE = ITEMS.register("iridium_axe", IridiumEquipment.Axe::new);
    public static final RegistryObject<Item> IRIDIUM_SHOVEL = ITEMS.register("iridium_shovel", IridiumEquipment.Shovel::new);
    public static final RegistryObject<Item> IRIDIUM_HOE = ITEMS.register("iridium_hoe", IridiumEquipment.Hoe::new);
    public static final RegistryObject<Item> IRIDIUM_MACE = ITEMS.register("iridium_mace", IridiumMaceItem::new);
    public static final RegistryObject<Item> IRIDIUM_HELMET = ITEMS.register("iridium_helmet", () -> new IridiumEquipment.Armor(ArmorItem.Type.HELMET));
    public static final RegistryObject<Item> IRIDIUM_CHESTPLATE = ITEMS.register("iridium_chestplate", () -> new IridiumEquipment.Armor(ArmorItem.Type.CHESTPLATE));
    public static final RegistryObject<Item> IRIDIUM_LEGGINGS = ITEMS.register("iridium_leggings", () -> new IridiumEquipment.Armor(ArmorItem.Type.LEGGINGS));
    public static final RegistryObject<Item> IRIDIUM_BOOTS = ITEMS.register("iridium_boots", () -> new IridiumEquipment.Armor(ArmorItem.Type.BOOTS));

    private static ArmorItem platinumArmor(ArmorItem.Type type) {
        return new ArmorItem(PlatinumMaterial.PLATINUM, type, new Item.Properties().fireResistant());
    }

    private static DrinkItem drink(int nutrition, float saturation) {
        return new DrinkItem(new Item.Properties().stacksTo(16).food(new FoodProperties.Builder()
                .nutrition(nutrition)
                .saturationMod(saturation)
                .alwaysEat()
                .build()), true);
    }

    private ModItems() {
    }
}
