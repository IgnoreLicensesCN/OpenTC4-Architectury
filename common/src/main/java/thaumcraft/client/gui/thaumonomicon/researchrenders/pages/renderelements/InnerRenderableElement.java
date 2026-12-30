package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.linearity.opentc4.utils.jsonparse.GsonDispatcher;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;

public interface InnerRenderableElement extends GsonDispatcher.ResourceLocationTypeOwner {
    GsonDispatcher<InnerRenderableElement> DISPATCHER =
            new GsonDispatcher<>(InnerRenderableElement.class);

    static void init() {
        DISPATCHER.register(
                ComponentRenderableUpToDownElement.TYPE,
                ComponentRenderableUpToDownElement.class
        );
        DISPATCHER.register(
                ImageRenderableUpToDownElement.TYPE,
                ImageRenderableUpToDownElement.class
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
}
