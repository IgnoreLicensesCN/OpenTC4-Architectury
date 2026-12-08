package thaumcraft.api.crafting.arcane;

import com.linearity.opentc4.OpenTC4;
import com.linearity.annotations.JEILikeOnly;
import com.linearity.opentc4.recipeclean.itemmatch.ItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.TagItemMatcher;
import com.linearity.opentc4.recipeclean.recipewrapper.CanMatchViaOutputSample;
import com.linearity.opentc4.recipeclean.recipewrapper.IAspectCalculableRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.api.crafting.AbstractResourceLocationIdentifiedRecipe;
import thaumcraft.api.research.ThaumcraftResearches;
import thaumcraft.common.items.ThaumcraftItemInstances;
import thaumcraft.common.lib.crafting.ArcaneSceptreRecipe;
import thaumcraft.common.lib.crafting.ArcaneStaffRecipe;
import thaumcraft.common.lib.crafting.ArcaneWandRecipe;
import thaumcraft.common.lib.resourcelocations.AbstractArcaneRecipeResourceLocation;
import thaumcraft.common.tiles.abstracts.IArcaneWorkbenchContainer;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

import static com.linearity.opentc4.OpenTC4.logDuplicate;
import static com.linearity.opentc4.OpenTC4.throwDuplicate;
import static com.linearity.opentc4.recipeclean.itemmatch.EmptyMatcher.EMPTY_MATCHER;
import static net.minecraft.tags.ItemTags.*;
import static thaumcraft.common.items.ThaumcraftItemInstances.*;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.*;

/**
 * dont store crafting result or anything here,it's a singleton.
 * --IgnoreLicensesCN
 */
