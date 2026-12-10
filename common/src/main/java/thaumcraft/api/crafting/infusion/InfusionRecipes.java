package thaumcraft.api.crafting.infusion;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.itemmatch.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.enchantment.Enchantments;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.ThaumcraftResearches;
import thaumcraft.common.lib.enchantment.ThaumcraftEnchantments.ThaumcraftEnchantmentInstances;
import thaumcraft.common.lib.resourcelocations.InfusionRecipeResourceLocation;

import java.util.List;

import static thaumcraft.common.items.ThaumcraftItemInstances.*;
import static com.linearity.opentc4.SomeRecipeItemMatchers.*;

public class InfusionRecipes {


    public static final List<RecipeItemMatcher> ADVANCED_GOLEM_MATERIAL_MATCHERS = List.of(REDSTONE_MATCHER, GLOWSTONE_DUST_MATCHER, GUNPOWDER_MATCHER, ESSENTIA_JAR_MATCHER, ZOMBIE_BRAIN_MATCHER);
    public static final UnmodifiableAspectList<Aspect> ADVANCED_GOLEM_ESSENTIA_COST = UnmodifiableAspectList.of(Aspects.MIND, 8, Aspects.SENSES, 8, Aspects.LIFE, 8);
    public static final int ADVANCED_GOLEM_INFUSION_INSTABILITY = 3;

    public static void onDatapackReload(){
        registerInfusionRecipes();
    }
    public static void registerInfusionRecipes(){
        registerSimpleInfusionRecipes();
        registerInfusionEnchantmentRecipes();
        new RunicAugmentationRecipe();
    }

