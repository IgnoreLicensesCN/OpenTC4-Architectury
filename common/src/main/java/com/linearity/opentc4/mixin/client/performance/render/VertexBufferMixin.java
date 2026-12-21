package com.linearity.opentc4.mixin.client.performance.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ShaderInstance;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value = VertexBuffer.class,priority = Integer.MIN_VALUE/2)
public abstract class VertexBufferMixin {
    @Unique
    private static final String[] SAMPLER_NAMES = {
            "Sampler0", "Sampler1", "Sampler2", "Sampler3",
            "Sampler4", "Sampler5", "Sampler6", "Sampler7",
            "Sampler8", "Sampler9", "Sampler10", "Sampler11"
    };

    @Shadow
    private VertexFormat.Mode mode;

    @Shadow
    public abstract void draw();

    @WrapMethod(
            method = "_drawWithShader"
    )
    private void opentc4$_drawWithShader$noStringAdd(Matrix4f matrix4f, Matrix4f matrix4f2, ShaderInstance arg, Operation<Void> original) {
        for (int i = 0; i < 12; i++) {
            int j = RenderSystem.getShaderTexture(i);
            arg.setSampler(SAMPLER_NAMES[i], j);
        }

        if (arg.MODEL_VIEW_MATRIX != null) {
            arg.MODEL_VIEW_MATRIX.set(matrix4f);
        }

        if (arg.PROJECTION_MATRIX != null) {
            arg.PROJECTION_MATRIX.set(matrix4f2);
        }

        if (arg.INVERSE_VIEW_ROTATION_MATRIX != null) {
            arg.INVERSE_VIEW_ROTATION_MATRIX.set(RenderSystem.getInverseViewRotationMatrix());
        }

        if (arg.COLOR_MODULATOR != null) {
            arg.COLOR_MODULATOR.set(RenderSystem.getShaderColor());
        }

        if (arg.GLINT_ALPHA != null) {
            arg.GLINT_ALPHA.set(RenderSystem.getShaderGlintAlpha());
        }

        if (arg.FOG_START != null) {
            arg.FOG_START.set(RenderSystem.getShaderFogStart());
        }

        if (arg.FOG_END != null) {
            arg.FOG_END.set(RenderSystem.getShaderFogEnd());
        }

        if (arg.FOG_COLOR != null) {
            arg.FOG_COLOR.set(RenderSystem.getShaderFogColor());
        }

        if (arg.FOG_SHAPE != null) {
            arg.FOG_SHAPE.set(RenderSystem.getShaderFogShape().getIndex());
        }

        if (arg.TEXTURE_MATRIX != null) {
            arg.TEXTURE_MATRIX.set(RenderSystem.getTextureMatrix());
        }

        if (arg.GAME_TIME != null) {
            arg.GAME_TIME.set(RenderSystem.getShaderGameTime());
        }

        if (arg.SCREEN_SIZE != null) {
            Window window = Minecraft.getInstance().getWindow();
            arg.SCREEN_SIZE.set((float)window.getWidth(), (float)window.getHeight());
        }

        if (arg.LINE_WIDTH != null && (mode == VertexFormat.Mode.LINES || this.mode == VertexFormat.Mode.LINE_STRIP)) {
            arg.LINE_WIDTH.set(RenderSystem.getShaderLineWidth());
        }

        RenderSystem.setupShaderLights(arg);
        arg.apply();
        draw();
        arg.clear();
    }
}
