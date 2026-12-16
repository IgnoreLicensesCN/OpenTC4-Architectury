package com.linearity.opentc4.mixin;

import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;

import static com.linearity.opentc4.OpenTC4.afterOnDatapackReload;
import static com.linearity.opentc4.OpenTC4.onDatapackReload;

@Mixin(value = MinecraftServer.class)
public class MinecraftServerMixin {
//    @Inject(method = "reloadResources", at = @At("TAIL"))
//    private void opentc4$endResourceReload(Collection<String> collection, CallbackInfoReturnable<CompletableFuture<Void>> cir) {
//        cir.getReturnValue().handleAsync((value, throwable) -> {
//            // Hook into fail
////            ServerLifecycleEvents.END_DATA_PACK_RELOAD.invoker().endDataPackReload((MinecraftServer) (Object) this, this.resourceManagerHolder.resourceManager(), throwable == null);
//            onDatapackReload();
//            return value;
//        }, (MinecraftServer) (Object) this);
//    }

}