    //TODO:[maybe wont finished]new enchantment recipes for new enchantments.(we lost too much progress)
    public static void registerInfusionEnchantmentRecipes(){
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_repair"),
                List.of(ItemMatcher.of(Items.ANVIL), SALIS_MUNDUS_MATCHER),
                ThaumcraftEnchantmentInstances.REPAIR(),
                UnmodifiableAspectList.of( Aspects.MAGIC,8,Aspects.CRAFT,10,Aspects.ORDER,10 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                4);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_haste"),
                List.of(NITOR_MATCHER, SALIS_MUNDUS_MATCHER),
                ThaumcraftEnchantmentInstances.HASTE(),
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.TRAVEL,8,Aspects.FLIGHT,8 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                3);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_protection"),
                List.of(IRON_INGOT_MATCHER, SALIS_MUNDUS_MATCHER),
                Enchantments.ALL_DAMAGE_PROTECTION,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.ARMOR,8 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                1);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_fire_protection"),
                List.of(IRON_INGOT_MATCHER, ItemMatcher.of(Items.MAGMA_CREAM), SALIS_MUNDUS_MATCHER),
                Enchantments.FIRE_PROTECTION,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.ARMOR,4,Aspects.FIRE,4 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                1);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_blast_protection"),
                List.of(IRON_INGOT_MATCHER, GUNPOWDER_MATCHER, SALIS_MUNDUS_MATCHER),
                Enchantments.BLAST_PROTECTION,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.ARMOR,4,Aspects.ENTROPY,4 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                1);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_projectile_protection"),
                List.of(IRON_INGOT_MATCHER, ARROW_MATCHER, SALIS_MUNDUS_MATCHER),
                Enchantments.PROJECTILE_PROTECTION,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.ARMOR,4,Aspects.FLIGHT,4 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                1);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_feather_falling"),
                List.of(FEATHER_MATCHER, SALIS_MUNDUS_MATCHER),
                Enchantments.FALL_PROTECTION,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.AIR,4,Aspects.FLIGHT,4 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                1);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_respiration"),
                List.of(ItemMatcher.of(Items.SUGAR_CANE), SALIS_MUNDUS_MATCHER),
                Enchantments.RESPIRATION,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.AIR,8,Aspects.WATER,8 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                2);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_aqua_affinity"),
                List.of(ItemMatcher.of(Items.SUGAR_CANE), ItemMatcher.of(Items.SLIME_BALL), SALIS_MUNDUS_MATCHER),
                Enchantments.AQUA_AFFINITY,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.MOTION,8,Aspects.WATER,8 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                2);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_thorns"),
                List.of(ItemMatcher.of(Items.DEAD_BUSH), ItemMatcher.of(Items.QUARTZ), SALIS_MUNDUS_MATCHER),
                Enchantments.THORNS,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.WEAPON,8,Aspects.PLANT,8 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                2);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_sharpness"),
                List.of(ItemMatcher.of(Items.IRON_SWORD), SALIS_MUNDUS_MATCHER),
                Enchantments.SHARPNESS,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.WEAPON,8 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                2);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_smite"),
                List.of(ItemMatcher.of(Items.IRON_SWORD), GLOWSTONE_DUST_MATCHER, SALIS_MUNDUS_MATCHER),
                Enchantments.SMITE,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.WEAPON,4,Aspects.UNDEAD,4 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                2);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_bane_of_arthropods"),
                List.of(ItemMatcher.of(Items.IRON_SWORD), AMBER_GEM_MATCHER, SALIS_MUNDUS_MATCHER),
                Enchantments.BANE_OF_ARTHROPODS,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.WEAPON,4,Aspects.BEAST,4 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                2);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_knockback"),
                List.of(ItemMatcher.of(Items.PISTON), SALIS_MUNDUS_MATCHER),
                Enchantments.KNOCKBACK,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.WEAPON,3,Aspects.MOTION,3 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                1);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_fire_aspect"),
                List.of(ItemMatcher.of(Items.IRON_SWORD), ItemMatcher.of(Items.BLAZE_POWDER), SALIS_MUNDUS_MATCHER),
                Enchantments.FIRE_ASPECT,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.WEAPON,4,Aspects.FIRE,8 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                3);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_looting"),
                List.of(ItemMatcher.of(Items.IRON_SWORD), DIAMOND_MATCHER, SALIS_MUNDUS_MATCHER),
                Enchantments.MOB_LOOTING,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.WEAPON,4,Aspects.GREED,8 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                3);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_efficiency"),
                List.of(ItemMatcher.of(Items.IRON_PICKAXE), SALIS_MUNDUS_MATCHER),
                Enchantments.BLOCK_EFFICIENCY,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.TOOL,4,Aspects.ORDER,4 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                2);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_silk_touch"),
                List.of(ItemMatcher.of(Items.IRON_PICKAXE), ItemMatcher.of(Items.COBWEB), SALIS_MUNDUS_MATCHER),
                Enchantments.SILK_TOUCH,
                UnmodifiableAspectList.of( Aspects.MAGIC,16,Aspects.TOOL,16,Aspects.ORDER,16,Aspects.HARVEST,16,Aspects.MINE,16 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                5);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_unbreaking"),
                List.of(ItemMatcher.of(Items.IRON_PICKAXE), OBSIDIAN_MATCHER, SALIS_MUNDUS_MATCHER),
                Enchantments.UNBREAKING,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.TOOL,4,Aspects.ORDER,8 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                2);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_fortune"),
                List.of(ItemMatcher.of(Items.IRON_PICKAXE), DIAMOND_MATCHER, SALIS_MUNDUS_MATCHER),
                Enchantments.BLOCK_FORTUNE,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.TOOL,4,Aspects.GREED,8 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                3);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_power"),
                List.of(BOW_MATCHER, SALIS_MUNDUS_MATCHER),
                Enchantments.POWER_ARROWS,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.WEAPON,8 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                2);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_punch"),
                List.of(ItemMatcher.of(Items.PISTON), SALIS_MUNDUS_MATCHER),
                Enchantments.PUNCH_ARROWS,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.WEAPON,3,Aspects.MOTION,3 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                2);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_flame"),
                List.of(BOW_MATCHER, ItemMatcher.of(Items.BLAZE_POWDER), SALIS_MUNDUS_MATCHER),
                Enchantments.FLAMING_ARROWS,
                UnmodifiableAspectList.of( Aspects.MAGIC,4,Aspects.WEAPON,4,Aspects.FIRE,8 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                3);
        new SimpleInfusionEnchantmentRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_enchantment_infinity"),
                List.of(BOW_MATCHER, ARROW_MATCHER, SALIS_MUNDUS_MATCHER),
                Enchantments.INFINITY_ARROWS,
                UnmodifiableAspectList.of( Aspects.MAGIC,8,Aspects.WEAPON,16,Aspects.VOID,16,Aspects.EXCHANGE,16 ),
                ThaumcraftResearches.INFUSION_ENCHANTMENT,
                5);
    }
    public static void registerSimpleInfusionRecipes(){
        advancedGolemRecipe("advanced_clay_golem", ItemMatcher.of(CLAY_GOLEM()), new ItemStack(ADVANCED_CLAY_GOLEM()));
        advancedGolemRecipe("advanced_wood_golem", ItemMatcher.of(WOOD_GOLEM()), new ItemStack(ADVANCED_WOOD_GOLEM()));
        advancedGolemRecipe("advanced_iron_golem", ItemMatcher.of(IRON_GOLEM()), new ItemStack(ADVANCED_IRON_GOLEM()));
        advancedGolemRecipe("advanced_thaumium_golem", ItemMatcher.of(THAUMIUM_GOLEM()), new ItemStack(ADVANCED_THAUMIUM_GOLEM()));
        advancedGolemRecipe("advanced_tallow_golem", ItemMatcher.of(TALLOW_GOLEM()), new ItemStack(ADVANCED_TALLOW_GOLEM()));
        advancedGolemRecipe("advanced_flesh_golem", ItemMatcher.of(FLESH_GOLEM()), new ItemStack(ADVANCED_FLESH_GOLEM()));
        advancedGolemRecipe("advanced_stone_golem", ItemMatcher.of(STONE_GOLEM()), new ItemStack(ADVANCED_STONE_GOLEM()));
        advancedGolemRecipe("advanced_straw_golem", ItemMatcher.of(STRAW_GOLEM()), new ItemStack(ADVANCED_STRAW_GOLEM()));


        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"silver_wand_cap"),
                ItemMatcher.of(SILVER_INERT_WAND_CAP()),
                List.of(SALIS_MUNDUS_MATCHER, SALIS_MUNDUS_MATCHER),
                new ItemStack(SILVER_WAND_CAP()),
                UnmodifiableAspectList.of( Aspects.ENERGY,8,Aspects.AURA,4 ),
                ThaumcraftResearches.SILVER_WAND_CAP,
                4
        );
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"thaumium_wand_cap"),
                ItemMatcher.of(THAUMIUM_INERT_WAND_CAP()),
                List.of(SALIS_MUNDUS_MATCHER, SALIS_MUNDUS_MATCHER, SALIS_MUNDUS_MATCHER),
                new ItemStack(THAUMIUM_WAND_CAP()),
                UnmodifiableAspectList.of( Aspects.ENERGY,12,Aspects.AURA,6 ),
                ThaumcraftResearches.THAUMIUM_WAND_CAP,
                5);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"void_wand_cap"),
                ItemMatcher.of(VOID_INERT_WAND_CAP()),
                List.of(SALIS_MUNDUS_MATCHER, SALIS_MUNDUS_MATCHER, SALIS_MUNDUS_MATCHER, SALIS_MUNDUS_MATCHER),
                new ItemStack(VOID_WAND_CAP()),
                UnmodifiableAspectList.of( Aspects.ENERGY,18,Aspects.VOID,18,Aspects.ELDRITCH,18,Aspects.AURA,18 ),
                ThaumcraftResearches.VOID_WAND_CAP,
                8);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"obsidian_wand_rod"),
                ItemMatcher.of(Items.OBSIDIAN),
                List.of(BALANCE_SHARD_MATCHER, EARTH_SHARD_MATCHER),
                new ItemStack(OBSIDIAN_WAND_ROD()),
                UnmodifiableAspectList.of( Aspects.EARTH,12,Aspects.MAGIC,6,Aspects.DARKNESS,6 ),
                ThaumcraftResearches.OBSIDIAN_WAND_ROD,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"ice_wand_rod"),
                ItemMatcher.of(Items.ICE),
                List.of(BALANCE_SHARD_MATCHER, WATER_SHARD_MATCHER),
                new ItemStack(ICE_WAND_ROD()),
                UnmodifiableAspectList.of( Aspects.WATER,12,Aspects.MAGIC,6,Aspects.COLD,6 ),
                ThaumcraftResearches.ICE_WAND_ROD,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"quartz_wand_rod"),
                ItemMatcher.of(Items.QUARTZ_BLOCK),
                List.of(BALANCE_SHARD_MATCHER, ORDER_SHARD_MATCHER),
                new ItemStack(QUARTZ_WAND_ROD()),
                UnmodifiableAspectList.of( Aspects.ORDER,12,Aspects.MAGIC,6,Aspects.CRYSTAL,6 ),
                ThaumcraftResearches.QUARTZ_WAND_ROD,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"reed_wand_rod"),
                ItemMatcher.of(Items.SUGAR_CANE),
                List.of(BALANCE_SHARD_MATCHER, AIR_SHARD_MATCHER),
                new ItemStack(REED_WAND_ROD()),
                UnmodifiableAspectList.of( Aspects.AIR,12,Aspects.MAGIC,6,Aspects.MOTION,6 ),
                ThaumcraftResearches.REED_WAND_ROD,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"blaze_wand_rod"),
                ItemMatcher.of(Items.BLAZE_ROD),
                List.of(BALANCE_SHARD_MATCHER, FIRE_SHARD_MATCHER),
                new ItemStack(BLAZE_WAND_ROD()),
                UnmodifiableAspectList.of( Aspects.FIRE,12,Aspects.MAGIC,6,Aspects.BEAST,6 ),
                ThaumcraftResearches.BLAZE_WAND_ROD,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"bone_wand_rod"),
                BONE_MATCHER,
                List.of(BALANCE_SHARD_MATCHER, ENTROPY_SHARD_MATCHER),
                new ItemStack(BONE_WAND_ROD()),
                UnmodifiableAspectList.of( Aspects.ENTROPY,12,Aspects.MAGIC,6,Aspects.UNDEAD,6 ),
                ThaumcraftResearches.BONE_WAND_ROD,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"silverwood_wand_rod"),
                ItemMatcher.of(SILVERWOOD_LOG()),
                List.of(BALANCE_SHARD_MATCHER, AIR_SHARD_MATCHER, FIRE_SHARD_MATCHER, WATER_SHARD_MATCHER, EARTH_SHARD_MATCHER, ORDER_SHARD_MATCHER, ENTROPY_SHARD_MATCHER),
                new ItemStack(SILVERWOOD_WAND_ROD()),
                UnmodifiableAspectList.of( Aspects.AIR,9,Aspects.FIRE,9,Aspects.WATER,9,Aspects.EARTH,9,Aspects.ORDER,9,Aspects.ENTROPY,9,Aspects.MAGIC,9 ),
                ThaumcraftResearches.SILVERWOOD_WAND_ROD,
                5);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"primal_staff_rod"),
                ItemMatcher.of(SILVERWOOD_WAND_ROD()),
                List.of(PRIMAL_CHARM_MATCHER, ItemMatcher.of(OBSIDIAN_WAND_ROD()), ItemMatcher.of(ICE_WAND_ROD()), ItemMatcher.of(QUARTZ_WAND_ROD()), PRIMAL_CHARM_MATCHER, ItemMatcher.of(REED_WAND_ROD()), ItemMatcher.of(BLAZE_WAND_ROD()), ItemMatcher.of(BONE_WAND_ROD())),
                new ItemStack(PRIMAL_STAFF_ROD()),
                UnmodifiableAspectList.of( Aspects.AIR,32,Aspects.FIRE,32,Aspects.WATER,32,Aspects.EARTH,32,Aspects.ORDER,32,Aspects.ENTROPY,32,Aspects.MAGIC,64 ),
                ThaumcraftResearches.PRIMAL_STAFF_ROD,
                8);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"focus_hellbat"),
                ItemMatcher.of(Items.MAGMA_CREAM),
                List.of(QUARTZ_MATCHER, FIRE_SHARD_MATCHER, QUARTZ_MATCHER, AIR_SHARD_MATCHER, QUARTZ_MATCHER, ENTROPY_SHARD_MATCHER),
                new ItemStack(HELL_BAT_FOCUS()),
                UnmodifiableAspectList.of( Aspects.FIRE,25,Aspects.AIR,15,Aspects.BEAST,15,Aspects.ENTROPY,25 ),
                ThaumcraftResearches.HELL_BAT_FOCUS,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"focus_portable_hole"),
                ENDER_PEARL_MATCHER,
                List.of(QUARTZ_MATCHER, EARTH_SHARD_MATCHER, QUARTZ_MATCHER, AIR_SHARD_MATCHER, QUARTZ_MATCHER, ENTROPY_SHARD_MATCHER),
                new ItemStack(PORTABLE_HOLE()),
                UnmodifiableAspectList.of( Aspects.TRAVEL,25,Aspects.ELDRITCH,10,Aspects.EXCHANGE,10,Aspects.ENTROPY,25 ),
                ThaumcraftResearches.PORTABLE_HOLE_FOCUS,
                3);
