package com.linearity.opentc4.mixin.client.render;

import com.linearity.opentc4.mixinattachments.BlockEntityWithoutLevelRendererAccessor;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.ShieldModel;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.TridentModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.entity.*;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.client.renderers.item.itembe.BlockEntityProviderWithoutLevelProviderByItemContext;

import java.util.Map;

import static thaumcraft.client.renderers.item.itembe.BlockEntityProviderWithoutLevelProviderByItemContext.RENDERABLE_BE_PROVIDERS_FOR_ITEMS;


@Mixin(BlockEntityWithoutLevelRenderer.class)
public class BlockEntityWithoutLevelRendererMixin implements BlockEntityWithoutLevelRendererAccessor {

    @Override
    public ChestBlockEntity opentc4$getChest() {
        return chest;
    }

    @Override
    public ChestBlockEntity opentc4$getTrappedChest() {
        return trappedChest;
    }

    @Override
    public EnderChestBlockEntity opentc4$getEnderChest() {
        return enderChest;
    }

    @Override
    public BannerBlockEntity opentc4$getBanner() {
        return banner;
    }

    @Override
    public BedBlockEntity opentc4$getBed() {
        return bed;
    }

    @Override
    public ConduitBlockEntity opentc4$getConduit() {
        return conduit;
    }

    @Override
    public DecoratedPotBlockEntity opentc4$getDecoratedPot() {
        return decoratedPot;
    }

    @Override
    public ShieldModel opentc4$getShieldModel() {
        return shieldModel;
    }

    @Override
    public TridentModel opentc4$getTridentModel() {
        return tridentModel;
    }

    @Override
    public Map<SkullBlock.Type, SkullModelBase> opentc4$getSkullModels() {
        return skullModels;
    }

    @Override
    public BlockEntityRenderDispatcher opentc4$getBlockEntityRenderDispatcher() {
        return blockEntityRenderDispatcher;
    }

    @Override
    public EntityModelSet opentc4$getEntityModelSet() {
        return entityModelSet;
    }

    @Shadow
    @Final
    private BlockEntityRenderDispatcher blockEntityRenderDispatcher;

    @Shadow
    @Final
    private EntityModelSet entityModelSet;

    @Shadow
    private Map<SkullBlock.Type, SkullModelBase> skullModels;

    @Shadow
    private TridentModel tridentModel;

    @Shadow
    private ShieldModel shieldModel;

    @Shadow
    @Final
    private DecoratedPotBlockEntity decoratedPot;

    @Shadow
    @Final
    private ConduitBlockEntity conduit;

    @Shadow
    @Final
    private BedBlockEntity bed;

    @Shadow
    @Final
    private BannerBlockEntity banner;

    @Shadow
    @Final
    private EnderChestBlockEntity enderChest;

    @Shadow
    @Final
    private ChestBlockEntity trappedChest;

    @Shadow
    @Final
    private ChestBlockEntity chest;

    @WrapMethod(
            method = "renderByItem"
    )
    private <E extends BlockEntity> void opentc4$renderByItem$injectBlockEntityIfPossible(
            ItemStack itemStack,
            ItemDisplayContext itemDisplayContext,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int i,
            int j,
            Operation<Void> original
    ) {
        if (RENDERABLE_BE_PROVIDERS_FOR_ITEMS.get(itemStack.getItem())
                instanceof BlockEntityProviderWithoutLevelProviderByItemContext provider) {
            var be = provider.getBlockEntityFor(itemStack, itemDisplayContext);
            if (be != null) {
                this.blockEntityRenderDispatcher.renderItem(be, poseStack, multiBufferSource, i, j);
                return;
            }
        }
        original.call(itemStack, itemDisplayContext, poseStack, multiBufferSource, i, j);
    }
}
