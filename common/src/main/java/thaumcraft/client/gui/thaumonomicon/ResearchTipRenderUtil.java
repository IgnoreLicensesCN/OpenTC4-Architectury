package thaumcraft.client.gui.thaumonomicon;

import com.google.common.collect.Lists;
import com.linearity.colorannotation.annotation.ARGBColor;
import com.linearity.colorannotation.annotation.RGBColor;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientBundleTooltip;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.client.gui.screens.inventory.tooltip.DefaultTooltipPositioner;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.inventory.tooltip.BundleTooltip;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import org.joml.Matrix4f;
import org.joml.Vector2ic;

import java.util.List;
import java.util.stream.Collectors;

//TODO:[maybe wont finished] enhance
public class ResearchTipRenderUtil {
    public static final int MOUSE_OFFSET = 12;
    private static final int PADDING = 3;
    public static final int PADDING_LEFT = 3;
    public static final int PADDING_RIGHT = 3;
    public static final int PADDING_TOP = 3;
    public static final int PADDING_BOTTOM = 3;
    private static final @ARGBColor int BACKGROUND_COLOR = 0xf0100010;
    private static final int BORDER_COLOR_TOP = 1347420415;
    private static final int BORDER_COLOR_BOTTOM = 1344798847;

    public static void renderTooltipBackgroundWithoutBorder(
            GuiGraphics guiGraphics,
            int i,
            int j,
            int k,
            int l,
            int m,
            @ARGBColor int color
    ) {
        int n = i - 3;
        int o = j - 3;
        int p = k + 3 + 3;
        int q = l + 3 + 3;
//        renderHorizontalLine(guiGraphics, n, o/* - 1*/, p, m, color);
//        renderHorizontalLine(guiGraphics, n, o + q, p, m, color);
        renderRectangle(guiGraphics, n, o, p, q, m, color);
//        renderVerticalLine(guiGraphics, n/* - 1*/, o, q, m, color);
//        renderVerticalLine(guiGraphics, n + p, o, q, m, color);
    }

    public static void renderTooltipBackgroundWithoutBorder(
            GuiGraphics guiGraphics,
            int i,
            int j,
            int k,
            int l,
            int m
    ) {
        int n = i - 3;
        int o = j - 3;
        int p = k + 3 + 3;
        int q = l + 3 + 3;
        renderTooltipBackgroundWithoutBorder(guiGraphics, i, j, k, l, m, BACKGROUND_COLOR);
//        renderFrameGradient(guiGraphics, n, o + 1, p, q, m, BORDER_COLOR_TOP, BORDER_COLOR_BOTTOM);
    }
    public static void renderTooltipBackground(
            GuiGraphics guiGraphics,
            int i,
            int j,
            int k,
            int l,
            int m
    ) {
        int n = i - 3;
        int o = j - 3;
        int p = k + 3 + 3;
        int q = l + 3 + 3;
        renderTooltipBackgroundWithoutBorder(guiGraphics, i, j, k, l, m, BACKGROUND_COLOR);
        renderFrameGradient(guiGraphics, n, o + 1, p, q, m, BORDER_COLOR_TOP, BORDER_COLOR_BOTTOM);
    }

    private static void renderFrameGradient(
            GuiGraphics guiGraphics,
            int i,
            int j,
            int k,
            int l,
            int m,
            int n,
            int o
    ) {
        renderVerticalLineGradient(guiGraphics, i, j, l - 2, m, n, o);
        renderVerticalLineGradient(guiGraphics, i + k - 1, j, l - 2, m, n, o);
        renderHorizontalLine(guiGraphics, i, j - 1, k, m, n);
        renderHorizontalLine(guiGraphics, i, j - 1 + l - 1, k, m, o);
    }

    private static void renderVerticalLine(
            GuiGraphics guiGraphics,
            int i,
            int j,
            int k,
            int l,
            int m
    ) {
        guiGraphics.fill(i, j, i + 1, j + k, l, m);
    }

    private static void renderVerticalLineGradient(
            GuiGraphics guiGraphics,
            int i,
            int j,
            int k,
            int l,
            int m,
            int n
    ) {
        guiGraphics.fillGradient(i, j, i + 1, j + k, l, m, n);
    }

    private static void renderHorizontalLine(
            GuiGraphics guiGraphics,
            int i,
            int j,
            int k,
            int l,
            int m
    ) {
        guiGraphics.fill(i, j, i + k, j + 1, l, m);
    }

    private static void renderRectangle(
            GuiGraphics guiGraphics,
            int i,
            int j,
            int k,
            int l,
            int m,
            int n
    ) {
        guiGraphics.fill(i, j, i + k, j + l, m, n);
    }


