package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.builder;

import com.google.common.collect.Iterables;
import com.linearity.opentc4.OpenTC4;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.LeftRightPairedPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.UpToDownElementRenderingPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.AspectRenderableElement;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.InnerRenderableElement;

import java.util.ArrayList;
import java.util.List;

import static thaumcraft.api.aspects.Aspects.ALL_ASPECTS;

@AllArgsConstructor
@NoArgsConstructor
public class LeftRightEndWithAspectsPageBuilder implements IResearchPagesBuilder{
    private final List<? extends InnerRenderableElement> additionalElements = ALL_ASPECTS.values().stream().map(
            AspectRenderableElement::new).toList();
    private List<InnerRenderableElement> pageElements;

    @Override
    public List<IRenderableResearchPage> buildResearchPages() {
        List<IRenderableResearchPage> result = new ArrayList<>();
        var currentPage = new LeftRightPairedPage();
        var currentLeft = new UpToDownElementRenderingPage();
        var currentRight = new UpToDownElementRenderingPage();
        currentPage.setLeftPage(currentLeft);
        currentPage.setRightPage(currentRight);
        result.add(currentPage);
        for (var element: Iterables.concat(pageElements,additionalElements)){
            if (currentLeft.isEmpty() || !currentLeft.willFullIfElementAdded(element)){
                currentLeft.addElement(element);
                continue;
            }
            if (currentRight.isEmpty() || !currentRight.willFullIfElementAdded(element)){
                currentRight.addElement(element);
                continue;
            }
            currentPage = new LeftRightPairedPage();
            currentLeft = new UpToDownElementRenderingPage();
            currentRight = new UpToDownElementRenderingPage();
            currentPage.setLeftPage(currentLeft);
            currentPage.setRightPage(currentRight);
            result.add(currentPage);
            currentLeft.addElement(element);
        }
        return result;
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID, "left_right_endwith_aspects_builder");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
