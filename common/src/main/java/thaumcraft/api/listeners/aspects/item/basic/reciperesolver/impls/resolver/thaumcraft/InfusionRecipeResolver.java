package thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.resolver.thaumcraft;

import thaumcraft.api.crafting.infusion.InfusionRecipe;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.IAspectCalculableRecipeResolver;

public class InfusionRecipeResolver extends IAspectCalculableRecipeResolver {

    public InfusionRecipeResolver(int weight) {
        super(weight, InfusionRecipe.INFUSION_RECIPES_VIEW::values,(recipe, aspList) -> {
            var count = recipe.getAspectCalculationOutput().getCount();
            var aspListAdditional = recipe.getAspectCalculationAspectsList();
            for (var pair:aspListAdditional){
                var asp = pair.left();
                var amount = pair.rightInt();
                aspList.addAll(asp,Math.max(1,(int)Math.ceil(Math.sqrt((double) amount /(double) count))));
            }
            return aspList;
        });
    }

    @Override
    public String toString() {
        return "INFUSION";
    }
}
