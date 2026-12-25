package com.adash333.minecraftpokemon;

import com.adash333.minecraftpokemon.entity.MewBlockEntity;
import com.adash333.minecraftpokemon.entity.DragonPokemonEntity;
import com.adash333.minecraftpokemon.item.FirearmItem;
import com.adash333.minecraftpokemon.item.NipponMaruItem;
import com.adash333.minecraftpokemon.registry.ModBlocks;
import com.adash333.minecraftpokemon.registry.ModEntities;
import com.adash333.minecraftpokemon.registry.ModItems;
import com.adash333.minecraftpokemon.registry.ModMenus;
import com.adash333.minecraftpokemon.registry.ModEffects;
import com.adash333.minecraftpokemon.world.SpawnGachaPlacer;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MinecraftPokemonMod.MOD_ID)
public class MinecraftPokemonMod {
    public static final String MOD_ID = "minecraftpokemon";

    public MinecraftPokemonMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.ITEMS.register(modBus);
        ModEffects.EFFECTS.register(modBus);
        ModBlocks.BLOCKS.register(modBus);
        ModEntities.ENTITY_TYPES.register(modBus);
        ModMenus.MENUS.register(modBus);
        NipponMaruItem.registerNetwork();
        FirearmItem.registerNetwork();

        modBus.addListener(this::addCreativeItems);
        modBus.addListener(this::registerAttributes);
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> com.adash333.minecraftpokemon.client.ClientSetup.register(modBus));

        MinecraftForge.EVENT_BUS.register(new SpawnGachaPlacer());
    }

    private void addCreativeItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(ModItems.UNICORN_SPAWN_EGG);
        }
        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            event.accept(ModItems.NIPPON_MARU);
            event.accept(ModItems.MP_ACE);
            event.accept(ModItems.AK_47);
            event.accept(ModItems.SHURIKEN);
            event.accept(ModItems.PLATINUM_SWORD);
            event.accept(ModItems.PLATINUM_HELMET);
            event.accept(ModItems.PLATINUM_CHESTPLATE);
            event.accept(ModItems.PLATINUM_LEGGINGS);
            event.accept(ModItems.PLATINUM_BOOTS);
            event.accept(ModItems.IRIDIUM_SWORD);
            event.accept(ModItems.IRIDIUM_AXE);
            event.accept(ModItems.IRIDIUM_MACE);
            event.accept(ModItems.IRIDIUM_HELMET);
            event.accept(ModItems.IRIDIUM_CHESTPLATE);
            event.accept(ModItems.IRIDIUM_LEGGINGS);
            event.accept(ModItems.IRIDIUM_BOOTS);
        }
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.PLATINUM_INGOT);
            event.accept(ModItems.IRIDIUM_INGOT);
            event.accept(ModItems.RAW_IRIDIUM);
        }
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(ModBlocks.IRIDIUM_ORE);
        }
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.IRIDIUM_PICKAXE);
            event.accept(ModItems.IRIDIUM_AXE);
            event.accept(ModItems.IRIDIUM_SHOVEL);
            event.accept(ModItems.IRIDIUM_HOE);
            event.accept(ModItems.MONSTER_BALL);
            event.accept(ModItems.PEACH_BERRY);
            event.accept(ModItems.RAINBOW_MANGO);
            event.accept(ModItems.HAMBURGER);
            event.accept(ModItems.FRENCH_FRIES);
            event.accept(ModItems.ICE_CREAM);
            event.accept(ModItems.SALAD);
            event.accept(ModItems.CREEPER_COLA);
            event.accept(ModItems.MELON_PAN);
            event.accept(ModItems.ALLAY_BREAD);
            event.accept(ModItems.MELON_SODA);
            event.accept(ModItems.WATER);
            event.accept(ModItems.HONEY_LEMON);
            event.accept(ModItems.CHOCOLATE_DRINK);
            event.accept(ModItems.ORANGE_JUICE);
            event.accept(ModItems.APPLE_JUICE);
            event.accept(ModItems.GRAPE_JUICE);
            event.accept(ModItems.COFFEE);
            event.accept(ModBlocks.BALL_GACHA);
            event.accept(ModBlocks.FOOD_GACHA);
            event.accept(ModBlocks.VENDING_MACHINE);
            event.accept(ModBlocks.ESCALATOR);
        }
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        AttributeSupplier attributes = MewBlockEntity.createAttributes().build();
        event.put(ModEntities.MEW_BLOCK.get(), attributes);
        event.put(ModEntities.UNICORN.get(), AbstractHorse.createBaseHorseAttributes().build());
        event.put(ModEntities.DRAGON_POKEMON.get(), DragonPokemonEntity.createAttributes().build());
    }

}
