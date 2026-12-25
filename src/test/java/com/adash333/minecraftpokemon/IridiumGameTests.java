package com.adash333.minecraftpokemon;

import com.adash333.minecraftpokemon.item.IridiumMaceItem;
import com.adash333.minecraftpokemon.registry.ModBlocks;
import com.adash333.minecraftpokemon.registry.ModItems;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

@GameTestHolder(MinecraftPokemonMod.MOD_ID)
@PrefixGameTestTemplate(false)
public final class IridiumGameTests {
    private static ItemEntity drop(GameTestHelper helper, Item item, int count) {
        BlockPos pos = helper.absolutePos(new BlockPos(3, 3, 3));
        ItemEntity entity = new ItemEntity(helper.getLevel(), pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5,
                new ItemStack(item, count), 0, 0, 0);
        entity.setNoGravity(true);
        return entity;
    }

    @GameTest(template = "iridium_empty")
    public static void dropsRejectAllDamage(GameTestHelper helper) {
        ServerLevel level = helper.getLevel();
        List<DamageSource> sources = List.of(level.damageSources().inFire(), level.damageSources().lava(),
                level.damageSources().cactus(), level.damageSources().explosion(null, null),
                level.damageSources().anvil(null), level.damageSources().fellOutOfWorld(),
                level.damageSources().genericKill(), level.damageSources().generic());
        for (Item item : protectedItems()) {
            ItemEntity entity = drop(helper, item, 1);
            for (DamageSource source : sources) {
                helper.assertFalse(entity.hurt(source, 10000), "Iridium drop took " + source.getMsgId());
                helper.assertTrue(entity.isAlive() && entity.getItem().getCount() == 1, "Iridium drop was destroyed");
            }
        }
        ItemEntity ordinary = drop(helper, Items.IRON_INGOT, 1);
        ordinary.hurt(level.damageSources().cactus(), 10000);
        helper.assertTrue(ordinary.isRemoved(), "Control iron ingot should be destroyed");
        helper.succeed();
    }

    @GameTest(template = "iridium_empty")
    public static void oldAndReloadedDropsNeverExpire(GameTestHelper helper) {
        for (Item item : protectedItems()) {
            ItemEntity entity = drop(helper, item, 1);
            CompoundTag saved = new CompoundTag();
            entity.saveWithoutId(saved);
            saved.putShort("Age", (short)5999);
            saved.putInt("Lifespan", 6000);
            entity.load(saved);
            for (int i = 0; i < 10; i++) {
                entity.tick();
            }
            helper.assertTrue(entity.isAlive(), "An old iridium drop expired");
            helper.assertTrue(entity.getAge() < 0 && entity.getAge() != -32768,
                    "Lifetime refresh should preserve stack merging");
        }
        helper.succeed();
    }

    @GameTest(template = "iridium_empty")
    public static void voidRecoverySurvivesSaving(GameTestHelper helper) {
        ItemEntity entity = drop(helper, ModItems.IRIDIUM_INGOT.get(), 7);
        entity.tick();
        Vec3 anchor = entity.position();
        CompoundTag saved = new CompoundTag();
        entity.saveWithoutId(saved);
        ItemEntity loaded = new ItemEntity(EntityType.ITEM, helper.getLevel());
        loaded.load(saved);
        loaded.setNoGravity(false);
        loaded.setPos(anchor.x, helper.getLevel().getMinBuildHeight() - 100, anchor.z);
        loaded.setDeltaMovement(0, -10, 0);
        loaded.tick();
        helper.assertTrue(loaded.isAlive(), "Void destroyed the saved drop");
        helper.assertTrue(loaded.position().distanceTo(anchor) < 0.01, "Drop did not return to its saved location");
        helper.assertTrue(loaded.isNoGravity() && loaded.getDeltaMovement().lengthSqr() < 0.001,
                "Recovered drop should float");
        helper.assertTrue(loaded.getItem().getCount() == 7, "Recovery changed the stack count");
        helper.succeed();
    }

