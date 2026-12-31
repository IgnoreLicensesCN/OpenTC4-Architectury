package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.NonNullParsedValue;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.PositiveValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ImageRenderableUpToDownElement implements ResearchPageRenderableElement {
    @NonNullParsedValue
    private Alignment alignmentX = Alignment.CENTER;
    @NonNullParsedValue
    private Alignment alignmentY = Alignment.NONE;
    @PositiveValue
    private int width = 20;
    @PositiveValue
    private int height = 20;
    @Setter
    @NonNullParsedValue
    private ResourceLocation image = Aspect.UNKNOWN.getTextureLoc();

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "image_up_to_down");

    public ImageRenderableUpToDownElement(ResourceLocation image) {
        this.image = image;
    }

    public ImageRenderableUpToDownElement(int width, int height, ResourceLocation image) {
        this.width = width;
        this.height = height;
        this.image = image;
    }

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
        float halfWidth = getWidth() / 2F;
        float halfHeight = getHeight() / 2F;
        var centerX = ctx.getXForAlignment(getWidth(), getAlignmentX()) + halfWidth;
        var centerY = ctx.getYForAlignment(getHeight(), getAlignmentY()) + halfHeight;
        var poseStack = guiGraphics.pose();
        poseStack.pushPose();
        poseStack.translate(centerX, centerY, 1);
        blitWithCenteredCoords(
                guiGraphics,
                getImage(),
                0, 0,
                getWidth(), getHeight()
        );
        poseStack.popPose();
//        ctx.addChildOccupiedWidth(getWidth());
        ctx.addChildOccupiedHeight(getHeight());
    }

    @Override
    public double willOccupyWidth() {
        return getWidth();
    }

    @Override
    public double willOccupyHeight() {
        return getHeight();
    }

    @Override
    public String toString() {
        return "ImageRenderableUpToDownElement{" +
                ", alignmentX=" + alignmentX +
                ", alignmentY=" + alignmentY +
                ", width=" + width +
                ", height=" + height +
                ", image=" + image +
                "}";
    }
}
