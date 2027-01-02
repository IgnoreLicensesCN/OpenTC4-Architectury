package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.linearity.opentc4.utils.jsonparse.GsonDispatcher;
import net.minecraft.client.gui.GuiGraphics;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.craftingtable.ArcaneCraftingTableRecipePageElementByID;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.craftingtable.ArcaneCraftingTableRecipePageElementHardcoded;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.craftingtable.CraftingTableRecipePageElementByID;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.craftingtable.CraftingTableRecipePageElementHardcoded;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.crucible.CrucibleRecipePageElementByID;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.crucible.CrucibleRecipePageHardcoded;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.infusion.InfusionRecipePageElementByID;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.infusion.InfusionRecipePageElementHardcoded;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.multiblock.MultiblockPageElementByIDNotFull;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.multiblock.MultiblockPageElementHardcoded;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.smelting.SmeltingRecipePageElementByID;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.smelting.SmeltingRecipePageElementHardcoded;

public interface ResearchPageRenderableElement extends GsonDispatcher.ResourceLocationTypeOwner {
    GsonDispatcher<ResearchPageRenderableElement> DISPATCHER =
            new GsonDispatcher<>(ResearchPageRenderableElement.class);

    static void init() {
        DISPATCHER.register(
                OneLineComponentPageElement.TYPE,
                OneLineComponentPageElement.class
        );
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
        {
            DISPATCHER.register(
                    CraftingTableRecipePageElementByID.TYPE,
                    CraftingTableRecipePageElementByID.class
            );
            DISPATCHER.register(
                    CraftingTableRecipePageElementHardcoded.TYPE,
                    CraftingTableRecipePageElementHardcoded.class
            );
            DISPATCHER.register(
                    ArcaneCraftingTableRecipePageElementByID.TYPE,
                    ArcaneCraftingTableRecipePageElementByID.class
            );
            DISPATCHER.register(
                    ArcaneCraftingTableRecipePageElementHardcoded.TYPE,
                    ArcaneCraftingTableRecipePageElementHardcoded.class
            );
            DISPATCHER.register(
                    CrucibleRecipePageHardcoded.TYPE,
                    CrucibleRecipePageHardcoded.class
            );
            DISPATCHER.register(
                    CrucibleRecipePageElementByID.TYPE,
                    CrucibleRecipePageElementByID.class
            );
            DISPATCHER.register(
                    SmeltingRecipePageElementByID.TYPE,
                    SmeltingRecipePageElementByID.class
            );
            DISPATCHER.register(
                    SmeltingRecipePageElementHardcoded.TYPE,
                    SmeltingRecipePageElementHardcoded.class
            );
            DISPATCHER.register(
                    InfusionRecipePageElementByID.TYPE,
                    InfusionRecipePageElementByID.class
            );
            DISPATCHER.register(
                    InfusionRecipePageElementHardcoded.TYPE,
                    InfusionRecipePageElementHardcoded.class
            );
            DISPATCHER.register(
                    BlockRenderLikeItemElement.TYPE,
                    BlockRenderLikeItemElement.class
            );
            DISPATCHER.register(
                    MultiblockPageElementHardcoded.TYPE,
                    MultiblockPageElementHardcoded.class
            );
            DISPATCHER.register(
                    MultiblockPageElementByIDNotFull.TYPE,
                    MultiblockPageElementByIDNotFull.class
            );
        }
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
