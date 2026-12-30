package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;

@Getter
@AllArgsConstructor
public class ComponentRenderableUpToDownElement implements InnerRenderableElement {
    public static final Codec<ComponentRenderableUpToDownElement> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    ExtraCodecs.COMPONENT
                            .fieldOf("text")
                            .forGetter(ComponentRenderableUpToDownElement::getComponent)
            ).apply(i, ComponentRenderableUpToDownElement::new)
    );
    public final Component component;
    public static final ResourceLocation
            TYPE = new ResourceLocation(OpenTC4.MOD_ID, "text_up_to_down");

    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
        var font = Minecraft.getInstance().font;
        var startWidth = ctx.getCurrentStartX();
        var startHeight = ctx.getCurrentStartY();

        var lines = font.split(component, (int) ctx.getProvidedWidthForChild());
        int lineHeight = font.lineHeight;
        var poseStack = guiGraphics.pose();
        poseStack.pushPose();
//        OpenTC4.LOGGER.warn("{},{},\n{},{}",mouseXInt,mouseYInt,startWidth,startHeight);
        poseStack.translate(startWidth, startHeight, 1);

        for (int i = 0; i < lines.size(); i++) {
            var line = lines.get(i);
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
        if (!lines.isEmpty()) {
            ctx.addChildOccupiedHeight(lineHeight * (lines.size()));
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
}
