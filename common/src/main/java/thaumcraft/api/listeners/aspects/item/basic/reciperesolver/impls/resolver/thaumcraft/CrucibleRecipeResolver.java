package thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.resolver.thaumcraft;

import thaumcraft.api.crafting.crucible.CrucibleRecipe;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.IAspectCalculableRecipeResolver;

public class CrucibleRecipeResolver extends IAspectCalculableRecipeResolver {

    public CrucibleRecipeResolver(int weight) {
        super(weight, CrucibleRecipe.CRUCIBLE_RECIPES_VIEW::values,(recipe, result) -> {
            var count = recipe.getAspectCalculationOutput().getCount();
            var aspListAdditional = recipe.getAspectCalculationAspectsList();

            for (var pair:aspListAdditional){
                var asp = pair.left();
                var amount = pair.rightInt();
                result.addAll(asp,Math.max(1,(int)Math.ceil(Math.sqrt((double) amount /(double) count))));
            }
            return result;
        });
    }

    @Override
    public String toString() {
        return "CRUCIBLE";
    }
}
