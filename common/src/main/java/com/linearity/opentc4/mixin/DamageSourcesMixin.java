package com.linearity.opentc4.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thaumcraft.common.entities.abstracts.IMobAttackDamageTypeReplaceable;
import thaumcraft.common.entities.projectile.AspectArrowEntity;

import static thaumcraft.common.entities.projectile.AspectArrowEntity.AspectArrowManager.aspectArrowModifyDamageSource;

@Mixin(DamageSources.class)
public abstract class DamageSourcesMixin {

    @Shadow
    protected abstract DamageSource source(ResourceKey<DamageType> resourceKey,@Nullable Entity e);
    @Shadow
    protected abstract DamageSource source(ResourceKey<DamageType> resourceKey,@Nullable Entity e0,@Nullable Entity e);

    @WrapMethod(
            method = "mobAttack"
    )
    private DamageSource opentc4$mobDamageSourceReplacement(LivingEntity livingEntity, Operation<DamageSource> original) {
        if (livingEntity instanceof IMobAttackDamageTypeReplaceable replaceable){
            return source(replaceable.replaceDamageTypeWith(),livingEntity);
        }
        return original.call(livingEntity);
    }

    @Inject(
            method = "arrow",
            at = @At("HEAD"),
            cancellable = true
    )
    private void opentc4$modifyArrowDamageSource(
            AbstractArrow abstractArrow,
            Entity entity,
            CallbackInfoReturnable<DamageSource> cir){
        if (abstractArrow instanceof AspectArrowEntity aspectArrow){
            var damageSource = aspectArrowModifyDamageSource(aspectArrow, entity, cir);
            cir.setReturnValue(this.source(damageSource, aspectArrow, entity));
        }
    }
}
