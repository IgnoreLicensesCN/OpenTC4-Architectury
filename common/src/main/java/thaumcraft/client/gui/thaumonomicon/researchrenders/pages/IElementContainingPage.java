package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

public interface IElementContainingPage extends IRenderableAsChildResearchPage {
    void addElement(ResearchPageRenderableElement element);
    void removeElement(ResearchPageRenderableElement element);
    boolean willFullIfElementAdded(ResearchPageRenderableElement element);
    boolean isElementFullForView();
    boolean isEmpty();
}
