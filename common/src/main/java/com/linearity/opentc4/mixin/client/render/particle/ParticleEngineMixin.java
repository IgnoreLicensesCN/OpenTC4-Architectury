package com.linearity.opentc4.mixin.client.render.particle;

import com.linearity.opentc4.client.ICrackOverrideBlock;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static thaumcraft.client.fx.migrated.ThaumcraftParticle.PARTICLE_TYPES;
import static thaumcraft.client.renderers.item.RenderUtils.FORCE_LOAD_PARTICLES;

@Mixin(ParticleEngine.class)
public class ParticleEngineMixin {
    @Mutable
    @Shadow
    @Final
    private static List<ParticleRenderType> RENDER_ORDER;

    @Inject(
            method = "<clinit>",
            at = @At("TAIL")
    )
    private static void opentc4$modifiableRenderOrder(CallbackInfo ci) {
        RENDER_ORDER = new ArrayList<>(RENDER_ORDER);
        RENDER_ORDER.addAll(PARTICLE_TYPES);
    }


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

    @WrapMethod(
            method = "crack"
    )
    private void opentc4$crackOverride(BlockPos blockPos, Direction direction, Operation<Void> original){
        var lvl = Minecraft.getInstance().level;
        if (lvl != null){
            var state = lvl.getBlockState(blockPos);
            if (state.getBlock() instanceof ICrackOverrideBlock overrideBlock){
                overrideBlock.opentc4$crackOverride(lvl,blockPos,direction);
                return;
            }
        }
        original.call(blockPos, direction);
    }
}
