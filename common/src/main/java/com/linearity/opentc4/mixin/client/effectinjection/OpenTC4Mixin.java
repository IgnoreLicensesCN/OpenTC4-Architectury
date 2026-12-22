package com.linearity.opentc4.mixin.client.effectinjection;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.mixininjections.client.OpenTC4Injection;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.spongepowered.asm.mixin.Mixin;

@Environment(EnvType.CLIENT)
@Mixin(OpenTC4.class)
public class OpenTC4Mixin {
    @WrapMethod(
            method = "onInitializeClient",
            remap = false
    )
    private static void opentc4$onInitializeClient(Operation<Void> original) {
        OpenTC4Injection.initializeClient();
        original.call();
    }
}
