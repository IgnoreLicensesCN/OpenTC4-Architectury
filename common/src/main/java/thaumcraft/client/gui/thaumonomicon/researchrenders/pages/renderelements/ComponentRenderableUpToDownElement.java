package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.mojang.blaze3d.systems.RenderSystem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.LeftRightPairedPage;

import java.util.List;
import java.util.Objects;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ComponentRenderableUpToDownElement implements ResearchPageRenderableElement {

    private float scale = 1;

    public ComponentRenderableUpToDownElement(float scale) {
        this.scale = scale;
    }

    private Component component = Component.empty();
    private int wantedWidth = LeftRightPairedPage.DEFAULT_GIVEN_INNER_WIDTH;
    @NoJsonSerialization
    private List<FormattedCharSequence> componentsSplit;
    @NoJsonSerialization
    private boolean initedComponentsSplit = false;

    public void setComponent(Component component) {
        if (Objects.equals(this.component, component)) {
            return;
        }
        this.component = component;
        this.componentsSplit = null;
        this.initedComponentsSplit = false;
    }

    public static final ResourceLocation
            TYPE = new ResourceLocation(OpenTC4.MOD_ID, "text_up_to_down");

    public static List<FormattedCharSequence> splitComponentIntoLines(
            Component component,
            int widthWanted
    ) {
        if (widthWanted <= 0) {
            widthWanted = Integer.MAX_VALUE;
        }
        return Minecraft.getInstance().font.split(
                component, widthWanted
        );
    }

    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
        var font = Minecraft.getInstance().font;
        if (componentsSplit == null || !initedComponentsSplit) {
            initedComponentsSplit = true;
            componentsSplit = splitComponentIntoLines(component, (int)(getWantedWidth() / getScale()));
        }
        var startWidth = ctx.getCurrentStartX();
        var startHeight = ctx.getCurrentStartY();

        var lineHeight = font.lineHeight*getScale();
        var poseStack = guiGraphics.pose();
        poseStack.pushPose();
//        OpenTC4.LOGGER.warn("{},{},\n{},{}",mouseXInt,mouseYInt,startWidth,startHeight);
        poseStack.translate(startWidth, startHeight, 1);

        for (int i = 0; i < componentsSplit.size(); i++) {
            var line = componentsSplit.get(i);
            poseStack.pushPose();
            poseStack.translate(0,i * lineHeight,0);
            poseStack.scale(getScale(), getScale(), 1);
            guiGraphics.drawString(
                    font,
                    line,
                    0/*startX*/,
                    /*y*/ 0,
                    0xFF000000,
                    false
            );
            poseStack.popPose();
        }
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
        poseStack.popPose();
        if (!componentsSplit.isEmpty()) {
            ctx.addChildOccupiedHeight(lineHeight * (componentsSplit.size()));
        }
    }

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    @Override
    public String toString() {
        return "ComponentRenderableUpToDownElement{" +
                "component=" + component +
                '}';
    }

    @Override
    public double willOccupyHeight() {
        if (componentsSplit == null || !initedComponentsSplit) {
            initedComponentsSplit = true;
            componentsSplit = splitComponentIntoLines(component, getWantedWidth());
        }
        return Minecraft.getInstance().font.lineHeight * (componentsSplit.size());
    }

    @Override
    public double willOccupyWidth() {
        return getWantedWidth();
    }
}
