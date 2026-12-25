package com.adash333.minecraftpokemon.world;

import com.adash333.minecraftpokemon.MinecraftPokemonMod;
import com.adash333.minecraftpokemon.registry.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MinecraftPokemonMod.MOD_ID)
public final class UniversalAnvilRepair {
    private UniversalAnvilRepair() {
    }

    @SubscribeEvent
    public static void repair(AnvilUpdateEvent event) {
        ItemStack tool = event.getLeft();
        ItemStack material = event.getRight();
        if (!tool.isDamageableItem() || !tool.isDamaged()
                || !(material.is(Items.NETHERITE_INGOT) || material.is(ModItems.IRIDIUM_INGOT.get()))) {
            return;
        }

        ItemStack repaired = tool.copy();
        repaired.setDamageValue(0);
        String name = event.getName();
        if (name != null && !name.equals(tool.getHoverName().getString())) {
            if (name.isBlank()) {
                repaired.resetHoverName();
            } else {
                repaired.setHoverName(Component.literal(name));
            }
        }
        event.setOutput(repaired);
        event.setMaterialCost(1);
        event.setCost(1);
    }
}
