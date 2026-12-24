package thaumcraft.client.gui.thaumonomicon.collapsedefaultinterface;

import net.minecraft.client.gui.GuiGraphics;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.ThaumonomiconRenderableCategory;

public interface ICategoryIterable {

    interface ForEachCategoryPositionAction {
        boolean accept(
                ThaumonomiconRenderableCategory category,
                GuiGraphics guiGraphics,
                int centerX,
                int centerY,
                boolean isOnLeft
        );
    }

    boolean forEachCategoryWithCenterCoords(
            @Nullable("then your consumer will receive null") GuiGraphics guiGraphics,
            ThaumonomiconRenderableCategory.ForEachCategoryPositionAction action
    );

}
