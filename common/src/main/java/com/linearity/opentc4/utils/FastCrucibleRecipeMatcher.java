package com.linearity.opentc4.utils;

import it.unimi.dsi.fastutil.ints.Int2ObjectRBTreeMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap;
import it.unimi.dsi.fastutil.ints.IntComparator;
import it.unimi.dsi.fastutil.ints.IntComparators;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.crafting.crucible.CrucibleRecipe;

import java.util.ArrayList;
import java.util.List;

import static thaumcraft.api.crafting.crucible.CrucibleRecipe.CRUCIBLE_RECIPES_VIEW;

public class FastCrucibleRecipeMatcher {
    //size->visSize->recipe
    private static final IntComparator INTEGER_COMPARATOR = IntComparators.NATURAL_COMPARATOR;
    private static final Int2ObjectSortedMap<Int2ObjectSortedMap<List<CrucibleRecipe>>> recipeMap = new Int2ObjectRBTreeMap<>(INTEGER_COMPARATOR);

    public static void onDatapackReload() {
        recipeMap.clear();
        CRUCIBLE_RECIPES_VIEW.values().forEach(FastCrucibleRecipeMatcher::registerRecipe);
    }

    public static void registerRecipe(CrucibleRecipe recipe) {
        recipeMap.computeIfAbsent(
                        recipe.getAspectRequirementMin().size(),
                        FastCrucibleRecipeMatcher::getMapForMinRequiredAspectAmounts
                )
                .computeIfAbsent(
                        recipe.getAspectRequirementMin().visSize(),
                        FastCrucibleRecipeMatcher::getListForRecipes
                )
                .add(recipe);
    }

    private static Int2ObjectSortedMap<List<CrucibleRecipe>> getMapForMinRequiredAspectAmounts(int minRequiredAspectAmounts) {
        return new Int2ObjectRBTreeMap<>(INTEGER_COMPARATOR);
    }

    private static List<CrucibleRecipe> getListForRecipes(int minVisSize) {
        return new ArrayList<>();
    }

    @Nullable
    public static CrucibleRecipe findRecipeCanUse(@Nullable LivingEntity living, ItemStack stack, AspectList<Aspect> aspectList) {
        final int currentSize = aspectList.size();
        final int currentEssentiaSize = aspectList.visSize();

        var sizeBasedMaps = recipeMap.tailMap(currentSize);

        for (var visSizeBasedMap : sizeBasedMaps.values()) {

            var eligibleVisRecipes = visSizeBasedMap.tailMap(currentEssentiaSize);

            for (var visEntry : eligibleVisRecipes.int2ObjectEntrySet()) {
                List<CrucibleRecipe> recipes = visEntry.getValue();

                for (CrucibleRecipe recipe : recipes) {
                    if ((recipe.research == null
                            || recipe.research.isLivingEntityCompletedResearch(living))
                            && recipe.matches(living,aspectList, stack)
                    ) {
                        return recipe;
                    }
                }
            }
        }
        return null;
    }
}
