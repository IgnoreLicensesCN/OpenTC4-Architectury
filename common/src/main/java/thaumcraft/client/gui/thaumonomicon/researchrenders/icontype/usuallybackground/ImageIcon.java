package thaumcraft.client.gui.thaumonomicon.researchrenders.icontype.usuallybackground;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import thaumcraft.client.gui.thaumonomicon.researchrenders.icontype.RenderableResearchIcon;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconRenderableCategory.blitWithCenteredCoords;

/*both fore and background*/
public record ImageIcon(
        ResourceLocation imageResourceLocation,
        int renderWidth,
        int renderHeight
) implements RenderableResearchIcon {
    public static final Codec<ImageIcon> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                            ResourceLocation.CODEC.fieldOf("image").forGetter(ImageIcon::imageResourceLocation),
                            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("render_width").orElse(16).forGetter(
                                    ImageIcon::renderWidth),
                            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("render_height").orElse(16).forGetter(
                                    ImageIcon::renderHeight)
                    )
                    .apply(instance, ImageIcon::new)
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
