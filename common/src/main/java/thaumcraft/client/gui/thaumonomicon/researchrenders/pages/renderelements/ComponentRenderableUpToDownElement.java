package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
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

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ComponentRenderableUpToDownElement implements ResearchPageRenderableElement {
    private Component component = Component.empty();
    private int wantedWidth = LeftRightPairedPage.DEFAULT_GIVEN_INNER_WIDTH;
    @NoJsonSerialization
    private List<FormattedCharSequence> componentsSplit;
    @NoJsonSerialization
    private boolean initedComponentsSplit = false;
    public static final ResourceLocation
            TYPE = new ResourceLocation(OpenTC4.MOD_ID, "text_up_to_down");

    public static List<FormattedCharSequence> splitComponentIntoLines(
            Component component,
            int widthWanted
    ) {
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
            componentsSplit = splitComponentIntoLines(component, getWantedWidth());
        }
        var startWidth = ctx.getCurrentStartX();
        var startHeight = ctx.getCurrentStartY();

        int lineHeight = font.lineHeight;
        var poseStack = guiGraphics.pose();
        poseStack.pushPose();
//        OpenTC4.LOGGER.warn("{},{},\n{},{}",mouseXInt,mouseYInt,startWidth,startHeight);
        poseStack.translate(startWidth, startHeight, 1);

        for (int i = 0; i < componentsSplit.size(); i++) {
            var line = componentsSplit.get(i);
            guiGraphics.drawString(
                    font,
                    line,
                    0/*startX*/,
                    /*y*/ i * lineHeight,
                    0xFF000000,
                    false
            );
        }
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
