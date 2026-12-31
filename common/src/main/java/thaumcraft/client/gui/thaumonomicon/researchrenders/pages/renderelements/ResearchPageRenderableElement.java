package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.linearity.opentc4.utils.jsonparse.GsonDispatcher;
import net.minecraft.client.gui.GuiGraphics;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.CraftingTableRecipePageElementByID;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.CraftingTableRecipePageElementHardcoded;

public interface ResearchPageRenderableElement extends GsonDispatcher.ResourceLocationTypeOwner {
    GsonDispatcher<ResearchPageRenderableElement> DISPATCHER =
            new GsonDispatcher<>(ResearchPageRenderableElement.class);

    static void init() {
        DISPATCHER.register(
                ComponentRenderableUpToDownElement.TYPE,
                ComponentRenderableUpToDownElement.class
        );
        DISPATCHER.register(
                ImageRenderableUpToDownElement.TYPE,
                ImageRenderableUpToDownElement.class
        );
        DISPATCHER.register(
                RenderableCompoundAspectDescription.TYPE,
                RenderableCompoundAspectDescription.class
        );
        DISPATCHER.register(
                RenderablePrimalAspectDescription.TYPE,
                RenderablePrimalAspectDescription.class
        );
        DISPATCHER.register(
                AspectRenderableElement.TYPE,
                AspectRenderableElement.class
        );
        DISPATCHER.register(
                CraftingTableRecipePageElementByID.TYPE,
                CraftingTableRecipePageElementByID.class
        );
        DISPATCHER.register(
                CraftingTableRecipePageElementHardcoded.TYPE,
                CraftingTableRecipePageElementHardcoded.class
        );
    }

    void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    );

    default void refreshAsElement(IRenderableAsChildResearchPage.IParentProvidedContext ctx) {
    }

    default boolean mouseClickedAsElement(
            double mouseX,
            double mouseY,
            int button,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
        return false;
    }

    default boolean mouseDraggedAsElement(
            double mouseX,
            double mouseY,
            int button,
            double deltaX,
            double deltaY,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
        return false;
    }

    double willOccupyWidth();

    double willOccupyHeight();
}
