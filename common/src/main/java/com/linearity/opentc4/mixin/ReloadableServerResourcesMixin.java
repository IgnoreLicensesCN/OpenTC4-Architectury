package com.linearity.opentc4.mixin;

import com.linearity.opentc4.OpenTC4ServerResources;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.server.ReloadableServerResources;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.List;

@Mixin(ReloadableServerResources.class)
public class ReloadableServerResourcesMixin {
    @Unique
    private final OpenTC4ServerResources opentc4$additionalServerResources = new OpenTC4ServerResources();
    @ModifyReturnValue(
            method = "listeners",
            at = @At("RETURN")
    )
    private List<PreparableReloadListener> opentc4$addServerDataListeners(List<PreparableReloadListener> original){
        var toAdd = opentc4$additionalServerResources.listeners();
        if (original.getClass() == ArrayList.class) {//if we're lucky enough...
            original.addAll(toAdd);
            return original;
        }
        var result = new ArrayList<PreparableReloadListener>(original.size() + toAdd.size());
        result.addAll(original);
        result.addAll(opentc4$additionalServerResources.listeners());
        return result;
    }
}
