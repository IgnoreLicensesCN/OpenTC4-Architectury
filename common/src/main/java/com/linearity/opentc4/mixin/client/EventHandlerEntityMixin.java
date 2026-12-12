package com.linearity.opentc4.mixin.client;


import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.architectury.event.events.client.ClientTickEvent;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.lib.effects.effectshaderhandlers.BlurredVisionShaderHandler;
import thaumcraft.common.lib.effects.effectshaderhandlers.DeathGazeShaderHandler;
import thaumcraft.common.lib.effects.effectshaderhandlers.SunScornedShaderHandler;
import thaumcraft.common.lib.effects.effectshaderhandlers.UnnaturalHungerShaderHandler;
import thaumcraft.common.lib.events.EventHandlerEntity;

@Environment(EnvType.CLIENT)
@Mixin(EventHandlerEntity.class)
public class EventHandlerEntityMixin {
    @WrapMethod(
            method = "init",
            remap = false
    )
    private static void init(Operation<Void> original) {

        ClientTickEvent.CLIENT_POST.register(mc -> {
            var player = mc.player;
            if (player == null){return;}
            DeathGazeShaderHandler.INSTANCE.tick(player);
            BlurredVisionShaderHandler.INSTANCE.tick(player);
            SunScornedShaderHandler.INSTANCE.tick(player);
            UnnaturalHungerShaderHandler.INSTANCE.tick(player);
        });
        original.call();
    }
}
