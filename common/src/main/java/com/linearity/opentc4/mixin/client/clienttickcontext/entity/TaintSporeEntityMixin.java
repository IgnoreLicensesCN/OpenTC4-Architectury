package com.linearity.opentc4.mixin.client.clienttickcontext.entity;

import com.linearity.opentc4.mixinattachments.client.cliententity.TaintSporeEntityClientAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.entities.monster.tainted.TaintSporeEntity;

@Mixin(TaintSporeEntity.class)
public abstract class TaintSporeEntityMixin implements TaintSporeEntityClientAccessor {
    @Unique
    private final TaintSporeEntity.ClientTickContext opentc4$clientTickContext = new TaintSporeEntity.ClientTickContext();

    @Override
    public TaintSporeEntity.ClientTickContext opentc4$getClientTickContext() {
        return opentc4$clientTickContext;
    }

    @Inject(
            method = "tick",
            at = @At("TAIL")
    )
    private void opentc4$clientTick(CallbackInfo ci){
        var thiz = (TaintSporeEntity)(Object) this;
        if (thiz.level().isClientSide) {
            TaintSporeEntity.ClientTickContext.clientTick(thiz);
        }
    }
}
