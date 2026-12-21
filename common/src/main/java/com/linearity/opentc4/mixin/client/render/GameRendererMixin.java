package com.linearity.opentc4.mixin.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.linearity.opentc4.client.ClientRenderEventHandlers.RENDER_LEVEL_POST;
import static com.linearity.opentc4.client.ClientRenderEventHandlers.RENDER_LEVEL_PRE;

@Environment(EnvType.CLIENT)
@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(
            method = "renderLevel",
            at = @At("HEAD")
    )
    private void opentc4$beforeRenderLevel(float tickDelta, long l, PoseStack poseStack, CallbackInfo ci){
        for (var listener:RENDER_LEVEL_PRE.getListeners()){
            listener.preRender(tickDelta, poseStack);
        }
    }
    @Inject(
            method = "renderLevel",
            at = @At("TAIL")
    )
    private void opentc4$afterRenderLevel(float tickDelta, long l, PoseStack poseStack, CallbackInfo ci){
        for (var listener:RENDER_LEVEL_POST.getListeners()){
            listener.postRender(tickDelta, poseStack);
        }
    }
}
