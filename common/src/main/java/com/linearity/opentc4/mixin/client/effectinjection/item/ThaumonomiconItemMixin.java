package com.linearity.opentc4.mixin.client.effectinjection.item;

import com.linearity.opentc4.mixininjections.client.item.ThaumonomiconItemInjection;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.items.misc.ThaumonomiconItem;

@Environment(EnvType.CLIENT)
@Mixin(ThaumonomiconItem.class)
public class ThaumonomiconItemMixin {
    @WrapMethod(
            method = "openThaumonomiconScreen",
            remap = false
    )
    private static void opentc4$openScreen(Operation<Void> original){
        ThaumonomiconItemInjection.openThaumonomiconScreen();
    }
}
