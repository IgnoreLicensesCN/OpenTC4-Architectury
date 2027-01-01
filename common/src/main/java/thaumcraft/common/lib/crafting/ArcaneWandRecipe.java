package thaumcraft.common.lib.crafting;

import com.google.common.collect.MapMaker;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import lombok.Getter;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.items.ThaumcraftItemInstances;
import thaumcraft.common.lib.resourcelocations.AbstractArcaneRecipeResourceLocation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntBinaryOperator;

import static com.linearity.opentc4.Consts.WandCastingCompoundTagAccessors.WAND_CAP_ACCESSOR;
import static com.linearity.opentc4.Consts.WandCastingCompoundTagAccessors.WAND_ROD_ACCESSOR;
import static com.linearity.opentc4.SomeRecipeItemMatchers.*;

//tried
public class ArcaneWandRecipe extends AbstractArcaneWandRecipe {

    @Getter
    private final List<RecipeItemMatcher> inMatchers = List.of(
            EMPTY_MATCHER, EMPTY_MATCHER, WAND_CAP_MATCHER,
            EMPTY_MATCHER, WAND_ROD_MATCHER, EMPTY_MATCHER,
            WAND_CAP_MATCHER, EMPTY_MATCHER, EMPTY_MATCHER
    );

    public ArcaneWandRecipe() {
        super(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "arcane_wand"));
    }

    @Override
    public Item getItemOfResult() {
        return ThaumcraftItemInstances.WAND_CASTING();
    }
}
