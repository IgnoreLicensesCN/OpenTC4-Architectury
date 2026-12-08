package com.linearity.opentc4.mixin.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.client.renderers.item.ItemRenderListener;

import static thaumcraft.client.renderers.item.RenderUtils.ITEM_RENDERERS;


@Mixin(ItemRenderer.class)
public class ItemRendererMixin {

    @Inject(method = "render",
            at = @At("HEAD"),
            cancellable = true)
    private void opentc4$render(ItemStack itemStack, ItemDisplayContext itemDisplayContext, boolean bl, PoseStack poseStack, MultiBufferSource multiBufferSource, int i, int j, BakedModel bakedModel, CallbackInfo ci) {
        if (itemStack != null && !itemStack.isEmpty()) {
            var item = itemStack.getItem();
            var rendererList = ITEM_RENDERERS.get(item);
            if (rendererList != null) {
                var ctx = new ItemRenderListener.Context(itemStack,itemDisplayContext,bl,poseStack,multiBufferSource,i,j,bakedModel);
                for (var renderer:rendererList.getListeners()){
                    if (renderer != null){
                        if (renderer.render(ctx)){
                            ci.cancel();
                            return;
                        }
                    }
                }
            }
        }
    }
}

