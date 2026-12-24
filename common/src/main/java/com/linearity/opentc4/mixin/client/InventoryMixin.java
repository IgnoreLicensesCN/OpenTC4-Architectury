package com.linearity.opentc4.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$extendCachedObject;
import static thaumcraft.client.renderers.item.ItemStackHeldByEntityFakeField.setItemStackHeldBy;

@Environment(EnvType.CLIENT)
@Mixin(Inventory.class)
public abstract class InventoryMixin {
    @Shadow
    @Final
    public Player player;

    @Shadow
    public abstract ItemStack getItem(int i);

    @WrapMethod(
            method = "setItem"
    )
    private void opentc4$setItemStackHeldBy(int i, ItemStack itemStack, Operation<Void> original){
        var old = getItem(i);
        if (!old.isEmpty()){
            opentc4$extendCachedObject(old,itemStack);
        }
        setItemStackHeldBy(player,itemStack);
        original.call(i,itemStack);
    }
}
