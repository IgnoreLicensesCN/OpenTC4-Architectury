package com.linearity.opentc4.mixin.client.render;

import com.linearity.opentc4.OpenTC4CommonProxy;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.architectury.platform.Platform;
import dev.architectury.utils.Env;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.api.aspects.Aspect;

@Environment(EnvType.CLIENT)
@Mixin(Aspect.class)
public class AspectMixin {

    @WrapMethod(
            method = "getNameFor",
            remap = false
    )
    private Component opentc4$getNameFor(LivingEntity living, Operation<Component> original){
        if (living == null && Platform.getEnvironment() == Env.CLIENT) {
            living = OpenTC4CommonProxy.INSTANCE.getLocalPlayer();
        }
        return original.call(living);
    }

    @WrapMethod(
            method = "getLatinNameColoredFor",
            remap = false
    )
    private Component opentc4$getLatinNameFor(LivingEntity living, Operation<Component> original){
        if (living == null && Platform.getEnvironment() == Env.CLIENT) {
            living = OpenTC4CommonProxy.INSTANCE.getLocalPlayer();
        }
        return original.call(living);
    }
}
