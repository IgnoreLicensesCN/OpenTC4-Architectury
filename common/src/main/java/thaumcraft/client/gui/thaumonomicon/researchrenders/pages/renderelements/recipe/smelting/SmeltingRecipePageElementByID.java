package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.smelting;

import com.google.gson.annotations.SerializedName;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeType;

import java.util.ArrayList;
import java.util.List;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class SmeltingRecipePageElementByID extends SmeltingRecipePageElement {

    @ImmutableListValue
    @SerializedName("recipes")
    private List<ResourceLocation> recipeResourceLocations = List.of();
    @NoJsonSerialization
    private List<DisplayRecipe> displayRecipes = null;

    protected List<DisplayRecipe> initAndGetDisplayRecipes() {
        if (displayRecipes == null) {
            var mc = Minecraft.getInstance();
            ClientLevel level = mc.level;
            if (level == null) {
                return List.of();
            }
            displayRecipes = new ArrayList<>();
            var result = level.getRecipeManager()
                    .getAllRecipesFor(RecipeType.SMELTING)
                    .stream()
                    .filter(r -> recipeResourceLocations.contains(r.getId()))
                    .map(
                            r -> {
                                var ingredients = r.getIngredients();


                                var s = r.getResultItem(Minecraft.getInstance().level.registryAccess());
                                return new DisplayRecipe(
                                        () -> pickByTime(pickByTime(ingredients).getItems()),
                                        () -> s
                                );
                            }
                    ).toList();
            displayRecipes.addAll(result);
        }
        return displayRecipes;
    }

    @Override
    protected DisplayRecipe getDisplayRecipe() {
        return pickByTime(initAndGetDisplayRecipes());
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "smelting_recipe_by_id");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
