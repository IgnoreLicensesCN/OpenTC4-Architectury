package com.linearity.opentc4.mixin.client;


import com.linearity.opentc4.client.ClientRenderLevelEvent;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.authlib.minecraft.client.MinecraftClient;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.architectury.event.EventResult;
import dev.architectury.event.events.client.ClientGuiEvent;
import dev.architectury.event.events.client.ClientTickEvent;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.DeathScreen;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.lib.effects.effectshaderhandlers.BlurredVisionMobEffectShaderHandler;
import thaumcraft.common.lib.effects.effectshaderhandlers.DeathGazeMobEffectShaderHandler;
import thaumcraft.common.lib.effects.effectshaderhandlers.SunScornedMobEffectShaderHandler;
import thaumcraft.common.lib.effects.effectshaderhandlers.UnnaturalHungerMobEffectShaderHandler;
import thaumcraft.common.lib.events.EventHandlerEntity;

import static com.linearity.opentc4.client.ClientRenderLevelEvent.RENDER_LEVEL_POST;

@Environment(EnvType.CLIENT)
@Mixin(EventHandlerEntity.class)
public class EventHandlerEntityMixin {
    @WrapMethod(
            method = "init",
            remap = false
    )
    private static void thaumcraft$init(Operation<Void> original) {
        ClientTickEvent.CLIENT_POST.register(mc -> {
            var player = mc.player;
            if (player == null){return;}
            DeathGazeMobEffectShaderHandler.INSTANCE.tick(player);
            BlurredVisionMobEffectShaderHandler.INSTANCE.tick(player);
            SunScornedMobEffectShaderHandler.INSTANCE.tick(player);
            UnnaturalHungerMobEffectShaderHandler.INSTANCE.tick(player);
        });
        original.call();
        RENDER_LEVEL_POST.registerListener(new ClientRenderLevelEvent.RenderLevelPost(0) {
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
