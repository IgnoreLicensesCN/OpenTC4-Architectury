package com.linearity.opentc4.chatcomponent.renderer;

import com.linearity.annotations.InterfaceShouldAttachTo;
import com.linearity.opentc4.OpenTC4CommonProxy;
import com.linearity.opentc4.chatcomponent.componentcontent.AspectWithMarkChatComponent;
import com.linearity.opentc4.mixinattachments.IAttachedChatComponentStyle;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import org.joml.Matrix4f;
import thaumcraft.api.aspects.Aspect;

@Environment(EnvType.CLIENT)
@InterfaceShouldAttachTo(AspectWithMarkChatComponent.class)
public interface RenderableAspectWithMarkChatComponent extends RenderableStyleAttachedChatComponent {
    int RENDER_SIZE = 9;
    @Override
    default float render(MultiBufferSource bufferSource, Matrix4f pose, int packedLightCoords, float x0, float y0,
                         Style style
    ) {
        var thiz = (AspectWithMarkChatComponent) (Object) this;
        var asp = Aspect.getAspect(thiz.aspectResourceLocation);
        float size = RENDER_SIZE;
        float x1 = x0 + size;
        float y1 = y0 + size;

//        pose.translate(0,0,150);
        renderAmountText(bufferSource, pose, packedLightCoords, thiz.mark, x1, y1,style);

//        pose.translate(0,0,-150);
        renderAspectImage(bufferSource, pose, packedLightCoords,asp, x0, y0, x1, y1);
        return size;
    }

    static void renderAspectImage(MultiBufferSource bufferSource, Matrix4f pose, int packedLightCoords, Aspect asp, float x0, float y0,
                                  float x1, float y1) {

        if (asp == null) {
            asp = Aspect.UNKNOWN;
        } else {
            var player = OpenTC4CommonProxy.INSTANCE.getLocalPlayer();
            if (player != null) {
                if (!asp.hasDiscoveredBy(player)) {
                    asp = Aspect.UNKNOWN;
                }
            }
        }
        var textureLoc = asp.getTextureLoc();

        var consumer = bufferSource.getBuffer(RenderType.text(textureLoc));
        consumer.vertex(pose, x0, y0, 0.0f).color(255, 255, 255, 255).uv(0.0f, 0.0f).uv2(packedLightCoords).endVertex();
        consumer.vertex(pose, x0, y1, 0.0f).color(255, 255, 255, 255).uv(0.0f, 1.0f).uv2(packedLightCoords).endVertex();
        consumer.vertex(pose, x1, y1, 0.0f).color(255, 255, 255, 255).uv(1.0f, 1.0f).uv2(packedLightCoords).endVertex();
        consumer.vertex(pose, x1, y0, 0.0f).color(255, 255, 255, 255).uv(1.0f, 0.0f).uv2(packedLightCoords).endVertex();//lazy vertex powered by gemini
    }

    static void renderAmountText(MultiBufferSource bufferSource, Matrix4f pose, int packedLightCoords, String mark, float x1, float y1,Style style) {
        Font font = Minecraft.getInstance().font;
        float scale = 0.5f;
        int textWidth = font.width(mark);
        Matrix4f textPose = new Matrix4f(pose);
        textPose.translate(x1 - textWidth * scale/2, y1 - font.lineHeight * scale + 1.0f, 0.1f);
        textPose.scale(scale, scale, 1.0f);

        font.drawInBatch(
                Component.literal(mark).withStyle(((IAttachedChatComponentStyle)style).opentc4$withoutChatComponent()),
                0,
                0,
                0xFFFFFFFF,
                true,
                textPose,
                bufferSource,
                Font.DisplayMode.NORMAL,
                0,
                packedLightCoords
        );
//        textPose.scale(1/scale, 1/scale, 1.0f);
//        textPose.translate(1/(x1 - textWidth * scale/2), 1/(y1 - font.lineHeight * scale + 1.0f), 0.1f);
    }
}
