package thaumcraft.api.crafting.arcane;

import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.StrictItemStackMatcher;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.calculateutils.SameValueList;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.lib.resourcelocations.AbstractArcaneRecipeResourceLocation;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class SimpleShapedArcaneRecipe extends ShapedArcaneRecipe {
    private static final RecipeItemMatcher[] EMPTY = new RecipeItemMatcher[0];
    public SimpleShapedArcaneRecipe(
            AbstractArcaneRecipeResourceLocation id,
            @Nullable ResearchItem research,
            ItemStack result,
            CentiVisList<Aspect> centiVisCost,
            RecipeItemMatcher[][] input,
            int width,
            int height
    ){
        this(id,
                research,result,
                centiVisCost,
                Arrays.stream(input).flatMap(Arrays::stream).toList().toArray(EMPTY),
                width,height);
    }
    public SimpleShapedArcaneRecipe(
            AbstractArcaneRecipeResourceLocation id,
            @Nullable ResearchItem research,
            ItemStack result,
            CentiVisList<Aspect> centiVisCost,
            RecipeItemMatcher[] input,
            int width,
            int height
    ) {
        super(id,
                research,
                _ignored -> result,
                _ignored -> centiVisCost,
                input,
                width,
                height,
                new StrictItemStackMatcher(result),
                result,
                Arrays.stream(input).map(RecipeItemMatcher::opentc4$getAvailableItemStackSample).toList(),
                Arrays.stream(input).map(
                        matcher -> (List<Function<ItemStack,ItemStack>>)
                                new SameValueList<Function<ItemStack,ItemStack>>(matcher.opentc4$getAvailableItemStackSample().size(),matcher::opentc4$getRemainingStack)
                        )
                        .toList(),
                centiVisCost
        );
    }
}
