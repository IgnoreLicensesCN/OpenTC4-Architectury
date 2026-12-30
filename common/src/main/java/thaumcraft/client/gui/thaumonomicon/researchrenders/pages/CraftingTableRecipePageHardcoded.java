package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

public class CraftingTableRecipePageHardcoded extends AbstractCraftingTableRecipePage{
    @ImmutableListValue
    private List<DisplayRecipe> recipes;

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

    @Override
    public boolean mouseClickedAsChild(
            double mouseX,
            double mouseY,
            int button,
            IParentProvidedContext ctx
    ) {
        return false;
    }

    @Override
    public boolean mouseDraggedAsChild(
            double mouseX,
            double mouseY,
            int button,
            double deltaX,
            double deltaY,
            IParentProvidedContext ctx
    ) {
        return false;
    }

    @Override
    public void refreshAsChild(IParentProvidedContext ctx) {

    }
}