//        new SimpleInfusionRecipe(
//                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"focus_warding"),
//                ItemMatcher.of(Items.NETHER_STAR),
//                List.of(ItemMatcher.of(QUICK_SILVER()), EARTH_SHARD_MATCHER, QUARTZ_MATCHER, ORDER_SHARD_MATCHER, ItemMatcher.of(QUICK_SILVER()), EARTH_SHARD_MATCHER, QUARTZ_MATCHER, ORDER_SHARD_MATCHER),
//                new ItemStack(WARDING_FOCUS()),
//                UnmodifiableAspectList.of( Aspects.EARTH,25,Aspects.ARMOR,25,Aspects.ORDER,25,Aspects.MIND,10 ),
//                ThaumcraftResearches.FOCUSWARDING,
//                4);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"wand_ped"),
                ItemMatcher.of(ARCANE_PEDESTAL()),
                List.of(GOLD_INGOT_MATCHER, DIAMOND_MATCHER, PRIMAL_CHARM_MATCHER, DIAMOND_MATCHER),
                new ItemStack(WAND_RECHARGE_PEDESTAL()),
                UnmodifiableAspectList.of( Aspects.AURA,10,Aspects.MAGIC,15,Aspects.EXCHANGE,15 ),
                ThaumcraftResearches.WAND_RECHARGE_PEDESTAL,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"wand_ped_focus"),
                ItemMatcher.of(Items.COMPARATOR),
                List.of(EARTH_SHARD_MATCHER, ESSENTIA_FILTER_MATCHER, EARTH_SHARD_MATCHER, ESSENTIA_FILTER_MATCHER, EARTH_SHARD_MATCHER, ESSENTIA_FILTER_MATCHER, EARTH_SHARD_MATCHER, ESSENTIA_FILTER_MATCHER),
                new ItemStack(COMPOUND_RECHARGE_FOCUS()),
                UnmodifiableAspectList.of( Aspects.ORDER,10,Aspects.MAGIC,15,Aspects.EXCHANGE,10 ),
                ThaumcraftResearches.COMPOUND_RECHARGE_FOCUS,
                4);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"node_stabilizer_adv"),
                ItemMatcher.of(NODE_STABILIZER()),
                List.of(NITOR_MATCHER, REDSTONE_BLOCK_MATCHER, ALUMENTUM_MATCHER, REDSTONE_BLOCK_MATCHER, NITOR_MATCHER, REDSTONE_BLOCK_MATCHER, ALUMENTUM_MATCHER, REDSTONE_BLOCK_MATCHER),
                new ItemStack(ADVANCED_NODE_STABILIZER()),
                UnmodifiableAspectList.of( Aspects.AURA,32,Aspects.MAGIC,16,Aspects.ORDER,16,Aspects.ENERGY,16 ),
                ThaumcraftResearches.ADVANCED_NODE_STABILIZER,
                10);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"jar_brain"),
                ESSENTIA_JAR_MATCHER,
                List.of(ZOMBIE_BRAIN_MATCHER, ItemMatcher.of(Items.SPIDER_EYE), ItemMatcher.of(Items.WATER_BUCKET), ItemMatcher.of(Items.SPIDER_EYE)),
                new ItemStack(BRAIN_JAR()),
                UnmodifiableAspectList.of( Aspects.MIND,10,Aspects.SENSES,10,Aspects.UNDEAD,20 ),
                ThaumcraftResearches.BRAIN_JAR,
                4);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"hover_harness"),
                ItemMatcher.of(Items.LEATHER_CHESTPLATE),
                List.of(AIR_SHARD_MATCHER, AIR_SHARD_MATCHER, ItemMatcher.of(GREATWOOD_PLANKS()), ItemMatcher.of(GREATWOOD_PLANKS()), ItemMatcher.of(Items.COMPARATOR), GOLD_INGOT_MATCHER, GOLD_INGOT_MATCHER, IRON_INGOT_MATCHER, IRON_INGOT_MATCHER),
                new ItemStack(THAUMOSTATIC_HARNESS()),
                UnmodifiableAspectList.of( Aspects.FLIGHT,32,Aspects.ENERGY,32,Aspects.MECHANISM,32,Aspects.TRAVEL,16 ),
                ThaumcraftResearches.HOVER_HARNESS,
                6);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"hover_girdle"),
                ItemMatcher.of(MUNDANE_BELT()),
                List.of(AIR_SHARD_MATCHER, FEATHER_MATCHER, GOLD_INGOT_MATCHER, EARTH_SHARD_MATCHER, FEATHER_MATCHER, GOLD_INGOT_MATCHER),
                new ItemStack(HOVER_GIRDLE()),
                UnmodifiableAspectList.of( Aspects.FLIGHT,16,Aspects.ENERGY,32,Aspects.AIR,32,Aspects.TRAVEL,16 ),
                ThaumcraftResearches.HOVER_GIRDLE,
                8);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"vis_amulet"),
                ItemMatcher.of(MUNDANE_AMULET()),
                List.of(PRIMAL_CHARM_MATCHER, MIXED_CRYSTAL_MATCHER, MIXED_CRYSTAL_MATCHER, PRIMAL_CHARM_MATCHER, MIXED_CRYSTAL_MATCHER, MIXED_CRYSTAL_MATCHER),
                new ItemStack(REINFORCED_VIS_AMULET()),
                UnmodifiableAspectList.of( Aspects.AURA,24,Aspects.ENERGY,64,Aspects.MAGIC,64,Aspects.VOID,24 ),
                ThaumcraftResearches.VIS_AMULET,
                6);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"runic_amulet"),
                ItemMatcher.of(MUNDANE_AMULET()),
                List.of(PRIMAL_CHARM_MATCHER, AMBER_GEM_MATCHER, ENCHANTED_FABRIC_MATCHER, NITOR_MATCHER, NITOR_MATCHER, ItemMatcher.of(INK_WELL())),
                new ItemStack(RUNIC_AMULET()),
                UnmodifiableAspectList.of( Aspects.ARMOR,20,Aspects.MAGIC,35,Aspects.ENERGY,35 ),
                ThaumcraftResearches.RUNIC_ARMOR,
                4);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"runic_amulet_emergency"),
                ItemMatcher.of(RUNIC_AMULET()),
                List.of(BALANCE_SHARD_MATCHER, EARTH_SHARD_MATCHER, EARTH_SHARD_MATCHER, new StrictItemStackNoCountMatcher(PotionUtils.setPotion(new ItemStack(Items.SPLASH_POTION), Potions.STRONG_STRENGTH)), EARTH_SHARD_MATCHER, EARTH_SHARD_MATCHER),
                new ItemStack(EMERGENCY_RUNIC_AMULET()),
                UnmodifiableAspectList.of( Aspects.ARMOR,20,Aspects.MAGIC,35,Aspects.EARTH,32,Aspects.VOID,32 ),
                ThaumcraftResearches.EMERGENCY_RUNIC_SHIELD,
                7);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"runic_ring"),
                ItemMatcher.of(MUNDANE_RING()),
                List.of(PRIMAL_CHARM_MATCHER, AMBER_GEM_MATCHER, ENCHANTED_FABRIC_MATCHER, NITOR_MATCHER, ItemMatcher.of(INK_WELL())),
                new ItemStack(RUNIC_SHIELD_RING()),
                UnmodifiableAspectList.of( Aspects.ARMOR,10,Aspects.MAGIC,25,Aspects.ENERGY,25 ),
                ThaumcraftResearches.RUNIC_ARMOR,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"runic_ring_charged"),
                ItemMatcher.of(RUNIC_SHIELD_RING()),
                List.of(BALANCE_SHARD_MATCHER, FIRE_SHARD_MATCHER, FIRE_SHARD_MATCHER, new StrictItemStackNoCountMatcher(PotionUtils.setPotion(new ItemStack(Items.SPLASH_POTION), Potions.STRONG_SWIFTNESS)), FIRE_SHARD_MATCHER, FIRE_SHARD_MATCHER),
                new ItemStack(CHARGED_RUNIC_SHIELD_RING()),
                UnmodifiableAspectList.of( Aspects.ARMOR,16,Aspects.MAGIC,16,Aspects.ENERGY,64 ),
                ThaumcraftResearches.CHARGED_RUNIC_SHIELD,
                6);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"runic_ring_healing"),
                ItemMatcher.of(RUNIC_SHIELD_RING()),
                List.of(BALANCE_SHARD_MATCHER, WATER_SHARD_MATCHER, WATER_SHARD_MATCHER, new StrictItemStackNoCountMatcher(PotionUtils.setPotion(new ItemStack(Items.SPLASH_POTION), Potions.LONG_REGENERATION)), WATER_SHARD_MATCHER, WATER_SHARD_MATCHER),
                new ItemStack(REVITALIZING_RUNIC_SHIELD_RING()),
                UnmodifiableAspectList.of( Aspects.ARMOR,16,Aspects.MAGIC,16,Aspects.WATER,32,Aspects.HEAL,32 ),
                ThaumcraftResearches.HEALING_RUNIC_SHIELD,
                6);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"runic_girdle"),
                ItemMatcher.of(MUNDANE_BELT()),
                List.of(PRIMAL_CHARM_MATCHER, AMBER_GEM_MATCHER, ENCHANTED_FABRIC_MATCHER, NITOR_MATCHER, NITOR_MATCHER, NITOR_MATCHER, ItemMatcher.of(INK_WELL())),
                new ItemStack(RUNIC_GIRDLE()),
                UnmodifiableAspectList.of( Aspects.ARMOR,30,Aspects.MAGIC,50,Aspects.ENERGY,50 ),
                ThaumcraftResearches.RUNIC_ARMOR,
                4);
        RecipeItemMatcher DAMAGE_II_SPLASH_MATCHER = new StrictItemStackNoCountMatcher(PotionUtils.setPotion(new ItemStack(Items.SPLASH_POTION), Potions.STRONG_HARMING));
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"runic_girdle_kinetic"),
                ItemMatcher.of(RUNIC_GIRDLE()),
                List.of(BALANCE_SHARD_MATCHER, AIR_SHARD_MATCHER, AIR_SHARD_MATCHER,DAMAGE_II_SPLASH_MATCHER, AIR_SHARD_MATCHER, AIR_SHARD_MATCHER),
                new ItemStack(KINETIC_RUNIC_GIRDLE()),
                UnmodifiableAspectList.of( Aspects.ARMOR,33,Aspects.MAGIC,55,Aspects.AIR,64 ),
                ThaumcraftResearches.KINETIC_RUNIC_SHIELD,
                7);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"runic_girdle_kinetic_2"),
                ItemMatcher.of(RUNIC_GIRDLE()),
                List.of(BALANCE_SHARD_MATCHER, AIR_SHARD_MATCHER, AIR_SHARD_MATCHER, DAMAGE_II_SPLASH_MATCHER, AIR_SHARD_MATCHER, AIR_SHARD_MATCHER),
                new ItemStack(KINETIC_RUNIC_GIRDLE()),
                UnmodifiableAspectList.of( Aspects.ARMOR,33,Aspects.MAGIC,55,Aspects.AIR,64 ),
                ThaumcraftResearches.KINETIC_RUNIC_SHIELD,
                7);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"mirror"),
                ItemMatcher.of(MIRRORED_GLASS()),
                List.of(GOLD_INGOT_MATCHER, GOLD_INGOT_MATCHER, GOLD_INGOT_MATCHER, ENDER_PEARL_MATCHER),
                new ItemStack(MIRROR()),
                UnmodifiableAspectList.of( Aspects.TRAVEL,8,Aspects.DARKNESS,8,Aspects.EXCHANGE,8 ),
                ThaumcraftResearches.MIRROR,
                1);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"mirror_hand"),
                ItemMatcher.of(MIRROR()),
                List.of(ItemMatcher.of(Items.STICK), ItemMatcher.of(Items.COMPASS), ItemMatcher.of(Items.MAP)),
                new ItemStack(HAND_MIRROR()),
                UnmodifiableAspectList.of( Aspects.TOOL,16,Aspects.TRAVEL,16 ),
                ThaumcraftResearches.HAND_MIRROR,
                5);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"mirror_essentia"),
                ItemMatcher.of(MIRRORED_GLASS()),
                List.of(IRON_INGOT_MATCHER, IRON_INGOT_MATCHER, IRON_INGOT_MATCHER, ENDER_PEARL_MATCHER),
                new ItemStack(ESSENTIA_MIRROR()),
                UnmodifiableAspectList.of( Aspects.TRAVEL,8,Aspects.WATER,8,Aspects.EXCHANGE,8 ),
                ThaumcraftResearches.ESSENTIA_MIRROR,
                2);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"elemental_axe"),
                ItemMatcher.of(THAUMIUM_AXE()),
                List.of(WATER_SHARD_MATCHER, WATER_SHARD_MATCHER, DIAMOND_MATCHER, GREATWOOD_LOG_MATCHER),
                new ItemStack(ELEMENTAL_AXE()),
                UnmodifiableAspectList.of( Aspects.WATER,16,Aspects.TREE,8 ),
                ThaumcraftResearches.ELEMENTAL_AXE,
                1);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"elemental_pick"),
                ItemMatcher.of(THAUMIUM_PICKAXE()),
                List.of(FIRE_SHARD_MATCHER, FIRE_SHARD_MATCHER, DIAMOND_MATCHER, GREATWOOD_LOG_MATCHER),
                new ItemStack(ELEMENTAL_PICKAXE()),
                UnmodifiableAspectList.of( Aspects.FIRE,8,Aspects.MINE,8,Aspects.SENSES,8 ),
                ThaumcraftResearches.ELEMENTAL_PICKAXE,
                1);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"elemental_sword"),
                ItemMatcher.of(THAUMIUM_SWORD()),
                List.of(AIR_SHARD_MATCHER, AIR_SHARD_MATCHER, DIAMOND_MATCHER, GREATWOOD_LOG_MATCHER),
                new ItemStack(ELEMENTAL_SWORD()),
                UnmodifiableAspectList.of( Aspects.AIR,8,Aspects.MOTION,8,Aspects.ENERGY,8 ),
                ThaumcraftResearches.ELEMENTAL_SWORD,
                1);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"elemental_shovel"),
                ItemMatcher.of(THAUMIUM_SHOVEL()),
                List.of(EARTH_SHARD_MATCHER, EARTH_SHARD_MATCHER, DIAMOND_MATCHER, GREATWOOD_LOG_MATCHER),
                new ItemStack(ELEMENTAL_SHOVEL()),
                UnmodifiableAspectList.of( Aspects.EARTH,16,Aspects.CRAFT,8 ),
                ThaumcraftResearches.ELEMENTAL_SHOVEL,
                1);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"elemental_hoe"),
                ItemMatcher.of(THAUMIUM_HOE()),
                List.of(ORDER_SHARD_MATCHER, ENTROPY_SHARD_MATCHER, DIAMOND_MATCHER, GREATWOOD_LOG_MATCHER),
                new ItemStack(ELEMENTAL_HOE()),
                UnmodifiableAspectList.of( Aspects.HARVEST,8,Aspects.PLANT,8,Aspects.EARTH,8 ),
                ThaumcraftResearches.ELEMENTAL_HOE,
                1);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"boots_traveller"),
                ItemMatcher.of(Items.LEATHER_BOOTS),
                List.of(AIR_SHARD_MATCHER, AIR_SHARD_MATCHER, ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER, FEATHER_MATCHER, TagItemMatcher.of(TagKey.create(Registries.ITEM,new ResourceLocation("minecraft","fishes")))),
                new ItemStack(TRAVELLER_BOOTS()),
                UnmodifiableAspectList.of( Aspects.FLIGHT,25,Aspects.TRAVEL,25 ),
                ThaumcraftResearches.TRAVELLER_BOOTS,
                1);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"core_alchemy"),
                ItemMatcher.of(LIQUID_GOLEM_CORE()),
                List.of(ESSENTIA_JAR_MATCHER, ItemMatcher.of(Items.POTION), ItemMatcher.of(Items.POTION), ItemMatcher.of(Items.POTION)),
                new ItemStack(ESSENTIA_GOLEM_CORE()),
                UnmodifiableAspectList.of( Aspects.MAGIC,15,Aspects.WATER,15,Aspects.MOTION,15 ),
                ThaumcraftResearches.ALCHEMY_CORE,
                2);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"core_sorting"),
                ZOMBIE_BRAIN_MATCHER,
                List.of(ItemMatcher.of(FILL_GOLEM_CORE()), ItemMatcher.of(Items.COMPARATOR), ItemMatcher.of(EMPTY_GOLEM_CORE()), ItemMatcher.of(Items.PAPER)),
                new ItemStack(SORT_GOLEM_CORE()),
                UnmodifiableAspectList.of( Aspects.VOID,16,Aspects.EXCHANGE,16,Aspects.HUNGER,16,Aspects.GREED,16 ),
                ThaumcraftResearches.SORTING_CORE,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"core_lumber"),
                ItemMatcher.of(HARVEST_GOLEM_CORE()),
                List.of(ItemMatcher.of(ELEMENTAL_AXE()), ItemMatcher.of(Items.IRON_AXE), ItemMatcher.of(Items.IRON_AXE), ItemMatcher.of(Items.IRON_AXE)),
                new ItemStack(HARVEST_GOLEM_CORE()),
                UnmodifiableAspectList.of( Aspects.TOOL,16,Aspects.TREE,16,Aspects.HARVEST,16 ),
                ThaumcraftResearches.LUMBER_CORE,
                2);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"core_fishing"),
                ItemMatcher.of(HARVEST_GOLEM_CORE()),
                List.of(ItemMatcher.of(Items.FISHING_ROD), ItemMatcher.of(Items.COD), ItemMatcher.of(Items.TROPICAL_FISH), ItemMatcher.of(Items.PUFFERFISH)),
                new ItemStack(FISHING_GOLEM_CORE()),
                UnmodifiableAspectList.of( Aspects.WATER,16,Aspects.HARVEST,16,Aspects.BEAST,16 ),
                ThaumcraftResearches.FISHING_CORE,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"core_use"),
                ItemMatcher.of(EMPTY_GOLEM_CORE()),
                List.of(ItemMatcher.of(Items.COMPARATOR), ItemMatcher.of(Items.FLINT_AND_STEEL), ItemMatcher.of(Items.SHEARS), ItemMatcher.of(Items.LEVER)),
                new ItemStack(USE_GOLEM_CORE()),
                UnmodifiableAspectList.of( Aspects.TOOL,20,Aspects.MECHANISM,20,Aspects.MAN,20 ),
                ThaumcraftResearches.USE_CORE,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"arcane_bore"),
                ItemMatcher.of(Items.PISTON),
                List.of(ItemMatcher.of(GREATWOOD_PLANKS()), ItemMatcher.of(GREATWOOD_PLANKS()), GOLD_INGOT_MATCHER, GOLD_INGOT_MATCHER, ItemMatcher.of(Items.DIAMOND_PICKAXE), ItemMatcher.of(Items.DIAMOND_SHOVEL), AIR_SHARD_MATCHER, EARTH_SHARD_MATCHER),
                new ItemStack(ARCANE_BORE()),
                UnmodifiableAspectList.of( Aspects.ENERGY,16,Aspects.MINE,32,Aspects.MECHANISM,32,Aspects.VOID,16,Aspects.MOTION,16 ),
                ThaumcraftResearches.ARCANE_BORE,
                4);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"travel_trunk"),
                ItemMatcher.of(HUNGRY_CHEST()),
                List.of(IRON_INGOT_MATCHER, ItemMatcher.of(GREATWOOD_PLANKS()), ItemMatcher.of(WOOD_GOLEM()), ItemMatcher.of(GREATWOOD_PLANKS())),
                new ItemStack(TRAVELING_TRUNK()),
                UnmodifiableAspectList.of( Aspects.MOTION,4,Aspects.SOUL,4,Aspects.TRAVEL,4,Aspects.VOID,16 ),
                ThaumcraftResearches.TRAVELLING_TRUNK,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"lamp_growth"),
                ItemMatcher.of(ARCANE_LAMP()),
                List.of(GOLD_INGOT_MATCHER, ItemMatcher.of(Items.BONE_MEAL), EARTH_SHARD_MATCHER, GOLD_INGOT_MATCHER, ItemMatcher.of(Items.BONE_MEAL), EARTH_SHARD_MATCHER),
                new ItemStack(GROWTH_ARCANE_LAMP()),
                UnmodifiableAspectList.of( Aspects.PLANT,16,Aspects.LIGHT,8,Aspects.LIFE,16 ),
                ThaumcraftResearches.GROWTH_LAMP,
                4);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"lamp_fertility"),
                ItemMatcher.of(ARCANE_LAMP()),
                List.of(GOLD_INGOT_MATCHER, ItemMatcher.of(Items.WHEAT), FIRE_SHARD_MATCHER, GOLD_INGOT_MATCHER, ItemMatcher.of(Items.CARROT), FIRE_SHARD_MATCHER),
                new ItemStack(FERTILITY_ARCANE_LAMP()),
                UnmodifiableAspectList.of( Aspects.BEAST,16,Aspects.LIFE,16,Aspects.LIGHT,8 ),
                ThaumcraftResearches.FERTILITY_LAMP,
                4);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"thaumium_fortress_helm"),
                ItemMatcher.of(THAUMIUM_HELMET()),
                List.of(THAUMIUM_INGOT_MATCHER, THAUMIUM_INGOT_MATCHER, GOLD_INGOT_MATCHER, GOLD_INGOT_MATCHER, ItemMatcher.of(Items.EMERALD)),
                new ItemStack(THAUMIUM_FORTRESS_HELMET()),
                UnmodifiableAspectList.of( Aspects.METAL,24,Aspects.ARMOR,16,Aspects.MAGIC,16 ),
                ThaumcraftResearches.THAUMIUM_FORTRESS_ARMOR,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"thaumium_fortress_chest"),
                ItemMatcher.of(THAUMIUM_CHESTPLATE()),
                List.of(THAUMIUM_INGOT_MATCHER, THAUMIUM_INGOT_MATCHER, THAUMIUM_INGOT_MATCHER, THAUMIUM_INGOT_MATCHER, GOLD_INGOT_MATCHER, LEATHER_MATCHER),
                new ItemStack(THAUMIUM_FORTRESS_CHESTPLATE()),
                UnmodifiableAspectList.of( Aspects.METAL,24,Aspects.ARMOR,24,Aspects.MAGIC,16 ),
                ThaumcraftResearches.THAUMIUM_FORTRESS_ARMOR,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"thaumium_fortress_legs"),
                ItemMatcher.of(THAUMIUM_LEGGINGS()),
                List.of(THAUMIUM_INGOT_MATCHER, THAUMIUM_INGOT_MATCHER, THAUMIUM_INGOT_MATCHER, GOLD_INGOT_MATCHER, LEATHER_MATCHER),
                new ItemStack(THAUMIUM_FORTRESS_LEGGINGS()),
                UnmodifiableAspectList.of( Aspects.METAL,24,Aspects.ARMOR,20,Aspects.MAGIC,16 ),
                ThaumcraftResearches.THAUMIUM_FORTRESS_ARMOR,
                3);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"void_robe_helm"),
                ItemMatcher.of(VOID_HELMET()),
                List.of(ItemMatcher.of(GOGGLES_OF_REVEALING()), ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER, SALIS_MUNDUS_MATCHER, ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER),
                new ItemStack(VOID_ROBE_HELMET()),
                UnmodifiableAspectList.of( Aspects.METAL,16,Aspects.SENSES,16,Aspects.ARMOR,16,Aspects.CLOTH,16,Aspects.MAGIC,16,Aspects.ELDRITCH,16,Aspects.VOID,16 ),
                ThaumcraftResearches.VOID_FORTRESS_ARMOR,
                6);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"void_robe_chest"),
                ItemMatcher.of(VOID_CHESTPLATE()),
                List.of(ItemMatcher.of(ROBE_CHESTPLATE()), VOID_INGOT_MATCHER, THAUMIUM_INGOT_MATCHER, SALIS_MUNDUS_MATCHER, ENCHANTED_FABRIC_MATCHER, LEATHER_MATCHER),
                new ItemStack(VOID_ROBE_CHESTPLATE()),
                UnmodifiableAspectList.of( Aspects.METAL,24,Aspects.ARMOR,24,Aspects.CLOTH,24,Aspects.MAGIC,16,Aspects.ELDRITCH,16,Aspects.VOID,24 ),
                ThaumcraftResearches.VOID_FORTRESS_ARMOR,
                6);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"void_robe_legs"),
                ItemMatcher.of(VOID_LEGGINGS()),
                List.of(ItemMatcher.of(ROBE_LEGGINGS()), VOID_INGOT_MATCHER, THAUMIUM_INGOT_MATCHER, SALIS_MUNDUS_MATCHER, ENCHANTED_FABRIC_MATCHER, LEATHER_MATCHER),
                new ItemStack(VOID_ROBE_LEGGINGS()),
                UnmodifiableAspectList.of( Aspects.METAL,20,Aspects.ARMOR,20,Aspects.CLOTH,20,Aspects.MAGIC,16,Aspects.ELDRITCH,16,Aspects.VOID,20 ),
                ThaumcraftResearches.VOID_FORTRESS_ARMOR,
                6);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"mask_grinning_devil"),
                ItemMatcher.of(THAUMIUM_FORTRESS_HELMET()),
                List.of(BLACK_DYE_MATCHER, IRON_INGOT_MATCHER, LEATHER_MATCHER, ItemMatcher.of(SHIMMER_LEAF()), ZOMBIE_BRAIN_MATCHER, IRON_INGOT_MATCHER),
                new ItemStack(GRINNING_DEVILS_MASK()),
                UnmodifiableAspectList.of( Aspects.MIND,64,Aspects.HEAL,64,Aspects.ARMOR,16 ),
                ThaumcraftResearches.GRINNING_DEVIL_FACEPLATE,
                8);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"mask_angry_ghost"),
                ItemMatcher.of(THAUMIUM_FORTRESS_HELMET()),
                List.of(WHITE_DYE_MATCHER, IRON_INGOT_MATCHER, LEATHER_MATCHER, ItemMatcher.of(Items.POISONOUS_POTATO), ItemMatcher.of(Items.SKELETON_SKULL), IRON_INGOT_MATCHER),
                new ItemStack(ANGRY_GHOST_MASK()),
                UnmodifiableAspectList.of( Aspects.ENTROPY,64,Aspects.DEATH,64,Aspects.ARMOR,16 ),
                ThaumcraftResearches.ANGRY_GHOST_FACEPLATE,
                8);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"mask_sipping_fiend"),
                ItemMatcher.of(THAUMIUM_FORTRESS_HELMET()),
                List.of(RED_DYE_MATCHER, IRON_INGOT_MATCHER, LEATHER_MATCHER, ItemMatcher.of(Items.GHAST_TEAR), ItemMatcher.of(Items.MILK_BUCKET), IRON_INGOT_MATCHER),
                new ItemStack(SIPPING_FIEND_MASK()),
                UnmodifiableAspectList.of( Aspects.UNDEAD,64,Aspects.LIFE,64,Aspects.ARMOR,16 ),
                ThaumcraftResearches.SIPPING_FIEND_FACEPLATE,
                8);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"sanity_check"),
                ItemMatcher.of(THAUMOMETER()),
                List.of(ItemMatcher.of(MIRRORED_GLASS()), ZOMBIE_BRAIN_MATCHER, DIAMOND_MATCHER),
                new ItemStack(SANITY_CHECKER()),
                UnmodifiableAspectList.of( Aspects.MIND,24,Aspects.SENSES,24,Aspects.ELDRITCH,8 ),
                ThaumcraftResearches.SANITY_CHECK,
                4);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"essentia_reservoir"),
                ItemMatcher.of(ESSENTIA_BUFFER()),
                List.of(VOID_INGOT_MATCHER, ESSENTIA_JAR_MATCHER, ESSENTIA_JAR_MATCHER, VOID_INGOT_MATCHER, ESSENTIA_JAR_MATCHER, ESSENTIA_JAR_MATCHER),
                new ItemStack(ESSENTIA_RESERVOIR()),
                UnmodifiableAspectList.of( Aspects.WATER,8,Aspects.VOID,8,Aspects.MAGIC,8,Aspects.EXCHANGE,8 ),
                ThaumcraftResearches.ESSENTIA_RESERVOIR,
                6);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"sin_stone"),
                ItemMatcher.of(Items.FLINT),
                List.of(NITOR_MATCHER, ORDER_SHARD_MATCHER, ItemMatcher.of(KNOWLEDGE_FRAGMENT()), ENTROPY_SHARD_MATCHER),
                new ItemStack(COMPASS_STONE()),
                UnmodifiableAspectList.of( Aspects.SENSES,8,Aspects.DARKNESS,8,Aspects.ELDRITCH,8,Aspects.AURA,8 ),
                ThaumcraftResearches.SINISTER_LODESTONE,
                5);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"primal_crusher"),
                ItemMatcher.of(PRIME_PEARL()),
                List.of(PRIMAL_CHARM_MATCHER, ItemMatcher.of(VOID_PICKAXE()), ItemMatcher.of(VOID_SHOVEL()), PRIMAL_CHARM_MATCHER, ItemMatcher.of(ELEMENTAL_PICKAXE()), ItemMatcher.of(ELEMENTAL_SHOVEL())),
                new ItemStack(PRIMAL_CRUSHER()),
                UnmodifiableAspectList.of( Aspects.MINE,24,Aspects.TOOL,24,Aspects.ENTROPY,16,Aspects.VOID,16,Aspects.WEAPON,16,Aspects.ELDRITCH,16,Aspects.GREED,16 ),
                ThaumcraftResearches.PRIMAL_CRUSHER,
                6);
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"eldritch_eye"),
                ItemMatcher.of(Items.ENDER_EYE),
                List.of(ItemMatcher.of(VOID_SEED()), GOLD_INGOT_MATCHER),
                new ItemStack(ELDRITCH_EYE()),
                UnmodifiableAspectList.of( Aspects.ELDRITCH,64,Aspects.VOID,16,Aspects.DARKNESS,16,Aspects.TRAVEL,16 ),
                ThaumcraftResearches.REVELATIONS_IN_THE_OUTER_LANDS,
                5);

    }

    private static void advancedGolemRecipe(String recipeID, ItemMatcher fromGolem, ItemStack toGolem) {
        new SimpleInfusionRecipe(
                InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID, recipeID),
                fromGolem,
                ADVANCED_GOLEM_MATERIAL_MATCHERS,
                toGolem,
                ADVANCED_GOLEM_ESSENTIA_COST,
                ThaumcraftResearches.ADVANCED_GOLEM,
                ADVANCED_GOLEM_INFUSION_INSTABILITY
        );
    }
}
