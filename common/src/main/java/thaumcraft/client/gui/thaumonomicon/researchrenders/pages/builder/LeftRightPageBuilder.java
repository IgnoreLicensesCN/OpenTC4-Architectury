package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.builder;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.LeftRightPairedPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.UpToDownElementRenderingPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.elementfiller.IResearchPageElementsFiller;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class LeftRightPageBuilder implements IResearchPagesBuilder{
    @ImmutableListValue
    private List<IResearchPageElementsFiller> pageElementFillers = List.of();

    protected List<ResearchPageRenderableElement> getElements() {
        List<List<ResearchPageRenderableElement>> elementLists = new ArrayList<>(Math.max(10,pageElementFillers.size()));
        int totalSize = 0;
        for (var filler : pageElementFillers) {
            var elemL = filler.getElements();
            elementLists.add(elemL);
            totalSize += elemL.size();
        }
        List<ResearchPageRenderableElement> elements = new ArrayList<>(totalSize);
        for (var elemL:elementLists){
            elements.addAll(elemL);
        }
        return elements;
    }
    @Override
    public List<IRenderableResearchPage> buildResearchPages() {
        List<IRenderableResearchPage> result = new ArrayList<>();
        var currentPage = new LeftRightPairedPage();
        var currentLeft = new UpToDownElementRenderingPage();
        var currentRight = new UpToDownElementRenderingPage();
        currentPage.setLeftPage(currentLeft);
        currentPage.setRightPage(currentRight);
        result.add(currentPage);
        for (var element:getElements()) {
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

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID, "left_right_builder");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
