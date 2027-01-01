package thaumcraft.common.lib.crafting;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import lombok.Getter;
import net.minecraft.world.item.Item;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.api.research.ThaumcraftResearches;
import thaumcraft.common.items.ThaumcraftItemInstances;
import thaumcraft.common.lib.resourcelocations.AbstractArcaneRecipeResourceLocation;

import java.util.List;

import static com.linearity.opentc4.SomeRecipeItemMatchers.*;

//tried
public class ArcaneSceptreRecipe extends AbstractArcaneWandRecipe {

    @Getter
    private final List<RecipeItemMatcher> inMatchers = List.of(
            EMPTY_MATCHER, WAND_CAP_MATCHER, PRIMAL_CHARM_MATCHER,
            EMPTY_MATCHER, WAND_ROD_MATCHER, WAND_CAP_MATCHER,
            WAND_CAP_MATCHER, EMPTY_MATCHER, EMPTY_MATCHER
    );

    public ArcaneSceptreRecipe() {
        super(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "arcane_sceptre"));
    }

    @Override
    public ResearchItem getResearch() {
        return ThaumcraftResearches.SCEPTRE_CRAFTING;
    }

    @Override
    public int mergeCost(int costOld, int costNew) {
        return (int) ((costOld * costNew * 1.5) / 100);
    }

    @Override
    public Item getItemOfResult() {
        return ThaumcraftItemInstances.SCEPTRE_CASTING();
    }

}
