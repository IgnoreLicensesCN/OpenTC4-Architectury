package thaumcraft.client.gui.thaumonomicon.collapsedefaultinterface;

import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IRenderableResearchItem;

import java.util.List;

public interface IResearchItemOwnerCategory {
    List<IRenderableResearchItem> getResearchesToRender();
}
