package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype;

import com.linearity.opentc4.utils.jsonparse.GsonDispatcher;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.usuallybackground.ImageDisplayIcon;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.usuallyforeground.ItemStackDisplayIcon;

public interface IRenderableResearchDisplayIcon extends GsonDispatcher.ResourceLocationTypeOwner {
    static void initPageDebug() {

    }

    void render(GuiGraphics graphics, double x, double y, float partialTicks);

    @Override
    ResourceLocation opentc4$type();

    GsonDispatcher<IRenderableResearchDisplayIcon> DISPATCHER =
            new GsonDispatcher<>(IRenderableResearchDisplayIcon.class);

    static void init() {
        DISPATCHER.register(ImageDisplayIcon.TYPE, ImageDisplayIcon.class);
        DISPATCHER.register(ItemStackDisplayIcon.TYPE, ItemStackDisplayIcon.class);
    }
}
