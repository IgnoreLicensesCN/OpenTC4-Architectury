package com.linearity.opentc4.mixin.client.clienttickcontext.entity;

import com.linearity.opentc4.mixinattachments.client.cliententity.EldritchGuardianEntityClientAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.entities.monster.boss.EldritchWardenEntity;
import thaumcraft.common.entities.monster.eldritch.EldritchGuardianEntity;


@Mixin(EldritchWardenEntity.class)
public abstract class EldritchWardenEntityMixin implements EldritchGuardianEntityClientAccessor {
    @Unique
    EldritchGuardianEntity.ClientTickContext opentc4$clientTickContext = new EldritchGuardianEntity.ClientTickContext();


    @Override
    public EldritchGuardianEntity.ClientTickContext opentc4$getClientTickContext() {
        return opentc4$clientTickContext;
    }

    @Inject(
            method = "tick",
            at = @At("TAIL")
    )
    private void opentc4$clientTick(CallbackInfo ci){
        var thiz = (EldritchWardenEntity)(Object) this;
        if (thiz.level().isClientSide) {
            EldritchGuardianEntity.ClientTickContext.clientTick(thiz);
        }
    }
}
