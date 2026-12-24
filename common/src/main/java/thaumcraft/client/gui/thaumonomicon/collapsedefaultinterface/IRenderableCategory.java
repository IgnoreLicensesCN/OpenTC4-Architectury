package thaumcraft.client.gui.thaumonomicon.collapsedefaultinterface;

public interface IRenderableCategory extends IResearchItemRenderableCategory {
    default boolean categoryCanDisplay() {
        return true;//eldritch category might need this
    }
}
