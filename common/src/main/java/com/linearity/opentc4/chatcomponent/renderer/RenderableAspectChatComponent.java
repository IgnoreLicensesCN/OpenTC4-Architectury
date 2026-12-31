package com.linearity.opentc4.chatcomponent.renderer;

import com.linearity.annotations.InterfaceShouldAttachTo;
import com.linearity.opentc4.chatcomponent.componentcontent.AspectChatComponent;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Style;
import org.joml.Matrix4f;
import thaumcraft.api.aspects.Aspect;

@Environment(EnvType.CLIENT)
@InterfaceShouldAttachTo(AspectChatComponent.class)
public interface RenderableAspectChatComponent extends RenderableStyleAttachedChatComponent {
    int RENDER_SIZE = 9;
    @Override
    default float render(MultiBufferSource bufferSource, Matrix4f pose, int packedLightCoords, float x0, float y0,
                         Style style
    ) {
        var thiz = (AspectChatComponent) this;
        var asp = Aspect.getAspect(thiz.aspectResourceLocation);
        float size = RENDER_SIZE;
        float x1 = x0 + size;
        float y1 = y0 + size;

        RenderableAspectWithMarkChatComponent.renderAspectImage(bufferSource,pose,packedLightCoords,asp,x0,y0,x1,y1);
        return size;
    }
}
