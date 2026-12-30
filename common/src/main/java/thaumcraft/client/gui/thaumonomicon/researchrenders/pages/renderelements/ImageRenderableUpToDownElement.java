package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;

@Getter
@AllArgsConstructor
public class ImageRenderableUpToDownElement implements InnerRenderableElement {
    public final ResourceLocation image;
    public final int width;
    public final int height;
    public final Alignment align;

    public enum Alignment implements StringRepresentable {
        START("start"),
        CENTER("center"),
        END("end");
        public static final Codec<Alignment> CODEC =
                StringRepresentable.fromEnum(Alignment::values);
        public final String represent;

        Alignment(String represent) {
            this.represent = represent;
        }

        @Override
        public @NotNull String getSerializedName() {
            return represent;
        }
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "image_up_to_down");
    public static final Codec<ImageRenderableUpToDownElement> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    ResourceLocation.CODEC
                            .fieldOf("image")
                            .forGetter(ImageRenderableUpToDownElement::getImage),
                    ExtraCodecs.POSITIVE_INT
                            .fieldOf("width")
                            .forGetter(ImageRenderableUpToDownElement::getWidth),
                    ExtraCodecs.POSITIVE_INT
                            .fieldOf("height")
                            .forGetter(ImageRenderableUpToDownElement::getHeight),
                    Alignment.CODEC
                            .optionalFieldOf("alignment",Alignment.CENTER)
                            .forGetter(ImageRenderableUpToDownElement::getAlign)
            ).apply(i, ImageRenderableUpToDownElement::new)
    );

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
        float halfWidth = width / 2F;
        float halfHeight = height / 2F;
        var startX = ctx.getCurrentStartX();
        var startY = ctx.getCurrentStartY();
        var centerX = switch (align) {
            case START -> startX + halfWidth;
            case CENTER -> ctx.getProvidedCenterXForChild();
            case END -> startX + ctx.getProvidedWidthForChild() - halfWidth;
        };
        var centerY = startY + halfHeight;
        var poseStack = guiGraphics.pose();
        poseStack.pushPose();
        poseStack.translate(centerX, centerY, 1);
        blitWithCenteredCoords(
                guiGraphics,
                image,
                0, 0,
                width, height
        );
        poseStack.popPose();
        ctx.addChildOccupiedHeight(height);
    }

    @Override
    public double willOccupyWidth() {
        return width;
    }

    @Override
    public double willOccupyHeight() {
        return height;
    }

    @Override
    public String toString() {
        return "ImageRenderableUpToDownElement{" +
                "image=" + image +
                ", width=" + width +
                ", height=" + height +
                ", align=" + align +
                '}';
    }
}
