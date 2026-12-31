package thaumcraft.api.crafting.arcane;

import com.linearity.opentc4.OpenTC4;
import com.linearity.annotations.JEILikeOnly;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import lombok.Getter;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.*;
import thaumcraft.api.aspects.aspectlists.*;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.lib.resourcelocations.AbstractArcaneRecipeResourceLocation;
import thaumcraft.common.tiles.abstracts.IArcaneWorkbenchContainer;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

import static com.linearity.opentc4.OpenTC4.logDuplicate;
import static com.linearity.opentc4.OpenTC4.throwDuplicate;
import static com.linearity.opentc4.recipeclean.itemmatch.EmptyMatcher.EMPTY_MATCHER;
import static com.linearity.opentc4.utils.IndexPicker.pickByTime;

public class ShapedArcaneRecipe extends AbstractArcaneRecipe {
    //Added in for future ease of change, but hard coded for now.
    private static final int MAX_CRAFT_GRID_WIDTH = 3;
    private static final int MAX_CRAFT_GRID_HEIGHT = 3;

    //    public ItemStack output = null;
    public final List<RecipeItemMatcher> input;
    private final ItemStack[] sampleArr;
    protected final Function<List<ItemStack>, ItemStack> resultGenerator;
    //    public final AspectList<Aspect>aspects;
    public final Function<List<ItemStack>, CentiVisList<Aspect>> aspectsGenerator;
    @Getter
    public final @Nullable ResearchItem research;
    @Getter
    public final int width;
    @Getter
    public final int height;
    public final RecipeItemMatcher outMatcher;
    private boolean mirrored = true;

    private final boolean supportsAspectCalculation;
    private final @NotNull List<List<ItemStack>> inputForAspectCalculation;
    private final @NotNull ItemStack outputForAspectCalculation;
//    private final @NotNull List<List<Function<ItemStack,ItemStack>>> remainingForAspectCalculation;
    private final @NotNull CentiVisList<Aspect> centiVisListForCalculation;
    //since the original is too messy,i should do some cleaning for this.
    public ShapedArcaneRecipe(
            AbstractArcaneRecipeResourceLocation id,
            @Nullable ResearchItem research,
            Function<List<ItemStack>, ItemStack> resultGenerator,
            AspectList<Aspect> aspects,
            RecipeItemMatcher[] input,
            int width,
            int height,
            RecipeItemMatcher outMatcher
    ) {
        this(id,research, resultGenerator, arr -> CentiVisList.fromAspectVisList(aspects), input, width, height, outMatcher);
    }

    public ShapedArcaneRecipe(
            AbstractArcaneRecipeResourceLocation id,
            @Nullable ResearchItem research,
            Function<List<ItemStack>, ItemStack> resultGenerator,
            CentiVisList<Aspect> aspects,
            RecipeItemMatcher[] input,
            int width,
            int height,
            RecipeItemMatcher outMatcher
    ) {
        this(
                id,
                research,
                resultGenerator,
                arr -> aspects,
                input,
                width,
                height,
                outMatcher
        );
    }

