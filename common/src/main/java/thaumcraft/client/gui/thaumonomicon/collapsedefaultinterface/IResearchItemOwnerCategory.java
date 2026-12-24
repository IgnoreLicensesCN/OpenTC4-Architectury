package thaumcraft.client.gui.thaumonomicon.collapsedefaultinterface;

import thaumcraft.client.gui.thaumonomicon.researchrenders.RenderableResearchItem;

import java.util.List;

public interface IResearchItemOwnerCategory {
    List<RenderableResearchItem> getResearchesToRender();
}
