package thaumcraft.api.crafting.crucible;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.itemmatch.ItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.StrictItemStackMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.TagItemMatcher;
import com.linearity.opentc4.recipeclean.recipewrapper.CanMatchViaOutputSample;
import com.linearity.opentc4.recipeclean.recipewrapper.IAspectCalculableRecipe;
import com.linearity.opentc4.utils.FastCrucibleRecipeMatcher;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.LinkedHashAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.crafting.AbstractResourceLocationIdentifiedRecipe;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.api.research.ThaumcraftResearches;
import thaumcraft.common.items.ThaumcraftItemInstances;
import thaumcraft.common.lib.resourcelocations.CrucibleRecipeResourceLocation;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static com.linearity.opentc4.OpenTC4.logDuplicate;
import static com.linearity.opentc4.OpenTC4.throwDuplicate;
import static thaumcraft.common.items.ThaumcraftItemInstances.ESSENTIA_PHIAL;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.*;
import static thaumcraft.common.items.ThaumcraftItemsRegistry.CLUSTER_ITEMS;
import static thaumcraft.common.items.ThaumcraftItemsRegistry.SUPPLIER_BLOCK_OF_FLESH;

public abstract class CrucibleRecipe
        extends AbstractResourceLocationIdentifiedRecipe<CrucibleRecipe, CrucibleRecipeResourceLocation>
        implements
        CanMatchViaOutputSample,
        IAspectCalculableRecipe {
    public static void onDatapackReload() {
        CRUCIBLE_RECIPES.clear();
        FastCrucibleRecipeMatcher.onDatapackReload();
        initCrucibleRecipes();
    }

    public static final UnmodifiableAspectList<Aspect> ORE_PURIFICATION_COST = UnmodifiableAspectList.of(Aspects.METAL, 1, Aspects.ORDER, 1);
    public static void initCrucibleRecipes() {
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "shard_balance_from_air"), ItemMatcher.of(ThaumcraftItemInstances.AIR_SHARD()), new ItemStack(ThaumcraftItemInstances.BALANCE_SHARD()), UnmodifiableAspectList.of(Aspects.FIRE, 2, Aspects.WATER, 2, Aspects.EARTH, 2, Aspects.ORDER, 2, Aspects.ENTROPY, 2), null);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "shard_balance_from_fire"), ItemMatcher.of(ThaumcraftItemInstances.FIRE_SHARD()), new ItemStack(ThaumcraftItemInstances.BALANCE_SHARD()), UnmodifiableAspectList.of(Aspects.AIR, 2, Aspects.WATER, 2, Aspects.EARTH, 2, Aspects.ORDER, 2, Aspects.ENTROPY, 2), null);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "shard_balance_from_water"), ItemMatcher.of(ThaumcraftItemInstances.WATER_SHARD()), new ItemStack(ThaumcraftItemInstances.BALANCE_SHARD()), UnmodifiableAspectList.of(Aspects.AIR, 2, Aspects.FIRE, 2, Aspects.EARTH, 2, Aspects.ORDER, 2, Aspects.ENTROPY, 2), null);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "shard_balance_from_earth"), ItemMatcher.of(ThaumcraftItemInstances.EARTH_SHARD()), new ItemStack(ThaumcraftItemInstances.BALANCE_SHARD()), UnmodifiableAspectList.of(Aspects.AIR, 2, Aspects.FIRE, 2, Aspects.WATER, 2, Aspects.ORDER, 2, Aspects.ENTROPY, 2), null);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "shard_balance_from_order"), ItemMatcher.of(ThaumcraftItemInstances.ORDER_SHARD()), new ItemStack(ThaumcraftItemInstances.BALANCE_SHARD()), UnmodifiableAspectList.of(Aspects.AIR, 2, Aspects.FIRE, 2, Aspects.WATER, 2, Aspects.EARTH, 2, Aspects.ENTROPY, 2), null);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "shard_balance_from_entropy"), ItemMatcher.of(ThaumcraftItemInstances.ENTROPY_SHARD()), new ItemStack(ThaumcraftItemInstances.BALANCE_SHARD()), UnmodifiableAspectList.of(Aspects.AIR, 2, Aspects.FIRE, 2, Aspects.WATER, 2, Aspects.EARTH, 2, Aspects.ORDER, 2), null);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "alumentum"), TagItemMatcher.of(TagKey.create(Registries.ITEM, new ResourceLocation("c", "coal"))), new ItemStack(ThaumcraftItemInstances.ALUMENTUM()), UnmodifiableAspectList.of(Aspects.ENERGY, 3, Aspects.FIRE, 3, Aspects.ENTROPY, 3), ThaumcraftResearches.ALUMENTUM);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "thaumium"), ItemMatcher.of(Items.IRON_INGOT), new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()), UnmodifiableAspectList.of(Aspects.MAGIC, 4), ThaumcraftResearches.THAUMIUM);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "void_metal"), ItemMatcher.of(ThaumcraftItemInstances.VOID_SEED()), new ItemStack(ThaumcraftItemInstances.VOID_INGOT()), UnmodifiableAspectList.of(Aspects.METAL, 8), ThaumcraftResearches.VOID_METAL);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "void_seed"), ItemMatcher.of(Items.WHEAT_SEEDS), new ItemStack(ThaumcraftItemInstances.VOID_SEED()), UnmodifiableAspectList.of(Aspects.DARKNESS, 8, Aspects.VOID, 8, Aspects.ELDRITCH, 2), ThaumcraftResearches.VOID_METAL);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "tallow"), ItemMatcher.of(Items.ROTTEN_FLESH), new ItemStack(ThaumcraftItemInstances.MAGIC_TALLOW()), UnmodifiableAspectList.of(Aspects.MAGIC, 2), ThaumcraftResearches.TALLOW);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "duplicate_gunpowder"), ItemMatcher.of(Items.GUNPOWDER), new ItemStack(Items.GUNPOWDER, 2), UnmodifiableAspectList.of(Aspects.FIRE, 4, Aspects.ENTROPY, 4), ThaumcraftResearches.ALCHEMICAL_DUPLICATION);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "duplicate_slime_ball"), ItemMatcher.of(Items.SLIME_BALL), new ItemStack(Items.SLIME_BALL, 2), UnmodifiableAspectList.of(Aspects.WATER, 2, Aspects.LIFE, 2), ThaumcraftResearches.ALCHEMICAL_DUPLICATION);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "duplicate_clay_ball"), ItemMatcher.of(Items.CLAY_BALL), new ItemStack(Items.CLAY_BALL, 2), UnmodifiableAspectList.of(Aspects.WATER, 1, Aspects.EARTH, 2), ThaumcraftResearches.ALCHEMICAL_DUPLICATION);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "duplicate_ink_sac"), ItemMatcher.of(Items.INK_SAC), new ItemStack(Items.INK_SAC, 2), UnmodifiableAspectList.of(Aspects.WATER, 2, Aspects.SENSES, 2), ThaumcraftResearches.ALCHEMICAL_DUPLICATION);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "duplicate_string"), ItemMatcher.of(Items.STRING), new ItemStack(Items.COBWEB), UnmodifiableAspectList.of(Aspects.TRAP, 2, Aspects.CLOTH, 2), ThaumcraftResearches.ALCHEMICAL_MANUFACTURE);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "manufacture_cobblestone"), ItemMatcher.of(Items.COBBLESTONE), new ItemStack(Items.MOSSY_COBBLESTONE), UnmodifiableAspectList.of(Aspects.PLANT, 2, Aspects.MAGIC, 1), ThaumcraftResearches.ALCHEMICAL_MANUFACTURE);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "manufacture_snow"), ItemMatcher.of(Items.SNOW), new ItemStack(Items.ICE), UnmodifiableAspectList.of(Aspects.ORDER, 1, Aspects.COLD, 1), ThaumcraftResearches.ALCHEMICAL_MANUFACTURE);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "entropicprocessing_stone_bricks"), ItemMatcher.of(Items.STONE_BRICKS), new ItemStack(Items.CRACKED_STONE_BRICKS, 1), UnmodifiableAspectList.of(Aspects.ENTROPY, 2), ThaumcraftResearches.ENTROPIC_PROCESSING);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "entropicprocessing_bone"), ItemMatcher.of(Items.BONE), new ItemStack(Items.BONE_MEAL, 4), UnmodifiableAspectList.of(Aspects.ENTROPY, 1), ThaumcraftResearches.ENTROPIC_PROCESSING);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "etherealbloom"), ItemMatcher.of(ThaumcraftItemInstances.SHIMMER_LEAF()), new ItemStack(ThaumcraftItemInstances.ETHEREAL_BLOOM()), UnmodifiableAspectList.of(Aspects.MAGIC, 16, Aspects.PLANT, 16, Aspects.HEAL, 16, Aspects.TAINT, 8), ThaumcraftResearches.ETHEREAL_BLOOM);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "liquiddeath"), ItemMatcher.of(Items.BUCKET), new ItemStack(ThaumcraftItemInstances.DEATH_FLUID_BUCKET()), UnmodifiableAspectList.of(Aspects.DEATH, 32, Aspects.POISON, 32, Aspects.ENTROPY, 32), ThaumcraftResearches.DEATH_LIQUID);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "golemstraw"), ItemMatcher.of(Items.HAY_BLOCK), new ItemStack(ThaumcraftItemInstances.STRAW_GOLEM()), UnmodifiableAspectList.of(Aspects.MAN, 4, Aspects.MOTION, 4, Aspects.SOUL, 4), ThaumcraftResearches.STRAW_GOLEM);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "golemwood"), ItemMatcher.of(ThaumcraftItemInstances.GREATWOOD_LOG()), new ItemStack(ThaumcraftItemInstances.WOOD_GOLEM()), UnmodifiableAspectList.of(Aspects.MAN, 4, Aspects.MOTION, 4, Aspects.SOUL, 4), ThaumcraftResearches.WOOD_GOLEM);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "golemtallow"), ItemMatcher.of(ThaumcraftItemInstances.TALLOW_BLOCK()), new ItemStack(ThaumcraftItemInstances.TALLOW_GOLEM()), UnmodifiableAspectList.of(Aspects.MAN, 8, Aspects.MOTION, 8, Aspects.SOUL, 8), ThaumcraftResearches.TALLOW_GOLEM);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "golemclay"), ItemMatcher.of(Items.BRICKS), new ItemStack(ThaumcraftItemInstances.CLAY_GOLEM()), UnmodifiableAspectList.of(Aspects.MAN, 4, Aspects.MOTION, 4, Aspects.SOUL, 4), ThaumcraftResearches.CLAY_GOLEM);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "golemflesh"), ItemMatcher.of(SUPPLIER_BLOCK_OF_FLESH.get()), new ItemStack(ThaumcraftItemInstances.FLESH_GOLEM()), UnmodifiableAspectList.of(Aspects.MAN, 8, Aspects.MOTION, 8, Aspects.SOUL, 8), ThaumcraftResearches.FLESH_GOLEM);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "golemstone"), ItemMatcher.of(Items.STONE_BRICKS), new ItemStack(ThaumcraftItemInstances.STONE_GOLEM()), UnmodifiableAspectList.of(Aspects.MAN, 4, Aspects.MOTION, 4, Aspects.SOUL, 4), ThaumcraftResearches.STONE_GOLEM);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "golemiron"), ItemMatcher.of(Items.IRON_BLOCK), new ItemStack(ThaumcraftItemInstances.IRON_GOLEM()), UnmodifiableAspectList.of(Aspects.MAN, 4, Aspects.MOTION, 4, Aspects.SOUL, 4), ThaumcraftResearches.IRON_GOLEM);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "golemthaumium"), ItemMatcher.of(ThaumcraftItemInstances.THAUMIUM_BLOCK()), new ItemStack(ThaumcraftItemInstances.THAUMIUM_GOLEM()), UnmodifiableAspectList.of(Aspects.MAN, 8, Aspects.MOTION, 8, Aspects.SOUL, 8), ThaumcraftResearches.THAUMIUM_GOLEM);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "coregather"), ItemMatcher.of(ThaumcraftItemInstances.EMPTY_GOLEM_CORE()), new ItemStack(ThaumcraftItemInstances.GATHER_GOLEM_CORE()), UnmodifiableAspectList.of(Aspects.GREED, 5, Aspects.EARTH, 5), ThaumcraftResearches.GATHER_CORE);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "corefill"), ItemMatcher.of(ThaumcraftItemInstances.EMPTY_GOLEM_CORE()), new ItemStack(ThaumcraftItemInstances.FILL_GOLEM_CORE()), UnmodifiableAspectList.of(Aspects.HUNGER, 5, Aspects.VOID, 5), ThaumcraftResearches.FILL_CORE);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "coreempty"), ItemMatcher.of(ThaumcraftItemInstances.EMPTY_GOLEM_CORE()), new ItemStack(ThaumcraftItemInstances.EMPTY_GOLEM_CORE()), UnmodifiableAspectList.of(Aspects.GREED, 5, Aspects.VOID, 5), ThaumcraftResearches.EMPTY_CORE);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "coreharvest"), ItemMatcher.of(ThaumcraftItemInstances.EMPTY_GOLEM_CORE()), new ItemStack(ThaumcraftItemInstances.HARVEST_GOLEM_CORE()), UnmodifiableAspectList.of(Aspects.HARVEST, 5, Aspects.CROP, 5), ThaumcraftResearches.HARVEST_CORE);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "coreguard"), ItemMatcher.of(ThaumcraftItemInstances.EMPTY_GOLEM_CORE()), new ItemStack(ThaumcraftItemInstances.GUARD_GOLEM_CORE()), UnmodifiableAspectList.of(Aspects.WEAPON, 5, Aspects.TRAP, 5), ThaumcraftResearches.GUARD_CORE);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "corebutcher"), ItemMatcher.of(ThaumcraftItemInstances.GUARD_GOLEM_CORE()), new ItemStack(ThaumcraftItemInstances.BUTCHER_GOLEM_CORE()), UnmodifiableAspectList.of(Aspects.FLESH, 5, Aspects.BEAST, 5), ThaumcraftResearches.BUTCHER_CORE);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "coreliquid"), ItemMatcher.of(ThaumcraftItemInstances.EMPTY_GOLEM_CORE()), new ItemStack(ThaumcraftItemInstances.LIQUID_GOLEM_CORE()), UnmodifiableAspectList.of(Aspects.WATER, 5, Aspects.VOID, 5), ThaumcraftResearches.LIQUID_CORE);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "bathsalts"), ItemMatcher.of(ThaumcraftItemInstances.SALIS_MUNDUS()), new ItemStack(ThaumcraftItemInstances.BATH_SALTS()), UnmodifiableAspectList.of(Aspects.MIND, 6, Aspects.AURA, 6, Aspects.ORDER, 6, Aspects.HEAL, 6), ThaumcraftResearches.BATH_SALTS);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "sanesoap"), ItemMatcher.of(ThaumcraftItemInstances.TALLOW_BLOCK()), new ItemStack(ThaumcraftItemInstances.SANITY_SOAP()), UnmodifiableAspectList.of(Aspects.MIND, 16, Aspects.ELDRITCH, 16, Aspects.ORDER, 16, Aspects.HEAL, 16), ThaumcraftResearches.SANITY_SOAP);
        var taintedBottleStack = ESSENTIA_PHIAL().getDefaultInstance();
        ESSENTIA_PHIAL().setAspect(taintedBottleStack, Aspects.TAINT);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "tainted_bottle"), new StrictItemStackMatcher(taintedBottleStack), new ItemStack(ThaumcraftItemInstances.TAINT_BOTTLE()), UnmodifiableAspectList.of(Aspects.TAINT, 8, Aspects.MAGIC, 8), ThaumcraftResearches.SANITY_SOAP);


        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "nitor"), ItemMatcher.of(Items.GLOWSTONE_DUST), new ItemStack(ThaumcraftItemInstances.NITOR()), UnmodifiableAspectList.of(Aspects.ENERGY, 3, Aspects.FIRE, 3, Aspects.LIGHT, 3), ThaumcraftResearches.NITOR);
        new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "duplication_glowstone_dust"), ItemMatcher.of(Items.GLOWSTONE_DUST), new ItemStack(Items.GLOWSTONE_DUST, 2), UnmodifiableAspectList.of(Aspects.LIGHT, 3, Aspects.SENSES, 1), ThaumcraftResearches.ALCHEMICAL_DUPLICATION);

        generatePureOreRecipe("iron",ORE_PURIFICATION_COST,ThaumcraftResearches.PURE_IRON);
        generatePureOreRecipe("gold",ORE_PURIFICATION_COST,ThaumcraftResearches.PURE_GOLD);
        generatePureOreRecipe("copper",ORE_PURIFICATION_COST,ThaumcraftResearches.PURE_COPPER);
        generatePureOreRecipe("tin",ORE_PURIFICATION_COST,ThaumcraftResearches.PURE_TIN);
        generatePureOreRecipe("silver",ORE_PURIFICATION_COST,ThaumcraftResearches.PURE_SILVER);
        generatePureOreRecipe("lead",ORE_PURIFICATION_COST,ThaumcraftResearches.PURE_LEAD);
        generateTransOreRecipe("iron", UnmodifiableAspectList.of(Aspects.METAL, 2), ThaumcraftResearches.TRANS_IRON);
        generateTransOreRecipe("gold", UnmodifiableAspectList.of(Aspects.METAL, 2, Aspects.GREED, 1), ThaumcraftResearches.TRANS_GOLD);
        generateTransOreRecipe("copper", UnmodifiableAspectList.of(Aspects.METAL, 2, Aspects.EXCHANGE, 1), ThaumcraftResearches.TRANS_COPPER);
        generateTransOreRecipe("tin", UnmodifiableAspectList.of(Aspects.METAL, 2, Aspects.CRYSTAL, 1), ThaumcraftResearches.TRANS_TIN);
        generateTransOreRecipe("silver", UnmodifiableAspectList.of(Aspects.METAL, 2, Aspects.GREED, 1), ThaumcraftResearches.TRANS_SILVER);
        generateTransOreRecipe("lead", UnmodifiableAspectList.of(Aspects.METAL, 2, Aspects.ORDER, 1), ThaumcraftResearches.TRANS_LEAD);
    }

    private static void generateTransOreRecipe(String oreName, AspectList<Aspect> cost, ResearchItem researchItem) {
        var tags = getNuggetTags(oreName);
        var nuggets = itemStackSupplierForTags(tags,3).get();
        if (nuggets != null && !nuggets.isEmpty()) {
            var tagMatcher = TagItemMatcher.of(tags);
            new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "trans_"+ oreName),
                    tagMatcher, nuggets, cost,
                    researchItem);
        }
    }


    private static void generatePureOreRecipe(String oreName,AspectList<Aspect> cost,@Nullable ResearchItem research) {
        var tags = getRawOreTags(oreName);
        var matcher = TagItemMatcher.of(tags);
        var cluster =  tags.stream().filter(CLUSTER_ITEMS::containsKey).findFirst().map(CLUSTER_ITEMS::get).orElse(null);
        if (cluster != null && cluster.get() != null) {
            new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID, "pure_"+oreName),
                    matcher, cluster.get().getDefaultInstance(), cost, research);
        }
    }

    public final @Nullable ResearchItem research;

    public CrucibleRecipe(@NotNull CrucibleRecipeResourceLocation recipeID, @Nullable ResearchItem research) {
        super(recipeID);
        this.research = research;
    }

    public boolean matches(@Nullable LivingEntity entityUsingRecipe,@NotNull AspectList<Aspect> aspectsForRecipe, ItemStack cat) {
        if (!catalystMatches(cat)) return false;
        return aspectRequirementMatches(aspectsForRecipe, cat);
    }

    public boolean aspectRequirementMatches(@NotNull AspectList<Aspect> aspectsForRecipe, ItemStack in) {
        return !getAspectRequirement(in).forEachWithBreak(
                aspectsForRecipe::containsEnough
        );
    }

    //this is for dynamic aspect requirement recipe
    public abstract AspectList<Aspect> getAspectRequirement(ItemStack cat);

    //if dynamic,plz set this
    // to least aspects and vis size of this recipe
    // to ensure fastCrucibleRecipeMatcher works
    public abstract AspectList<Aspect> getAspectRequirementMin();

    public abstract boolean catalystMatches(ItemStack cat);

    public AspectList<Aspect> removeMatchingReturnNew(AspectList<Aspect> toRemoveMatching, ItemStack in) {
        AspectList<Aspect> result = new LinkedHashAspectList<>();
        result.addAll(toRemoveMatching);
        for (var tag : getAspectRequirement(in).keySet()) {
            result.reduceAndRemoveIfNotPositive(tag, getAspectRequirement(in).get(tag));
        }
        return result;
    }

    public void removeMatching(AspectList<Aspect> aspectsToRemove, ItemStack in) {
        for (var tag : getAspectRequirement(in).keySet()) {
            aspectsToRemove.reduceAndRemoveIfNotPositive(tag, getAspectRequirement(in).get(tag));
        }
    }

    public abstract List<ItemStack> getRecipeOutputExample();


    private static final Map<CrucibleRecipeResourceLocation, CrucibleRecipe> CRUCIBLE_RECIPES = new ConcurrentHashMap<>();
    @Unmodifiable
    public static final Map<CrucibleRecipeResourceLocation, CrucibleRecipe> CRUCIBLE_RECIPES_VIEW = Collections.unmodifiableMap(CRUCIBLE_RECIPES);

    //if you want a fake recipe plz override this and do not register.
    @Override
    protected void registerRecipe(CrucibleRecipeResourceLocation recipeID) {
        var got = CRUCIBLE_RECIPES.get(recipeID);
        if (got != null) {
            var exception = new RuntimeException("duplicate recipe ID: " + recipeID + " for " + got + " and " + this);
            if (throwDuplicate) {
                throw exception;
            } else if (logDuplicate) {
                OpenTC4.LOGGER.error(exception);
            }
        }
        CRUCIBLE_RECIPES.put(recipeID, this);
//		crucibleRecipes.add(this);
        FastCrucibleRecipeMatcher.registerRecipe(this);
    }

    @Nullable
    public static CrucibleRecipe findRecipeCanUse(@Nullable LivingEntity living, ItemStack stack, AspectList<Aspect> aspectListCanUse) {
        return FastCrucibleRecipeMatcher.findRecipeCanUse(living, stack, aspectListCanUse);
    }

    public abstract ItemStack getRecipeOutput(ItemStack inStack);
}
