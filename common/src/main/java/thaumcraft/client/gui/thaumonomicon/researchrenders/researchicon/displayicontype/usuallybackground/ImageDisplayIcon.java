package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.usuallybackground;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.IRenderableResearchDisplayIcon;


import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;

/*both fore and background*/
public record ImageDisplayIcon(
        ResourceLocation imageResourceLocation,
        int renderWidth,
        int renderHeight
) implements IRenderableResearchDisplayIcon {
    public static final Codec<ImageDisplayIcon> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                            ResourceLocation.CODEC.fieldOf("image").forGetter(ImageDisplayIcon::imageResourceLocation),
                            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("render_width").orElse(16).forGetter(
                                    ImageDisplayIcon::renderWidth),
                            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("render_height").orElse(16).forGetter(
                                    ImageDisplayIcon::renderHeight)
                    )
                    .apply(instance, ImageDisplayIcon::new)
    );

    @Override
    public void render(GuiGraphics graphics, int x, int y, float partialTicks) {
        blitWithCenteredCoords(
                graphics,
                imageResourceLocation,
                x,
                y,
                renderWidth(),
                renderHeight()
        );
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID, "image_icon");

    @Override
    public ResourceLocation type() {
        return TYPE;
    }
}
