package com.linearity.opentc4.mixininjections.client;

import com.linearity.opentc4.KeyBindingEvents;
import com.linearity.opentc4.client.ClientRenderEventHandlers;
import com.linearity.opentc4.mixininjections.client.item.ElementalPickaxeItemInjection;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.architectury.event.events.client.ClientGuiEvent;
import dev.architectury.event.events.client.ClientTickEvent;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.debug.DebugRenderer;
import thaumcraft.common.lib.effects.effectshaderhandlers.BlurredVisionMobEffectShaderHandler;
import thaumcraft.common.lib.effects.effectshaderhandlers.DeathGazeMobEffectShaderHandler;
import thaumcraft.common.lib.effects.effectshaderhandlers.SunScornedMobEffectShaderHandler;
import thaumcraft.common.lib.effects.effectshaderhandlers.UnnaturalHungerMobEffectShaderHandler;

import static com.linearity.opentc4.client.ClientRenderEventHandlers.RENDER_DEBUG_PRE;
import static com.linearity.opentc4.client.ClientRenderEventHandlers.RENDER_LEVEL_POST;

@Environment(EnvType.CLIENT)
public class EventHandlerEntityInjection {

    public static void initClientSide(){
        ClientTickEvent.CLIENT_POST.register(mc -> {
            var player = mc.player;
            if (player == null) {
                return;
            }
            DeathGazeMobEffectShaderHandler.INSTANCE.tick(player);
            BlurredVisionMobEffectShaderHandler.INSTANCE.tick(player);
            SunScornedMobEffectShaderHandler.INSTANCE.tick(player);
            UnnaturalHungerMobEffectShaderHandler.INSTANCE.tick(player);
        });
        RENDER_DEBUG_PRE.registerListener(new ClientRenderEventHandlers.RenderDebugPre(100) {
            @Override
            public void preRender(DebugRenderer instance, PoseStack arg, MultiBufferSource.BufferSource arg2, double d, double e, double f) {
                ElementalPickaxeItemInjection.renderElementalPickaxeInfo(Minecraft.getInstance().getDeltaFrameTime(), arg,arg2);
            }
        });
        ClientGuiEvent.RENDER_HUD.register((graphics, tickDelta) -> {
            KeyBindingEvents.prepareAndRenderFocusChange(graphics,tickDelta);
        });
        RENDER_LEVEL_POST.registerListener(new ClientRenderEventHandlers.RenderLevelPost(1000) {
            @Override
            public void postRender(float tickDelta, PoseStack poseStack) {
                DeathGazeMobEffectShaderHandler.INSTANCE.render(tickDelta);
                BlurredVisionMobEffectShaderHandler.INSTANCE.render(tickDelta);
                SunScornedMobEffectShaderHandler.INSTANCE.render(tickDelta);
                UnnaturalHungerMobEffectShaderHandler.INSTANCE.render(tickDelta);
            }
        });
    }
}
