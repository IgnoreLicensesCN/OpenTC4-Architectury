package com.linearity.opentc4.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$extendCachedObject;

@Environment(EnvType.CLIENT)
@Mixin(AbstractContainerMenu.class)
public abstract class AbstractContainerMenuMixin {

    @Shadow
    public abstract Slot getSlot(int i);

    @WrapMethod(
            method = "setItem"
    )
    private void opentc4$extendFakeField(
            int i,
            int j,
            ItemStack itemStack,
            Operation<Void> original
    ){
        var old = this.getSlot(i).getItem();
        if (!old.isEmpty()){
            opentc4$extendCachedObject(old,itemStack);
        }
        original.call(i,j,itemStack);
    }
}