    @GameTest(template = "iridium_empty")
    public static void voidRecoveryHandlesMissingAnchor(GameTestHelper helper) {
        ItemEntity entity = drop(helper, ModItems.IRIDIUM_SWORD.get(), 1);
        entity.setPos(entity.getX(), helper.getLevel().getMinBuildHeight() - 100, entity.getZ());
        entity.tick();
        helper.assertTrue(entity.isAlive() && entity.getY() > helper.getLevel().getMinBuildHeight(),
                "Drop created in the void was not recovered");
        helper.assertTrue(entity.isNoGravity(), "Recovered drop should float");
        helper.succeed();
    }

    @GameTest(template = "iridium_empty")
    public static void dropsStillMergeAndCanBePickedUp(GameTestHelper helper) {
        ItemEntity first = drop(helper, ModItems.IRIDIUM_INGOT.get(), 7);
        ItemEntity second = drop(helper, ModItems.IRIDIUM_INGOT.get(), 6);
        helper.getLevel().addFreshEntity(first);
        helper.getLevel().addFreshEntity(second);
        first.tick();
        second.tick();
        ItemEntity survivor = first.isAlive() ? first : second;
        helper.assertTrue(first.isRemoved() != second.isRemoved(), "Drops did not merge");
        helper.assertTrue(survivor.getItem().getCount() == 13, "Merging lost or duplicated items");
        Player player = helper.makeMockPlayer();
        survivor.setNoPickUpDelay();
        survivor.playerTouch(player);
        helper.assertTrue(player.getInventory().countItem(ModItems.IRIDIUM_INGOT.get()) == 13,
                "Protected drop could not be picked up");
        helper.succeed();
    }

    @GameTest(template = "iridium_empty")
    public static void equipmentNeverLosesDurabilityAndCanBeEnchanted(GameTestHelper helper) {
        Player player = helper.makeMockPlayer();
        for (Item item : equipment()) {
            ItemStack stack = new ItemStack(item);
            helper.assertTrue(stack.isEnchantable(), "Iridium equipment should remain enchantable");
            stack.setDamageValue(stack.getMaxDamage() - 1);
            helper.assertTrue(stack.getDamageValue() == 0, "Damage assignment reduced durability");
            helper.assertFalse(stack.hurt(Integer.MAX_VALUE, helper.getLevel().random, null),
                    "Direct durability damage should never break iridium equipment");
            stack.hurtAndBreak(100000, player, broken -> helper.fail("Iridium equipment broke"));
            helper.assertTrue(stack.getCount() == 1 && stack.getDamageValue() == 0,
                    "Iridium equipment took wear damage");
        }
        helper.succeed();
    }

    @GameTest(template = "iridium_empty")
    public static void anvilFullyRepairsEveryKindOfEquipment(GameTestHelper helper) {
        List<Item> tools = List.of(Items.IRON_SWORD, Items.IRON_AXE, Items.DIAMOND_PICKAXE, Items.IRON_SHOVEL,
                Items.IRON_HOE, Items.IRON_HELMET, Items.DIAMOND_CHESTPLATE, Items.IRON_LEGGINGS, Items.IRON_BOOTS,
                Items.BOW, Items.CROSSBOW, Items.TRIDENT, Items.ELYTRA, Items.SHIELD, Items.FISHING_ROD,
                Items.SHEARS, Items.FLINT_AND_STEEL, Items.NETHERITE_SWORD, ModItems.PLATINUM_SWORD.get());
        for (Item material : List.of(Items.NETHERITE_INGOT, ModItems.IRIDIUM_INGOT.get())) {
            for (Item tool : tools) {
                Player player = helper.makeMockPlayer();
                player.experienceLevel = 30;
                AnvilMenu menu = new AnvilMenu(1, player.getInventory(), ContainerLevelAccess.NULL);
                ItemStack damaged = new ItemStack(tool);
                damaged.setDamageValue(damaged.getMaxDamage() - 1);
                damaged.enchant(Enchantments.UNBREAKING, 3);
                damaged.setHoverName(Component.literal("Keep this name"));
                menu.getSlot(0).set(damaged);
                menu.getSlot(1).set(new ItemStack(material, 3));
                menu.createResult();
                ItemStack output = menu.getSlot(2).getItem();
                helper.assertTrue(output.is(tool) && output.getDamageValue() == 0, "Anvil did not fully repair " + tool);
                helper.assertTrue(output.isEnchanted() && output.getHoverName().getString().equals("Keep this name"),
                        "Repair lost enchantments or custom name");
                helper.assertTrue(menu.getCost() == 1 && menu.getSlot(2).mayPickup(player), "Wrong repair level cost");
                menu.getSlot(2).onTake(player, output);
                helper.assertTrue(menu.getSlot(1).getItem().getCount() == 2, "Repair should consume one ingot");
                helper.assertTrue(player.experienceLevel == 29, "Repair should consume one level");
            }
        }
        helper.succeed();
    }

