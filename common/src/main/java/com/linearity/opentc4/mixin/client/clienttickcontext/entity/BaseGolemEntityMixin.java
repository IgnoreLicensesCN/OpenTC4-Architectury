package com.linearity.opentc4.mixin.client.clienttickcontext.entity;

import com.linearity.opentc4.mixinattachments.client.cliententity.BaseGolemEntityClientAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.entities.golems.BaseGolemEntity;

@Mixin(BaseGolemEntity.class)
public abstract class BaseGolemEntityMixin implements BaseGolemEntityClientAccessor {
    @Unique
    private final BaseGolemEntity.ClientTickContext opentc4$clientTickContext = new BaseGolemEntity.ClientTickContext();

    @Override
    public BaseGolemEntity.ClientTickContext opentc4$getClientTickContext() {
        return opentc4$clientTickContext;
    }

    @Inject(
            method = "tick",
            at = @At("TAIL")
    )
    private void opentc4$clientTick(CallbackInfo ci){
        var thiz = (BaseGolemEntity)(Object) this;
        if (thiz.level().isClientSide) {
            BaseGolemEntity.ClientTickContext.clientTick(thiz);
        }
    }
}
