package com.linearity.opentc4.mixin.client.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.client.renderers.IKeepItemStackOnHandRenderUpdateItem;

@Mixin(ItemInHandRenderer.class)
public abstract class ItemInHandRendererMixin {

    @Shadow
    private ItemStack mainHandItem;

    @Shadow
    private ItemStack offHandItem;

    @WrapMethod(
            method = "tick"
    )
    private void opentc4$keepTagForItem(Operation<Void> original){
        var player = Minecraft.getInstance().player;
        if (player != null) {
            {
                ItemStack handStack = player.getMainHandItem();
                if (!ItemStack.matches(this.mainHandItem, handStack)) {
                    if (this.mainHandItem.getItem() == handStack.getItem()
                            && this.mainHandItem.getItem() instanceof IKeepItemStackOnHandRenderUpdateItem keepRenderItem
                            && keepRenderItem.shouldKeepItemStackOnHandRenderUpdate(this.mainHandItem)
                    ) {
                        this.mainHandItem = handStack;
                    }
                }
            }
            {
                ItemStack handStack = player.getOffhandItem();
                if (!ItemStack.matches(this.offHandItem, handStack)) {
                    if (this.offHandItem.getItem() == handStack.getItem()
                            && this.offHandItem.getItem() instanceof IKeepItemStackOnHandRenderUpdateItem keepRenderItem
                            && keepRenderItem.shouldKeepItemStackOnHandRenderUpdate(this.offHandItem)
                    ) {
                        this.offHandItem = handStack;
                    }
                }
            }
        }
        original.call();
    }
}
