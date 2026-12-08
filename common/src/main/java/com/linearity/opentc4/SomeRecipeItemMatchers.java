package com.linearity.opentc4;

import com.linearity.opentc4.recipeclean.itemmatch.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import thaumcraft.common.items.ThaumcraftItemInstances;
import thaumcraft.common.items.ThaumcraftItemsRegistry;

import static net.minecraft.tags.ItemTags.*;
import static thaumcraft.common.items.ThaumcraftItemInstances.*;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.*;

public class SomeRecipeItemMatchers {

    public static final RecipeItemMatcher EMPTY_MATCHER = EmptyMatcher.EMPTY_MATCHER;
    public static final RecipeItemMatcher WAND_CAP_MATCHER = TagItemMatcher.of(WAND_CAP);
    public static final RecipeItemMatcher WAND_ROD_MATCHER = TagItemMatcher.of(WAND_ROD);
    public static final RecipeItemMatcher STAFF_ROD_MATCHER = TagItemMatcher.of(STAFF_ROD);
    public static final RecipeItemMatcher PRIMAL_CHARM_MATCHER = ItemMatcher.of(ThaumcraftItemsRegistry.SUPPLIER_PRIMAL_CHARM.get());
    public static final RecipeItemMatcher SCEPTRE_MATCHER = ItemMatcher.of(ThaumcraftItemsRegistry.SUPPLIER_SCEPTRE_CASTING.get());
    public static final RecipeItemMatcher COPPER_NUGGET_MATCHER = TagItemMatcher.of(getNuggetTags("copper"));
    public static final RecipeItemMatcher SILVER_NUGGET_MATCHER = TagItemMatcher.of(getNuggetTags("silver"));
    public static final RecipeItemMatcher AIR_SHARD_MATCHER = ItemMatcher.of(AIR_SHARD());
    public static final RecipeItemMatcher GOLD_NUGGET_MATCHER = ItemMatcher.of(Items.GOLD_NUGGET);
    public static final RecipeItemMatcher STRING_MATCHER = ItemMatcher.of(Items.STRING);
    public static final RecipeItemMatcher STONE_MATCHER = ItemMatcher.of(Items.STONE);
    public static final RecipeItemMatcher WOODEN_SLAB = TagItemMatcher.of(WOODEN_SLABS);
    public static final RecipeItemMatcher GLASS_MATCHER = TagItemMatcher.of(TagKey.create(Registries.ITEM,new ResourceLocation("c","glass_blocks")));
    public static final RecipeItemMatcher ALCHEMICAL_CONSTRUCT_MATCHER = ItemMatcher.of(ALCHEMICAL_CONSTRUCT());
    public static final RecipeItemMatcher GREATWOOD_PLANKS_MATCHER = ItemMatcher.of(GREATWOOD_PLANKS());
    public static final RecipeItemMatcher TUBE_MATCHER = ItemMatcher.of(ESSENTIA_TUBE());
    public static final RecipeItemMatcher GREATWOOD_LOG = ItemMatcher.of(GREATWOOD_LOG());
    public static final RecipeItemMatcher TABLE_MATCHER = ItemMatcher.of(TABLE());
    public static final RecipeItemMatcher QUARTZ_MATCHER = ItemMatcher.of(Items.QUARTZ);
    public static final RecipeItemMatcher ESSENTIA_JAR_MATCHER = ItemMatcher.of(ESSENTIA_JAR());
    public static final RecipeItemMatcher ANY_SHARD_MATCHER = TagItemMatcher.of(SHARDS);
    public static final RecipeItemMatcher WOOD_PLANK_MATCHER = TagItemMatcher.of(PLANKS);
    public static final RecipeItemMatcher THAUMIUM_INGOT_MATCHER = TagItemMatcher.of(THAUMIUM_INGOT_TAG);
    public static final RecipeItemMatcher GREATWOOD_WAND_ROD = ItemMatcher.of(GREATWOOD_WAND_ROD());
    public static final RecipeItemMatcher ESSENTIA_PHIAL_MATCHER = ItemMatcher.of(ESSENTIA_PHIAL());
    public static final RecipeItemMatcher IRON_INGOT_MATCHER = ItemMatcher.of(Items.IRON_INGOT);
    public static final RecipeItemMatcher ARCANE_STONE_MATCHER = ItemMatcher.of(ARCANE_STONE_BLOCK());
    public static final RecipeItemMatcher WOOL_MATCHER = TagItemMatcher.of(WOOL);
    public static final RecipeItemMatcher AMBER_BLOCK_MATCHER = ItemMatcher.of(AMBER_BLOCK());
    public static final RecipeItemMatcher WOODEN_STICK_MATCHER = ItemMatcher.of(Items.STICK);
    public static final RecipeItemMatcher ARCANE_STONE_BRICKS_MATCHER = ItemMatcher.of(ARCANE_STONE_BRICKS());
    public static final RecipeItemMatcher STONE_SLAB_MATCHER = ItemMatcher.of(Items.STONE_SLAB);
    public static final RecipeItemMatcher ENCHANTED_FABRIC_MATCHER = ItemMatcher.of(ENCHANTED_FABRIC());
    public static final RecipeItemMatcher ARROW_MATCHER = ItemMatcher.of(Items.ARROW);
    public static final RecipeItemMatcher GOLD_INGOT_MATCHER = ItemMatcher.of(Items.GOLD_INGOT);
    public static final RecipeItemMatcher RED_WOOL_MATCHER = ItemMatcher.of(Items.RED_WOOL);
    public static final RecipeItemMatcher BLACK_WOOL_MATCHER = ItemMatcher.of(Items.BLACK_WOOL);

    public static final RecipeItemMatcher REDSTONE_BLOCK_MATCHER = ItemMatcher.of(Items.REDSTONE_BLOCK);
    public static final RecipeItemMatcher WATER_SHARD_MATCHER = ItemMatcher.of(WATER_SHARD());
    public static final RecipeItemMatcher BALANCE_SHARD_MATCHER = ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD());
    public static final RecipeItemMatcher BRICK_MATCHER = ItemMatcher.of(Items.BRICK);
    public static final RecipeItemMatcher NITOR_MATCHER = ItemMatcher.of(ThaumcraftItemInstances.NITOR());
    public static final RecipeItemMatcher QUARTZ_BLOCK_MATCHER = ItemMatcher.of(Items.QUARTZ_BLOCK);
    public static final RecipeItemMatcher PISTON_MATCHER = ItemMatcher.of(Items.PISTON);
    public static final RecipeItemMatcher DISPENSER_MATCHER = ItemMatcher.of(Items.DISPENSER);
    public static final RecipeItemMatcher EARTH_SHARD_MATCHER = ItemMatcher.of(EARTH_SHARD());
    public static final RecipeItemMatcher FIRE_SHARD_MATCHER = ItemMatcher.of(FIRE_SHARD());
    public static final RecipeItemMatcher ORDER_SHARD_MATCHER = ItemMatcher.of(ORDER_SHARD());
    public static final RecipeItemMatcher DIAMOND_MATCHER = ItemMatcher.of(Items.DIAMOND);
    public static final RecipeItemMatcher VOID_NUGGET_MATCHER = TagItemMatcher.of(getNuggetTags("void"));
    public static final RecipeItemMatcher ENDER_PEARL_MATCHER = ItemMatcher.of(Items.ENDER_PEARL);
    public static final RecipeItemMatcher ENTROPY_SHARD_MATCHER = ItemMatcher.of(ENTROPY_SHARD());
    public static final RecipeItemMatcher BONE_BOW_MATCHER = ItemMatcher.of(Items.BONE);

}
