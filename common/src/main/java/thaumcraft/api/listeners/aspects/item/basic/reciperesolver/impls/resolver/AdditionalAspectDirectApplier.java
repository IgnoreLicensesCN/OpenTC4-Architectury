package thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.resolver;

import net.minecraft.core.registries.BuiltInRegistries;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.AbstractRecipeResolver;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.calcstage.RecipeResolveContext;

import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectCalculator.CALCULATED_ASPECT_ADDITIONS_VIEW;

public class AdditionalAspectDirectApplier extends AbstractRecipeResolver {
    public AdditionalAspectDirectApplier(int weight) {
        super(weight);
    }
    public AdditionalAspectDirectApplier() {
        this(1500);
    }

    @Override
    public void resolveItems(RecipeResolveContext context) {
        if (!context.itemsResolvedLastTurnView.isEmpty()){
            return;
        }
        for (var item: BuiltInRegistries.ITEM){
            var alreadyCalculated = context.getAlreadyCalculatedAspectForItem(item);
            if (alreadyCalculated == null || alreadyCalculated.isEmpty()){
                alreadyCalculated = UnmodifiableAspectList.EMPTY;
                for (var entry:CALCULATED_ASPECT_ADDITIONS_VIEW) {
                    if (entry.a().opentc4$matches(item.getDefaultInstance())){
                        alreadyCalculated = alreadyCalculated.addAllAsNewKeepPositive(entry.b());
                    }
                }
                if (!alreadyCalculated.isEmpty()){
                    context.addResolvedAspectForItem(item, alreadyCalculated);
                }
            }
        }
    }

    @Override
    public void reloadRecipes() {

    }
}
