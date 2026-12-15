package com.linearity.opentc4.mixin.client.render.particle;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Map;

import static thaumcraft.client.renderers.item.RenderUtils.FORCE_LOAD_PARTICLES;

@Mixin(ParticleEngine.class)
public class ParticleEngineMixin {
    @Shadow
    @Final
    private Map<ResourceLocation, ParticleEngine.MutableSpriteSet> spriteSets;
    @WrapMethod(
            method = "registerProviders"
    )
    private void opentc4$registerProviders(Operation<Void> original) {
        original.call();
        for(var forceLoadResLoc: FORCE_LOAD_PARTICLES){
            spriteSets.put(forceLoadResLoc,new ParticleEngine.MutableSpriteSet());
        }
    }
}
