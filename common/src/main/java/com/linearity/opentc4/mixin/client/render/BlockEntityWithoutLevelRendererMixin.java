package com.linearity.opentc4.mixin.client.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.client.renderers.item.itembe.BlockEntityProviderWithoutLevelProviderByItemContext;

import static thaumcraft.client.renderers.item.itembe.BlockEntityProviderWithoutLevelProviderByItemContext.RENDERABLE_BE_PROVIDERS_FOR_ITEMS;


@Mixin(BlockEntityWithoutLevelRenderer.class)
public class BlockEntityWithoutLevelRendererMixin {
    @Shadow
    @Final
    private BlockEntityRenderDispatcher blockEntityRenderDispatcher;

    @WrapMethod(
            method = "renderByItem"
    )
    private <E extends BlockEntity> void opentc4$renderByItem$injectBlockEntityIfPossible(
            ItemStack itemStack, ItemDisplayContext itemDisplayContext, PoseStack poseStack, MultiBufferSource multiBufferSource, int i, int j, Operation<Void> original
    ){
        if (RENDERABLE_BE_PROVIDERS_FOR_ITEMS.get(itemStack.getItem()) instanceof BlockEntityProviderWithoutLevelProviderByItemContext provider){
            var be = provider.getBlockEntityFor(itemStack,itemDisplayContext);
            if (be != null){
                this.blockEntityRenderDispatcher.renderItem(be, poseStack, multiBufferSource, i, j);
                return;
            }
        }
        original.call(itemStack,itemDisplayContext,poseStack,multiBufferSource,i,j);
    }
}
