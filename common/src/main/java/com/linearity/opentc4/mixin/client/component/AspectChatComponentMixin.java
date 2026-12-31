package com.linearity.opentc4.mixin.client.component;

import com.linearity.opentc4.chatcomponent.componentcontent.AspectChatComponent;
import com.linearity.opentc4.chatcomponent.renderer.RenderableAspectChatComponent;
import com.linearity.opentc4.chatcomponent.renderer.RenderableStyleAttachedChatComponent;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Style;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AspectChatComponent.class)
public class AspectChatComponentMixin implements RenderableAspectChatComponent, RenderableStyleAttachedChatComponent {
    @Override
    public float render(MultiBufferSource bufferSource, Matrix4f pose, int packedLightCoords, float x0, float y0,
                        Style style
    ) {
        return RenderableAspectChatComponent.super.render(bufferSource, pose, packedLightCoords, x0, y0,
                style
        );
    }
}
