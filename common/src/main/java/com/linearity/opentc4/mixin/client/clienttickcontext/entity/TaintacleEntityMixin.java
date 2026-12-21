package com.linearity.opentc4.mixin.client.clienttickcontext.entity;

import com.linearity.opentc4.mixinattachments.client.cliententity.TaintacleEntityClientAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.entities.monster.tainted.TaintacleEntity;

@Mixin(TaintacleEntity.class)
public abstract class TaintacleEntityMixin implements TaintacleEntityClientAccessor {
    @Unique
    private final TaintacleEntity.ClientTickContext opentc4$clientTickContext = new TaintacleEntity.ClientTickContext();

    @Override
    public TaintacleEntity.ClientTickContext opentc4$getClientTickContext() {
        return opentc4$clientTickContext;
    }

    @Inject(
            method = "tick",
            at = @At("TAIL")
    )
    private void opentc4$clientTick(CallbackInfo ci){
        var thiz = (TaintacleEntity)(Object) this;
        if (thiz.level().isClientSide) {
            TaintacleEntity.ClientTickContext.clientTick(thiz);
        }
    }
}
