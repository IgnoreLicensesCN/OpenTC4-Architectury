package com.linearity.opentc4.mixin.client.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.renderers.item.ItemRenderListener;

import static thaumcraft.client.renderers.item.RenderUtils.ITEM_RENDERERS;


@Mixin(ItemRenderer.class)
public class ItemRendererMixin {

    @WrapMethod(method = "render")
    private void opentc4$render(ItemStack itemStack, ItemDisplayContext itemDisplayContext, boolean bl, PoseStack poseStack, MultiBufferSource multiBufferSource, int i, int j, BakedModel bakedModel, Operation<Void> original) {
        if (itemStack != null && !itemStack.isEmpty()) {
            var item = itemStack.getItem();
            var rendererList = ITEM_RENDERERS.get(item);
            if (rendererList != null) {
                var ctx = new ItemRenderListener.Context(itemStack,itemDisplayContext,bl,poseStack,multiBufferSource,i,j,bakedModel,original);
                for (var renderer:rendererList.getListeners()){
                    if (renderer != null){
                        if (renderer.render(ctx)){
                            return;
                        }
                    }
                }
                original.call(ctx.itemStack,ctx.itemDisplayContext,ctx.bl,ctx.poseStack,ctx.multiBufferSource,ctx.light,ctx.overlay,ctx.bakedModel);
                return;
            }
        }
        original.call(itemStack,itemDisplayContext,bl,poseStack,multiBufferSource,i,j,bakedModel);
    }
}

