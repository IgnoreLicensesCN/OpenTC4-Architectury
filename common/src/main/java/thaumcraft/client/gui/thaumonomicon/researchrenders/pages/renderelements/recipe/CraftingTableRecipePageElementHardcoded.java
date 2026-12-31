package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class CraftingTableRecipePageElementHardcoded extends AbstractCraftingTableRecipePageElement {
    @ImmutableListValue
    private List<DisplayRecipe> recipes = List.of();

    @Override
    protected List<DisplayRecipe> getRecipesToShow() {
        return recipes;
    }

    private static final Component DESC = Component.translatable("recipe.type.workbench");
    @Override
    protected Component getDescriptionComponent() {
        return DESC;
    }

    public static final ResourceLocation
            TYPE = new ResourceLocation(OpenTC4.MOD_ID, "crafting_recipe_hardcoded");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
