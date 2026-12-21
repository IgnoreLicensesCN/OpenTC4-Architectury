package com.linearity.opentc4.mixin.client.render;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.debug.DebugRenderer;
import net.minecraft.util.profiling.ProfilerFiller;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import static com.linearity.opentc4.client.ClientRenderEventHandlers.*;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {
    @WrapOperation(
            method = "renderLevel",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/debug/DebugRenderer;render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;DDD)V")
    )
    private void opentc4$hookRenderDebug(DebugRenderer instance, PoseStack arg, MultiBufferSource.BufferSource arg2, double d, double e, double f, Operation<Void> original){
        for (var l:RENDER_DEBUG_PRE.getListeners()){
            l.preRender(instance, arg, arg2, d, e, f);
        }
        original.call(instance, arg, arg2, d, e, f);
        for (var l:RENDER_DEBUG_POST.getListeners()){
            l.postRender(instance, arg, arg2, d, e, f);
        }
    }
    @WrapOperation(
            method = "renderLevel",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V")
    )
    private void opentc4$profilePopPush(
            ProfilerFiller instance, String s, Operation<Void> original,
            @Local(argsOnly = true) PoseStack poseStack,
            @Local(argsOnly = true)float f,
            @Local(argsOnly = true)long l,
            @Local(argsOnly = true)boolean bl,
            @Local(argsOnly = true)Camera camera,
            @Local(argsOnly = true)GameRenderer gameRenderer,
            @Local(argsOnly = true)LightTexture lightTexture,
            @Local(argsOnly = true)Matrix4f matrix4f
    ){
        if ("entities".equals(s)){
            for (var listener:RENDER_ENTITY_PRE.getListeners()){
                listener.preRender(poseStack, f, l, bl, camera, gameRenderer, lightTexture, matrix4f);
            }
        }
    }
}
