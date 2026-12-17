package thaumcraft.api.listeners.aspects.item.basic;

import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.AbstractRecipeResolver;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.RecipeCalculateStage;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.calcstage.RecipeResolveContext;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.calcstage.SimpleCalculateStageImpl;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.resolver.AdditionalAspectDirectApplier;

import java.util.*;

import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectRegistration.ITEMS_WITH_REGISTERED_BASIC_ASPECTS;
import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectRegistration.getCalculatedRegisteredBasicEssentia;

public class ItemBasicAspectCalculator {
    private static final Map<Item, UnmodifiableAspectList<Aspect>> ITEM_BASIC_ASPECTS_CALCULATED = new HashMap<>();
    private static final List<SimplePair<RecipeItemMatcher, UnmodifiableAspectList<Aspect>>> CALCULATED_ASPECT_ADDITIONS = new ArrayList<>();
    public static final List<SimplePair<RecipeItemMatcher, UnmodifiableAspectList<Aspect>>> CALCULATED_ASPECT_ADDITIONS_VIEW = Collections.unmodifiableList(CALCULATED_ASPECT_ADDITIONS);
    public static void registerCalculatedAspectAdditions(RecipeItemMatcher matcher,UnmodifiableAspectList<Aspect>/*allow negative values*/ aspects) {
        CALCULATED_ASPECT_ADDITIONS.add(new SimplePair<>(matcher, aspects));
    }

    private static final RecipeResolveContext.ResolvedAspectAdder adder = (item, aspects) -> {
        for (var entry:CALCULATED_ASPECT_ADDITIONS_VIEW) {
            if (entry.a().opentc4$matches(item.getDefaultInstance())){
                aspects = aspects.addAllAsNewKeepPositive(entry.b());
            }
        }
        var current = ITEM_BASIC_ASPECTS_CALCULATED.getOrDefault(item,UnmodifiableAspectList.EMPTY);
        if (current.isEmpty()) {
            ITEM_BASIC_ASPECTS_CALCULATED.put(item,aspects);
        }
        else if (!aspects.isEmpty()) {
            if (current.visSize() > aspects.visSize()) {
                ITEM_BASIC_ASPECTS_CALCULATED.put(item,aspects);
            }
        }
    };
    private static final RecipeResolveContext.ResolvedAspectGetter getter = item -> {
        var fromRegistered = getCalculatedRegisteredBasicEssentia(item);
        if (!fromRegistered.isEmpty()){
            return fromRegistered;
        }
        return ITEM_BASIC_ASPECTS_CALCULATED.get(item);
    };

    public static final ListenerManager<AbstractRecipeResolver> STONE_CUTTER_RESOLVERS = new ListenerManager<>();
    public static final ListenerManager<AbstractRecipeResolver> VANILLA_CRAFTING_RESOLVER = new ListenerManager<>();
    public static final ListenerManager<AbstractRecipeResolver> VANILLA_SMITHING_RESOLVER = new ListenerManager<>();
    public static final ListenerManager<AbstractRecipeResolver> CRUCIBLE_RESOLVER = new ListenerManager<>();
    public static final ListenerManager<AbstractRecipeResolver> ALL_RESOLVERS = new ListenerManager<>();
    public static final ListenerManager<AbstractRecipeResolver> TRY_DIRECTLY_APPLY_ADDITION = new ListenerManager<>();
    static {
        STONE_CUTTER_RESOLVERS.registerListener(RecipeAspectResolvers.VANILLA_STONE_CUTTER.resolver);
        VANILLA_SMITHING_RESOLVER.registerListener(RecipeAspectResolvers.VANILLA_SMITHING.resolver);
        VANILLA_CRAFTING_RESOLVER.registerListener(RecipeAspectResolvers.VANILLA_CRAFTING.resolver);
        CRUCIBLE_RESOLVER.registerListener(RecipeAspectResolvers.CRUCIBLE_RECIPE.resolver);
        for (var vanillaResolver:RecipeAspectResolvers.values()) {
            ALL_RESOLVERS.registerListener(vanillaResolver.resolver);
        }
        TRY_DIRECTLY_APPLY_ADDITION.registerListener(new AdditionalAspectDirectApplier());
    }
    public static final ListenerManager<RecipeCalculateStage> calculateStages = new ListenerManager<>();

    public static final RecipeCalculateStage STAGE_VANILLA_STONE_CUTTER = new SimpleCalculateStageImpl(
            100, STONE_CUTTER_RESOLVERS
    );
    public static final RecipeCalculateStage STAGE_VANILLA_SMITHING = new SimpleCalculateStageImpl(
            200, VANILLA_SMITHING_RESOLVER
    );

    public static final RecipeCalculateStage STAGE_CRUCIBLE = new SimpleCalculateStageImpl(
            600, CRUCIBLE_RESOLVER
    );
    public static final RecipeCalculateStage STAGE_VANILLA_CRAFTING = new SimpleCalculateStageImpl(
            800, VANILLA_CRAFTING_RESOLVER
    );
    public static final RecipeCalculateStage STAGE_ALL_RESOLVERS = new SimpleCalculateStageImpl(
            1000, ALL_RESOLVERS
    );
    public static final RecipeCalculateStage STAGE_TRY_DIRECTLY_APPLY_ADDITION = new SimpleCalculateStageImpl(
            1500, TRY_DIRECTLY_APPLY_ADDITION
    );
    public static final RecipeCalculateStage STAGE_ALL_RESOLVERS_AGAIN = new SimpleCalculateStageImpl(
            2000, ALL_RESOLVERS
    );

    static {
        calculateStages.registerListener(STAGE_VANILLA_STONE_CUTTER);
        calculateStages.registerListener(STAGE_VANILLA_SMITHING);
        calculateStages.registerListener(STAGE_CRUCIBLE);
        calculateStages.registerListener(STAGE_VANILLA_CRAFTING);
        calculateStages.registerListener(STAGE_ALL_RESOLVERS);
        calculateStages.registerListener(STAGE_TRY_DIRECTLY_APPLY_ADDITION);
        calculateStages.registerListener(STAGE_ALL_RESOLVERS_AGAIN);
    }

    public static final boolean TEST_CALCULATOR_FLAG = false;
    public static void onDatapackReload(){
        ITEM_BASIC_ASPECTS_CALCULATED.clear();
        ItemBasicAspectRegistration.onDatapackReload();
        Set<Item> calculatedNow = new HashSet<>(ITEMS_WITH_REGISTERED_BASIC_ASPECTS);
        var context = new RecipeResolveContext(getter,adder,calculatedNow);
        for (RecipeCalculateStage listener : calculateStages.getListeners()) {
            if (TEST_CALCULATOR_FLAG) {
                System.out.println(listener);
            }
            listener.startStage(context);
            //reload for next stage
            ITEM_BASIC_ASPECTS_CALCULATED.forEach(
                    (item,aspects) -> {
                        if (!aspects.isEmpty()) {
                            calculatedNow.add(item);
                        }
                    }
            );
            context = new RecipeResolveContext(getter,adder,calculatedNow);
        }
    }

    @NotNull("null -> empty")
    static UnmodifiableAspectList<Aspect> getBasicAspectsFromCalculated(@NotNull Item item) {
        return ITEM_BASIC_ASPECTS_CALCULATED.getOrDefault(item,UnmodifiableAspectList.EMPTY);
    }
    public static void init() {

    }
}
