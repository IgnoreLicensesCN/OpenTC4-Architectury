package thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface;

import net.minecraft.client.gui.GuiGraphics;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.category.IThaumonomiconRenderableCategory;

public interface ICategoryIterable {

    interface ForEachCategoryPositionAction {
        boolean accept(
                IThaumonomiconRenderableCategory category,
                GuiGraphics guiGraphics,
                int centerX,
                int centerY,
                boolean isOnLeft
        );
    }

    boolean forEachCategoryWithCenterCoords(
            @Nullable("then your consumer will receive null") GuiGraphics guiGraphics,
            ForEachCategoryPositionAction action
    );

}
