package com.linearity.opentc4.chatcomponent.renderer;

import com.linearity.annotations.InterfaceShouldAttachTo;
import com.linearity.opentc4.OpenTC4CommonProxy;
import com.linearity.opentc4.chatcomponent.componentcontent.AspectChatComponent;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import org.joml.Matrix4f;
import thaumcraft.api.aspects.Aspect;

@Environment(EnvType.CLIENT)
@InterfaceShouldAttachTo(AspectChatComponent.class)
public interface RenderableAspectChatComponent extends RenderableStyleAttachedChatComponent {
    @Override
    default float render(MultiBufferSource bufferSource, Matrix4f pose, int packedLightCoords, float x0, float y0) {
        var thiz = (AspectChatComponent) (Object) this;
        var asp = Aspect.getAspect(thiz.aspectResourceLocation);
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

        float size = 8.0f;
        float x1 = x0 + size;
        float y1 = y0 + size;

        var consumer = bufferSource.getBuffer(RenderType.text(textureLoc));
        consumer.vertex(pose, x0, y0, 0.0f).color(255, 255, 255, 255).uv(0.0f, 0.0f).uv2(packedLightCoords).endVertex();
        consumer.vertex(pose, x0, y1, 0.0f).color(255, 255, 255, 255).uv(0.0f, 1.0f).uv2(packedLightCoords).endVertex();
        consumer.vertex(pose, x1, y1, 0.0f).color(255, 255, 255, 255).uv(1.0f, 1.0f).uv2(packedLightCoords).endVertex();
        consumer.vertex(pose, x1, y0, 0.0f).color(255, 255, 255, 255).uv(1.0f, 0.0f).uv2(packedLightCoords).endVertex();//lazy vertex powered by gemini

        return size;
    }
}
