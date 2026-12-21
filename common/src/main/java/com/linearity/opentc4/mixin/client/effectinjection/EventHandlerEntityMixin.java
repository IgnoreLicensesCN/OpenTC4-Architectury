package com.linearity.opentc4.mixin.client.effectinjection;


import com.linearity.opentc4.mixininjections.client.EventHandlerEntityInjection;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.lib.events.EventHandlerEntity;

@Environment(EnvType.CLIENT)
@Mixin(EventHandlerEntity.class)
public class EventHandlerEntityMixin {
    @WrapMethod(
            method = "init",
            remap = false
    )
    private static void thaumcraft$init(Operation<Void> original) {
        EventHandlerEntityInjection.initClientSide();
        original.call();
    }
}
