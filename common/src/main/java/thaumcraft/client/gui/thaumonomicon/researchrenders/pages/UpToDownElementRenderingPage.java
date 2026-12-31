package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.linearity.opentc4.OpenTC4;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

import java.util.ArrayList;
import java.util.List;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.LeftRightPairedPage.DEFAULT_GIVEN_INNER_HEIGHT;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UpToDownElementRenderingPage implements IElementContainingPage {
    public List<ResearchPageRenderableElement> elements = new ArrayList<>();
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID, "up_to_down_element_rendering");
    private int canHoldHeight = DEFAULT_GIVEN_INNER_HEIGHT;

    @Override
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    @Override
    public void addElement(ResearchPageRenderableElement element) {
        elements.add(element);
    }

    @Override
    public void removeElement(ResearchPageRenderableElement element) {
        elements.remove(element);
    }

    @Override
    public boolean isElementFullForView() {
        return getCurrentOccupiedHeight() >= getCanHoldHeight();
    }

    @Override
    public boolean willFullIfElementAdded(ResearchPageRenderableElement element) {
        return getCurrentOccupiedHeight() + element.willOccupyHeight() > getCanHoldHeight() ;
    }

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
    public static void init() {
        ResearchPageRenderableElement.init();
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
        return "UpToDownElementRenderingPage{" +
                "elements=" + elements +
                '}';
    }

    protected double getCurrentOccupiedHeight() {
        double result = 0;
        for (var element : elements) {
            result += element.willOccupyHeight();
        }
        return result;
    }
}
