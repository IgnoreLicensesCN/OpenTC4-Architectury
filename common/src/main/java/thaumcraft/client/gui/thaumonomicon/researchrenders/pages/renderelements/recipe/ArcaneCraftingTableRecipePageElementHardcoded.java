package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.api.aspects.aspectlists.CentiVisList;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class ArcaneCraftingTableRecipePageElementHardcoded extends AbstractArcaneCraftingTableRecipePageElement {
    @ImmutableListValue
    private List<DisplayRecipe> recipes = List.of();
    @ImmutableListValue
    private List<CentiVisList<?>> centivisRequired = List.of();

    @Override
    protected List<DisplayRecipe> getRecipesToShow() {
        return recipes;
    }

    public static final ResourceLocation
            TYPE = new ResourceLocation(OpenTC4.MOD_ID, "arcane_crafting_recipe_hardcoded");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    @Override
    public List<CentiVisList<?>> getCentiVisRequired() {
        return centivisRequired;
    }
}
