package thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.recipewrapper.IAspectCalculableRecipe;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.crafting.crucible.SimpleCrucibleRecipe;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.AbstractRecipeResolver;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.VanillaTypedRecipeResolver;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.calcstage.RecipeResolveContext;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Supplier;

import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectCalculator.TEST_CALCULATOR_FLAG;
import static thaumcraft.api.listeners.aspects.item.basic.reciperesolver.VanillaTypedRecipeResolver.resolveItemsCommon;

public class IAspectCalculableRecipeResolver extends AbstractRecipeResolver {

    public IAspectCalculableRecipeResolver(int weight, Supplier<? extends Collection<? extends IAspectCalculableRecipe>> onReloadRecipesGetter) {
        this(weight, onReloadRecipesGetter, (recipe, aspList) -> aspList);
    }

    public IAspectCalculableRecipeResolver(
            int weight,
            Supplier<? extends Collection<? extends IAspectCalculableRecipe>> onReloadRecipesGetter,
            BiFunction<IAspectCalculableRecipe, AspectList<Aspect>,
            AspectList<Aspect>> resolvedAspectResultModifier) {
        super(weight);
        this.onReloadRecipesGetter = onReloadRecipesGetter;
        this.resolvedAspectResultModifier = resolvedAspectResultModifier;
    }

    //    private final Map<Item, Multimap<CompoundTag, Recipe<?>>> ITEM_WITH_NBT_CRAFTED_FROM_RECIPES = new HashMap<>();
    private final Multimap<Item, IAspectCalculableRecipe> ITEM_CRAFTED_FROM_RECIPES = HashMultimap.create();
    private final Multimap<Item, IAspectCalculableRecipe> ITEM_IN_RECIPES = HashMultimap.create();
    private final Set<IAspectCalculableRecipe> ALL_RECIPES = new HashSet<>();
    private final Supplier<? extends Collection<? extends IAspectCalculableRecipe>> onReloadRecipesGetter;
    private final BiFunction<IAspectCalculableRecipe, AspectList<Aspect>, AspectList<Aspect>> resolvedAspectResultModifier;

    @Override
    public void reloadRecipes() {
//        ITEM_WITH_NBT_CRAFTED_FROM_RECIPES.clear();
        ITEM_CRAFTED_FROM_RECIPES.clear();
        ITEM_IN_RECIPES.clear();
        var got = onReloadRecipesGetter.get();
//        if (TEST_CALCULATOR_FLAG){
//            OpenTC4.LOGGER.warn("{}", got, new Exception());
//        }
        recipeLabel:/*is this a good practice?I--DONT--KNOW!*/
        for (var recipe : got) {
            if (!recipe.supportsAspectCalculation()) {
                continue;
            }
//            if (TEST_CALCULATOR_FLAG){
//                if (recipe instanceof SimpleCrucibleRecipe) {
//                    System.out.println("simple crucible:"+recipe);
//                }
//            }
            ALL_RECIPES.add(recipe);
            try {
                var inputs = recipe.getAspectCalculationInputs();
                var output = recipe.getAspectCalculationOutput();

                for (List<ItemStack> input : inputs) {
                    for (ItemStack stack : input) {
                        if (stack == null || stack.isEmpty()) {
                            continue recipeLabel;//skip to next recipe
                        }
                        ITEM_IN_RECIPES.put(stack.getItem(), recipe);
                        var returnStack = recipe.getAspectCalculationRemaining(stack);
                        if (returnStack.isEmpty()) {
                            continue recipeLabel;
                        }
                        ITEM_IN_RECIPES.put(returnStack.getItem(), recipe);
                    }
                }
                ITEM_CRAFTED_FROM_RECIPES.put(output.getItem(), recipe);
            } catch (Exception e) {
                throw new RuntimeException("error during handling recipe " + recipe, e);
            }
        }
    }

    private static final float CRAFTING_ASPECTS_MULTIPLIER = 0.75F;//azanor's strange idea.

    @Override
    public void resolveItems(RecipeResolveContext context) {
        VanillaTypedRecipeResolver.ResolveProgressAndRecipeAccessor<IAspectCalculableRecipe> accessor =
                new VanillaTypedRecipeResolver.ResolveProgressAndRecipeAccessor<>() {
                    @Override
                    public Collection<IAspectCalculableRecipe> getAllRecipes() {
                        return ALL_RECIPES;
                    }

                    @Override
                    public boolean isItemResolved(Item item) {
                        return context.isItemCalculated(item);
                    }

                    @Override
                    public ItemStack getResultStack(IAspectCalculableRecipe iAspectCalculableRecipe) {
                        return iAspectCalculableRecipe.getAspectCalculationOutput();
                    }

                    @Override
                    public Collection<Item> getItemsResolvedLastTurnView() {
                        return context.itemsResolvedLastTurnView;
                    }

                    @Override
                    public Collection<IAspectCalculableRecipe> getItemsCraftedFromWhatRecipes(Item item) {
                        return ITEM_CRAFTED_FROM_RECIPES.get(item);
                    }

                    @Override
                    public Collection<IAspectCalculableRecipe> getRecipesWhereItemAsIngredient(Item item) {
                        return ITEM_IN_RECIPES.get(item);
                    }

                    @Override
                    public @Nullable UnmodifiableAspectList<Aspect> getAlreadyCalculatedAspectForItem(Item item) {
                        return context.getAlreadyCalculatedAspectForItem(item);
                    }

                    @Override
                    public List<List<ItemStack>> getIngredientItems(IAspectCalculableRecipe iAspectCalculableRecipe) {
                        return iAspectCalculableRecipe.getAspectCalculationInputs();
                    }

                    @Override
                    public ItemStack getRemainingItems(IAspectCalculableRecipe iAspectCalculableRecipe, ItemStack from) {
                        return iAspectCalculableRecipe.getAspectCalculationRemaining(from);
                    }

//            @Override
//            public void addResolvedItem(Item item) {
//                context.addResolvedItem(item);
//            }

                    @Override
                    public void addResolvedAspectForItem(Item item, UnmodifiableAspectList<Aspect> aspects) {
                        context.addResolvedAspectForItem(item, aspects);
                    }

                    @Override
                    public AspectList<Aspect> modifyCalculatedAspect(IAspectCalculableRecipe iAspectCalculableRecipe, AspectList<Aspect> aspectsNotModified) {
                        return resolvedAspectResultModifier.apply(iAspectCalculableRecipe, aspectsNotModified);
                    }
                };
        resolveItemsCommon(
                accessor
//                context.itemsResolvedLastTurnView,
//                RECIPES_RESOLVED,
//                ITEM_CRAFTED_FROM_RECIPES,
//                ITEM_IN_RECIPES,
//                IAspectCalculableRecipe::getAspectCalculationOutput,
//                context::getAlreadyCalculatedAspectForItem,
//                IAspectCalculableRecipe::getAspectCalculationInputs,
//                IAspectCalculableRecipe::getAspectCalculationRemaining,
//                context::addResolvedItem,
//                context::addResolvedAspectForItem,
//                resolvedAspectResultModifier
////                (recipe,aspList) -> aspList.multiplyAndCeil(CRAFTING_ASPECTS_MULTIPLIER)//i dont want this now
        );
    }
}