    @GameTest(template = "iridium_empty")
    public static void anvilCanRenameWhileRepairing(GameTestHelper helper) {
        Player player = helper.makeMockPlayer();
        AnvilMenu menu = new AnvilMenu(1, player.getInventory(), ContainerLevelAccess.NULL);
        ItemStack damaged = new ItemStack(Items.DIAMOND_AXE);
        damaged.setDamageValue(100);
        menu.getSlot(0).set(damaged);
        menu.getSlot(1).set(new ItemStack(ModItems.IRIDIUM_INGOT.get()));
        menu.setItemName("Restored axe");
        menu.createResult();
        helper.assertTrue(menu.getSlot(2).getItem().getHoverName().getString().equals("Restored axe"),
                "Anvil rename was ignored");
        helper.assertTrue(menu.getSlot(2).getItem().getDamageValue() == 0, "Renamed axe was not repaired");
        helper.succeed();
    }

    @GameTest(template = "iridium_empty")
    public static void rawIridiumMustBeSurroundedByEightPlatinumIngots(GameTestHelper helper) {
        Player player = helper.makeMockPlayer();
        CraftingContainer grid = new TransientCraftingContainer(new CraftingMenu(1, player.getInventory()), 3, 3);
        for (int slot = 0; slot < 9; slot++) {
            grid.setItem(slot, new ItemStack(slot == 4 ? ModItems.RAW_IRIDIUM.get() : ModItems.PLATINUM_INGOT.get()));
        }
        CraftingRecipe recipe = helper.getLevel().getRecipeManager().getRecipeFor(RecipeType.CRAFTING, grid,
                helper.getLevel()).orElseThrow();
        helper.assertTrue(recipe.assemble(grid, helper.getLevel().registryAccess()).is(ModItems.IRIDIUM_INGOT.get()),
                "Alloy recipe did not produce iridium");
        grid.setItem(0, ItemStack.EMPTY);
        helper.assertFalse(recipe.matches(grid, helper.getLevel()), "All eight platinum ingots should be required");
        helper.succeed();
    }

    @GameTest(template = "iridium_empty")
    public static void allTenEquipmentRecipesUseVanillaShapes(GameTestHelper helper) {
        Map<String, String[]> patterns = Map.of(
                "sword", new String[]{"I", "I", "S"}, "pickaxe", new String[]{"III", " S ", " S "},
                "axe", new String[]{"II", "IS", " S"}, "shovel", new String[]{"I", "S", "S"},
                "hoe", new String[]{"II", " S", " S"}, "helmet", new String[]{"III", "I I"},
                "chestplate", new String[]{"I I", "III", "III"}, "leggings", new String[]{"III", "I I", "I I"},
                "boots", new String[]{"I I", "I I"}, "mace", new String[]{"I", "B"});
        for (Map.Entry<String, String[]> entry : patterns.entrySet()) {
            CraftingContainer grid = new TransientCraftingContainer(new CraftingMenu(1, helper.makeMockPlayer().getInventory()), 3, 3);
            for (int row = 0; row < entry.getValue().length; row++) {
                String pattern = entry.getValue()[row];
                for (int col = 0; col < pattern.length(); col++) {
                    char symbol = pattern.charAt(col);
                    if (symbol != ' ') {
                        grid.setItem(row * 3 + col, new ItemStack(symbol == 'I' ? ModItems.IRIDIUM_INGOT.get()
                                : symbol == 'S' ? Items.STICK : Items.BLAZE_ROD));
                    }
                }
            }
            ResourceLocation id = new ResourceLocation(MinecraftPokemonMod.MOD_ID, "iridium_" + entry.getKey());
            CraftingRecipe recipe = helper.getLevel().getRecipeManager().getRecipeFor(RecipeType.CRAFTING, grid,
                    helper.getLevel()).orElseThrow();
            helper.assertTrue(recipe.getId().equals(id), "Wrong shaped recipe: " + id);
        }
        helper.succeed();
    }

