package thaumcraft.api.crafting.crucible;

import com.linearity.opentc4.recipeclean.itemmatch.ItemCountMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.lib.resourcelocations.CrucibleRecipeResourceLocation;

import java.util.List;

public class SimpleCrucibleDuplicationRecipe extends CrucibleRecipe {

    public final RecipeItemMatcher catalyst;
    public final AspectList<Aspect> aspectsRequiring;
    private final RecipeItemMatcher outputMatcher;
    private final int outAmount;

    public SimpleCrucibleDuplicationRecipe(
            @NotNull CrucibleRecipeResourceLocation recipeID,
            RecipeItemMatcher catalystMatcher,
            int outAmount,
            AspectList<Aspect> aspectsRequiring,
            @Nullable ResearchItem research
    ) {
        super(recipeID,research);
        this.catalyst = catalystMatcher;
        this.aspectsRequiring = aspectsRequiring;
        this.outAmount = outAmount;
        this.outputMatcher = ItemCountMatcher.of(outAmount,catalystMatcher);
    }

    @Override
    public AspectList<Aspect> getAspectRequirement(ItemStack cat) {
        return aspectsRequiring;
    }

    @Override
    public @NotNull AspectList<Aspect> getAspectRequirementMin() {
        return aspectsRequiring;
    }

    @Override
    public boolean catalystMatches(ItemStack cat) {
        return catalyst.opentc4$matches(cat);
    }

    @Override
    public List<ItemStack> getRecipeOutputExample() {
        return outputMatcher.opentc4$getAvailableItemStackSample();
    }

    @Override
    public ItemStack getRecipeOutput(ItemStack inStack) {
        inStack = inStack.copy();
        inStack.setCount(outAmount);
        return inStack;
    }

    @Override
    public boolean matchViaOutput(ItemStack res) {
        return outputMatcher.opentc4$matches(res);
    }

    @Override
    public String toString() {
        return "SimpleCrucibleDuplicationRecipe{" +
                "catalyst=" + catalyst +
                ", aspectsRequiring=" + aspectsRequiring +
                ", outputMatcher=" + outputMatcher +
                ", outAmount=" + outAmount +
                ", research=" + research +
                ", recipeID=" + recipeID +
                '}';
    }
}
