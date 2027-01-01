package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.crucible;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;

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
