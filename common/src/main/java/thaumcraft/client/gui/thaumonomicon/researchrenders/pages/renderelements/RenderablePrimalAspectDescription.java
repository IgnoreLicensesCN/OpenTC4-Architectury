package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.NonNullParsedValue;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.PositiveValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.api.aspects.PrimalAspect;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.AspectRenderableElement.DEFAULT_RIGHT_SCALE;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RenderablePrimalAspectDescription implements ResearchPageRenderableElement {
    public RenderablePrimalAspectDescription(PrimalAspect primalAspect,float scale) {
        this.aspect = primalAspect;
        this.scale = scale;
    }
    @NonNullParsedValue
    private PrimalAspect aspect;
    @PositiveValue
    private float scale = DEFAULT_RIGHT_SCALE;

    private static final Component
            PRIMAL_DESC = Component.translatable("aspect.thaumcraft.primal").withStyle(s -> s.withColor(0x444444));

    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
       var poseStack = guiGraphics.pose();
       poseStack.pushPose();
       poseStack.translate(
               0,- Minecraft.getInstance().font.lineHeight / 2F,0
       );
       poseStack.scale(scale, scale, 1);
       guiGraphics.drawString(Minecraft.getInstance().font, PRIMAL_DESC,0,0,0xFF444444,false);
       ctx.addChildOccupiedWidth(willOccupyWidth());
       poseStack.popPose();
    }

    private boolean occupyWidth = false;
    @Override
    public double willOccupyWidth() {
        if (!occupyWidth) {
            return 0;
        }
        return Minecraft.getInstance().font.width(PRIMAL_DESC)*getScale();
    }

    @Override
    public double willOccupyHeight() {
        return Minecraft.getInstance().font.lineHeight*getScale();
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"primal_aspect_description");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
