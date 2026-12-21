package com.linearity.opentc4.mixin.client.effectinjection.item;

import com.linearity.opentc4.mixin.client.accessors.ItemRendererAccessor;
import com.linearity.opentc4.mixinattachments.BakedQuadCachedItem;
import com.linearity.opentc4.mixininjections.client.item.ThaumcraftWandCapItemInjection;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import thaumcraft.common.items.abstracts.IRenderableComponentItem;
import thaumcraft.common.items.wands.componentbase.ThaumcraftWandCapItem;

import static thaumcraft.client.renderers.item.AbstractWandCastingItemRenderer.Context;

@Environment(EnvType.CLIENT)
@Mixin(ThaumcraftWandCapItem.class)
public class ThaumcraftWandCapItemMixin implements BakedQuadCachedItem, IRenderableComponentItem {
    @Unique
    private final ThaumcraftWandCapItemInjection.WandCapResourceLocationField opentc4$resourceLocations = new ThaumcraftWandCapItemInjection.WandCapResourceLocationField();


    @Override
    public ResourceLocation opentc4$getComponentModelResourceLocation(ItemStack stack, ItemStack parentStack, @Nullable ResourceLocation parentExpectedType) {
        return ThaumcraftWandCapItemInjection.opentc4$getComponentModelResourceLocation(opentc4$resourceLocations, (Item) (Object) this, stack, parentStack, parentExpectedType);
    }

    @Override
    public ResourceLocation opentc4$initComponentModelResourceLocation(ItemStack stack, ItemStack parentStack, @Nullable ResourceLocation parentExpectedType) {
        var item = (Item) (Object) this;
        return ThaumcraftWandCapItemInjection.opentc4$initComponentModelResourceLocation(item, stack, parentStack, parentExpectedType);
    }


    @Override
    public void opentc4$renderAsComponent(BakedModel model, ItemRendererAccessor renderer, ItemStack capStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, @Nullable ResourceLocation renderType, Context context) {
        ThaumcraftWandCapItemInjection.opentc4$renderAsComponent((Item) (Object) this, model, renderer, capStack, light, overlay, poseStack, consumer, renderType, context);
    }
}
