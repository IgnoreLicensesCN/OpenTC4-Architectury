package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.InnerRenderableElement;

import java.util.List;

@Getter
@AllArgsConstructor
public class ElementRenderingPage implements IRenderableAsChildResearchPage {
    public final List<InnerRenderableElement> elements;
    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "element_rendering");
    public static final Codec<ElementRenderingPage> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    InnerRenderableElement.DISPATCHER.asDispatchCodec
                            .listOf()
                            .fieldOf("elements")
                            .forGetter(ElementRenderingPage::getElements)
            ).apply(i,ElementRenderingPage::new)
    );

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
    public static void init() {
        InnerRenderableElement.init();
    }

    @Override
    public void refreshAsChild(IParentProvidedContext ctx) {
        for (var element : elements) {
            element.refreshAsElement(ctx);
        }
    }

    @Override
    public boolean mouseClickedAsChild(
            double mouseX,
            double mouseY,
            int button,
            IParentProvidedContext ctx
    ) {

        for (var element : elements) {
            if (element.mouseClickedAsElement(mouseX, mouseY, button, ctx)) {
                return true;
            }
        }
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
        for (var element : elements) {
            if (element.mouseDraggedAsElement(mouseX, mouseY, button, deltaX, deltaY, ctx)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void renderCurrentPagesAsChild(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IParentProvidedContext ctx
    ) {
        for (var element : elements) {
            element.renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
        }
    }

    @Override
    public String toString() {
        return "ElementRenderingPage{" +
                "elements=" + elements +
                '}';
    }
}