    public static void renderComponentTooltip(
            GuiGraphics guiGraphics,
            PoseStack poseStack,
            Font font,
            List<Component> list,
            int i,
            int j,
            @ARGBColor int backgroundColor
    ) {
        renderTooltip(
                guiGraphics,
                poseStack,
                font,
                Lists.transform(list, Component::getVisualOrderText),
                i,
                j,
                backgroundColor
        );
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
    }

    static ClientTextTooltipModified createModified(FormattedCharSequence formattedCharSequence) {
        return new ClientTextTooltipModified(formattedCharSequence);
    }

    static ClientTooltipComponent createModified(TooltipComponent tooltipComponent) {
        if (tooltipComponent instanceof BundleTooltip) {
            return new ClientBundleTooltip((BundleTooltip) tooltipComponent);
        } else {
            throw new IllegalArgumentException("Unknown TooltipComponent");
        }
    }

    public static class ClientTextTooltipModified implements ClientTooltipComponent {
        private final FormattedCharSequence text;

        public ClientTextTooltipModified(FormattedCharSequence formattedCharSequence) {
            this.text = formattedCharSequence;
        }

        @Override
        public int getWidth(Font font) {
            return font.width(this.text);
        }

        @Override
        public int getHeight() {
            return 10;
        }

        public static final @RGBColor int DEFAULT_COLOR = 0xf000f0;

        @Override
        public void renderText(
                Font font,
                int i,
                int j,
                Matrix4f matrix4f,
                MultiBufferSource.BufferSource bufferSource
        ) {
            font.drawInBatch(
                    this.text,
                    (float) i,
                    (float) j,
                    -1,
                    true,
                    matrix4f,
                    bufferSource,
                    Font.DisplayMode.NORMAL,
                    0,
                    DEFAULT_COLOR
            );
        }
    }

    public static void renderTooltip(
            GuiGraphics guiGraphics,
            PoseStack poseStack,
            Font font,
            List<? extends FormattedCharSequence> list,
            int i,
            int j,
            @ARGBColor int backgroundColor
    ) {
        renderTooltipInternal(
                guiGraphics,
                poseStack,
                font, list.stream().map(ResearchTipRenderUtil::createModified).collect(
                        Collectors.toList()), i, j,
                backgroundColor, DefaultTooltipPositioner.INSTANCE
        );
    }

    public static void renderTooltip(
            GuiGraphics guiGraphics,
            PoseStack poseStack,
            Font font,
            List<FormattedCharSequence> list,
            ClientTooltipPositioner clientTooltipPositioner,
            int i,
            int j,
            @ARGBColor int backgroundColor
    ) {
        renderTooltipInternal(
                guiGraphics,
                poseStack,
                font,
                list.stream().map(ClientTooltipComponent::create).collect(Collectors.toList()),
                i,
                j,
                backgroundColor,
                clientTooltipPositioner
        );
    }

    public static void renderTooltipInternal(
            GuiGraphics guiGraphics,
            PoseStack poseStack,
            Font font,
            List<ClientTooltipComponent> list,
            int i,
            int j,
            @ARGBColor int backgroundColor,
            ClientTooltipPositioner clientTooltipPositioner
    ) {
        if (!list.isEmpty()) {
            int k = 0;
            int l = list.size() == 1 ? -2 : 0;

            for (ClientTooltipComponent clientTooltipComponent : list) {
                int m = clientTooltipComponent.getWidth(font);
                if (m > k) {
                    k = m;
                }

                l += clientTooltipComponent.getHeight();
            }

            int n = k;
            int o = l;
            Vector2ic vector2ic = clientTooltipPositioner.positionTooltip(
                    guiGraphics.guiWidth(),
                    guiGraphics.guiHeight(),
                    i,
                    j,
                    n,
                    o
            );
            int p = vector2ic.x();
            int q = vector2ic.y();
            poseStack.pushPose();
            int r = 400;
            guiGraphics.drawManaged(() -> renderTooltipBackgroundWithoutBorder(guiGraphics, p, q, n, o, r,backgroundColor));
            poseStack.translate(0.0F, 0.0F, 400.0F);
            int s = q;

            for (int t = 0; t < list.size(); t++) {
                ClientTooltipComponent clientTooltipComponent2 = list.get(t);
                clientTooltipComponent2.renderText(
                        font, p, s, poseStack.last().pose(),
                        guiGraphics.bufferSource()
                );
                s += clientTooltipComponent2.getHeight() + (t == 0 ? 2 : 0);
            }

            s = q;

            for (int t = 0; t < list.size(); t++) {
                ClientTooltipComponent clientTooltipComponent2 = list.get(t);
                clientTooltipComponent2.renderImage(font, p, s, guiGraphics);
                s += clientTooltipComponent2.getHeight() + (t == 0 ? 2 : 0);
            }

            poseStack.popPose();
        }
    }
}
