package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.linearity.colorannotation.annotation.ARGBColor;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.NonNullParsedValue;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.PositiveValue;
import com.mojang.blaze3d.systems.RenderSystem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class OneLineComponentPageElement implements ResearchPageRenderableElement{
    public OneLineComponentPageElement(Component component) {
        this(1,Alignment.CENTER,Alignment.NONE,component,0xFF000000,false);
    }

    public OneLineComponentPageElement(float scale) {
        this.scale = scale;
    }

    @PositiveValue
    private float scale = 1;
    @NonNullParsedValue
    private Alignment alignmentX = Alignment.CENTER;
    @NonNullParsedValue
    private Alignment alignmentY = Alignment.NONE;
    @Setter
    @NonNullParsedValue
    private Component component = Component.empty();
    private @ARGBColor int defaultTextColor = 0xFF000000;
    private boolean enableShadow = false;
    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
        var font = Minecraft.getInstance().font;
        float scale = getScale();
        var component = getComponent();
        var width = willOccupyWidth();
        var height = willOccupyHeight();
        var renderAtX = ctx.getXForAlignment(width, alignmentX);
        var renderAtY = ctx.getYForAlignment(height, alignmentY);
        var poseStack = guiGraphics.pose();
        poseStack.pushPose();
        poseStack.translate(renderAtX,renderAtY,1);
        poseStack.scale(scale,scale,1);
        guiGraphics.drawString(
                font,
                component,
                0,0,
                getDefaultTextColor(),
                isEnableShadow()
        );
        poseStack.popPose();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
        ctx.addChildOccupiedHeight(willOccupyHeight());
        ctx.addChildOccupiedWidth(willOccupyWidth());
    }

    @Override
    public double willOccupyWidth() {
        return Minecraft.getInstance().font.width(getComponent())* getScale();
    }

    @Override
    public double willOccupyHeight() {
        return Minecraft.getInstance().font.lineHeight * getScale();
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"one_line_component");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
