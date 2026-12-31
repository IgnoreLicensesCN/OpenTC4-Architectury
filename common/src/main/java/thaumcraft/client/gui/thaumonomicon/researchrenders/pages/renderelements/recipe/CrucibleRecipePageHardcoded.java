package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.crafting.crucible.CrucibleRecipe;
import thaumcraft.api.crafting.crucible.SimpleCrucibleDuplicationRecipe;
import thaumcraft.api.crafting.crucible.SimpleCrucibleRecipe;
import thaumcraft.common.lib.resourcelocations.CrucibleRecipeResourceLocation;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.AbstractCraftingTableRecipePageElement.DisplayRecipe.SUPPLIER_EMPTY_ARR;

public class CrucibleRecipePageHardcoded extends CrucibleRecipePageElement {

    public static final ResourceLocation
            TYPE = new ResourceLocation(OpenTC4.MOD_ID, "crucible_recipe_hardcoded");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    @ImmutableListValue
    private final List<CrucibleDisplayRecipe> recipes = List.of();


    @Override
    protected @Nullable CrucibleDisplayRecipe currentDisplayRecipe() {
        return recipes.isEmpty() ? null : pickByTime(recipes);
    }
}
