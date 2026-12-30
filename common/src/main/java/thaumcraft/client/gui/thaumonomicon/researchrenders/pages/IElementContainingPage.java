package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.InnerRenderableElement;

public interface IElementContainingPage extends IRenderableAsChildResearchPage {
    void addElement(InnerRenderableElement element);
    void removeElement(InnerRenderableElement element);
    boolean willFullIfElementAdded(InnerRenderableElement element);
    boolean isElementFullForView();
    boolean isEmpty();
}
