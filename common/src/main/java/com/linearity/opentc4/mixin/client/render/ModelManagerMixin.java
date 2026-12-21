package com.linearity.opentc4.mixin.client.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Mixin;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

import static thaumcraft.client.renderers.ThaumcraftRenderers.LAST_RELOAD_MODEL_TIMESTAMP;

@Mixin(ModelManager.class)
public class ModelManagerMixin {
    @WrapMethod(
            method = "reload"
    )
    private CompletableFuture<Void> recordReloadTimestamp(
            PreparableReloadListener.PreparationBarrier preparationBarrier,
            ResourceManager resourceManager,
            ProfilerFiller profilerFiller,
            ProfilerFiller profilerFiller2,
            Executor executor,
            Executor executor2,
            Operation<CompletableFuture<Void>> original) {

        return original.call(preparationBarrier,resourceManager, profilerFiller, profilerFiller2, executor, executor2).thenRunAsync(() -> LAST_RELOAD_MODEL_TIMESTAMP.set(System.currentTimeMillis()));
    }
}
