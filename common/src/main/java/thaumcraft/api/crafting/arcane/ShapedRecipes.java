package thaumcraft.api.crafting.arcane;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.itemmatch.ItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.ItemMatcherOr;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.TagItemMatcher;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.api.research.ThaumcraftResearches;
import thaumcraft.common.items.ThaumcraftItemInstances;
import thaumcraft.common.lib.crafting.ArcaneSceptreRecipe;
import thaumcraft.common.lib.crafting.ArcaneStaffRecipe;
import thaumcraft.common.lib.crafting.ArcaneWandRecipe;
import thaumcraft.common.lib.resourcelocations.AbstractArcaneRecipeResourceLocation;

import static com.linearity.opentc4.SomeRecipeItemMatchers.*;
import static com.linearity.opentc4.SomeRecipeItemMatchers.GREATWOOD_LOG;
import static com.linearity.opentc4.SomeRecipeItemMatchers.GREATWOOD_WAND_ROD;
import static com.linearity.opentc4.recipeclean.itemmatch.EmptyMatcher.EMPTY_MATCHER;
import static net.minecraft.tags.ItemTags.WOODEN_TRAPDOORS;
import static thaumcraft.common.items.ThaumcraftItemInstances.*;
import static thaumcraft.common.items.ThaumcraftItemInstances.GREATWOOD_WAND_ROD;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.getNuggetTags;

public class ShapedRecipes {

