package com.linearity.opentc4.mixin.client.component;

import com.linearity.opentc4.chatcomponent.componentcontent.AspectWithMarkChatComponent;
import com.linearity.opentc4.chatcomponent.renderer.RenderableAspectWithMarkChatComponent;
import com.linearity.opentc4.chatcomponent.renderer.RenderableStyleAttachedChatComponent;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Style;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;

@Environment(EnvType.CLIENT)
@Mixin(AspectWithMarkChatComponent.class)
public class AspectWithMarkChatComponentMixin implements RenderableAspectWithMarkChatComponent, RenderableStyleAttachedChatComponent {
    @Override
    public float render(MultiBufferSource bufferSource, Matrix4f pose, int packedLightCoords, float x0, float y0,
                        Style style
    ) {
        return RenderableAspectWithMarkChatComponent.super.render(bufferSource, pose, packedLightCoords, x0, y0,
                style
        );
    }
}
