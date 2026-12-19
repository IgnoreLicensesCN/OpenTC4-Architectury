package com.linearity.opentc4.client;

import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.architectury.event.Event;
import dev.architectury.event.EventFactory;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
public final class ClientRenderLevelEvent {

    public static final ListenerManager<RenderLevelPre> RENDER_LEVEL_PRE = new ListenerManager<>();
    public static final ListenerManager<RenderLevelPost> RENDER_LEVEL_POST = new ListenerManager<>();
    public abstract static class RenderLevelPre implements Comparable<RenderLevelPre>{
        public final int weight;
        public RenderLevelPre(int weight) {
            this.weight = weight;
        }

        @Override
        public int compareTo(@NotNull ClientRenderLevelEvent.RenderLevelPre o) {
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
        public int compareTo(@NotNull ClientRenderLevelEvent.RenderLevelPost o) {
            return Integer.compare(this.weight, o.weight);
        }

        public abstract void postRender(float tickDelta, PoseStack poseStack);
    }
}
