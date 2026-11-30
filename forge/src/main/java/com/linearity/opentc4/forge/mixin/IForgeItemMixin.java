package com.linearity.opentc4.forge.mixin;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.common.extensions.IForgeItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thaumcraft.common.items.abstracts.ISwordLikeItem;

@Mixin(IForgeItem.class)
public class IForgeItemMixin {
    @Inject(
            method = "canPerformAction",
            at = @At("HEAD"),
            cancellable = true
    )
    public void opentc4$canPerformAction(ItemStack stack, ToolAction toolAction, CallbackInfoReturnable<Boolean> cir) {
        if (toolAction.equals(ToolActions.SWORD_SWEEP) && this instanceof ISwordLikeItem){
            cir.setReturnValue(true);
        }
    }
}