        public static final @NotNull ItemMatcher REDSTONE_BLOCK_MATCHER = ItemMatcher.of(Items.REDSTONE_BLOCK);
        public static final @NotNull ItemMatcher WATER_SHARD_MATCHER = ItemMatcher.of(WATER_SHARD());
        public static final @NotNull ItemMatcher BALANCE_SHARD_MATCHER = ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD());
        public static final @NotNull ItemMatcher BRICK_MATCHER = ItemMatcher.of(Items.BRICK);
        public static final @NotNull ItemMatcher NITOR_MATCHER = ItemMatcher.of(ThaumcraftItemInstances.NITOR());
        public static final @NotNull ItemMatcher QUARTZ_BLOCK_MATCHER = ItemMatcher.of(Items.QUARTZ_BLOCK);
        public static final @NotNull ItemMatcher PISTON_MATCHER = ItemMatcher.of(Items.PISTON);
        public static final @NotNull ItemMatcher DISPENSER_MATCHER = ItemMatcher.of(Items.DISPENSER);
        public static final @NotNull ItemMatcher EARTH_SHARD_MATCHER = ItemMatcher.of(EARTH_SHARD());
        public static final @NotNull ItemMatcher FIRE_SHARD_MATCHER = ItemMatcher.of(FIRE_SHARD());
        public static final @NotNull ItemMatcher ORDER_SHARD_MATCHER = ItemMatcher.of(ORDER_SHARD());
        public static final @NotNull ItemMatcher DIAMOND_MATCHER = ItemMatcher.of(Items.DIAMOND);
        public static final @NotNull ItemMatcherOr VOID_NUGGET_MATCHER = TagItemMatcher.of(getNuggetTags("void"));
        public static final @NotNull ItemMatcher ENDER_PEARL_MATCHER = ItemMatcher.of(Items.ENDER_PEARL);
        public static final @NotNull ItemMatcher ENTROPY_SHARD_MATCHER = ItemMatcher.of(ENTROPY_SHARD());
        public static final @NotNull ItemMatcher BONE_BOW_MATCHER = ItemMatcher.of(Items.BONE);

        public static void registerShapedRecipes() {
        new ArcaneWandRecipe();
        new ArcaneStaffRecipe();
        new ArcaneSceptreRecipe();

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "primal_arrow_entropy"),
                ThaumcraftResearches.PRIMAL_ARROW, new ItemStack(ENTROPY_ARROW(), 8),
                UnmodifiableCentiVisList.of(
                        Aspects.ENTROPY, 8), new RecipeItemMatcher[][]{
                {ARROW_MATCHER, ARROW_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, ENTROPY_SHARD_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, ARROW_MATCHER, ARROW_MATCHER}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "focus_primal"),
                ThaumcraftResearches.FOCUS_PRIMAL, new ItemStack(ThaumcraftItemInstances.PRIMAL_FOCUS()),
                UnmodifiableCentiVisList.of(
                        Aspects.EARTH, 25,
                        Aspects.ENTROPY, 25,
                        Aspects.ORDER, 25,
                        Aspects.AIR, 25,
                        Aspects.FIRE, 25,
                        Aspects.WATER, 25
                ), new RecipeItemMatcher[][]{
                {DIAMOND_MATCHER, QUARTZ_MATCHER, DIAMOND_MATCHER},
                {QUARTZ_MATCHER, PRIMAL_CHARM_MATCHER, QUARTZ_MATCHER},
                {DIAMOND_MATCHER, QUARTZ_MATCHER, DIAMOND_MATCHER}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "tube"),
                ThaumcraftResearches.TUBES, new ItemStack(ESSENTIA_TUBE(), 8),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 5,
                        Aspects.ORDER, 5
                ), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, ItemMatcher.of(QUICKSILVER_DROP()), EMPTY_MATCHER},
                {IRON_INGOT_MATCHER, GLASS_MATCHER, IRON_INGOT_MATCHER},
                {EMPTY_MATCHER, GOLD_NUGGET_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "silver_inert_wand_cap"),
                ThaumcraftResearches.SILVER_WAND_CAP, new ItemStack(SILVER_INERT_WAND_CAP()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 4,
                        Aspects.FIRE, 4,
                        Aspects.AIR, 4
                ), new RecipeItemMatcher[][]{
                {SILVER_NUGGET_MATCHER, SILVER_NUGGET_MATCHER, SILVER_NUGGET_MATCHER},
                {SILVER_NUGGET_MATCHER, EMPTY_MATCHER, SILVER_NUGGET_MATCHER}
        },
                3, 2
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "focus_pouch"),
                ThaumcraftResearches.FOCUS_POUCH, new ItemStack(ThaumcraftItemInstances.FOCUS_POUCH()),
                UnmodifiableCentiVisList.of(
                        Aspects.EARTH, 10,
                        Aspects.ORDER, 10,
                        Aspects.ENTROPY, 10
                ), new RecipeItemMatcher[][]{
                {ItemMatcher.of(Items.LEATHER), GOLD_INGOT_MATCHER, ItemMatcher.of(Items.LEATHER)},
                {ItemMatcher.of(Items.LEATHER), ItemMatcher.of(MUNDANE_BELT()), ItemMatcher.of(Items.LEATHER)},
                {ItemMatcher.of(Items.LEATHER), ItemMatcher.of(Items.LEATHER), ItemMatcher.of(Items.LEATHER)}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "reed_staff_rod"),
                ThaumcraftResearches.REED_STAFF_ROD, new ItemStack(REED_STAFF_ROD()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 14), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER},
                {EMPTY_MATCHER, ItemMatcher.of(REED_WAND_ROD()), EMPTY_MATCHER},
                {ItemMatcher.of(REED_WAND_ROD()), EMPTY_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "arcane_lamp"),
                ThaumcraftResearches.ARCANE_LAMP, new ItemStack(ARCANE_LAMP()),
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE, 8,
                        Aspects.AIR, 8,
                        Aspects.WATER, 4,
                        Aspects.ENTROPY, 4
                ), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, ItemMatcher.of(Items.DAYLIGHT_DETECTOR), EMPTY_MATCHER},
                {IRON_INGOT_MATCHER, AMBER_BLOCK_MATCHER, IRON_INGOT_MATCHER},
                {EMPTY_MATCHER, NITOR_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "upgrade_air"),
                ThaumcraftResearches.AIR_GOLEM_UPGRADE, new ItemStack(AIR_GOLEM_UPGRADE()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 10), new RecipeItemMatcher[][]{
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER},
                {GOLD_NUGGET_MATCHER, AIR_SHARD_MATCHER, GOLD_NUGGET_MATCHER},
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "gold_wand_cap"),
                ThaumcraftResearches.GOLD_WAND_CAP, new ItemStack(GOLD_WAND_CAP()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 3,
                        Aspects.FIRE, 3,
                        Aspects.AIR, 3
                ), new RecipeItemMatcher[][]{
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER},
                {GOLD_NUGGET_MATCHER, EMPTY_MATCHER, GOLD_NUGGET_MATCHER}
        },
                3, 2
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "upgrade_earth"),
                ThaumcraftResearches.EARTH_GOLEM_UPGRADE, new ItemStack(EARTH_GOLEM_UPGRADE()),
                UnmodifiableCentiVisList.of(
                        Aspects.EARTH, 10), new RecipeItemMatcher[][]{
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER},
                {GOLD_NUGGET_MATCHER, EARTH_SHARD_MATCHER, GOLD_NUGGET_MATCHER},
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "upgrade_order"),
                ThaumcraftResearches.ORDER_GOLEM_UPGRADE, new ItemStack(ORDER_GOLEM_UPGRADE()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 10), new RecipeItemMatcher[][]{
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER},
                {GOLD_NUGGET_MATCHER, ORDER_SHARD_MATCHER, GOLD_NUGGET_MATCHER},
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "deconstructor"),
                ThaumcraftResearches.DECONSTRUCTOR, new ItemStack(DECONSTRUCTION_TABLE()),
                UnmodifiableCentiVisList.of(
                        Aspects.ENTROPY, 20), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.THAUMOMETER()), EMPTY_MATCHER},
                {ItemMatcher.of(Items.GOLDEN_AXE), TABLE_MATCHER, ItemMatcher.of(Items.GOLDEN_PICKAXE)}
        },
                3, 2
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "warded_glass"),
                ThaumcraftResearches.WARDED_ARCANA, new ItemStack(WARDED_GLASS(), 8),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 5,
                        Aspects.ORDER, 10,
                        Aspects.EARTH, 5,
                        Aspects.FIRE, 5
                ), new RecipeItemMatcher[][]{
                {GLASS_MATCHER, GLASS_MATCHER, GLASS_MATCHER},
                {GREATWOOD_PLANKS_MATCHER, ItemMatcher.of(ZOMBIE_BRAIN()), GREATWOOD_PLANKS_MATCHER},
                {GLASS_MATCHER, GLASS_MATCHER, GLASS_MATCHER}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "greatwood_wand_rod"),
                ThaumcraftResearches.GREATWOOD_WAND_ROD, new ItemStack(GREATWOOD_WAND_ROD()),
                UnmodifiableCentiVisList.of(
                        Aspects.ENTROPY, 3), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, GREATWOOD_LOG},
                {GREATWOOD_LOG, EMPTY_MATCHER}
        },
                2, 2
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "goggles"),
                ThaumcraftResearches.GOGGLES, new ItemStack(GOGGLES_OF_REVEALING()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 5,
                        Aspects.FIRE, 5,
                        Aspects.WATER, 5,
                        Aspects.EARTH, 5,
                        Aspects.ENTROPY, 3,
                        Aspects.ORDER, 3
                ), new RecipeItemMatcher[][]{
                {ItemMatcher.of(Items.LEATHER), GOLD_INGOT_MATCHER, ItemMatcher.of(Items.LEATHER)},
                {ItemMatcher.of(Items.LEATHER), EMPTY_MATCHER, ItemMatcher.of(Items.LEATHER)},
                {ItemMatcher.of(ThaumcraftItemInstances.THAUMOMETER()), GOLD_INGOT_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.THAUMOMETER())}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "golem_bell"),
                ThaumcraftResearches.GOLEM_BELL, new ItemStack(GOLEM_BELL()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 5), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, QUARTZ_MATCHER, QUARTZ_MATCHER},
                {EMPTY_MATCHER, QUARTZ_MATCHER, QUARTZ_MATCHER},
                {WOODEN_STICK_MATCHER, EMPTY_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "primal_arrow_earth"),
                ThaumcraftResearches.PRIMAL_ARROW, new ItemStack(EARTH_ARROW(), 8),
                UnmodifiableCentiVisList.of(
                        Aspects.EARTH, 8), new RecipeItemMatcher[][]{
                {ARROW_MATCHER, ARROW_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, EARTH_SHARD_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, ARROW_MATCHER, ARROW_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "thaumium_inert_wand_cap"),
                ThaumcraftResearches.THAUMIUM_WAND_CAP, new ItemStack(THAUMIUM_INERT_WAND_CAP()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 6,
                        Aspects.FIRE, 6,
                        Aspects.AIR, 6
                ), new RecipeItemMatcher[][]{
                {TagItemMatcher.of(getNuggetTags("thaumium")), TagItemMatcher.of(getNuggetTags("thaumium")), TagItemMatcher.of(getNuggetTags("thaumium"))},
                {TagItemMatcher.of(getNuggetTags("thaumium")), EMPTY_MATCHER, TagItemMatcher.of(getNuggetTags("thaumium"))}
        },
                3, 2
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "warded_jar"),
                ThaumcraftResearches.DISTILL_ESSENTIA, new ItemStack(ESSENTIA_JAR()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 1), new RecipeItemMatcher[][]{
                {ItemMatcher.of(Items.GLASS_PANE), WOODEN_SLAB, ItemMatcher.of(Items.GLASS_PANE)},
                {ItemMatcher.of(Items.GLASS_PANE), EMPTY_MATCHER, ItemMatcher.of(Items.GLASS_PANE)},
                {ItemMatcher.of(Items.GLASS_PANE), ItemMatcher.of(Items.GLASS_PANE), ItemMatcher.of(Items.GLASS_PANE)}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "arcane_bore_base"),
                ThaumcraftResearches.ARCANE_BORE, new ItemStack(ARCANE_BORE()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 10,
                        Aspects.ORDER, 10
                ), new RecipeItemMatcher[][]{
                {GREATWOOD_PLANKS_MATCHER, IRON_INGOT_MATCHER, GREATWOOD_PLANKS_MATCHER},
                {IRON_INGOT_MATCHER, DISPENSER_MATCHER, IRON_INGOT_MATCHER},
                {GREATWOOD_PLANKS_MATCHER, IRON_INGOT_MATCHER, GREATWOOD_PLANKS_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "blaze_staff_rod"),
                ThaumcraftResearches.BLAZE_STAFF_ROD, new ItemStack(BLAZE_STAFF_ROD()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 14), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER},
                {EMPTY_MATCHER, ItemMatcher.of(BLAZE_WAND_ROD()), EMPTY_MATCHER},
                {ItemMatcher.of(BLAZE_WAND_ROD()), EMPTY_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "centrifuge"),
                ThaumcraftResearches.ESSENTIA_CENTRIFUGE, new ItemStack(ESSENTIA_CENTRIFUGE()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 5,
                        Aspects.ORDER, 5,
                        Aspects.ENTROPY, 5
                ), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, TUBE_MATCHER, EMPTY_MATCHER},
                {ItemMatcher.of(ARCANE_ALEMBIC()), ALCHEMICAL_CONSTRUCT_MATCHER, PISTON_MATCHER},
                {EMPTY_MATCHER, TUBE_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "robe_boots"),
                ThaumcraftResearches.ENCHANTED_FABRIC, new ItemStack(ROBE_BOOTS()),
                UnmodifiableCentiVisList.of(
                        Aspects.EARTH, 3), new RecipeItemMatcher[][]{
                {ENCHANTED_FABRIC_MATCHER, EMPTY_MATCHER, ENCHANTED_FABRIC_MATCHER},
                {ENCHANTED_FABRIC_MATCHER, EMPTY_MATCHER, ENCHANTED_FABRIC_MATCHER}
        },
                3, 2
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "tiny_hammer"),
                ThaumcraftResearches.TINY_HAMMER, new ItemStack(GOLEM_MACE()),
                UnmodifiableCentiVisList.of(
                        Aspects.EARTH, 4,
                        Aspects.FIRE, 4
                ), new RecipeItemMatcher[][]{
                {IRON_INGOT_MATCHER, IRON_INGOT_MATCHER, IRON_INGOT_MATCHER},
                {IRON_INGOT_MATCHER, IRON_INGOT_MATCHER, IRON_INGOT_MATCHER},
                {EMPTY_MATCHER, IRON_INGOT_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "golem_fetter"),
                ThaumcraftResearches.GOLEM_FETTER, new ItemStack(GOLEM_FETTER()),
                UnmodifiableCentiVisList.of(
                        Aspects.EARTH, 5,
                        Aspects.ORDER, 5
                ), new RecipeItemMatcher[][]{
                {ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER},
                {IRON_INGOT_MATCHER, REDSTONE_BLOCK_MATCHER, IRON_INGOT_MATCHER},
                {ARCANE_STONE_BRICKS_MATCHER, ARCANE_STONE_BRICKS_MATCHER, ARCANE_STONE_BRICKS_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "upgrade_fire"),
                ThaumcraftResearches.FIRE_GOLEM_UPGRADE, new ItemStack(FIRE_GOLEM_UPGRADE()),
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE, 10), new RecipeItemMatcher[][]{
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER},
                {GOLD_NUGGET_MATCHER, FIRE_SHARD_MATCHER, GOLD_NUGGET_MATCHER},
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "tiny_hat"),
                ThaumcraftResearches.TINY_HAT, new ItemStack(GOLEM_TOPHAT()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 8,
                        Aspects.FIRE, 8
                ), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, BLACK_WOOL_MATCHER, EMPTY_MATCHER},
                {EMPTY_MATCHER, GOLD_INGOT_MATCHER, EMPTY_MATCHER},
                {BLACK_WOOL_MATCHER, BLACK_WOOL_MATCHER, BLACK_WOOL_MATCHER}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "tiny_fez"),
                ThaumcraftResearches.TINY_FEZ, new ItemStack(GOLEM_FEZ()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 4,
                        Aspects.EARTH, 4
                ), new RecipeItemMatcher[][]{
                {RED_WOOL_MATCHER, RED_WOOL_MATCHER, STRING_MATCHER},
                {RED_WOOL_MATCHER, RED_WOOL_MATCHER, STRING_MATCHER},
                {EMPTY_MATCHER, EMPTY_MATCHER, STRING_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "arcane_pedestal"),
                ThaumcraftResearches.INFUSION, new ItemStack(ARCANE_PEDESTAL(), 2),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 5), new RecipeItemMatcher[][]{
                {ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER},
                {EMPTY_MATCHER, ARCANE_STONE_MATCHER, EMPTY_MATCHER},
                {ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "iron_key"),
                ThaumcraftResearches.WARDED_ARCANA, new ItemStack(IRON_KEY(), 2),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 5,
                        Aspects.ORDER, 5
                ), new RecipeItemMatcher[][]{
                {TagItemMatcher.of(getNuggetTags("iron")), TagItemMatcher.of(getNuggetTags("iron")), IRON_INGOT_MATCHER},
                {TagItemMatcher.of(getNuggetTags("iron")), EMPTY_MATCHER, EMPTY_MATCHER}
        },
                3, 2
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "adv_alchemy_construct"),
                ThaumcraftResearches.ADVANCED_ALCHEMICAL_FURNACE, new ItemStack(ADVANCED_ALCHEMICAL_CONSTRUCT(), 4),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 10,
                        Aspects.ORDER, 30,
                        Aspects.EARTH, 10
                ), new RecipeItemMatcher[][]{
                {ItemMatcher.of(ThaumcraftItemInstances.VOID_INGOT()), ALCHEMICAL_CONSTRUCT_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.VOID_INGOT())},
                {ALCHEMICAL_CONSTRUCT_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.PRIME_PEARL()), ALCHEMICAL_CONSTRUCT_MATCHER},
                {ItemMatcher.of(ThaumcraftItemInstances.VOID_INGOT()), ALCHEMICAL_CONSTRUCT_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.VOID_INGOT())}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "arcane_spa"),
                ThaumcraftResearches.ARCANE_SPA, new ItemStack(ARCANE_SPA()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 16,
                        Aspects.ORDER, 8,
                        Aspects.EARTH, 4
                ), new RecipeItemMatcher[][]{
                {QUARTZ_BLOCK_MATCHER, ItemMatcher.of(Items.IRON_BARS), QUARTZ_BLOCK_MATCHER},
                {ARCANE_STONE_MATCHER, ESSENTIA_JAR_MATCHER, ARCANE_STONE_MATCHER},
                {ARCANE_STONE_MATCHER, PISTON_MATCHER, ARCANE_STONE_MATCHER}
        },
                3, 3
        );
                /*new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"focus_trade"),ThaumcraftResearches.TRADE_FOCUS,new ItemStack(ThaumcraftItemInstances.TRADE_FOCUS()),UnmodifiableCentiVisList.of( Aspects.ORDER,15,Aspects.ENTROPY,15,Aspects.EARTH,10 ),new RecipeItemMatcher[][]{
{ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD()), ItemMatcher.of(Items.QUARTZ), ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD())}, 
{ItemMatcher.of(Items.QUARTZ), ItemMatcher.of(QUICK_SILVER()), ItemMatcher.of(Items.QUARTZ)}, 
{ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD()), ItemMatcher.of(Items.QUARTZ), ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD())}
},
3,3);*/

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "tube_buffer"),
                ThaumcraftResearches.ESSENTIA_CENTRIFUGE, new ItemStack(ESSENTIA_BUFFER()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 5,
                        Aspects.ORDER, 5
                ), new RecipeItemMatcher[][]{
                {ESSENTIA_PHIAL_MATCHER, ItemMatcher.of(ESSENTIA_TUBE_VALVE()), ESSENTIA_PHIAL_MATCHER},
                {TUBE_MATCHER, EMPTY_MATCHER, TUBE_MATCHER},
                {ESSENTIA_PHIAL_MATCHER, ItemMatcher.of(ESSENTIA_TUBE_RESTRICT()), ESSENTIA_PHIAL_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "jar_void"),
                ThaumcraftResearches.VOID_JAR, new ItemStack(VOID_JAR()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 5,
                        Aspects.ENTROPY, 15
                ), new RecipeItemMatcher[][]{
                {ItemMatcher.of(Items.OBSIDIAN)},
                {ESSENTIA_JAR_MATCHER},
                {ItemMatcher.of(Items.BLAZE_POWDER)}
        },
                1, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "pave_ward"),
                ThaumcraftResearches.PAVING_STONE_OF_WARDING, new ItemStack(PAVING_STONE_WARDING(), 4),
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE, 10,
                        Aspects.ORDER, 10
                ), new RecipeItemMatcher[][]{
                {ARCANE_STONE_BRICKS_MATCHER, FIRE_SHARD_MATCHER, ARCANE_STONE_BRICKS_MATCHER},
                {ARCANE_STONE_BRICKS_MATCHER, ORDER_SHARD_MATCHER, ARCANE_STONE_BRICKS_MATCHER}
        },
                3, 2
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "silverwood_staff_rod"),
                ThaumcraftResearches.SILVERWOOD_STAFF_ROD, new ItemStack(SILVERWOOD_STAFF_ROD()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 24), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER},
                {EMPTY_MATCHER, ItemMatcher.of(SILVERWOOD_WAND_ROD()), EMPTY_MATCHER},
                {ItemMatcher.of(SILVERWOOD_WAND_ROD()), EMPTY_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "primal_arrow_air"),
                ThaumcraftResearches.PRIMAL_ARROW, new ItemStack(AIR_ARROW(), 8),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 8), new RecipeItemMatcher[][]{
                {ARROW_MATCHER, ARROW_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, AIR_SHARD_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, ARROW_MATCHER, ARROW_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "primal_arrow_order"),
                ThaumcraftResearches.PRIMAL_ARROW, new ItemStack(ORDER_ARROW(), 8),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 8), new RecipeItemMatcher[][]{
                {ARROW_MATCHER, ARROW_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, ORDER_SHARD_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, ARROW_MATCHER, ARROW_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "focus_frost"),
                ThaumcraftResearches.FROST_FOCUS, new ItemStack(FROST_FOCUS()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 10,
                        Aspects.ORDER, 10,
                        Aspects.ENTROPY, 10
                ), new RecipeItemMatcher[][]{
                {WATER_SHARD_MATCHER, QUARTZ_MATCHER, WATER_SHARD_MATCHER},
                {QUARTZ_MATCHER, DIAMOND_MATCHER, QUARTZ_MATCHER},
                {WATER_SHARD_MATCHER, QUARTZ_MATCHER, WATER_SHARD_MATCHER}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "greatwood_staff_rod"),
                ThaumcraftResearches.GREATWOOD_STAFF_ROD, new ItemStack(GREATWOOD_STAFF_ROD()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 8), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER},
                {EMPTY_MATCHER, GREATWOOD_WAND_ROD, EMPTY_MATCHER},
                {GREATWOOD_WAND_ROD, EMPTY_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "levitator"),
                ThaumcraftResearches.ARCANE_LEVITATOR, new ItemStack(ARCANE_LEVITATOR()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 10,
                        Aspects.EARTH, 5
                ), new RecipeItemMatcher[][]{
                {GREATWOOD_PLANKS_MATCHER, EARTH_SHARD_MATCHER, GREATWOOD_PLANKS_MATCHER},
                {IRON_INGOT_MATCHER, NITOR_MATCHER, IRON_INGOT_MATCHER},
                {GREATWOOD_PLANKS_MATCHER, AIR_SHARD_MATCHER, GREATWOOD_PLANKS_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "void_inert_wand_cap"),
                ThaumcraftResearches.VOID_WAND_CAP, new ItemStack(VOID_INERT_WAND_CAP()),
                UnmodifiableCentiVisList.of(
                        Aspects.ENTROPY, 27,
                        Aspects.ORDER, 27,
                        Aspects.FIRE, 18,
                        Aspects.AIR, 18
                ), new RecipeItemMatcher[][]{
                {VOID_NUGGET_MATCHER, VOID_NUGGET_MATCHER, VOID_NUGGET_MATCHER},
                {VOID_NUGGET_MATCHER, EMPTY_MATCHER, VOID_NUGGET_MATCHER}
        },
                3, 2
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "infusion_matrix"),
                ThaumcraftResearches.INFUSION, new ItemStack(INFUSION_MATRIX()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 40), new RecipeItemMatcher[][]{
                {ARCANE_STONE_MATCHER, ANY_SHARD_MATCHER, ARCANE_STONE_MATCHER},
                {ANY_SHARD_MATCHER, ENDER_PEARL_MATCHER, ANY_SHARD_MATCHER},
                {ARCANE_STONE_MATCHER, ANY_SHARD_MATCHER, ARCANE_STONE_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "bone_bow"),
                ThaumcraftResearches.BONE_BOW, new ItemStack(BONE_BOW()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 16,
                        Aspects.ENTROPY, 32
                ), new RecipeItemMatcher[][]{
                {STRING_MATCHER, BONE_BOW_MATCHER, EMPTY_MATCHER},
                {STRING_MATCHER, ENTROPY_SHARD_MATCHER, BONE_BOW_MATCHER},
                {STRING_MATCHER, BONE_BOW_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "focus_shock"),
                ThaumcraftResearches.SHOCK_FOCUS, new ItemStack(SHOCK_FOCUS()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 10,
                        Aspects.ORDER, 10,
                        Aspects.ENTROPY, 10
                ), new RecipeItemMatcher[][]{
                {AIR_SHARD_MATCHER, QUARTZ_MATCHER, AIR_SHARD_MATCHER},
                {QUARTZ_MATCHER, ItemMatcher.of(Items.POTATO), QUARTZ_MATCHER},
                {AIR_SHARD_MATCHER, QUARTZ_MATCHER, AIR_SHARD_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "robe_legs"),
                ThaumcraftResearches.ENCHANTED_FABRIC, new ItemStack(ROBE_LEGGINGS()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 5), new RecipeItemMatcher[][]{
                {ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER},
                {ENCHANTED_FABRIC_MATCHER, EMPTY_MATCHER, ENCHANTED_FABRIC_MATCHER},
                {ENCHANTED_FABRIC_MATCHER, EMPTY_MATCHER, ENCHANTED_FABRIC_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "flux_scrubber"),
                ThaumcraftResearches.FLUX_SCRUBBER, new ItemStack(FLUX_SCRUBBER()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 16,
                        Aspects.ORDER, 16,
                        Aspects.AIR, 8
                ), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, ItemMatcher.of(ARCANE_BELLOW()), EMPTY_MATCHER},
                {ItemMatcher.of(Items.IRON_BARS), ItemMatcher.of(ThaumcraftItemInstances.VIS_FILTER()), ItemMatcher.of(Items.IRON_BARS)},
                {ARCANE_STONE_BRICKS_MATCHER, TUBE_MATCHER, ARCANE_STONE_BRICKS_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "mnemonic_matrix"),
                ThaumcraftResearches.THAUMATORIUM, new ItemStack(MNEMONIC_MATRIX()),
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE, 5,
                        Aspects.WATER, 5,
                        Aspects.ORDER, 5
                ), new RecipeItemMatcher[][]{
                {IRON_INGOT_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.AMBER_GEM()), IRON_INGOT_MATCHER},
                {ItemMatcher.of(ThaumcraftItemInstances.AMBER_GEM()), ItemMatcher.of(ZOMBIE_BRAIN()), ItemMatcher.of(ThaumcraftItemInstances.AMBER_GEM())},
                {IRON_INGOT_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.AMBER_GEM()), IRON_INGOT_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "bone_staff_rod"),
                ThaumcraftResearches.BONE_STAFF_ROD, new ItemStack(BONE_STAFF_ROD()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 14), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER},
                {EMPTY_MATCHER, ItemMatcher.of(BONE_WAND_ROD()), EMPTY_MATCHER},
                {ItemMatcher.of(BONE_WAND_ROD()), EMPTY_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "hungry_chest"),
                ThaumcraftResearches.HUNGRY_CHEST, new ItemStack(HUNGRY_CHEST()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 5,
                        Aspects.ORDER, 3,
                        Aspects.ENTROPY, 3
                ), new RecipeItemMatcher[][]{
                {WOOD_PLANK_MATCHER, TagItemMatcher.of(WOODEN_TRAPDOORS), WOOD_PLANK_MATCHER},
                {WOOD_PLANK_MATCHER, EMPTY_MATCHER, WOOD_PLANK_MATCHER},
                {WOOD_PLANK_MATCHER, WOOD_PLANK_MATCHER, WOOD_PLANK_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "bellows"),
                ThaumcraftResearches.ARCANE_BELLOWS, new ItemStack(ARCANE_BELLOW()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 10,
                        Aspects.ORDER, 5
                ), new RecipeItemMatcher[][]{
                {WOOD_PLANK_MATCHER, WOOD_PLANK_MATCHER, EMPTY_MATCHER},
                {ItemMatcher.of(Items.LEATHER), AIR_SHARD_MATCHER, IRON_INGOT_MATCHER},
                {WOOD_PLANK_MATCHER, WOOD_PLANK_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "primal_arrow_fire"),
                ThaumcraftResearches.PRIMAL_ARROW, new ItemStack(FIRE_ARROW(), 8),
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE, 8), new RecipeItemMatcher[][]{
                {ARROW_MATCHER, ARROW_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, FIRE_SHARD_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, ARROW_MATCHER, ARROW_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "arcane_pressure_plate"),
                ThaumcraftResearches.WARDED_ARCANA, new ItemStack(ARCANE_PRESSURE_PLATE()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 20,
                        Aspects.ORDER, 10,
                        Aspects.FIRE, 5,
                        Aspects.EARTH, 10
                ), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, ItemMatcher.of(ZOMBIE_BRAIN()), EMPTY_MATCHER},
                {ItemMatcher.of(ThaumcraftItemInstances.THAUMIUM_INGOT()), GREATWOOD_PLANKS_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.THAUMIUM_INGOT())}
        },
                3, 2
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "copper_wand_cap"),
                ThaumcraftResearches.COPPER_WAND_CAP, new ItemStack(COPPER_WAND_CAP()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 2,
                        Aspects.FIRE, 2,
                        Aspects.AIR, 2
                ), new RecipeItemMatcher[][]{
                {COPPER_NUGGET_MATCHER, COPPER_NUGGET_MATCHER, COPPER_NUGGET_MATCHER},
                {COPPER_NUGGET_MATCHER, EMPTY_MATCHER, COPPER_NUGGET_MATCHER}
        },
                3, 2
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "primal_arrow_water"),
                ThaumcraftResearches.PRIMAL_ARROW, new ItemStack(WATER_ARROW()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 8), new RecipeItemMatcher[][]{
                {ARROW_MATCHER, ARROW_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, WATER_SHARD_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, ARROW_MATCHER, ARROW_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "tiny_glasses"),
                ThaumcraftResearches.TINY_GLASSES, new ItemStack(GOLEM_GLASSES()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 4,
                        Aspects.WATER, 4
                ), new RecipeItemMatcher[][]{
                {GLASS_MATCHER, IRON_INGOT_MATCHER, GLASS_MATCHER}
        },
                3, 1
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "upgrade_water"),
                ThaumcraftResearches.WATER_GOLEM_UPGRADE, new ItemStack(WATER_GOLEM_UPGRADE()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 10), new RecipeItemMatcher[][]{
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER},
                {GOLD_NUGGET_MATCHER, WATER_SHARD_MATCHER, GOLD_NUGGET_MATCHER},
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "alchemical_construct"),
                ThaumcraftResearches.DISTILL_ESSENTIA, new ItemStack(ALCHEMICAL_CONSTRUCT()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 5,
                        Aspects.ORDER, 5
                ), new RecipeItemMatcher[][]{
                {ItemMatcher.of(ESSENTIA_TUBE_VALVE()), TUBE_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.VIS_FILTER())},
                {TUBE_MATCHER, GREATWOOD_PLANKS_MATCHER, TUBE_MATCHER},
                {ItemMatcher.of(ThaumcraftItemInstances.VIS_FILTER()), TUBE_MATCHER, ItemMatcher.of(ESSENTIA_TUBE_VALVE())}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "essentia_crystalizer"),
                ThaumcraftResearches.ESSENTIA_CRYSTAL, new ItemStack(ESSENTIA_CRYSTALLIZER()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 5,
                        Aspects.EARTH, 15,
                        Aspects.ORDER, 5
                ), new RecipeItemMatcher[][]{
                {IRON_INGOT_MATCHER, DISPENSER_MATCHER, IRON_INGOT_MATCHER},
                {BALANCE_SHARD_MATCHER, ALCHEMICAL_CONSTRUCT_MATCHER, BALANCE_SHARD_MATCHER},
                {WOOD_PLANK_MATCHER, TUBE_MATCHER, WOOD_PLANK_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "obsidian_staff_rod"),
                ThaumcraftResearches.OBSIDIAN_STAFF_ROD, new ItemStack(OBSIDIAN_STAFF_ROD()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 14), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER},
                {EMPTY_MATCHER, ItemMatcher.of(OBSIDIAN_WAND_ROD()), EMPTY_MATCHER},
                {ItemMatcher.of(OBSIDIAN_WAND_ROD()), EMPTY_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "gold_key"),
                ThaumcraftResearches.WARDED_ARCANA, new ItemStack(GOLD_KEY(), 2),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 5,
                        Aspects.ORDER, 5
                ), new RecipeItemMatcher[][]{
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_INGOT_MATCHER},
                {GOLD_NUGGET_MATCHER, EMPTY_MATCHER, EMPTY_MATCHER}
        },
                3, 2
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "upgrade_entropy"),
                ThaumcraftResearches.ENTROPY_GOLEM_UPGRADE, new ItemStack(ENTROPY_GOLEM_UPGRADE()),
                UnmodifiableCentiVisList.of(
                        Aspects.ENTROPY, 10), new RecipeItemMatcher[][]{
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER},
                {GOLD_NUGGET_MATCHER, ENTROPY_SHARD_MATCHER, GOLD_NUGGET_MATCHER},
                {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "primal_charm"), null, new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM()),
                UnmodifiableCentiVisList.of(
                        Aspects.EARTH, 25,
                        Aspects.FIRE, 25,
                        Aspects.AIR, 25,
                        Aspects.WATER, 25,
                        Aspects.ORDER, 25,
                        Aspects.ENTROPY, 25
                ), new RecipeItemMatcher[][]{
                {AIR_SHARD_MATCHER, FIRE_SHARD_MATCHER, WATER_SHARD_MATCHER},
                {GOLD_INGOT_MATCHER, BALANCE_SHARD_MATCHER, GOLD_INGOT_MATCHER},
                {EARTH_SHARD_MATCHER, ORDER_SHARD_MATCHER, ENTROPY_SHARD_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "arcane_door"),
                ThaumcraftResearches.WARDED_ARCANA, new ItemStack(ARCANE_DOOR()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 20,
                        Aspects.ORDER, 10,
                        Aspects.EARTH, 10,
                        Aspects.FIRE, 5
                ), new RecipeItemMatcher[][]{
                {THAUMIUM_INGOT_MATCHER, GREATWOOD_PLANKS_MATCHER, THAUMIUM_INGOT_MATCHER},
                {GREATWOOD_PLANKS_MATCHER, ItemMatcher.of(ZOMBIE_BRAIN()), GREATWOOD_PLANKS_MATCHER},
                {THAUMIUM_INGOT_MATCHER, GREATWOOD_PLANKS_MATCHER, THAUMIUM_INGOT_MATCHER}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "enchanted_fabric"),
                ThaumcraftResearches.ENCHANTED_FABRIC, new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 1,
                        Aspects.EARTH, 1,
                        Aspects.FIRE, 1,
                        Aspects.WATER, 1,
                        Aspects.ORDER, 1,
                        Aspects.ENTROPY, 1
                ), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, STRING_MATCHER, EMPTY_MATCHER},
                {STRING_MATCHER, WOOL_MATCHER, STRING_MATCHER},
                {EMPTY_MATCHER, STRING_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "quartz_staff_rod"),
                ThaumcraftResearches.QUARTZ_STAFF_ROD, new ItemStack(QUARTZ_STAFF_ROD()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 14), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER},
                {EMPTY_MATCHER, ItemMatcher.of(QUARTZ_WAND_ROD()), EMPTY_MATCHER},
                {ItemMatcher.of(QUARTZ_WAND_ROD()), EMPTY_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "resonator"),
                ThaumcraftResearches.TUBES, new ItemStack(ESSENTIA_RESONATOR()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 5,
                        Aspects.AIR, 5
                ), new RecipeItemMatcher[][]{
                {IRON_INGOT_MATCHER, EMPTY_MATCHER, IRON_INGOT_MATCHER},
                {IRON_INGOT_MATCHER, QUARTZ_MATCHER, IRON_INGOT_MATCHER},
                {EMPTY_MATCHER, WOODEN_STICK_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "arcane_ear"),
                ThaumcraftResearches.ARCANE_EAR, new ItemStack(ARCANE_EAR()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 10,
                        Aspects.ORDER, 10
                ), new RecipeItemMatcher[][]{
                {GOLD_INGOT_MATCHER, IRON_INGOT_MATCHER, GOLD_INGOT_MATCHER},
                {GOLD_INGOT_MATCHER, ItemMatcher.of(ZOMBIE_BRAIN()), GOLD_INGOT_MATCHER},
                {GREATWOOD_PLANKS_MATCHER, ItemMatcher.of(Items.REDSTONE), GREATWOOD_PLANKS_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "arcane_stone1"), null, new ItemStack(ARCANE_STONE_BLOCK(), 9),
                UnmodifiableCentiVisList.of(
                        Aspects.EARTH, 1,
                        Aspects.FIRE, 1
                ), new RecipeItemMatcher[][]{
                {STONE_MATCHER, STONE_MATCHER, STONE_MATCHER},
                {STONE_MATCHER, ANY_SHARD_MATCHER, STONE_MATCHER},
                {STONE_MATCHER, STONE_MATCHER, STONE_MATCHER}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "alchemy_furnace"),
                ThaumcraftResearches.DISTILL_ESSENTIA, new ItemStack(ALCHEMICAL_FURNACE()),
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE, 5,
                        Aspects.WATER, 5
                ), new RecipeItemMatcher[][]{
                {ARCANE_STONE_MATCHER, ItemMatcher.of(CRUCIBLE()), ARCANE_STONE_MATCHER},
                {ARCANE_STONE_MATCHER, ItemMatcher.of(Items.FURNACE), ARCANE_STONE_MATCHER},
                {ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "tiny_visor"),
                ThaumcraftResearches.TINY_VISOR, new ItemStack(GOLEM_VISOR()),
                UnmodifiableCentiVisList.of(
                        Aspects.EARTH, 4,
                        Aspects.WATER, 4
                ), new RecipeItemMatcher[][]{
                {IRON_INGOT_MATCHER, ItemMatcher.of(Items.IRON_HELMET), IRON_INGOT_MATCHER}
        },
                3, 1
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "node_charge_relay"),
                ThaumcraftResearches.VIS_CHARGE_RELAY, new ItemStack(VIS_CHARGE_RELAY()),
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE, 16,
                        Aspects.ORDER, 16,
                        Aspects.AIR, 16
                ), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, ItemMatcher.of(VIS_RELAY()), EMPTY_MATCHER},
                {GREATWOOD_WAND_ROD, EMPTY_MATCHER, GREATWOOD_WAND_ROD},
                {IRON_INGOT_MATCHER, EMPTY_MATCHER, IRON_INGOT_MATCHER}
        },
                3, 3
        );

        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "focal_manipulator"),
                ThaumcraftResearches.FOCAL_MANIPULATION, new ItemStack(FOCAL_MANIPULATOR()),
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE, 32,
                        Aspects.AIR, 32,
                        Aspects.ENTROPY, 32,
                        Aspects.EARTH, 32,
                        Aspects.WATER, 32,
                        Aspects.ORDER, 32
                ), new RecipeItemMatcher[][]{
                {IRON_INGOT_MATCHER, STONE_SLAB_MATCHER, IRON_INGOT_MATCHER},
                {ARCANE_STONE_MATCHER, PRIMAL_CHARM_MATCHER, ARCANE_STONE_MATCHER},
                {GOLD_INGOT_MATCHER, TABLE_MATCHER, GOLD_INGOT_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "robe_chest"),
                ThaumcraftResearches.ENCHANTED_FABRIC, new ItemStack(ROBE_CHESTPLATE()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 5), new RecipeItemMatcher[][]{
                {ENCHANTED_FABRIC_MATCHER, EMPTY_MATCHER, ENCHANTED_FABRIC_MATCHER},
                {ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER},
                {ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "core_blank"),
                ThaumcraftResearches.GATHER_CORE, new ItemStack(EMPTY_GOLEM_CORE()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 5,
                        Aspects.FIRE, 5
                ), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, BRICK_MATCHER, EMPTY_MATCHER},
                {BRICK_MATCHER, NITOR_MATCHER, BRICK_MATCHER},
                {EMPTY_MATCHER, BRICK_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "alembic"),
                ThaumcraftResearches.DISTILL_ESSENTIA, new ItemStack(ARCANE_ALEMBIC()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 5,
                        Aspects.WATER, 5
                ), new RecipeItemMatcher[][]{
                {ItemMatcher.of(ThaumcraftItemInstances.VIS_FILTER()), IRON_INGOT_MATCHER, GOLD_INGOT_MATCHER},
                {IRON_INGOT_MATCHER, ItemMatcher.of(Items.BUCKET), IRON_INGOT_MATCHER},
                {IRON_INGOT_MATCHER, EMPTY_MATCHER, IRON_INGOT_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "node_stabilizer_block"),
                ThaumcraftResearches.NODE_STABILIZER, new ItemStack(NODE_STABILIZER()),
                UnmodifiableCentiVisList.of(
                        Aspects.WATER, 32,
                        Aspects.EARTH, 32,
                        Aspects.ORDER, 32
                ), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, GOLD_INGOT_MATCHER, EMPTY_MATCHER},
                {QUARTZ_BLOCK_MATCHER, PISTON_MATCHER, QUARTZ_BLOCK_MATCHER},
                {ARCANE_STONE_BRICKS_MATCHER, NITOR_MATCHER, ARCANE_STONE_BRICKS_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "node_transducer"),
                ThaumcraftResearches.VIS_POWER, new ItemStack(NODE_TRANSDUCER()),
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE, 32,
                        Aspects.AIR, 32,
                        Aspects.ENTROPY, 32
                ), new RecipeItemMatcher[][]{
                {REDSTONE_BLOCK_MATCHER, ItemMatcher.of(Items.COMPARATOR), REDSTONE_BLOCK_MATCHER},
                {IRON_INGOT_MATCHER, ItemMatcher.of(NODE_STABILIZER()), IRON_INGOT_MATCHER},
                {REDSTONE_BLOCK_MATCHER, NITOR_MATCHER, REDSTONE_BLOCK_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "focus_fire"),
                ThaumcraftResearches.FIRE_FOCUS, new ItemStack(ThaumcraftItemInstances.FIRE_FOCUS()),
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE, 20,
                        Aspects.ENTROPY, 10
                ), new RecipeItemMatcher[][]{
                {FIRE_SHARD_MATCHER, QUARTZ_MATCHER, FIRE_SHARD_MATCHER},
                {QUARTZ_MATCHER, ItemMatcher.of(Items.FIRE_CHARGE), QUARTZ_MATCHER},
                {FIRE_SHARD_MATCHER, QUARTZ_MATCHER, FIRE_SHARD_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "tiny_dart"),
                ThaumcraftResearches.TINY_DART, new ItemStack(GOLEM_DART_LAUNCHER()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 4,
                        Aspects.FIRE, 4
                ), new RecipeItemMatcher[][]{
                {ARROW_MATCHER, IRON_INGOT_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, DISPENSER_MATCHER, ARROW_MATCHER},
                {ARROW_MATCHER, IRON_INGOT_MATCHER, ARROW_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "ice_staff_rod"),
                ThaumcraftResearches.ICE_STAFF_ROD, new ItemStack(ICE_STAFF_ROD()),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 14), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER},
                {EMPTY_MATCHER, ItemMatcher.of(ICE_WAND_ROD()), EMPTY_MATCHER},
                {ItemMatcher.of(ICE_WAND_ROD()), EMPTY_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "focus_excavation"),
                ThaumcraftResearches.EXCAVATION_FOCUS, new ItemStack(ThaumcraftItemInstances.EXCAVATION_FOCUS()),
                UnmodifiableCentiVisList.of(
                        Aspects.EARTH, 20,
                        Aspects.ENTROPY, 5,
                        Aspects.ORDER, 5
                ), new RecipeItemMatcher[][]{
                {EARTH_SHARD_MATCHER, QUARTZ_MATCHER, EARTH_SHARD_MATCHER},
                {QUARTZ_MATCHER, ItemMatcher.of(Items.EMERALD), QUARTZ_MATCHER},
                {EARTH_SHARD_MATCHER, QUARTZ_MATCHER, EARTH_SHARD_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "filter"),
                ThaumcraftResearches.DISTILL_ESSENTIA, new ItemStack(ThaumcraftItemInstances.VIS_FILTER(), 2),
                UnmodifiableCentiVisList.of(
                        Aspects.ORDER, 5,
                        Aspects.WATER, 5
                ), new RecipeItemMatcher[][]{
                {GOLD_INGOT_MATCHER, ItemMatcher.of(SILVERWOOD_PLANKS()), GOLD_INGOT_MATCHER}
        },
                3, 1
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "pave_travel"),
                ThaumcraftResearches.PAVING_STONE_OF_TRAVEL, new ItemStack(PAVING_STONE_TRAVEL()),
                UnmodifiableCentiVisList.of(
                        Aspects.EARTH, 10,
                        Aspects.AIR, 10
                ), new RecipeItemMatcher[][]{
                {ARCANE_STONE_BRICKS_MATCHER, AIR_SHARD_MATCHER, ARCANE_STONE_BRICKS_MATCHER},
                {ARCANE_STONE_BRICKS_MATCHER, EARTH_SHARD_MATCHER, ARCANE_STONE_BRICKS_MATCHER}
        },
                3, 2
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "tiny_bowtie"),
                ThaumcraftResearches.TINY_BOWTIE, new ItemStack(GOLEM_BOWTIE()),
                UnmodifiableCentiVisList.of(
                        Aspects.AIR, 4,
                        Aspects.ORDER, 4
                ), new RecipeItemMatcher[][]{
                {BLACK_WOOL_MATCHER, STRING_MATCHER, BLACK_WOOL_MATCHER},
                {BLACK_WOOL_MATCHER, EMPTY_MATCHER, BLACK_WOOL_MATCHER}
        },
                3, 2
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "node_relay"),
                ThaumcraftResearches.VIS_POWER, new ItemStack(VIS_RELAY()),
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE, 8,
                        Aspects.ORDER, 8
                ), new RecipeItemMatcher[][]{
                {EMPTY_MATCHER, IRON_INGOT_MATCHER, EMPTY_MATCHER},
                {IRON_INGOT_MATCHER, BALANCE_SHARD_MATCHER, IRON_INGOT_MATCHER},
                {EMPTY_MATCHER, IRON_INGOT_MATCHER, EMPTY_MATCHER}
        },
                3, 3
        );
        new SimpleShapedArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "tiny_armor"),
                ThaumcraftResearches.TINY_ARMOR, new ItemStack(GOLEM_IRON_PLATING()),
                UnmodifiableCentiVisList.of(
                        Aspects.EARTH, 8), new RecipeItemMatcher[][]{
                {IRON_INGOT_MATCHER, EMPTY_MATCHER, IRON_INGOT_MATCHER},
                {IRON_INGOT_MATCHER, ItemMatcher.of(Items.IRON_CHESTPLATE), IRON_INGOT_MATCHER}
        },
                3, 2
        );

    }
}
