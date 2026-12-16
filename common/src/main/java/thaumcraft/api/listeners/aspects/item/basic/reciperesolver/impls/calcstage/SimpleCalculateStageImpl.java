package thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.calcstage;

import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.AbstractRecipeResolver;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.RecipeCalculateStage;

import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectCalculator.TEST_CALCULATOR_FLAG;

public class SimpleCalculateStageImpl extends RecipeCalculateStage {

    public final ListenerManager<AbstractRecipeResolver> recipeAspectResolvers;

    public SimpleCalculateStageImpl(
            int weight,
            ListenerManager<AbstractRecipeResolver> recipeAspectResolvers
    ) {
        super(weight);
        this.recipeAspectResolvers = recipeAspectResolvers;
    }

    @Override
    public void startStage(RecipeResolveContext recipeResolveContext) {
        recipeAspectResolvers.getListeners().forEach(AbstractRecipeResolver::reloadRecipes);
        do {
            if (TEST_CALCULATOR_FLAG) {
                System.out.println("=========");
                System.out.println("last turn:" +recipeResolveContext.itemsResolvedLastTurnView);
            }
            recipeAspectResolvers.getListeners().forEach(l -> l.resolveItems(recipeResolveContext));

            if (TEST_CALCULATOR_FLAG) {
                System.out.println("newly resolved:" +recipeResolveContext.itemsNewlyResolvedView);
            }
        } while (recipeResolveContext.prepareForNextRun());
    }

    @Override
    public String toString() {
        return "SimpleCalculateStageImpl{" +
                "recipeAspectResolvers=" + recipeAspectResolvers +
                '}';
    }
}
