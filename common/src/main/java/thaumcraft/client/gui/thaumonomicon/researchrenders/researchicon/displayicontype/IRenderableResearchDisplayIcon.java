package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype;

import com.mojang.serialization.Codec;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.usuallybackground.ImageDisplayIcon;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.usuallyforeground.ItemStackDisplayIcon;

import java.util.HashMap;
import java.util.Map;

public interface IRenderableResearchDisplayIcon {
    static void initPageDebug() {

    }

    void render(GuiGraphics graphics, double x, double y, float partialTicks);

    ResourceLocation type();

    Map<ResourceLocation, Codec<? extends IRenderableResearchDisplayIcon>> REGISTERED_RESEARCH_ICONS =
            new HashMap<>();
    Codec<IRenderableResearchDisplayIcon> DISPATCH_CODEC = ResourceLocation.CODEC.dispatch(
            IRenderableResearchDisplayIcon::type,
            REGISTERED_RESEARCH_ICONS::get
    );
    static void init(){
        REGISTERED_RESEARCH_ICONS.put(ImageDisplayIcon.TYPE, ImageDisplayIcon.CODEC);
        REGISTERED_RESEARCH_ICONS.put(ItemStackDisplayIcon.TYPE, ItemStackDisplayIcon.CODEC);
    }
}