    public ShapedArcaneRecipe(
            AbstractArcaneRecipeResourceLocation id,
            @Nullable ResearchItem research,
            Function<List<ItemStack>, ItemStack> resultGenerator,
            Function<List<ItemStack>, CentiVisList<Aspect>> aspectsGenerator,
            RecipeItemMatcher[] input,
            int width,
            int height,
            RecipeItemMatcher outMatcher
    ){
        this(id,research,resultGenerator,aspectsGenerator,input,width,height,outMatcher,null,null, null);
    }
    public ShapedArcaneRecipe(
            AbstractArcaneRecipeResourceLocation id,
            @Nullable ResearchItem research,
            Function<List<ItemStack>, ItemStack> resultGenerator,
            Function<List<ItemStack>, CentiVisList<Aspect>> aspectsGenerator,
            RecipeItemMatcher[] input,
            int width,
            int height,
            RecipeItemMatcher outMatcher,
            ItemStack outputForAspectCalculation,
            List<List<ItemStack>> inputForAspectCalculation,
            CentiVisList<Aspect> centiVisListForCalculation
    ) {
        super(id);
        if (input.length != width * height) {
            throw new IllegalArgumentException("Invalid recipe shape!");
        }//yeah that's quite easy
        for (RecipeItemMatcher recipe : input) {
            if (recipe == null) {
                throw new IllegalArgumentException("Invalid recipe content!null should be replace with EMPTY_MATCHER!");
            }
        }
        this.resultGenerator = resultGenerator;
        this.research = research;
        this.aspectsGenerator = aspectsGenerator;
//        this.aspects = aspects;
//        StringBuilder shape = new StringBuilder();
        this.input = List.of(input);
        this.sampleArr = new ItemStack[input.length];
        this.width = width;
        this.height = height;
        this.outMatcher = outMatcher;


        this.supportsAspectCalculation =
                inputForAspectCalculation != null
                        && outputForAspectCalculation != null;
//                        && remainingForAspectCalculation != null;
        if (!this.supportsAspectCalculation
                && !(
                        inputForAspectCalculation == null
                && outputForAspectCalculation == null
//                && remainingForAspectCalculation == null
        )
        ){
            OpenTC4.LOGGER.warn(
                    """
                            not all aspect calculation elements are null or notnull,
                            this might be a bug or misunderstanding.
                            using researchItem:{}
                            """,research,new Exception());
        }
        if (inputForAspectCalculation != null && !inputForAspectCalculation.isEmpty()) {
            this.inputForAspectCalculation = inputForAspectCalculation.stream().filter(l -> l != null && !l.isEmpty())
                    .map(l -> l.stream().filter(_l -> _l != null && !_l.isEmpty()).toList())
                    .filter(l -> !l.isEmpty())
                    .toList();
        }else {
            this.inputForAspectCalculation = List.of();
        }
        this.outputForAspectCalculation = outputForAspectCalculation == null?ItemStack.EMPTY:outputForAspectCalculation;
//        this.remainingForAspectCalculation = remainingForAspectCalculation == null?List.of():remainingForAspectCalculation;
        this.centiVisListForCalculation = centiVisListForCalculation == null? UnmodifiableCentiVisList.EMPTY:centiVisListForCalculation;

//        int idx = 0;

//        if (recipe[idx] instanceof Boolean)
//        {
//            mirrored = (Boolean)recipe[idx];
//            if (recipe[idx+1] instanceof Object[])
//            {
//                recipe = (Object[])recipe[idx+1];
//            }
//            else
//            {
//                idx = 1;
//            }
//        }
//
//        if (recipe[idx] instanceof String[])
//        {
//            String[] parts = ((String[])recipe[idx++]);
//
//            for (String s : parts)
//            {
//                width = s.length();
//                shape.append(s);
//            }
//
//            height = parts.length;
//        }
//        else
//        {
//            while (recipe[idx] instanceof String)
//            {
//                String s = (String)recipe[idx++];
//                shape.append(s);
//                width = s.length();
//                height++;
//            }
//        }

//        if (width * height != shape.length())
//        {
//            StringBuilder ret = new StringBuilder("Invalid shaped ore recipe: ");
//            for (Object tmp :  recipe)
//            {
//                ret.append(tmp).append(", ");
//            }
//            ret.append(output);
//            throw new RuntimeException(ret.toString());
//        }
//
//        HashMap<Character, Object> itemMap = new HashMap<>();

//        for (; idx < recipe.length; idx += 2)
//        {
//            Character chr = (Character)recipe[idx];
//            Object in = recipe[idx + 1];
//
//            if (in instanceof ItemStack)
//            {
//                itemMap.put(chr, ((ItemStack)in).copy());
//            }
//            else if (in instanceof Item)
//            {
//                itemMap.put(chr, new ItemStack((Item)in));
//            }
//            else if (in instanceof Block)
//            {
//                itemMap.put(chr, new ItemStack((Block)in, 1, OreDictionary.WILDCARD_VALUE));
//            }
//            else if (in instanceof String)
//            {
//                itemMap.put(chr, OreDictionary.getOres((String)in));
//            }
//            else
//            {
//                StringBuilder ret = new StringBuilder("Invalid shaped ore recipe: ");
//                for (Object tmp :  recipe)
//                {
//                    ret.append(tmp).append(", ");
//                }
//                ret.append(output);
//                throw new RuntimeException(ret.toString());
//            }
//        }

//        input = new Object[width * height];
//        int x = 0;
//        for (char chr : shape.toString().toCharArray())
//        {
//            input[x++] = itemMap.get(chr);
//        }
    }

    @Override
    public ItemStack getCraftingResult(IArcaneWorkbenchContainer var1) {
        if (!matchesItems(var1)) {
            return ItemStack.EMPTY;
        }
        return resultGenerator.apply(var1.getInputItemStacks());
    }

    @Override
    public int getRecipeSize() {
        return input.size();
    }

    @Override
    public ItemStack getRecipeOutputExample() {
        return resultGenerator.apply(List.of(getInputSample()));
    }

    @Override
    public boolean matches(IArcaneWorkbenchContainer inv, Level world, LivingEntity entityExecutingRecipe) {
        if (research == null || research.isLivingEntityCompletedResearch(entityExecutingRecipe)) {
            return false;
        }

        return matchesItems(inv);
    }

