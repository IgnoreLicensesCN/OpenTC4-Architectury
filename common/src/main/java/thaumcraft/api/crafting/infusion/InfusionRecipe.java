package thaumcraft.api.crafting.infusion;

import com.linearity.opentc4.OpenTC4;
import com.linearity.annotations.JEILikeOnly;
import com.linearity.annotations.UtilityLikeAbstraction;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.recipeclean.recipewrapper.CanMatchViaOutputSample;
import com.linearity.opentc4.recipeclean.recipewrapper.IAspectCalculableRecipe;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.crafting.AbstractResourceLocationIdentifiedRecipe;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.ThaumcraftSounds;
import thaumcraft.common.lib.resourcelocations.InfusionRecipeResourceLocation;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static com.linearity.opentc4.OpenTC4.logDuplicate;
import static com.linearity.opentc4.OpenTC4.throwDuplicate;
import static com.linearity.opentc4.utils.IndexPicker.pickByTime;
import static thaumcraft.api.research.ThaumcraftResearches.ELEMENTAL_SWORD;
import static thaumcraft.common.items.ThaumcraftItemInstances.ELEMENTAL_SWORD;
import static thaumcraft.common.items.ThaumcraftItemInstances.THAUMIUM_SWORD;

/**
 * <p>i have to say sometimes it's a fool idea to write like this.(inspired by nodalDynamics)</p>
 * <p>
 * if two infusion(i mean matrix in world) with same recipe instance(this is a singleton for each recipe).the last recipe Output will override those before!
 * </p>
 * <p>
 *     so there's something
 *     did:store real output into infusion matrix.
 * </p>
 * <p>
 *     --IgnoreLicensesCN
 * </p>
 * **/
public abstract class InfusionRecipe extends AbstractResourceLocationIdentifiedRecipe<InfusionRecipe, InfusionRecipeResourceLocation>
		implements
		CanMatchViaOutputSample,
		IAspectCalculableRecipe
{
	public InfusionRecipe(@NotNull InfusionRecipeResourceLocation recipeID) {
		super(recipeID);
	}


	/**
	 * Used to check if a recipe matches current crafting inventory
	 *
	 * @param entityExecutingRecipe crafting it
	 */
	public abstract boolean matches(List<ItemStack> input, ItemStack central, Level world, LivingEntity entityExecutingRecipe, BlockPos probablyInfusionMatrixPos);

	private static final ThreadLocal<List<ItemStack>> MATCHING_RECIPE_CONTAINER = ThreadLocal.withInitial(() -> new ArrayList<>(4));
	@UtilityLikeAbstraction(reason = "lazy writing")
	public static boolean simpleMatch(
			List<ItemStack> input,
			ItemStack central,
			LivingEntity entityExecutingRecipe,
			@Nullable ResearchItem research,
			@Unmodifiable List<RecipeItemMatcher> componentMatchers,
			@Nullable RecipeItemMatcher centralMatcher
	) {
		//infusionEnchantment check XP here
		if (research != null && !research.isLivingEntityCompletedResearch(entityExecutingRecipe)) {
			return false;
		}

		if (input.size() != componentMatchers.size()) {
			return false;
		}

		if (centralMatcher != null && !centralMatcher.opentc4$matches(central)) {
			return false;
		}

		List<ItemStack> stacksToMatch = MATCHING_RECIPE_CONTAINER.get();
		stacksToMatch.clear();
		stacksToMatch.addAll(input);

		ItemStack i2;
		for (RecipeItemMatcher matcher:componentMatchers) {
			boolean matcherMatched=false;
			for (int a=0;a<stacksToMatch.size();a++) {
				i2 = stacksToMatch.get(a).copy();
				if (matcher.opentc4$matches(i2)) {
					stacksToMatch.remove(a);
					matcherMatched=true;
					break;
				}
			}
			if (!matcherMatched) {
				return false;
			}
		}
		return stacksToMatch.isEmpty();
	}

	@JEILikeOnly
    public ItemStack getExampleRecipeOutput() {
		return getRecipeOutput(pickByTime(this.getExampleRecipeInput()));
    }
	@JEILikeOnly
    public AspectList<Aspect> getAspectsExample() {
		return getAspects(pickByTime(this.getExampleRecipeInput()));
    }
	@JEILikeOnly
    public int getInstabilityExample() {
		return getInstability(pickByTime(this.getExampleRecipeInput()));
    }
    
    public abstract ResearchItem getResearch();
    
	public abstract List<ItemStack> getExampleRecipeInput();

	public abstract ItemStack getRecipeOutput(ItemStack input);
    public abstract AspectList<Aspect> getAspects(ItemStack input);
    public abstract int getInstability(ItemStack input);


	public void onInfusionStart(Level atLevel, BlockPos matrixPos, @Nullable String playerNameActivatedInfusion, ItemStack centralStack) {
		//infusion enchanting cost XP here(check when calling #match)
		atLevel.playSound(null,matrixPos, ThaumcraftSounds.CRAFT_START, SoundSource.BLOCKS, 0.5F, 1.0F);
	}
	public void onInfusionEnd(Level atLevel, BlockPos matrixPos,@Nullable String playerNameActivatedInfusion, ItemStack centralStack) {

	}

	private static final Map<InfusionRecipeResourceLocation,InfusionRecipe> INFUSION_RECIPES = new ConcurrentHashMap<>();
	@Unmodifiable
	public static final Map<InfusionRecipeResourceLocation,InfusionRecipe> INFUSION_RECIPES_VIEW = Collections.unmodifiableMap(INFUSION_RECIPES);
	@Override
	protected void registerRecipe(InfusionRecipeResourceLocation recipeID) {
		var got = INFUSION_RECIPES.get(recipeID);
		if (got != null) {
			var exception = new RuntimeException("duplicate recipe ID: " + recipeID + " for " + got + " and " + this);
			if (throwDuplicate){
				throw exception;
			}else if (logDuplicate){
				OpenTC4.LOGGER.error(exception);
			}
		}
		INFUSION_RECIPES.put(recipeID, this);
	}

	public abstract List<ItemStack> getRemainingStacks(List<ItemStack> inputsNotCenter);

	public abstract ResourceLocation type();



	public static final Map<ResourceLocation, Codec<? extends InfusionRecipe>> INFUSION_RECIPES_CODECS = new HashMap<>();
	public static final ResourceLocation SIMPLE_INFUSION_RECIPE = new ResourceLocation(OpenTC4.MOD_ID,"simple_infusion_recipe");
	public static final ResourceLocation SIMPLE_ENCHANTMENT_INFUSION_RECIPE = new ResourceLocation(OpenTC4.MOD_ID,"simple_enchantment_infusion_recipe");
	public static final Codec<InfusionRecipe> DISPATCH_CODEC = ResourceLocation.CODEC.dispatch(
			InfusionRecipe::type,
			INFUSION_RECIPES_CODECS::get
	);

	public static void init(){
        INFUSION_RECIPES_CODECS.put(SIMPLE_INFUSION_RECIPE, SimpleInfusionRecipe.CODEC);
        INFUSION_RECIPES_CODECS.put(SIMPLE_ENCHANTMENT_INFUSION_RECIPE, SimpleInfusionEnchantmentRecipe.CODEC);
    }
	public static void onDatapackReload(){
		InfusionRecipes.onDatapackReload();
	}
}
