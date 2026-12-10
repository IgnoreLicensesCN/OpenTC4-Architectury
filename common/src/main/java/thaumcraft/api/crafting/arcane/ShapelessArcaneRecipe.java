package thaumcraft.api.crafting.arcane;

import com.linearity.annotations.JEILikeOnly;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.StrictItemStackMatcher;
import lombok.Getter;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.lib.resourcelocations.AbstractArcaneRecipeResourceLocation;
import thaumcraft.common.tiles.abstracts.IArcaneWorkbenchContainer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

import static com.linearity.opentc4.OpenTC4.logDuplicate;
import static com.linearity.opentc4.OpenTC4.throwDuplicate;
import static com.linearity.opentc4.utils.IndexPicker.pickByTime;

//TODO:Clean
public class ShapelessArcaneRecipe extends AbstractArcaneRecipe {
    private final Function<ItemStack[], ItemStack> resultGenerator;
    private final RecipeItemMatcher[] input;
    private final ItemStack[] inputSampleArr;

    public final CentiVisList<Aspect> aspects;
    @Getter
    public final ResearchItem research;
    private final RecipeItemMatcher outMatcher;

    private final boolean supportsAspectCalculation;
    private final @NotNull List<List<ItemStack>> inputForAspectCalculation;
    private final @NotNull ItemStack outputForAspectCalculation;
    private final @NotNull List<List<Function<ItemStack, ItemStack>>> remainingForAspectCalculation;
    private final @NotNull CentiVisList<Aspect> centiVisListForCalculation;

    //do not set ItemStack.EMPTY matcher here.
    public ShapelessArcaneRecipe(
            AbstractArcaneRecipeResourceLocation id,
            @Nullable ResearchItem research,
            Function<ItemStack[], ItemStack> resultGenerator,
            CentiVisList<Aspect> aspects,
            RecipeItemMatcher[] recipe,
            RecipeItemMatcher outMatcher,
            ItemStack outputForAspectCalculation,
            List<List<ItemStack>> inputForAspectCalculation,
            List<List<Function<ItemStack, ItemStack>>> remainingForAspectCalculation,
            CentiVisList<Aspect> centiVisListForCalculation
    ) {
        super(id);
        this.resultGenerator = resultGenerator;
        this.research = research;
        this.aspects = UnmodifiableCentiVisList.of(aspects);
        this.input = recipe;
        this.inputSampleArr = new ItemStack[input.length];
        this.outMatcher = outMatcher;

        this.supportsAspectCalculation =
                inputForAspectCalculation != null
                        && outputForAspectCalculation != null
                        && remainingForAspectCalculation != null;
        if (!this.supportsAspectCalculation
                && !(inputForAspectCalculation == null
                && outputForAspectCalculation == null
                && remainingForAspectCalculation == null
        )
        ) {
            OpenTC4.LOGGER.warn(
                    """
                            not all aspect calculation elements are null or notnull,
                            this might be a bug or misunderstanding.
                            using researchItem:{}
                            """, research, new Exception()
            );
        }
        this.inputForAspectCalculation = inputForAspectCalculation == null ? List.of() : inputForAspectCalculation;
        this.outputForAspectCalculation = outputForAspectCalculation == null ? ItemStack.EMPTY : outputForAspectCalculation;
        this.remainingForAspectCalculation = remainingForAspectCalculation == null ? List.of() : remainingForAspectCalculation;
        this.centiVisListForCalculation = centiVisListForCalculation == null ? UnmodifiableCentiVisList.EMPTY : centiVisListForCalculation;
    }

    public ShapelessArcaneRecipe(
            AbstractArcaneRecipeResourceLocation id,
            @Nullable ResearchItem research,
            Function<ItemStack[], ItemStack> resultGenerator,
            CentiVisList<Aspect> aspects,
            RecipeItemMatcher[] recipe,
            RecipeItemMatcher outMatcher
    ) {
        this(id, research, resultGenerator, aspects, recipe, outMatcher, null, null, null, null);
    }
    public ShapelessArcaneRecipe(
            AbstractArcaneRecipeResourceLocation id,
            @Nullable ResearchItem research,
            ItemStack result,
            CentiVisList<Aspect> aspects,
            RecipeItemMatcher[] recipe
    ){
        this(id,research,_ignored -> result.copy(),aspects,recipe, new StrictItemStackMatcher(result));
    }

    @Override
    public int getRecipeSize() {
        return input.length;
    }

    @Override
    public ItemStack getRecipeOutputExample() {
        return getOutputSample(getInputSample())[0];
    }

    @Override
    public ItemStack getCraftingResult(IArcaneWorkbenchContainer var1) {
        List<ItemStack> inStacks = new ArrayList<>(9);
        int inCounter = 0;
        for (int x = 0; x < 9; x++) {
            ItemStack slot = var1.getItem(x);
            if (!slot.isEmpty()) {
                inStacks.add(slot);
                inCounter += 1;
            }
        }
        if (input.length != inCounter) {
            return ItemStack.EMPTY;
        }
        boolean[] used = new boolean[inCounter];
        if (matchPermutation(0, inStacks, used)) {
            return resultGenerator.apply(inStacks.toArray(new ItemStack[0]));
        }

        return ItemStack.EMPTY;


//        return output.copy();
    }

    private boolean matchPermutation(int index, List<ItemStack> inStacks, boolean[] used) {
        if (index == input.length) {
            return true; // 全部匹配成功
        }

        for (int i = 0; i < inStacks.size(); i++) {
            if (!used[i] && input[index].opentc4$matches(inStacks.get(i))) {
                used[i] = true;
                if (matchPermutation(index + 1, inStacks, used)) {
                    return true;
                }
                used[i] = false;
            }
        }

        return false;
    }