    private boolean matchesItems(IArcaneWorkbenchContainer inv) {
        for (int xOffset = 0; xOffset <= MAX_CRAFT_GRID_WIDTH - this.width; xOffset++) {
            for (int yOffset = 0; yOffset <= MAX_CRAFT_GRID_HEIGHT - this.height; ++yOffset) {
                if (checkMatch(inv, xOffset, yOffset, false)) {
                    return !resultGenerator.apply(inv.getInputItemStacks())
                            .isEmpty();
                }

                if (mirrored && checkMatch(inv, xOffset, yOffset, true)) {
                    return !resultGenerator.apply(inv.getInputItemStacks())
                            .isEmpty();
                }
            }
        }
        return false;
    }


    //so i've thrown item check job to RecipeItemMatcher.
    protected boolean checkMatch(IArcaneWorkbenchContainer inv, int startX, int startY, boolean mirror) {
        for (int x = 0; x < MAX_CRAFT_GRID_WIDTH; x++) {
            for (int y = 0; y < MAX_CRAFT_GRID_HEIGHT; y++) {
                int subX = x - startX;
                int subY = y - startY;
                RecipeItemMatcher target = EMPTY_MATCHER;

                if (subX >= 0 && subY >= 0 && subX < this.width && subY < this.height) {
                    if (mirror) {
                        target = input.get(this.width - subX - 1 + subY * this.width);
                    } else {
                        target = input.get(subX + subY * this.width);
                    }
                }

                ItemStack slot = inv.getStackInRowAndColumn(x,y);

                if (!target.opentc4$matches(slot)) {
                    return false;
                }
            }
        }

        return true;
    }

    public ShapedArcaneRecipe setMirrored(boolean mirror) {
        mirrored = mirror;
        return this;
    }

//    /**
//     * Returns the input for this recipe, any mod accessing this value should never
//     * manipulate the values in this array as it will effect the recipe itself.
//     *
//     * @return The recipes input vales.
//     */
//    public List<RecipeItemMatcher> getInput() {
//        return this.input;
//    }

    @Override
    public CentiVisList<Aspect> getCentiVisCostExample() {
        return aspectsGenerator.apply(null);
    }

    @Override
    public CentiVisList<Aspect> getCentiVisCost(IArcaneWorkbenchContainer inv) {
        return aspectsGenerator.apply(inv.getInputItemStacks());
    }

    @JEILikeOnly
    public ItemStack[] getInputSample() {
        for (int i = 0; i < input.size(); i++) {
            sampleArr[i] = pickByTime(input.get(i).opentc4$getAvailableItemStackSample());
        }
        return sampleArr;
    }

    private final ItemStack[] resultStore = new ItemStack[1];

//    @Override
//    public ItemStack[] getOutputSample(ItemStack[] inputSample) {
//        resultStore[0] = resultGenerator.apply(Arrays.asList(inputSample));
//        return resultStore;
//    }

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
        if (!supportsAspectCalculation){
            throw new RuntimeException("check supportsAspectCalculation() first!");
        }
        return inputForAspectCalculation;
    }

    @Override
    public @NotNull ItemStack getAspectCalculationOutput() {
        if (!supportsAspectCalculation){
            throw new RuntimeException("check supportsAspectCalculation() first!");
        }
        return outputForAspectCalculation;
    }

    @Override
    public @NotNull ItemStack getAspectCalculationRemaining(ItemStack from) {
        if (!supportsAspectCalculation){
            throw new RuntimeException("check supportsAspectCalculation() first!");
        }
        var i = from.getItem().getCraftingRemainingItem();
        return i == null ? ItemStack.EMPTY : i.getDefaultInstance();
    }

    @Override
    public @NotNull AspectList<Aspect> getAspectCalculationAspectsList() {
        if (!supportsAspectCalculation){
            throw new RuntimeException("check supportsAspectCalculation() first!");
        }
        return UnmodifiableAspectList.EMPTY;
    }

    @Override
    public @NotNull CentiVisList<Aspect> getAspectCalculationCentiVisList() {
        if (!supportsAspectCalculation){
            throw new RuntimeException("check supportsAspectCalculation() first!");
        }
        return centiVisListForCalculation;
    }

    private static final Map<AbstractArcaneRecipeResourceLocation,ShapedArcaneRecipe> SHAPED_ARCANE_RECIPES = new ConcurrentHashMap<>();
    @Unmodifiable
    public static final Map<AbstractArcaneRecipeResourceLocation,ShapedArcaneRecipe> SHAPED_ARCANE_RECIPES_VIEW = Collections.unmodifiableMap(SHAPED_ARCANE_RECIPES);
    @Override
    protected void registerRecipe(AbstractArcaneRecipeResourceLocation recipeID) {
        super.registerRecipe(recipeID);
        var got = SHAPED_ARCANE_RECIPES.get(recipeID);
        if (got != null) {
            var exception = new RuntimeException("duplicate recipe ID: " + recipeID + " for " + got + " and " + this);
            if (throwDuplicate){
                throw exception;
            }else if (logDuplicate){
                OpenTC4.LOGGER.error(exception);
            }
        }
        SHAPED_ARCANE_RECIPES.put(recipeID, this);
    }
}
