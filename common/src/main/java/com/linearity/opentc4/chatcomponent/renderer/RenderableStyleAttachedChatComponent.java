package com.linearity.opentc4.chatcomponent.renderer;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Style;
import org.joml.Matrix4f;

public interface RenderableStyleAttachedChatComponent {
    float/*size*/ render(
            MultiBufferSource bufferSource,
            Matrix4f pose,
            int packedLightCoords,
            float x,
            float y,
            Style style
    );
}
