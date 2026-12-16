package thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.resolver.thaumcraft;

import thaumcraft.api.crafting.arcane.AbstractArcaneRecipe;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.impls.IAspectCalculableRecipeResolver;

public class ArcaneCraftingRecipeResolver extends IAspectCalculableRecipeResolver {

    public ArcaneCraftingRecipeResolver(int weight) {
        super(weight, AbstractArcaneRecipe.ARCANE_RECIPES_VIEW::values);
    }

    @Override
    public String toString() {
        return "ARCANE_CRAFTING";
    }
}
