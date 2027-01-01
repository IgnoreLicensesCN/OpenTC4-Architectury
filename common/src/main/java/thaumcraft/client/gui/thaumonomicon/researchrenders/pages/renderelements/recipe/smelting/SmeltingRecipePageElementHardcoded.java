package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.smelting;

import com.google.gson.annotations.SerializedName;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class SmeltingRecipePageElementHardcoded extends SmeltingRecipePageElement {

    @ImmutableListValue
    @SerializedName("recipes")
    private List<DisplayRecipe> displayRecipes = List.of();

    @Override
    protected DisplayRecipe getDisplayRecipe() {
        return displayRecipes.isEmpty() ? null : pickByTime(displayRecipes);
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "smelting_recipe_hardcoded");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
