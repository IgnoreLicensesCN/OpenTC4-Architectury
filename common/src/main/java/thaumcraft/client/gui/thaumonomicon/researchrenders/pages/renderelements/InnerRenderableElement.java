package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.mojang.serialization.Codec;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public interface InnerRenderableElement {
    Map<ResourceLocation, Codec<? extends InnerRenderableElement>> INNER_RENDERABLE_ELEMENT_TYPES =
            new ConcurrentHashMap<>();
    Codec<InnerRenderableElement> DISPATCH_CODEC = ResourceLocation.CODEC.dispatch(
            InnerRenderableElement::type,
            INNER_RENDERABLE_ELEMENT_TYPES::get
    );

    static void init() {
        INNER_RENDERABLE_ELEMENT_TYPES.put(
                ComponentRenderableUpToDownElement.TYPE,
                ComponentRenderableUpToDownElement.CODEC
        );
        INNER_RENDERABLE_ELEMENT_TYPES.put(
                ImageRenderableUpToDownElement.TYPE,
                ImageRenderableUpToDownElement.CODEC
        );
    }

    ResourceLocation type();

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