    @Override
    public boolean matches(IArcaneWorkbenchContainer var1, Level world, LivingEntity entityExecutingRecipe) {
        if (!research.isLivingEntityCompletedResearch(entityExecutingRecipe)) {
            return false;
        }

        return getCraftingResult(var1).isEmpty();

//        ArrayList required = new ArrayList(input);
//
//        for (int x = 0; x < 9; x++)
//        {
//            ItemStack slot = var1.getItem(x);
//
//            if (!slot.isEmpty())
//            {
//                boolean inRecipe = false;
//
//                for (Object o : required) {
//                    boolean match = false;
//
//                    Object next = o;
//
//                    if (next instanceof ItemStack itemStack) {
//                        match = checkItemEquals(itemStack, slot);
//                    } else if (next instanceof List<?> list) {
//                        for (ItemStack item : (List<ItemStack>) list) {
//                            match = match || checkItemEquals(item, slot);
//                        }
//                    }
//
//                    if (match) {
//                        inRecipe = true;
//                        required.remove(next);
//                        break;
//                    }
//                }
//
//                if (!inRecipe)
//                {
//                    return false;
//                }
//            }
//        }

//        return required.isEmpty();
    }

//    private boolean checkItemEquals(ItemStack target, ItemStack input)
//    {
//        if (input == null && target != null || input != null && target == null)
//        {
//            return false;
//        }
//        return (target.getItem() == input.getItem() &&
//        		(!target.hasTagCompound() || ThaumcraftApiHelper.areItemStackTagsEqualForCrafting(input,target)) &&
//        		(ignoresDamage(target)|| target.getDamageValue() == input.getDamageValue()));
//    }

//    /**
//     * Returns the input for this recipe, any mod accessing this value should never
//     * manipulate the values in this array as it will effect the recipe itself.
//     * @return The recipes input vales.
//     */
//    public ArrayList getInput()
//    {
//        return this.input;
//    }

    @Override
    @JEILikeOnly
    public CentiVisList<Aspect> getCentiVisCostExample() {
        return aspects;
    }

    @Override
    public CentiVisList<Aspect> getCentiVisCost(IArcaneWorkbenchContainer inv) {
        return aspects;
    }

    @JEILikeOnly
    public ItemStack[] getInputSample() {
        for (int i = 0; i < input.length; i++) {
            inputSampleArr[i] = pickByTime(input[i].opentc4$getAvailableItemStackSample());
        }
        return inputSampleArr;
    }


    private final ItemStack[] outputSampleArr = new ItemStack[1];

    public ItemStack[] getOutputSample(ItemStack[] inputSample) {
        outputSampleArr[0] = resultGenerator.apply(inputSample);
        return outputSampleArr;
    }

    @Override
    public boolean matchViaOutput(ItemStack res) {
        return outMatcher.opentc4$matches(res);
    }

    @Override
    public boolean supportsAspectCalculation() {
        return supportsAspectCalculation;
    }

    @Override
    public @NotNull List<List<ItemStack>> getAspectCalculationInputs() {
        if (!supportsAspectCalculation) {
            throw new RuntimeException("check supportsAspectCalculation() first!");
        }
        return inputForAspectCalculation;
    }

    @Override
    public @NotNull ItemStack getAspectCalculationOutput() {
        if (!supportsAspectCalculation) {
            throw new RuntimeException("check supportsAspectCalculation() first!");
        }
        return outputForAspectCalculation;
    }

    @Override
    public @NotNull List<List<Function<ItemStack, ItemStack>>> getAspectCalculationRemaining() {
        if (!supportsAspectCalculation) {
            throw new RuntimeException("check supportsAspectCalculation() first!");
        }
        return remainingForAspectCalculation;
    }

    @Override
    public @NotNull AspectList<Aspect> getAspectCalculationAspectsList() {
        if (!supportsAspectCalculation) {
            throw new RuntimeException("check supportsAspectCalculation() first!");
        }
        return UnmodifiableAspectList.EMPTY;
    }

    @Override
    public @NotNull CentiVisList<Aspect> getAspectCalculationCentiVisList() {
        if (!supportsAspectCalculation) {
            throw new RuntimeException("check supportsAspectCalculation() first!");
        }
        return centiVisListForCalculation;
    }


    private static final Map<AbstractArcaneRecipeResourceLocation, ShapelessArcaneRecipe> SHAPELESS_ARCANE_RECIPES = new ConcurrentHashMap<>();
    @Unmodifiable
    public static final Map<AbstractArcaneRecipeResourceLocation, ShapelessArcaneRecipe> SHAPELESS_ARCANE_RECIPES_VIEW = Collections.unmodifiableMap(SHAPELESS_ARCANE_RECIPES);

    @Override
    protected void registerRecipe(AbstractArcaneRecipeResourceLocation recipeID) {
        super.registerRecipe(recipeID);
        var got = SHAPELESS_ARCANE_RECIPES.get(recipeID);
        if (got != null) {
            var exception = new RuntimeException("duplicate recipe ID: " + recipeID + " for " + got + " and " + this);
            if (throwDuplicate) {
                throw exception;
            } else if (logDuplicate) {
                OpenTC4.LOGGER.error(exception);
            }
        }
        SHAPELESS_ARCANE_RECIPES.put(recipeID, this);
    }
}
