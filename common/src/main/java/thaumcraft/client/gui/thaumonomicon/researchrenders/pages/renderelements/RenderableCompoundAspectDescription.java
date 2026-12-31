package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.linearity.opentc4.OpenTC4;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.CompoundAspect;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.AspectRenderableElement.drawAspectWithName;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RenderableCompoundAspectDescription implements ResearchPageRenderableElement {
    public RenderableCompoundAspectDescription(CompoundAspect compoundAspect,float scale) {
        this.aspect = compoundAspect;
        this.scale = scale;
    }
    private CompoundAspect aspect;
    private float scale = 2;
    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
        var aspectA = aspect.components.aspectA();
        var aspectB = aspect.components.aspectB();

        var poseStack = guiGraphics.pose();
        poseStack.pushPose();

        Font font = Minecraft.getInstance().font;
        poseStack.translate(
                0,- font.lineHeight / 2F,0
        );
        {
            poseStack.pushPose();
            poseStack.scale(scale, scale, 1);
            guiGraphics.drawString(font, "=", 0, 0, 0xFF555555, false);
            poseStack.popPose();
        }
        poseStack.translate(font.width("=")*getScale(),0,0);
        drawAspectComponentWithName(guiGraphics, aspectA, font);
        poseStack.translate(font.width(aspectA.getImageComponent())*getScale(),0,0);
        {
            poseStack.pushPose();
            poseStack.scale(scale, scale, 1);
            guiGraphics.drawString(font, "+", 0, 0, 0xFF555555, false);
            poseStack.popPose();
        }
        poseStack.translate(font.width("+")*getScale(),0,0);
        drawAspectComponentWithName(guiGraphics, aspectB, font);
        poseStack.popPose();
        ctx.addChildOccupiedWidth(willOccupyWidth());
    }

    protected void drawAspectComponentWithName(GuiGraphics guiGraphics, Aspect a, Font font) {
        drawAspectWithName(
                guiGraphics,
                a,
                font.width(a.getImageComponent())*getScale(),
                font.lineHeight*getScale(),
                getScale()
        );
    }

    private boolean occupyWidth = false;
    @Override
    public double willOccupyWidth() {
        if (!occupyWidth){
            return 0;
        }
        return getScale()*(Minecraft.getInstance().font.width("=")
                + Minecraft.getInstance().font.width(getAspect().components.aspectA().getImageComponent())
                + Minecraft.getInstance().font.width("+")
                + Minecraft.getInstance().font.width(getAspect().components.aspectA().getImageComponent()) )
                ;
    }

    @Override
    public double willOccupyHeight() {
        return 0;
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"compound_aspect_description");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
