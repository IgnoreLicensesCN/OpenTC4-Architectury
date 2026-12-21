package com.linearity.opentc4.client;

import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.debug.DebugRenderer;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

@Environment(EnvType.CLIENT)
public final class ClientRenderEventHandlers {

    public static final ListenerManager<RenderLevelPre> RENDER_LEVEL_PRE = new ListenerManager<>();
    public static final ListenerManager<RenderLevelPost> RENDER_LEVEL_POST = new ListenerManager<>();
    public static final ListenerManager<RenderDebugPre> RENDER_DEBUG_PRE = new ListenerManager<>();
    public static final ListenerManager<RenderDebugPost> RENDER_DEBUG_POST = new ListenerManager<>();
    public static final ListenerManager<RenderEntityPre> RENDER_ENTITY_PRE = new ListenerManager<>();
    public abstract static class RenderLevelPre implements Comparable<RenderLevelPre>{
        public final int weight;
        public RenderLevelPre(int weight) {
            this.weight = weight;
        }

        @Override
        public int compareTo(@NotNull ClientRenderEventHandlers.RenderLevelPre o) {
            return Integer.compare(this.weight, o.weight);
        }

        public abstract void preRender(float tickDelta, PoseStack poseStack);
    }
    public abstract static class RenderLevelPost implements Comparable<RenderLevelPost>{
        public final int weight;
        public RenderLevelPost(int weight) {
            this.weight = weight;
        }

        @Override
        public int compareTo(@NotNull ClientRenderEventHandlers.RenderLevelPost o) {
            return Integer.compare(this.weight, o.weight);
        }

        public abstract void postRender(float tickDelta, PoseStack poseStack);
    }
    public abstract static class RenderDebugPre implements Comparable<RenderDebugPre>{
        public final int weight;
        public RenderDebugPre(int weight) {
            this.weight = weight;
        }

        @Override
        public int compareTo(@NotNull ClientRenderEventHandlers.RenderDebugPre o) {
            return Integer.compare(this.weight, o.weight);
        }

        public abstract void preRender(DebugRenderer instance, PoseStack arg, MultiBufferSource.BufferSource arg2, double d, double e, double f);
    }
    public abstract static class RenderDebugPost implements Comparable<RenderDebugPost>{
        public final int weight;
        public RenderDebugPost(int weight) {
            this.weight = weight;
        }

        @Override
        public int compareTo(@NotNull ClientRenderEventHandlers.RenderDebugPost o) {
            return Integer.compare(this.weight, o.weight);
        }

        public abstract void postRender(DebugRenderer instance, PoseStack arg, MultiBufferSource.BufferSource arg2, double d, double e, double f);
    }
    public abstract static class RenderEntityPre implements Comparable<RenderEntityPre>{
        public final int weight;
        public RenderEntityPre(int weight) {
            this.weight = weight;
        }

        @Override
        public int compareTo(@NotNull ClientRenderEventHandlers.RenderEntityPre o) {
            return Integer.compare(this.weight, o.weight);
        }

        public abstract void preRender(
                PoseStack poseStack, float f, long l, boolean bl, Camera camera, GameRenderer gameRenderer, LightTexture lightTexture, Matrix4f matrix4f
        );
    }
}
