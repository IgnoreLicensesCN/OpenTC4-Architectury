package thaumcraft.api.crafting.arcane;

import com.linearity.opentc4.OpenTC4;
import com.linearity.annotations.JEILikeOnly;
import com.linearity.opentc4.recipeclean.itemmatch.ItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.TagItemMatcher;
import com.linearity.opentc4.recipeclean.recipewrapper.CanMatchViaOutputSample;
import com.linearity.opentc4.recipeclean.recipewrapper.IAspectCalculableRecipe;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.api.crafting.AbstractResourceLocationIdentifiedRecipe;
import thaumcraft.api.research.ThaumcraftResearches;
import thaumcraft.common.lib.resourcelocations.AbstractArcaneRecipeResourceLocation;
import thaumcraft.common.tiles.abstracts.IArcaneWorkbenchContainer;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static com.linearity.opentc4.OpenTC4.logDuplicate;
import static com.linearity.opentc4.OpenTC4.throwDuplicate;
import static com.linearity.opentc4.SomeRecipeItemMatchers.ESSENTIA_FILTER_MATCHER;
import static com.linearity.opentc4.SomeRecipeItemMatchers.STONE_MATCHER;
import static thaumcraft.common.items.ThaumcraftItemInstances.*;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.getDyeTags;

/**
 * dont store crafting result or anything here,it's a singleton.
 * --IgnoreLicensesCN
 */
public abstract class AbstractArcaneRecipe 
        extends AbstractResourceLocationIdentifiedRecipe<AbstractArcaneRecipe, AbstractArcaneRecipeResourceLocation>
        implements CanMatchViaOutputSample,
        IAspectCalculableRecipe
{
    public AbstractArcaneRecipe(@NotNull AbstractArcaneRecipeResourceLocation recipeID) {
        super(recipeID);
    }


    private static final Map<AbstractArcaneRecipeResourceLocation,AbstractArcaneRecipe> ARCANE_RECIPES = new ConcurrentHashMap<>();
    @Unmodifiable
    public static final Map<AbstractArcaneRecipeResourceLocation,AbstractArcaneRecipe> ARCANE_RECIPES_VIEW = Collections.unmodifiableMap(ARCANE_RECIPES);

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
        registerArcaneRecipes();
    }
    public static void registerArcaneRecipes(){
        ShapedRecipes.registerShapedRecipes();

        new ShapelessArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"glass_mirror"),
                null,
                MIRRORED_GLASS().getDefaultInstance(),
                UnmodifiableCentiVisList.of(Aspects.FIRE, 1000, Aspects.EARTH, 1000),
                new RecipeItemMatcher[] {ItemMatcher.of(QUICKSILVER()),ItemMatcher.of(Items.GLASS_PANE)}
        );
        new ShapelessArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tube_valve"),
                ThaumcraftResearches.TUBES,
                ESSENTIA_TUBE_VALVE().getDefaultInstance(),
                UnmodifiableCentiVisList.of(Aspects.WATER, 500, Aspects.ORDER, 500),
                new RecipeItemMatcher[] {ItemMatcher.of(ESSENTIA_TUBE()),ItemMatcher.of(Items.LEVER)}
        );
        new ShapelessArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tube_filter"),
                ThaumcraftResearches.TUBE_FILTER,
                ESSENTIA_TUBE_FILTER().getDefaultInstance(),
                UnmodifiableCentiVisList.of(Aspects.WATER, 500, Aspects.ORDER, 1600),
                new RecipeItemMatcher[] {ItemMatcher.of(ESSENTIA_TUBE()),ESSENTIA_FILTER_MATCHER}
        );
        new ShapelessArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tube_restrict"),
                ThaumcraftResearches.TUBE_FILTER,
                ESSENTIA_TUBE_RESTRICT().getDefaultInstance(),
                UnmodifiableCentiVisList.of(Aspects.WATER, 500, Aspects.EARTH, 1600),
                new RecipeItemMatcher[] {ItemMatcher.of(ESSENTIA_TUBE()),STONE_MATCHER}
        );
        new ShapelessArcaneRecipe(
                AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,"tube_oneway"),
                ThaumcraftResearches.TUBE_FILTER,
                ESSENTIA_TUBE_ONEWAY().getDefaultInstance(),
                UnmodifiableCentiVisList.of(Aspects.WATER, 500, Aspects.ORDER, 800, Aspects.ENTROPY, 800),
                new RecipeItemMatcher[] {ItemMatcher.of(ESSENTIA_TUBE()), TagItemMatcher.of(getDyeTags("blue"))}
        );
    }

}
