package com.linearity.opentc4.mixin.client.clienttickcontext.entity;

import com.linearity.opentc4.mixinattachments.client.cliententity.TaintedSwarmEntityClientAccessor;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.entities.monster.tainted.TaintedSwarmEntity;

@Mixin(TaintedSwarmEntity.class)
public abstract class TaintedSwarmEntityMixin implements TaintedSwarmEntityClientAccessor {
    @Unique
    private final TaintedSwarmEntity.ClientTickContext opentc4$clientTickContext = new TaintedSwarmEntity.ClientTickContext();

    @Override
    public TaintedSwarmEntity.ClientTickContext opentc4$getClientTickContext() {
        return opentc4$clientTickContext;
    }


    @Inject(
            method = "tick",
            at = @At("TAIL")
    )
    private void opentc4$clientTick(CallbackInfo ci){
        var thiz = (TaintedSwarmEntity)(Object) this;
        if (thiz.level().isClientSide) {
            TaintedSwarmEntity.ClientTickContext.clientTick(thiz);
        }
    }
}
