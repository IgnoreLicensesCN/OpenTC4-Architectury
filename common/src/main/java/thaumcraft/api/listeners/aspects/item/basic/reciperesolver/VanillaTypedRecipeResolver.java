package thaumcraft.api.listeners.aspects.item.basic.reciperesolver;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Container;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.HashAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectView;
import thaumcraft.api.crafting.crucible.SimpleCrucibleRecipe;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.calcstage.RecipeResolveContext;

import java.util.*;
import java.util.function.Function;

import static com.linearity.opentc4.OpenTC4.platformUtils;
import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectCalculator.TEST_CALCULATOR_FLAG;

public abstract class VanillaTypedRecipeResolver<T extends Recipe<C>, C extends Container> extends AbstractRecipeResolver {
    private final RecipeType<T> recipeType;

    public VanillaTypedRecipeResolver(int weight, RecipeType<T> type) {
        super(weight);
        this.recipeType = type;
    }

    @Override
    public void resolveItems(RecipeResolveContext context) {
        var registryAccess = platformUtils.getServer().registryAccess();

        ResolveProgressAndRecipeAccessor<Recipe<C>> accessor = new ResolveProgressAndRecipeAccessor<>() {

            @Override
            public Collection<Recipe<C>> getAllRecipes() {
                return ALL_RECIPES;
            }

            @Override
            public boolean isItemResolved(Item item) {
                return context.isItemCalculated(item);
            }

            @Override
            public ItemStack getResultStack(Recipe<C> recipe) {
                return recipe.getResultItem(registryAccess);
            }

            @Override
            public Collection<Item> getItemsResolvedLastTurnView() {
                return context.itemsResolvedLastTurnView;
            }

            @Override
            public Collection<Recipe<C>> getItemsCraftedFromWhatRecipes(Item item) {
                return ITEM_CRAFTED_FROM_WHAT_RECIPES.get(item);
            }

            @Override
            public Collection<Recipe<C>> getRecipesWhereItemAsIngredient(Item item) {
                return ITEM_IN_WHAT_RECIPES_AS_INGREDIENT.get(item);
            }

            @Override
            public @Nullable UnmodifiableAspectList<Aspect> getAlreadyCalculatedAspectForItem(Item item) {
                return context.getAlreadyCalculatedAspectForItem(item);
            }

            @Override
            public List<List<ItemStack>> getIngredientItems(Recipe<C> recipe) {
                return recipe.getIngredients().stream()
                        .map(ingredient -> Arrays.asList(ingredient.getItems()))
                        .toList();
            }

            @Override
            public ItemStack getRemainingItems(Recipe<C> recipe, ItemStack from) {
                var i = from.getItem().getCraftingRemainingItem();
                return i == null ? ItemStack.EMPTY : i.getDefaultInstance();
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
            public AspectList<Aspect> modifyCalculatedAspect(Recipe<C> recipe, AspectList<Aspect> aspectsNotModified) {
                return aspectsNotModified;
            }
        };
        resolveItemsCommon(
                accessor
        );
    }


    private final Map<Item, Multimap<CompoundTag, Recipe<C>>> ITEM_WITH_NBT_CRAFTED_FROM_RECIPES = new HashMap<>();
    private final Multimap<Item, Recipe<C>> ITEM_CRAFTED_FROM_WHAT_RECIPES = HashMultimap.create();
    private final Multimap<Item, Recipe<C>> ITEM_IN_WHAT_RECIPES_AS_INGREDIENT = HashMultimap.create();
    private final Set<Recipe<C>> ALL_RECIPES = new HashSet<>();

    @Override
    public void reloadRecipes() {
        ITEM_CRAFTED_FROM_WHAT_RECIPES.clear();
        ITEM_WITH_NBT_CRAFTED_FROM_RECIPES.clear();
        ITEM_IN_WHAT_RECIPES_AS_INGREDIENT.clear();
        ALL_RECIPES.clear();
        var server = platformUtils.getServer();
        var registryAccess = server.registryAccess();

        server
                .getRecipeManager()
                .getAllRecipesFor(recipeType)
                .forEach(recipe -> {
                            if (anyRecipeIntputSameAsOutput(recipe, registryAccess)) {
                                return;
                            }
                            ALL_RECIPES.add(recipe);
                            var stack = recipe.getResultItem(registryAccess);
                            if (stack.hasTag()) {
                                ITEM_WITH_NBT_CRAFTED_FROM_RECIPES.computeIfAbsent(stack.getItem(), i -> HashMultimap.create())
                                        .put(stack.getTag(), recipe);
                            } else {
                                ITEM_CRAFTED_FROM_WHAT_RECIPES.put(stack.getItem(), recipe);
                                for (var ingredient : recipe.getIngredients()) {
                                    for (var ingredientStack : ingredient.getItems()) {
                                        ITEM_IN_WHAT_RECIPES_AS_INGREDIENT.put(ingredientStack.getItem(), recipe);
                                    }
                                }
                            }
                        }
                );
    }

    public static <T extends Recipe<C>, C extends Container> boolean anyRecipeIntputSameAsOutput(T recipe, RegistryAccess.Frozen registryAccess) {
        for (var ingredient : recipe.getIngredients()) {
            for (var ingredientStack : ingredient.getItems()) {
                if (ingredientStack.getItem() == recipe.getResultItem(registryAccess).getItem()) {
                    return true;
                }
            }
        }
        return false;
    }

    public interface ResolveProgressAndRecipeAccessor<Recipe> {
        boolean isItemResolved(Item item);

        ItemStack getResultStack(Recipe recipe);

        Collection<Item> getItemsResolvedLastTurnView();

        Collection<Recipe> getAllRecipes();

        Collection<Recipe> getItemsCraftedFromWhatRecipes(Item item);

        Collection<Recipe> getRecipesWhereItemAsIngredient(Item item);

        @Nullable UnmodifiableAspectList<Aspect> getAlreadyCalculatedAspectForItem(Item item);

        //first index:slot,second index:possible itemstack
        List<List<ItemStack>> getIngredientItems(Recipe recipe);

        /* only call get(i) get(j) */
        //should have same structure as above,like arr[A][B] and arr[A][B]
        //at least,we will access them.When accessing please give the correct value
        ItemStack getRemainingItems(Recipe recipe, ItemStack from);

        //        void addResolvedItem(Item item);
        void addResolvedAspectForItem(Item item, UnmodifiableAspectList<Aspect> aspects);

        //you may want to scale 0.75 here?
        AspectList<Aspect> modifyCalculatedAspect(Recipe recipe, AspectList<Aspect> aspectsNotModified);
    }

    public static ItemStack getRemainingCommon(ItemStack from) {
        var i = from.getItem().getCraftingRemainingItem();
        return i == null ? ItemStack.EMPTY : i.getDefaultInstance();
    }

    public static <Recipe> void resolveItemsCommon(
            ResolveProgressAndRecipeAccessor<Recipe> resolveProgressAndRecipeAccessor
    ) {
        //only newly-introduced(newly solved last turn,or what defined before first turn) items
        // can lead us to new recipes that we can resolve for this turn,
        //and those are all we may solve in this turn
//        var resolvedLastTurn = resolveProgressAndRecipeAccessor.getItemsResolvedLastTurnView();

        var recipesToConsider = resolveProgressAndRecipeAccessor.getAllRecipes();
        List<Recipe> recipesToRemove = new ArrayList<>(recipesToConsider.size());
        for (var recipe : resolveProgressAndRecipeAccessor.getAllRecipes()) {
            var resultStack = resolveProgressAndRecipeAccessor.getResultStack(recipe);//recipe.getResultItem(registryAccess);
            if (resultStack.isEmpty() || resolveProgressAndRecipeAccessor.isItemResolved(resultStack.getItem())) {
                if (TEST_CALCULATOR_FLAG){
                    if (recipe instanceof SimpleCrucibleRecipe) {
                        System.out.println(recipe);
                    }
                }
                recipesToRemove.add(recipe);
                continue;
            }

            AspectList<Aspect> ingredientAspects = new HashAspectList<>();
            AspectList<Aspect> remainingItemAspects = new HashAspectList<>();
            var ingredientItems = resolveProgressAndRecipeAccessor.getIngredientItems(recipe);//ingredientItemsGetter.apply(recipe);
//                var remainingItemList = resolveProgressAndRecipeAccessor.getRemainingItems(recipe);//ingredientRemainingItemsGetter.apply(recipe);

            if (!addCalculatedAspects(
                    resolveProgressAndRecipeAccessor::getAlreadyCalculatedAspectForItem,
                    ingredientItems,
                    VanillaTypedRecipeResolver::getRemainingCommon,
                    remainingItemAspects,
                    ingredientAspects
            )
            ) {
                if (TEST_CALCULATOR_FLAG){
                    if (recipe instanceof SimpleCrucibleRecipe) {
                        System.out.println(recipe);
                    }
                }
                continue;
            }

            remainingItemAspects.forEach(ingredientAspects::reduceAndRemoveIfNotPositive);
//                        resolvedItemAdder.accept(item);
            ingredientAspects.divideAndCeil(resultStack.getCount());
            ingredientAspects = resolveProgressAndRecipeAccessor.modifyCalculatedAspect(recipe, ingredientAspects);//resolvedAspectsModifier.apply(recipe,ingredientAspects);
            ingredientAspects.removeIfNotPositive();
//                resolveProgressAndRecipeAccessor.addResolvedItem(item);

            resolveProgressAndRecipeAccessor.addResolvedAspectForItem(resultStack.getItem(), UnmodifiableAspectList.of(ingredientAspects));
//                recipesToRemove.add(recipe);
        }
        recipesToConsider.removeAll(recipesToRemove);
    }

    private static boolean addCalculatedAspects(
            Function<Item, @Nullable UnmodifiableAspectList<Aspect>> alreadyCalculatedAspectGetter,
            List<List<ItemStack>> ingredientItems,
            Function<ItemStack, ItemStack> remaining,
            AspectList<Aspect> remainingItemAspects,
            /*will fill in*/ AspectList<Aspect> ingredientAspectsSum
    ) {
        for (List<ItemStack> possibleItems : ingredientItems) {
            if (possibleItems == null || possibleItems.isEmpty()) {
                continue;
            }
            AspectList<Aspect> minimizedButNotEmpty = getMinimizedAspectsForItems(
                    alreadyCalculatedAspectGetter,
                    possibleItems,
                    remaining,
                    remainingItemAspects
            );
            if (minimizedButNotEmpty == null || minimizedButNotEmpty.isEmpty()) {
                return false;
            }
            ingredientAspectsSum.addAll(minimizedButNotEmpty);
        }
        return true;
    }

    private static @Nullable("if cant find") AspectList<Aspect> getMinimizedAspectsForItems(
            Function<Item, @Nullable UnmodifiableAspectList<Aspect>> alreadyCalculatedAspectGetter,
            List<ItemStack> possibleItems,
            Function<ItemStack, ItemStack> remaining,
            /*will be filled in*/ AspectList<Aspect> remainingItemAspects
    ) {
        @Unmodifiable AspectList<Aspect> minimizedButNotEmpty = UnmodifiableAspectList.EMPTY;
        for (ItemStack possibleStack : possibleItems) {
            if (possibleStack == null || possibleStack.isEmpty()) {
                continue;
            }
            var remainingItem = remaining.apply(possibleStack);
            var count = possibleStack.getCount();

            if (remainingItem != null && !remainingItem.isEmpty()) {
                var aspectRemaining = alreadyCalculatedAspectGetter.apply(possibleStack.getItem());
                if (aspectRemaining == null) {
                    return null;
                }
                remainingItemAspects.addAll(aspectRemaining.multiplyAsNew(remainingItem.getCount()));
            }

            var alreadyCalculated = alreadyCalculatedAspectGetter.apply(possibleStack.getItem());
            if (alreadyCalculated == null) {
                return null;
            }

            alreadyCalculated = alreadyCalculated.multiplyAsNew(count);
            if (!alreadyCalculated.isEmpty()) {
                if (minimizedButNotEmpty.isEmpty()) {
                    minimizedButNotEmpty = alreadyCalculated;
                } else if (minimizedButNotEmpty.visSize() > alreadyCalculated.visSize()
                        || (minimizedButNotEmpty.visSize() == alreadyCalculated.visSize()
                        && minimizedButNotEmpty.size() < /*on demand*/ alreadyCalculated.size()
                )
                ) {
                    minimizedButNotEmpty = alreadyCalculated;
                }
            }
            boolean[] notEnoughAspects = {false};
            if (!remainingItemAspects.isEmpty()) {
                AspectList<Aspect> cached = getAspectsReducedRemaining(
                        remainingItemAspects,
                        minimizedButNotEmpty,
                        notEnoughAspects
                );
                if (notEnoughAspects[0]) {
                    return null;
                }
                minimizedButNotEmpty = new UnmodifiableAspectView<>(cached);
            }
        }
        return minimizedButNotEmpty;
    }

    private static @NotNull AspectList<Aspect> getAspectsReducedRemaining(
            AspectList<Aspect> remainingItemAspects,
            AspectList<Aspect> minimizedButNotEmpty,
            boolean[] notEnoughAspects
    ) {
        AspectList<Aspect> cached = new HashAspectList<>();
        for (var pair:remainingItemAspects){
            var remainingAspect = pair.left();
            var remaining = pair.right();

            int owned = minimizedButNotEmpty.get(remainingAspect);
            if (owned < remaining) {
                notEnoughAspects[0] = true;
                continue;
            }
            cached.put(remainingAspect, owned - remaining);
        }
        for (var pair : minimizedButNotEmpty) {
            var owned = pair.left();
            var ownedAmount = pair.rightInt();
            if (!cached.containsKey(owned)) {
                cached.put(owned, ownedAmount);
            }
        }
        return cached;
    }

    private static <Recipe> boolean checkResultCalculated(
            Function<Item, @Nullable UnmodifiableAspectList<Aspect>> alreadyCalculatedAspectGetter,
            Recipe recipe,
            ItemStack resultStack,
            List<Recipe> recipesToRemove
    ) {
        //context.getAlreadyCalculatedAspectForItem(resultStack.getItem()) != null
        return alreadyCalculatedAspectGetter.apply(resultStack.getItem()) != null;
    }
}