    @GameTest(template = "iridium_empty")
    public static void oreDropsRawIridiumOrSilkTouchedOre(GameTestHelper helper) {
        BlockPos pos = helper.absolutePos(new BlockPos(3, 3, 3));
        var state = ModBlocks.IRIDIUM_ORE.get().defaultBlockState();
        ItemStack pickaxe = new ItemStack(Items.DIAMOND_PICKAXE);
        helper.assertTrue(pickaxe.isCorrectToolForDrops(state), "Diamond pickaxe should mine the ore");
        helper.assertFalse(new ItemStack(Items.IRON_PICKAXE).isCorrectToolForDrops(state),
                "Iron pickaxe should not harvest the ore");
        List<ItemStack> normal = Block.getDrops(state, helper.getLevel(), pos, null, null, pickaxe);
        helper.assertTrue(normal.size() == 1 && normal.get(0).is(ModItems.RAW_IRIDIUM.get()), "Ore should drop raw iridium");
        pickaxe.enchant(Enchantments.SILK_TOUCH, 1);
        List<ItemStack> silk = Block.getDrops(state, helper.getLevel(), pos, null, null, pickaxe);
        helper.assertTrue(silk.size() == 1 && silk.get(0).is(ModBlocks.IRIDIUM_ORE_ITEM.get()), "Silk Touch should preserve ore");
        helper.assertTrue(helper.getLevel().registryAccess().registryOrThrow(Registries.PLACED_FEATURE)
                .containsKey(new ResourceLocation(MinecraftPokemonMod.MOD_ID, "iridium_ore")), "Ore world generation is missing");
        helper.succeed();
    }

    @GameTest(template = "iridium_empty")
    public static void maceSmashAddsDamageAndResetsFallDistance(GameTestHelper helper) {
        Player player = helper.makeMockPlayer();
        player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, new ItemStack(ModItems.IRIDIUM_MACE.get()));
        player.fallDistance = 4;
        player.setDeltaMovement(0, -0.5, 0);
        Zombie target = new Zombie(EntityType.ZOMBIE, helper.getLevel());
        target.hurt(helper.getLevel().damageSources().playerAttack(player), 1);
        helper.assertTrue(target.getHealth() < 7, "Mace smash did not add damage");
        helper.assertTrue(player.fallDistance == 0, "Successful smash did not reset fall distance");
        helper.assertTrue(IridiumMaceItem.smashBonus(4) == 14, "Unexpected smash height scaling");
        helper.succeed();
    }

    private static List<Item> equipment() {
        return List.of(ModItems.IRIDIUM_SWORD.get(), ModItems.IRIDIUM_PICKAXE.get(), ModItems.IRIDIUM_AXE.get(),
                ModItems.IRIDIUM_SHOVEL.get(), ModItems.IRIDIUM_HOE.get(), ModItems.IRIDIUM_MACE.get(),
                ModItems.IRIDIUM_HELMET.get(), ModItems.IRIDIUM_CHESTPLATE.get(), ModItems.IRIDIUM_LEGGINGS.get(),
                ModItems.IRIDIUM_BOOTS.get());
    }

    private static List<Item> protectedItems() {
        java.util.ArrayList<Item> items = new java.util.ArrayList<>(equipment());
        items.add(ModItems.IRIDIUM_INGOT.get());
        return items;
    }
}