public abstract class AbstractArcaneRecipe 
        extends AbstractResourceLocationIdentifiedRecipe<AbstractArcaneRecipe, AbstractArcaneRecipeResourceLocation>
        implements CanMatchViaOutputSample,
        IAspectCalculableRecipe
{
    public static final List<AbstractArcaneRecipe> arcaneRecipes = new CopyOnWriteArrayList<>();
    public static final List<AbstractArcaneRecipe> unmodifiableArcaneRecipes = Collections.unmodifiableList(arcaneRecipes);
    public static final List<ShapedArcaneRecipe> shapedArcaneRecipes = new CopyOnWriteArrayList<>();
    public static final List<ShapedArcaneRecipe> unmodifiableShapedArcaneRecipes = Collections.unmodifiableList(shapedArcaneRecipes);
    public static final List<ShapelessArcaneRecipe> shapelessArcaneRecipes = new CopyOnWriteArrayList<>();
    public static final List<ShapelessArcaneRecipe> unmodifiableShapelessArcaneRecipes = Collections.unmodifiableList(shapelessArcaneRecipes);

    public AbstractArcaneRecipe(@NotNull AbstractArcaneRecipeResourceLocation recipeID) {
        super(recipeID);
    }


    private static final Map<AbstractArcaneRecipeResourceLocation,AbstractArcaneRecipe> ARCANE_RECIPES = new ConcurrentHashMap<>();
    @Unmodifiable
    public static final Map<AbstractArcaneRecipeResourceLocation,AbstractArcaneRecipe> ARCANE_RECIPES_VIEW = Collections.unmodifiableMap(ARCANE_RECIPES);

    @UnmodifiableView
    public static List<AbstractArcaneRecipe> getAbstractArcaneRecipes() {
        return unmodifiableArcaneRecipes;
    }

    @UnmodifiableView
    public static List<ShapedArcaneRecipe> getShapedArcaneRecipes() {
        return unmodifiableShapedArcaneRecipes;
    }

    @UnmodifiableView
    public static List<ShapelessArcaneRecipe> getShapelessArcaneRecipes() {
        return unmodifiableShapelessArcaneRecipes;
    }

    public static ShapedArcaneRecipe addArcaneCraftingRecipe(ShapedArcaneRecipe r) {
        shapedArcaneRecipes.add(r);
        arcaneRecipes.add(r);
        return r;
    }

    public static void registerAbstractArcaneRecipe(AbstractArcaneRecipe recipe) {
        arcaneRecipes.add(recipe);
        if (recipe instanceof ShapedArcaneRecipe shaped) {
            shapedArcaneRecipes.add(shaped);
        }
        if (recipe instanceof ShapelessArcaneRecipe shapeless) {
            shapelessArcaneRecipes.add(shapeless);
        }
    }

    public static ShapelessArcaneRecipe addShapelessArcaneCraftingRecipe(ShapelessArcaneRecipe r) {
        shapelessArcaneRecipes.add(r);
        arcaneRecipes.add(r);
        return r;
    }

    @Override
    protected void registerRecipe(AbstractArcaneRecipeResourceLocation recipeID) {
        var got = ARCANE_RECIPES.get(recipeID);
        if (got != null) {
            var exception = new RuntimeException("duplicate recipe ID: " + recipeID + " for " + got + " and " + this);
            if (throwDuplicate){
                throw exception;
            }else if (logDuplicate){
                OpenTC4.LOGGER.error(exception);
            }
        }
        ARCANE_RECIPES.put(recipeID, this);
    }

    public final @NotNull AbstractArcaneRecipeResourceLocation getRecipeID() {
        return recipeID;
    }

    /**
     * Used to check if a recipe matches current crafting inventory(and research condition meets and more)
     */
    public abstract boolean matches(IArcaneWorkbenchContainer var1, Level world, LivingEntity entityExecutingRecipe);

    /**
     * Returns an Item that is the result of this recipe
     */
    public abstract ItemStack getCraftingResult(IArcaneWorkbenchContainer var1);

    public void afterCrafting(IArcaneWorkbenchContainer var1, Level world, LivingEntity entityExecutedRecipe){};

    /**
     * Returns the size of the recipe area
     */
    public abstract int getRecipeSize();

    @JEILikeOnly
    public @Nullable("if not supported") ItemStack getRecipeOutputExample(){
        return null;
    }
    @JEILikeOnly
    public @Nullable("if not supported") CentiVisList<Aspect> getCentiVisCostExample(){
        return null;
    }
    public abstract CentiVisList<Aspect> getCentiVisCost(IArcaneWorkbenchContainer var1);

//    public abstract ResearchItem getResearch();

    public static void onDatapackReload(){
        ARCANE_RECIPES.clear();
        registerRecipes();
    }

    private static void registerRecipes() {
        new ArcaneWandRecipe();
        new ArcaneStaffRecipe();
        new ArcaneSceptreRecipe();

        var COPPER_NUGGET_MATCHER = TagItemMatcher.of(getNuggetTags("copper"));
        var SILVER_NUGGET_MATCHER = TagItemMatcher.of(getNuggetTags("silver"));
        var AIR_SHARD_MATCHER = ItemMatcher.of(AIR_SHARD());
        var PRIMAL_CHARM_MATCHER = ItemMatcher.of(PRIMAL_CHARM());
        var GOLD_NUGGET_MATCHER = ItemMatcher.of(Items.GOLD_NUGGET);
        var STRING_MATCHER = ItemMatcher.of(Items.STRING);
        var STONE_MATCHER = ItemMatcher.of(Items.STONE);
        var WOODEN_SLAB = TagItemMatcher.of(WOODEN_SLABS);
        var GLASS_MATCHER = TagItemMatcher.of(TagKey.create(Registries.ITEM,new ResourceLocation("c","glass_blocks")));
        var ALCHEMICAL_CONSTRUCT_MATCHER = ItemMatcher.of(ALCHEMICAL_CONSTRUCT());
        var GREATWOOD_PLANKS_MATCHER = ItemMatcher.of(GREATWOOD_PLANKS());
        var TUBE_MATCHER = ItemMatcher.of(ESSENTIA_TUBE());
        var GREATWOOD_LOG = ItemMatcher.of(GREATWOOD_LOG());
        var TABLE_MATCHER = ItemMatcher.of(TABLE());
        var QUARTZ_MATCHER = ItemMatcher.of(Items.QUARTZ);
        var ESSENTIA_JAR_MATCHER = ItemMatcher.of(ESSENTIA_JAR());
        var ANY_SHARD_MATCHER = TagItemMatcher.of(SHARDS);
        var WOOD_PLANK_MATCHER = TagItemMatcher.of(PLANKS);
        var THAUMIUM_INGOT_MATCHER = TagItemMatcher.of(THAUMIUM_INGOT_TAG);
        var GREATWOOD_WAND_ROD = ItemMatcher.of(GREATWOOD_WAND_ROD());
        var ESSENTIA_PHIAL_MATCHER = ItemMatcher.of(ESSENTIA_PHIAL());
        var IRON_INGOT_MATCHER = ItemMatcher.of(Items.IRON_INGOT);
        var ARCANE_STONE_MATCHER = ItemMatcher.of(ARCANE_STONE_BLOCK());
        var WOOL_MATCHER = TagItemMatcher.of(WOOL);
        var AMBER_BLOCK_MATCHER = ItemMatcher.of(AMBER_BLOCK());
        var WOODEN_STICK_MATCHER = ItemMatcher.of(Items.STICK);
        var ARCANE_STONE_BRICKS_MATCHER = ItemMatcher.of(ARCANE_STONE_BRICKS());
        var STONE_SLAB_MATCHER = ItemMatcher.of(Items.STONE_SLAB);
        ItemMatcher ENCHANTED_FABRIC_MATCHER = ItemMatcher.of(ENCHANTED_FABRIC());
        
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"primal_arrow_entropy"),ThaumcraftResearches.PRIMAL_ARROW,new ItemStack(ENTROPY_ARROW(),8),UnmodifiableCentiVisList.of( Aspects.ENTROPY,8 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), ItemMatcher.of(ENTROPY_SHARD()), ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW)}},3,3);
        
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"focus_primal"),ThaumcraftResearches.FOCUS_PRIMAL,new ItemStack(ThaumcraftItemInstances.PRIMAL_FOCUS()),UnmodifiableCentiVisList.of( Aspects.EARTH,25,Aspects.ENTROPY,25,Aspects.ORDER,25,Aspects.AIR,25,Aspects.FIRE,25,Aspects.WATER,25 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.DIAMOND), QUARTZ_MATCHER, ItemMatcher.of(Items.DIAMOND)}, {QUARTZ_MATCHER, PRIMAL_CHARM_MATCHER, QUARTZ_MATCHER}, {ItemMatcher.of(Items.DIAMOND), QUARTZ_MATCHER, ItemMatcher.of(Items.DIAMOND)}},3,3);
        
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tube"),ThaumcraftResearches.TUBES,new ItemStack(ESSENTIA_TUBE(),8),UnmodifiableCentiVisList.of( Aspects.WATER,5,Aspects.ORDER,5 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, ItemMatcher.of(QUICKSILVER_DROP()), EMPTY_MATCHER}, {ItemMatcher.of(Items.IRON_INGOT), GLASS_MATCHER, ItemMatcher.of(Items.IRON_INGOT)}, {EMPTY_MATCHER, GOLD_NUGGET_MATCHER, EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"silver_inert_wand_cap"),ThaumcraftResearches.SILVER_WAND_CAP,new ItemStack(SILVER_INERT_WAND_CAP()),UnmodifiableCentiVisList.of( Aspects.ORDER,4,Aspects.FIRE,4,Aspects.AIR,4 ),new RecipeItemMatcher[][]{{SILVER_NUGGET_MATCHER, SILVER_NUGGET_MATCHER, SILVER_NUGGET_MATCHER}, {SILVER_NUGGET_MATCHER, EMPTY_MATCHER, SILVER_NUGGET_MATCHER}},3,2);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"focus_pouch"),ThaumcraftResearches.FOCUS_POUCH,new ItemStack(ThaumcraftItemInstances.FOCUS_POUCH()),UnmodifiableCentiVisList.of( Aspects.EARTH,10,Aspects.ORDER,10,Aspects.ENTROPY,10 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.LEATHER), ItemMatcher.of(Items.GOLD_INGOT), ItemMatcher.of(Items.LEATHER)}, {ItemMatcher.of(Items.LEATHER), ItemMatcher.of(itemBaubleBlanks,2), ItemMatcher.of(Items.LEATHER)}, {ItemMatcher.of(Items.LEATHER), ItemMatcher.of(Items.LEATHER), ItemMatcher.of(Items.LEATHER)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"reed_staff_rod"),ThaumcraftResearches.REED_STAFF_ROD,new ItemStack(REED_STAFF_ROD()),UnmodifiableCentiVisList.of( Aspects.ORDER,14 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER}, {EMPTY_MATCHER, ItemMatcher.of(REED_WAND_ROD()), EMPTY_MATCHER}, {ItemMatcher.of(REED_WAND_ROD()), EMPTY_MATCHER, EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"arcane_lamp"),ThaumcraftResearches.ARCANE_LAMP,new ItemStack(ARCANE_LAMP()),UnmodifiableCentiVisList.of( Aspects.FIRE,8,Aspects.AIR,8,Aspects.WATER,4,Aspects.ENTROPY,4 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, ItemMatcher.of(Items.DAYLIGHT_DETECTOR), EMPTY_MATCHER}, {ItemMatcher.of(Items.IRON_INGOT), AMBER_BLOCK_MATCHER, ItemMatcher.of(Items.IRON_INGOT)}, {EMPTY_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.NITOR()), EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"upgrade_air"),ThaumcraftResearches.AIR_GOLEM_UPGRADE,new ItemStack(AIR_GOLEM_UPGRADE()),UnmodifiableCentiVisList.of( Aspects.AIR,10 ),new RecipeItemMatcher[][]{{GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}, {GOLD_NUGGET_MATCHER, AIR_SHARD_MATCHER, GOLD_NUGGET_MATCHER}, {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"gold_wand_cap"),ThaumcraftResearches.GOLD_WAND_CAP,new ItemStack(GOLD_WAND_CAP()),UnmodifiableCentiVisList.of( Aspects.ORDER,3,Aspects.FIRE,3,Aspects.AIR,3 ),new RecipeItemMatcher[][]{{GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}, {GOLD_NUGGET_MATCHER, EMPTY_MATCHER, GOLD_NUGGET_MATCHER}},3,2);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"upgrade_earth"),ThaumcraftResearches.EARTH_GOLEM_UPGRADE,new ItemStack(EARTH_GOLEM_UPGRADE()),UnmodifiableCentiVisList.of( Aspects.EARTH,10 ),new RecipeItemMatcher[][]{{GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}, {GOLD_NUGGET_MATCHER, ItemMatcher.of(EARTH_SHARD()), GOLD_NUGGET_MATCHER}, {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"upgrade_order"),ThaumcraftResearches.ORDER_GOLEM_UPGRADE,new ItemStack(ORDER_GOLEM_UPGRADE()),UnmodifiableCentiVisList.of( Aspects.ORDER,10 ),new RecipeItemMatcher[][]{{GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}, {GOLD_NUGGET_MATCHER, ItemMatcher.of(ORDER_SHARD()), GOLD_NUGGET_MATCHER}, {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}},3,3);

        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"deconstructor"),ThaumcraftResearches.DECONSTRUCTOR,new ItemStack(DECONSTRUCTION_TABLE()),UnmodifiableCentiVisList.of( Aspects.ENTROPY,20 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.THAUMOMETER()), EMPTY_MATCHER}, {ItemMatcher.of(Items.GOLDEN_AXE), TABLE_MATCHER, ItemMatcher.of(Items.GOLDEN_PICKAXE)}},3,2);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"warded_glass"),ThaumcraftResearches.WARDED_ARCANA,new ItemStack(WARDED_GLASS(),8),UnmodifiableCentiVisList.of( Aspects.WATER,5,Aspects.ORDER,10,Aspects.EARTH,5,Aspects.FIRE,5 ),new RecipeItemMatcher[][]{{GLASS_MATCHER, GLASS_MATCHER, GLASS_MATCHER}, {GREATWOOD_PLANKS_MATCHER, ItemMatcher.of(ZOMBIE_BRAIN()), GREATWOOD_PLANKS_MATCHER}, {GLASS_MATCHER, GLASS_MATCHER, GLASS_MATCHER}},3,3);

        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"greatwood_wand_rod"),ThaumcraftResearches.GREATWOOD_WAND_ROD,new ItemStack(GREATWOOD_WAND_ROD()),UnmodifiableCentiVisList.of( Aspects.ENTROPY,3 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, GREATWOOD_LOG}, {GREATWOOD_LOG, EMPTY_MATCHER}},2,2);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"goggles"),ThaumcraftResearches.GOGGLES,new ItemStack(GOGGLES_OF_REVEALING()),UnmodifiableCentiVisList.of( Aspects.AIR,5,Aspects.FIRE,5,Aspects.WATER,5,Aspects.EARTH,5,Aspects.ENTROPY,3,Aspects.ORDER,3 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.LEATHER), ItemMatcher.of(Items.GOLD_INGOT), ItemMatcher.of(Items.LEATHER)}, {ItemMatcher.of(Items.LEATHER), EMPTY_MATCHER, ItemMatcher.of(Items.LEATHER)}, {ItemMatcher.of(ThaumcraftItemInstances.THAUMOMETER()), ItemMatcher.of(Items.GOLD_INGOT), ItemMatcher.of(ThaumcraftItemInstances.THAUMOMETER())}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"golem_bell"),ThaumcraftResearches.GOLEM_BELL,new ItemStack(GOLEM_BELL()),UnmodifiableCentiVisList.of( Aspects.ORDER,5 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, QUARTZ_MATCHER, QUARTZ_MATCHER}, {EMPTY_MATCHER, QUARTZ_MATCHER, QUARTZ_MATCHER}, {WOODEN_STICK_MATCHER, EMPTY_MATCHER, EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"primal_arrow_earth"),ThaumcraftResearches.PRIMAL_ARROW,new ItemStack(EARTH_ARROW(),8),UnmodifiableCentiVisList.of( Aspects.EARTH,8 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), ItemMatcher.of(EARTH_SHARD()), ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"thaumium_inert_wand_cap"),ThaumcraftResearches.THAUMIUM_WAND_CAP,new ItemStack(THAUMIUM_INERT_WAND_CAP()),UnmodifiableCentiVisList.of( Aspects.ORDER,6,Aspects.FIRE,6,Aspects.AIR,6 ),new RecipeItemMatcher[][]{{TagItemMatcher.of(getNuggetTags("thaumium")), TagItemMatcher.of(getNuggetTags("thaumium")), TagItemMatcher.of(getNuggetTags("thaumium"))}, {TagItemMatcher.of(getNuggetTags("thaumium")), EMPTY_MATCHER, TagItemMatcher.of(getNuggetTags("thaumium"))}},3,2);

        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"warded_jar"),ThaumcraftResearches.DISTILL_ESSENTIA,new ItemStack(ESSENTIA_JAR()),UnmodifiableCentiVisList.of( Aspects.WATER,1 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.GLASS_PANE), WOODEN_SLAB, ItemMatcher.of(Items.GLASS_PANE)}, {ItemMatcher.of(Items.GLASS_PANE), EMPTY_MATCHER, ItemMatcher.of(Items.GLASS_PANE)}, {ItemMatcher.of(Items.GLASS_PANE), ItemMatcher.of(Items.GLASS_PANE), ItemMatcher.of(Items.GLASS_PANE)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"arcane_bore_base"),ThaumcraftResearches.ARCANE_BORE,new ItemStack(ARCANE_BORE()),UnmodifiableCentiVisList.of( Aspects.AIR,10,Aspects.ORDER,10 ),new RecipeItemMatcher[][]{{GREATWOOD_PLANKS_MATCHER, ItemMatcher.of(Items.IRON_INGOT), GREATWOOD_PLANKS_MATCHER}, {ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(Items.DISPENSER), ItemMatcher.of(Items.IRON_INGOT)}, {GREATWOOD_PLANKS_MATCHER, ItemMatcher.of(Items.IRON_INGOT), GREATWOOD_PLANKS_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"blaze_staff_rod"),ThaumcraftResearches.BLAZE_STAFF_ROD,new ItemStack(BLAZE_STAFF_ROD()),UnmodifiableCentiVisList.of( Aspects.ORDER,14 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER}, {EMPTY_MATCHER, ItemMatcher.of(BLAZE_WAND_ROD()), EMPTY_MATCHER}, {ItemMatcher.of(BLAZE_WAND_ROD()), EMPTY_MATCHER, EMPTY_MATCHER}},3,3);
        
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"centrifuge"),ThaumcraftResearches.ESSENTIA_CENTRIFUGE,new ItemStack(ESSENTIA_CENTRIFUGE()),UnmodifiableCentiVisList.of( Aspects.WATER,5,Aspects.ORDER,5,Aspects.ENTROPY,5 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, TUBE_MATCHER, EMPTY_MATCHER}, {ItemMatcher.of(ARCANE_ALEMBIC()), ALCHEMICAL_CONSTRUCT_MATCHER, ItemMatcher.of(Items.PISTON)}, {EMPTY_MATCHER, TUBE_MATCHER, EMPTY_MATCHER}},3,3);

        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"robe_boots"),ThaumcraftResearches.ENCHANTED_FABRIC,new ItemStack(ROBE_BOOTS()),UnmodifiableCentiVisList.of( Aspects.EARTH,3 ),new RecipeItemMatcher[][]{{ENCHANTED_FABRIC_MATCHER, EMPTY_MATCHER, ENCHANTED_FABRIC_MATCHER}, {ENCHANTED_FABRIC_MATCHER, EMPTY_MATCHER, ENCHANTED_FABRIC_MATCHER}},3,2);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tiny_hammer"),ThaumcraftResearches.TINY_HAMMER,new ItemStack(GOLEM_MACE()),UnmodifiableCentiVisList.of( Aspects.EARTH,4,Aspects.FIRE,4 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(Items.IRON_INGOT)}, {ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(Items.IRON_INGOT)}, {EMPTY_MATCHER, ItemMatcher.of(Items.IRON_INGOT), EMPTY_MATCHER}},3,3);
        
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"golem_fetter"),ThaumcraftResearches.GOLEM_FETTER,new ItemStack(GOLEM_FETTER()),UnmodifiableCentiVisList.of( Aspects.EARTH,5,Aspects.ORDER,5 ),new RecipeItemMatcher[][]{{ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER}, {ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(Items.REDSTONE_BLOCK), ItemMatcher.of(Items.IRON_INGOT)}, {ARCANE_STONE_BRICKS_MATCHER, ARCANE_STONE_BRICKS_MATCHER, ARCANE_STONE_BRICKS_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"upgrade_fire"),ThaumcraftResearches.FIRE_GOLEM_UPGRADE,new ItemStack(FIRE_GOLEM_UPGRADE()),UnmodifiableCentiVisList.of( Aspects.FIRE,10 ),new RecipeItemMatcher[][]{{GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}, {GOLD_NUGGET_MATCHER, ItemMatcher.of(FIRE_SHARD()), GOLD_NUGGET_MATCHER}, {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tiny_hat"),ThaumcraftResearches.TINY_HAT,new ItemStack(GOLEM_TOPHAT()),UnmodifiableCentiVisList.of( Aspects.ORDER,8,Aspects.FIRE,8 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, ItemMatcher.of(Items.WOOL,15), EMPTY_MATCHER}, {EMPTY_MATCHER, ItemMatcher.of(Items.GOLD_INGOT), EMPTY_MATCHER}, {ItemMatcher.of(Items.WOOL,15), ItemMatcher.of(Items.WOOL,15), ItemMatcher.of(Items.WOOL,15)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tiny_fez"),ThaumcraftResearches.TINY_FEZ,new ItemStack(GOLEM_FEZ()),UnmodifiableCentiVisList.of( Aspects.WATER,4,Aspects.EARTH,4 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.WOOL,14), ItemMatcher.of(Items.WOOL,14), ItemMatcher.of(Items.STRING)}, {ItemMatcher.of(Items.WOOL,14), ItemMatcher.of(Items.WOOL,14), ItemMatcher.of(Items.STRING)}, {EMPTY_MATCHER, EMPTY_MATCHER, ItemMatcher.of(Items.STRING)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"arcane_pedestal"),ThaumcraftResearches.INFUSION,new ItemStack(ARCANE_PEDESTAL(),2),UnmodifiableCentiVisList.of( Aspects.AIR,5 ),new RecipeItemMatcher[][]{{ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER}, {EMPTY_MATCHER, ARCANE_STONE_MATCHER, EMPTY_MATCHER}, {ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"iron_key"),ThaumcraftResearches.WARDED_ARCANA,new ItemStack(IRON_KEY(),2),UnmodifiableCentiVisList.of( Aspects.WATER,5,Aspects.ORDER,5 ),new RecipeItemMatcher[][]{{TagItemMatcher.of(getNuggetTags("iron")), TagItemMatcher.of(getNuggetTags("iron")), ItemMatcher.of(Items.IRON_INGOT)}, {TagItemMatcher.of(getNuggetTags("iron")), EMPTY_MATCHER, EMPTY_MATCHER}},3,2);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"adv_alchemy_construct"),ThaumcraftResearches.ADVANCED_ALCHEMICAL_FURNACE,new ItemStack(ADVANCED_ALCHEMICAL_CONSTRUCT(),4),UnmodifiableCentiVisList.of( Aspects.WATER,10,Aspects.ORDER,30,Aspects.EARTH,10 ),new RecipeItemMatcher[][]{{ItemMatcher.of(ThaumcraftItemInstances.VOID_INGOT()), ALCHEMICAL_CONSTRUCT_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.VOID_INGOT())}, {ALCHEMICAL_CONSTRUCT_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.PRIME_PEARL()), ALCHEMICAL_CONSTRUCT_MATCHER}, {ItemMatcher.of(ThaumcraftItemInstances.VOID_INGOT()), ALCHEMICAL_CONSTRUCT_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.VOID_INGOT())}},3,3);
        
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"arcane_spa"),ThaumcraftResearches.ARCANE_SPA,new ItemStack(ARCANE_SPA()),UnmodifiableCentiVisList.of( Aspects.WATER,16,Aspects.ORDER,8,Aspects.EARTH,4 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.QUARTZ_BLOCK), ItemMatcher.of(Items.IRON_BARS), ItemMatcher.of(Items.QUARTZ_BLOCK)}, {ARCANE_STONE_MATCHER, ESSENTIA_JAR_MATCHER, ARCANE_STONE_MATCHER}, {ARCANE_STONE_MATCHER, ItemMatcher.of(Items.PISTON), ARCANE_STONE_MATCHER}},3,3);
//        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"focus_trade"),ThaumcraftResearches.TRADE_FOCUS,new ItemStack(ThaumcraftItemInstances.TRADE_FOCUS()),UnmodifiableCentiVisList.of( Aspects.ORDER,15,Aspects.ENTROPY,15,Aspects.EARTH,10 ),new RecipeItemMatcher[][]{{ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD()), ItemMatcher.of(Items.QUARTZ), ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD())}, {ItemMatcher.of(Items.QUARTZ), ItemMatcher.of(QUICK_SILVER()), ItemMatcher.of(Items.QUARTZ)}, {ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD()), ItemMatcher.of(Items.QUARTZ), ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD())}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tube_buffer"),ThaumcraftResearches.ESSENTIA_CENTRIFUGE,new ItemStack(ESSENTIA_BUFFER()),UnmodifiableCentiVisList.of( Aspects.WATER,5,Aspects.ORDER,5 ),new RecipeItemMatcher[][]{{ESSENTIA_PHIAL_MATCHER, ItemMatcher.of(BLOCKTube,1), ESSENTIA_PHIAL_MATCHER}, {TUBE_MATCHER, EMPTY_MATCHER, TUBE_MATCHER}, {ESSENTIA_PHIAL_MATCHER, ItemMatcher.of(BLOCKTube,5), ESSENTIA_PHIAL_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"jar_void"),ThaumcraftResearches.VOID_JAR,new ItemStack(VOID_JAR()),UnmodifiableCentiVisList.of( Aspects.WATER,5,Aspects.ENTROPY,15 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.OBSIDIAN)}, {ESSENTIA_JAR_MATCHER}, {ItemMatcher.of(Items.BLAZE_POWDER)}},1,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"pave_ward"),ThaumcraftResearches.PAVING_STONE_OF_WARDING,new ItemStack(PAVING_STONE_WARDING(),4),UnmodifiableCentiVisList.of( Aspects.FIRE,10,Aspects.ORDER,10 ),new RecipeItemMatcher[][]{{ARCANE_STONE_BRICKS_MATCHER, ItemMatcher.of(FIRE_SHARD()), ARCANE_STONE_BRICKS_MATCHER}, {ARCANE_STONE_BRICKS_MATCHER, ItemMatcher.of(ORDER_SHARD()), ARCANE_STONE_BRICKS_MATCHER}},3,2);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"silverwood_staff_rod"),ThaumcraftResearches.SILVERWOOD_STAFF_ROD,new ItemStack(SILVERWOOD_STAFF_ROD()),UnmodifiableCentiVisList.of( Aspects.ORDER,24 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER}, {EMPTY_MATCHER, ItemMatcher.of(itemWandRod,2), EMPTY_MATCHER}, {ItemMatcher.of(itemWandRod,2), EMPTY_MATCHER, EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"primal_arrow_air"),ThaumcraftResearches.PRIMAL_ARROW,new ItemStack(AIR_ARROW(),8),UnmodifiableCentiVisList.of( Aspects.AIR,8 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), AIR_SHARD_MATCHER, ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"primal_arrow_order"),ThaumcraftResearches.PRIMAL_ARROW,new ItemStack(ORDER_ARROW(),8),UnmodifiableCentiVisList.of( Aspects.ORDER,8 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), ItemMatcher.of(ORDER_SHARD()), ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"focus_frost"),ThaumcraftResearches.FROST_FOCUS,new ItemStack(FROST_FOCUS()),UnmodifiableCentiVisList.of( Aspects.WATER,10,Aspects.ORDER,10,Aspects.ENTROPY,10 ),new RecipeItemMatcher[][]{{ItemMatcher.of(WATER_SHARD()), QUARTZ_MATCHER, ItemMatcher.of(WATER_SHARD())}, {QUARTZ_MATCHER, ItemMatcher.of(Items.DIAMOND), QUARTZ_MATCHER}, {ItemMatcher.of(WATER_SHARD()), QUARTZ_MATCHER, ItemMatcher.of(WATER_SHARD())}},3,3);
        
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"greatwood_staff_rod"),ThaumcraftResearches.GREATWOOD_STAFF_ROD,new ItemStack(GREATWOOD_STAFF_ROD()),UnmodifiableCentiVisList.of( Aspects.ORDER,8 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER}, {EMPTY_MATCHER, GREATWOOD_WAND_ROD, EMPTY_MATCHER}, {GREATWOOD_WAND_ROD, EMPTY_MATCHER, EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"levitator"),ThaumcraftResearches.ARCANE_LEVITATOR,new ItemStack(ARCANE_LEVITATOR()),UnmodifiableCentiVisList.of( Aspects.AIR,10,Aspects.EARTH,5 ),new RecipeItemMatcher[][]{{GREATWOOD_PLANKS_MATCHER, ItemMatcher.of(EARTH_SHARD()), GREATWOOD_PLANKS_MATCHER}, {ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(ThaumcraftItemInstances.NITOR()), ItemMatcher.of(Items.IRON_INGOT)}, {GREATWOOD_PLANKS_MATCHER, AIR_SHARD_MATCHER, GREATWOOD_PLANKS_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"void_inert_wand_cap"),ThaumcraftResearches.VOID_WAND_CAP,new ItemStack(VOID_INERT_WAND_CAP()),UnmodifiableCentiVisList.of( Aspects.ENTROPY,27,Aspects.ORDER,27,Aspects.FIRE,18,Aspects.AIR,18 ),new RecipeItemMatcher[][]{{TagItemMatcher.of(getNuggetTags("void")), TagItemMatcher.of(getNuggetTags("void")), TagItemMatcher.of(getNuggetTags("void"))}, {TagItemMatcher.of(getNuggetTags("void")), EMPTY_MATCHER, TagItemMatcher.of(getNuggetTags("void"))}},3,2);
        
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"infusion_matrix"),ThaumcraftResearches.INFUSION,new ItemStack(INFUSION_MATRIX()),UnmodifiableCentiVisList.of( Aspects.ORDER,40 ),new RecipeItemMatcher[][]{{ARCANE_STONE_MATCHER, ANY_SHARD_MATCHER, ARCANE_STONE_MATCHER}, {ANY_SHARD_MATCHER, ItemMatcher.of(Items.ENDER_PEARL), ANY_SHARD_MATCHER}, {ARCANE_STONE_MATCHER, ANY_SHARD_MATCHER, ARCANE_STONE_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"bone_bow"),ThaumcraftResearches.BONE_BOW,new ItemStack(BONE_BOW()),UnmodifiableCentiVisList.of( Aspects.AIR,16,Aspects.ENTROPY,32 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.STRING), ItemMatcher.of(Items.BONE), EMPTY_MATCHER}, {ItemMatcher.of(Items.STRING), ItemMatcher.of(ENTROPY_SHARD()), ItemMatcher.of(Items.BONE)}, {ItemMatcher.of(Items.STRING), ItemMatcher.of(Items.BONE), EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"focus_shock"),ThaumcraftResearches.SHOCK_FOCUS,new ItemStack(SHOCK_FOCUS()),UnmodifiableCentiVisList.of( Aspects.AIR,10,Aspects.ORDER,10,Aspects.ENTROPY,10 ),new RecipeItemMatcher[][]{{AIR_SHARD_MATCHER, QUARTZ_MATCHER, AIR_SHARD_MATCHER}, {QUARTZ_MATCHER, ItemMatcher.of(Items.POTATO), QUARTZ_MATCHER}, {AIR_SHARD_MATCHER, QUARTZ_MATCHER, AIR_SHARD_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"robe_legs"),ThaumcraftResearches.ENCHANTED_FABRIC,new ItemStack(ROBE_LEGGINGS()),UnmodifiableCentiVisList.of( Aspects.WATER,5 ),new RecipeItemMatcher[][]{{ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER}, {ENCHANTED_FABRIC_MATCHER, EMPTY_MATCHER, ENCHANTED_FABRIC_MATCHER}, {ENCHANTED_FABRIC_MATCHER, EMPTY_MATCHER, ENCHANTED_FABRIC_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"flux_scrubber"),ThaumcraftResearches.FLUX_SCRUBBER,new ItemStack(FLUX_SCRUBBER()),UnmodifiableCentiVisList.of( Aspects.WATER,16,Aspects.ORDER,16,Aspects.AIR,8 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, ItemMatcher.of(BLOCKWoodenDevice), EMPTY_MATCHER}, {ItemMatcher.of(Items.IRON_BARS), ItemMatcher.of(ThaumcraftItemInstances.VIS_FILTER()), ItemMatcher.of(Items.IRON_BARS)}, {ARCANE_STONE_BRICKS_MATCHER, TUBE_MATCHER, ARCANE_STONE_BRICKS_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"mnemonic_matrix"),ThaumcraftResearches.THAUMATORIUM,new ItemStack(MNEMONIC_MATRIX()),UnmodifiableCentiVisList.of( Aspects.FIRE,5,Aspects.WATER,5,Aspects.ORDER,5 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(ThaumcraftItemInstances.AMBER_GEM()), ItemMatcher.of(Items.IRON_INGOT)}, {ItemMatcher.of(ThaumcraftItemInstances.AMBER_GEM()), ItemMatcher.of(ZOMBIE_BRAIN()), ItemMatcher.of(ThaumcraftItemInstances.AMBER_GEM())}, {ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(ThaumcraftItemInstances.AMBER_GEM()), ItemMatcher.of(Items.IRON_INGOT)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"bone_staff_rod"),ThaumcraftResearches.BONE_STAFF_ROD,new ItemStack(BONE_STAFF_ROD()),UnmodifiableCentiVisList.of( Aspects.ORDER,14 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER}, {EMPTY_MATCHER, ItemMatcher.of(itemWandRod,7), EMPTY_MATCHER}, {ItemMatcher.of(itemWandRod,7), EMPTY_MATCHER, EMPTY_MATCHER}},3,3);
        
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"hungry_chest"),ThaumcraftResearches.HUNGRY_CHEST,new ItemStack(HUNGRY_CHEST()),UnmodifiableCentiVisList.of( Aspects.AIR,5,Aspects.ORDER,3,Aspects.ENTROPY,3 ),new RecipeItemMatcher[][]{{WOOD_PLANK_MATCHER, TagItemMatcher.of(WOODEN_TRAPDOORS), WOOD_PLANK_MATCHER}, {WOOD_PLANK_MATCHER, EMPTY_MATCHER, WOOD_PLANK_MATCHER}, {WOOD_PLANK_MATCHER, WOOD_PLANK_MATCHER, WOOD_PLANK_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"bellows"),ThaumcraftResearches.ARCANE_BELLOWS,new ItemStack(ARCANE_BELLOW()),UnmodifiableCentiVisList.of( Aspects.AIR,10,Aspects.ORDER,5 ),new RecipeItemMatcher[][]{{WOOD_PLANK_MATCHER, WOOD_PLANK_MATCHER, EMPTY_MATCHER}, {ItemMatcher.of(Items.LEATHER), AIR_SHARD_MATCHER, ItemMatcher.of(Items.IRON_INGOT)}, {WOOD_PLANK_MATCHER, WOOD_PLANK_MATCHER, EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"primal_arrow_fire"),ThaumcraftResearches.PRIMAL_ARROW,new ItemStack(FIRE_ARROW(),8),UnmodifiableCentiVisList.of( Aspects.FIRE,8 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), ItemMatcher.of(FIRE_SHARD()), ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"arcane_pressure_plate"),ThaumcraftResearches.WARDED_ARCANA,new ItemStack(ARCANE_PRESSURE_PLATE()),UnmodifiableCentiVisList.of( Aspects.WATER,20,Aspects.ORDER,10,Aspects.FIRE,5,Aspects.EARTH,10 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, ItemMatcher.of(ZOMBIE_BRAIN()), EMPTY_MATCHER}, {ItemMatcher.of(ThaumcraftItemInstances.THAUMIUM_INGOT()), GREATWOOD_PLANKS_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.THAUMIUM_INGOT())}},3,2);
        
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"copper_wand_cap"),ThaumcraftResearches.COPPER_WAND_CAP,new ItemStack(COPPER_WAND_CAP()),UnmodifiableCentiVisList.of( Aspects.ORDER,2,Aspects.FIRE,2,Aspects.AIR,2 ),new RecipeItemMatcher[][]{{COPPER_NUGGET_MATCHER, COPPER_NUGGET_MATCHER, COPPER_NUGGET_MATCHER}, {COPPER_NUGGET_MATCHER, EMPTY_MATCHER, COPPER_NUGGET_MATCHER}},3,2);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"primal_arrow_water"),ThaumcraftResearches.PRIMAL_ARROW,new ItemStack(WATER_ARROW()),UnmodifiableCentiVisList.of( Aspects.WATER,8 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), ItemMatcher.of(WATER_SHARD()), ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.ARROW)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tiny_glasses"),ThaumcraftResearches.TINY_GLASSES,new ItemStack(GOLEM_GLASSES()),UnmodifiableCentiVisList.of( Aspects.AIR,4,Aspects.WATER,4 ),new RecipeItemMatcher[][]{{GLASS_MATCHER, ItemMatcher.of(Items.IRON_INGOT), GLASS_MATCHER}},3,1);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"upgrade_water"),ThaumcraftResearches.WATER_GOLEM_UPGRADE,new ItemStack(WATER_GOLEM_UPGRADE()),UnmodifiableCentiVisList.of( Aspects.WATER,10 ),new RecipeItemMatcher[][]{{GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}, {GOLD_NUGGET_MATCHER, ItemMatcher.of(WATER_SHARD()), GOLD_NUGGET_MATCHER}, {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"alchemical_construct"),ThaumcraftResearches.DISTILL_ESSENTIA,new ItemStack(BLOCKMetalDevice,1,9),UnmodifiableCentiVisList.of( Aspects.WATER,5,Aspects.ORDER,5 ),new RecipeItemMatcher[][]{{ItemMatcher.of(BLOCKTube,1), TUBE_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.VIS_FILTER())}, {TUBE_MATCHER, GREATWOOD_PLANKS_MATCHER, TUBE_MATCHER}, {ItemMatcher.of(ThaumcraftItemInstances.VIS_FILTER()), TUBE_MATCHER, ItemMatcher.of(BLOCKTube,1)}},3,3);

        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"essentia_crystalizer"),ThaumcraftResearches.ESSENTIA_CRYSTAL,new ItemStack(BLOCKTube,1,7),UnmodifiableCentiVisList.of( Aspects.WATER,5,Aspects.EARTH,15,Aspects.ORDER,5 ),new RecipeItemMatcher[][]{{ItemMatcher.of(ingotIron), ItemMatcher.of(Items.DISPENSER), IRON_INGOT_MATCHER}, {ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD()), ALCHEMICAL_CONSTRUCT_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD())}, {WOOD_PLANK_MATCHER, TUBE_MATCHER, WOOD_PLANK_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"obsidian_staff_rod"),ThaumcraftResearches.OBSIDIAN_STAFF_ROD,new ItemStack(OBSIDIAN_STAFF_ROD()),UnmodifiableCentiVisList.of( Aspects.ORDER,14 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER}, {EMPTY_MATCHER, ItemMatcher.of(OBSIDIAN_WAND_ROD()), EMPTY_MATCHER}, {ItemMatcher.of(OBSIDIAN_WAND_ROD()), EMPTY_MATCHER, EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"gold_key"),ThaumcraftResearches.WARDED_ARCANA,new ItemStack(GOLD_KEY(),2),UnmodifiableCentiVisList.of( Aspects.WATER,5,Aspects.ORDER,5 ),new RecipeItemMatcher[][]{{GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, ItemMatcher.of(Items.GOLD_INGOT)}, {GOLD_NUGGET_MATCHER, EMPTY_MATCHER, EMPTY_MATCHER}},3,2);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"upgrade_entropy"),ThaumcraftResearches.ENTROPY_GOLEM_UPGRADE,new ItemStack(ENTROPY_GOLEM_UPGRADE()),UnmodifiableCentiVisList.of( Aspects.ENTROPY,10 ),new RecipeItemMatcher[][]{{GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}, {GOLD_NUGGET_MATCHER, ItemMatcher.of(ENTROPY_SHARD()), GOLD_NUGGET_MATCHER}, {GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER, GOLD_NUGGET_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"primal_charm"),null,new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM()),UnmodifiableCentiVisList.of( Aspects.EARTH,25,Aspects.FIRE,25,Aspects.AIR,25,Aspects.WATER,25,Aspects.ORDER,25,Aspects.ENTROPY,25 ),new RecipeItemMatcher[][]{{AIR_SHARD_MATCHER, ItemMatcher.of(FIRE_SHARD()), ItemMatcher.of(WATER_SHARD())}, {ItemMatcher.of(Items.GOLD_INGOT), ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD()), ItemMatcher.of(Items.GOLD_INGOT)}, {ItemMatcher.of(EARTH_SHARD()), ItemMatcher.of(ORDER_SHARD()), ItemMatcher.of(ENTROPY_SHARD())}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"arcane_door"),ThaumcraftResearches.WARDED_ARCANA,new ItemStack(ARCANE_DOOR()),UnmodifiableCentiVisList.of( Aspects.WATER,20,Aspects.ORDER,10,Aspects.EARTH,10,Aspects.FIRE,5 ),new RecipeItemMatcher[][]{{THAUMIUM_INGOT_MATCHER, GREATWOOD_PLANKS_MATCHER, THAUMIUM_INGOT_MATCHER}, {GREATWOOD_PLANKS_MATCHER, ItemMatcher.of(ZOMBIE_BRAIN()), GREATWOOD_PLANKS_MATCHER}, {THAUMIUM_INGOT_MATCHER, GREATWOOD_PLANKS_MATCHER, THAUMIUM_INGOT_MATCHER}},3,3);

        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"enchanted_fabric"),ThaumcraftResearches.ENCHANTED_FABRIC,new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()),UnmodifiableCentiVisList.of( Aspects.AIR,1,Aspects.EARTH,1,Aspects.FIRE,1,Aspects.WATER,1,Aspects.ORDER,1,Aspects.ENTROPY,1 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, STRING_MATCHER, EMPTY_MATCHER}, {STRING_MATCHER, WOOL_MATCHER, STRING_MATCHER}, {EMPTY_MATCHER, STRING_MATCHER, EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"quartz_staff_rod"),ThaumcraftResearches.QUARTZ_STAFF_ROD,new ItemStack(QUARTZ_STAFF_ROD()),UnmodifiableCentiVisList.of( Aspects.ORDER,14 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER}, {EMPTY_MATCHER, ItemMatcher.of(itemWandRod,4), EMPTY_MATCHER}, {ItemMatcher.of(itemWandRod,4), EMPTY_MATCHER, EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"resonator"),ThaumcraftResearches.TUBES,new ItemStack(ESSENTIA_RESONATOR()),UnmodifiableCentiVisList.of( Aspects.WATER,5,Aspects.AIR,5 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.IRON_INGOT), EMPTY_MATCHER, ItemMatcher.of(Items.IRON_INGOT)}, {ItemMatcher.of(Items.IRON_INGOT), QUARTZ_MATCHER, ItemMatcher.of(Items.IRON_INGOT)}, {EMPTY_MATCHER, WOODEN_STICK_MATCHER, EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"arcane_ear"),ThaumcraftResearches.ARCANE_EAR,new ItemStack(ARCANE_EAR()),UnmodifiableCentiVisList.of( Aspects.AIR,10,Aspects.ORDER,10 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.GOLD_INGOT), ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(Items.GOLD_INGOT)}, {ItemMatcher.of(Items.GOLD_INGOT), ItemMatcher.of(ZOMBIE_BRAIN()), ItemMatcher.of(Items.GOLD_INGOT)}, {GREATWOOD_PLANKS_MATCHER, ItemMatcher.of(Items.REDSTONE), GREATWOOD_PLANKS_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"arcane_stone1"),null,new ItemStack(ARCANE_STONE_BLOCK(),9),UnmodifiableCentiVisList.of( Aspects.EARTH,1,Aspects.FIRE,1 ),new RecipeItemMatcher[][]{{STONE_MATCHER, STONE_MATCHER, STONE_MATCHER}, {STONE_MATCHER, ANY_SHARD_MATCHER, STONE_MATCHER}, {STONE_MATCHER, STONE_MATCHER, STONE_MATCHER}},3,3);

        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"alchemy_furnace"),ThaumcraftResearches.DISTILL_ESSENTIA,new ItemStack(ALCHEMICAL_FURNACE()),UnmodifiableCentiVisList.of( Aspects.FIRE,5,Aspects.WATER,5 ),new RecipeItemMatcher[][]{{ARCANE_STONE_MATCHER, ItemMatcher.of(BLOCKMetalDevice), ARCANE_STONE_MATCHER}, {ARCANE_STONE_MATCHER, ItemMatcher.of(Items.FURNACE), ARCANE_STONE_MATCHER}, {ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER, ARCANE_STONE_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tiny_visor"),ThaumcraftResearches.TINY_VISOR,new ItemStack(GOLEM_VISOR()),UnmodifiableCentiVisList.of( Aspects.EARTH,4,Aspects.WATER,4 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(Items.IRON_HELMET), ItemMatcher.of(Items.IRON_INGOT)}},3,1);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"node_charge_relay"),ThaumcraftResearches.VIS_CHARGE_RELAY,new ItemStack(VIS_CHARGE_RELAY()),UnmodifiableCentiVisList.of( Aspects.FIRE,16,Aspects.ORDER,16,Aspects.AIR,16 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, ItemMatcher.of(BLOCKMetalDevice,14), EMPTY_MATCHER}, {GREATWOOD_WAND_ROD, EMPTY_MATCHER, GREATWOOD_WAND_ROD}, {ItemMatcher.of(Items.IRON_INGOT), EMPTY_MATCHER, ItemMatcher.of(Items.IRON_INGOT)}},3,3);

        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"focal_manipulator"),ThaumcraftResearches.FOCAL_MANIPULATION,new ItemStack(FOCAL_MANIPULATOR()),UnmodifiableCentiVisList.of( Aspects.FIRE,32,Aspects.AIR,32,Aspects.ENTROPY,32,Aspects.EARTH,32,Aspects.WATER,32,Aspects.ORDER,32 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.IRON_INGOT), STONE_SLAB_MATCHER, ItemMatcher.of(Items.IRON_INGOT)}, {ARCANE_STONE_MATCHER, PRIMAL_CHARM_MATCHER, ARCANE_STONE_MATCHER}, {ItemMatcher.of(Items.GOLD_INGOT), TABLE_MATCHER, ItemMatcher.of(Items.GOLD_INGOT)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"robe_chest"),ThaumcraftResearches.ENCHANTED_FABRIC,new ItemStack(ROBE_CHESTPLATE()),UnmodifiableCentiVisList.of( Aspects.AIR,5 ),new RecipeItemMatcher[][]{{ENCHANTED_FABRIC_MATCHER, EMPTY_MATCHER, ENCHANTED_FABRIC_MATCHER}, {ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER}, {ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER, ENCHANTED_FABRIC_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"core_blank"),ThaumcraftResearches.GATHER_CORE,new ItemStack(EMPTY_GOLEM_CORE()),UnmodifiableCentiVisList.of( Aspects.ORDER,5,Aspects.FIRE,5 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, ItemMatcher.of(Items.BRICK), EMPTY_MATCHER}, {ItemMatcher.of(Items.BRICK), ItemMatcher.of(ThaumcraftItemInstances.NITOR()), ItemMatcher.of(Items.BRICK)}, {EMPTY_MATCHER, ItemMatcher.of(Items.BRICK), EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"alembic"),ThaumcraftResearches.DISTILL_ESSENTIA,new ItemStack(ARCANE_ALEMBIC()),UnmodifiableCentiVisList.of( Aspects.AIR,5,Aspects.WATER,5 ),new RecipeItemMatcher[][]{{ItemMatcher.of(ThaumcraftItemInstances.VIS_FILTER()), ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(Items.GOLD_INGOT)}, {ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(Items.BUCKET), ItemMatcher.of(Items.IRON_INGOT)}, {ItemMatcher.of(Items.IRON_INGOT), EMPTY_MATCHER, ItemMatcher.of(Items.IRON_INGOT)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"node_stabilizer_block"),ThaumcraftResearches.NODE_STABILIZER,new ItemStack(NODE_STABILIZER()),UnmodifiableCentiVisList.of( Aspects.WATER,32,Aspects.EARTH,32,Aspects.ORDER,32 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, ItemMatcher.of(Items.GOLD_INGOT), EMPTY_MATCHER}, {ItemMatcher.of(Items.QUARTZ_BLOCK), ItemMatcher.of(Items.PISTON), ItemMatcher.of(Items.QUARTZ_BLOCK)}, {ARCANE_STONE_BRICKS_MATCHER, ItemMatcher.of(ThaumcraftItemInstances.NITOR()), ARCANE_STONE_BRICKS_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"node_transducer"),ThaumcraftResearches.VIS_POWER,new ItemStack(NODE_TRANSDUCER()),UnmodifiableCentiVisList.of( Aspects.FIRE,32,Aspects.AIR,32,Aspects.ENTROPY,32 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.REDSTONE_BLOCK), ItemMatcher.of(Items.COMPARATOR), ItemMatcher.of(Items.REDSTONE_BLOCK)}, {ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(BLOCKStoneDevice,9), ItemMatcher.of(Items.IRON_INGOT)}, {ItemMatcher.of(Items.REDSTONE_BLOCK), ItemMatcher.of(ThaumcraftItemInstances.NITOR()), ItemMatcher.of(Items.REDSTONE_BLOCK)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"focus_fire"),ThaumcraftResearches.FIRE_FOCUS,new ItemStack(ThaumcraftItemInstances.FIRE_FOCUS()),UnmodifiableCentiVisList.of( Aspects.FIRE,20,Aspects.ENTROPY,10 ),new RecipeItemMatcher[][]{{ItemMatcher.of(FIRE_SHARD()), QUARTZ_MATCHER, ItemMatcher.of(FIRE_SHARD())}, {QUARTZ_MATCHER, ItemMatcher.of(Items.FIRE_CHARGE), QUARTZ_MATCHER}, {ItemMatcher.of(FIRE_SHARD()), QUARTZ_MATCHER, ItemMatcher.of(FIRE_SHARD())}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tiny_dart"),ThaumcraftResearches.TINY_DART,new ItemStack(GOLEM_DART_LAUNCHER()),UnmodifiableCentiVisList.of( Aspects.AIR,4,Aspects.FIRE,4 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.DISPENSER), ItemMatcher.of(Items.ARROW)}, {ItemMatcher.of(Items.ARROW), ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(Items.ARROW)}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"ice_staff_rod"),ThaumcraftResearches.ICE_STAFF_ROD,new ItemStack(ICE_STAFF_ROD()),UnmodifiableCentiVisList.of( Aspects.ORDER,14 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, EMPTY_MATCHER, PRIMAL_CHARM_MATCHER}, {EMPTY_MATCHER, ItemMatcher.of(ICE_WAND_ROD()), EMPTY_MATCHER}, {ItemMatcher.of(ICE_WAND_ROD()), EMPTY_MATCHER, EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"focus_excavation"),ThaumcraftResearches.EXCAVATION_FOCUS,new ItemStack(ThaumcraftItemInstances.EXCAVATION_FOCUS()),UnmodifiableCentiVisList.of( Aspects.EARTH,20,Aspects.ENTROPY,5,Aspects.ORDER,5 ),new RecipeItemMatcher[][]{{ItemMatcher.of(EARTH_SHARD()), QUARTZ_MATCHER, ItemMatcher.of(EARTH_SHARD())}, {QUARTZ_MATCHER, ItemMatcher.of(Items.EMERALD), QUARTZ_MATCHER}, {ItemMatcher.of(EARTH_SHARD()), QUARTZ_MATCHER, ItemMatcher.of(EARTH_SHARD())}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"filter"),ThaumcraftResearches.DISTILL_ESSENTIA,new ItemStack(ThaumcraftItemInstances.VIS_FILTER(),2),UnmodifiableCentiVisList.of( Aspects.ORDER,5,Aspects.WATER,5 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.GOLD_INGOT), ItemMatcher.of(BLOCKWoodenDevice,7), ItemMatcher.of(Items.GOLD_INGOT)}},3,1);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"pave_travel"),ThaumcraftResearches.PAVING_STONE_OF_TRAVEL,new ItemStack(PAVING_STONE_TRAVEL()),UnmodifiableCentiVisList.of( Aspects.EARTH,10,Aspects.AIR,10 ),new RecipeItemMatcher[][]{{ARCANE_STONE_BRICKS_MATCHER, AIR_SHARD_MATCHER, ARCANE_STONE_BRICKS_MATCHER}, {ARCANE_STONE_BRICKS_MATCHER, ItemMatcher.of(EARTH_SHARD()), ARCANE_STONE_BRICKS_MATCHER}},3,2);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tiny_bowtie"),ThaumcraftResearches.TINY_BOWTIE,new ItemStack(GOLEM_BOWTIE()),UnmodifiableCentiVisList.of( Aspects.AIR,4,Aspects.ORDER,4 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.WOOL,15), ItemMatcher.of(Items.STRING), ItemMatcher.of(Items.WOOL,15)}, {ItemMatcher.of(Items.WOOL,15), EMPTY_MATCHER, ItemMatcher.of(Items.WOOL,15)}},3,2);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"node_relay"),ThaumcraftResearches.VIS_POWER,new ItemStack(VIS_RELAY()), UnmodifiableCentiVisList.of( Aspects.FIRE,8,Aspects.ORDER,8 ),new RecipeItemMatcher[][]{{EMPTY_MATCHER, ItemMatcher.of(Items.IRON_INGOT), EMPTY_MATCHER}, {ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(ThaumcraftItemInstances.BALANCE_SHARD()), ItemMatcher.of(Items.IRON_INGOT)}, {EMPTY_MATCHER, ItemMatcher.of(Items.IRON_INGOT), EMPTY_MATCHER}},3,3);
        new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tiny_armor"),ThaumcraftResearches.TINY_ARMOR,new ItemStack(GOLEM_IRON_PLATING()),UnmodifiableCentiVisList.of( Aspects.EARTH,8 ),new RecipeItemMatcher[][]{{ItemMatcher.of(Items.IRON_INGOT), EMPTY_MATCHER, ItemMatcher.of(Items.IRON_INGOT)}, {ItemMatcher.of(Items.IRON_INGOT), ItemMatcher.of(Items.IRON_CHESTPLATE), ItemMatcher.of(Items.IRON_INGOT)}},3,2);

    }
}
