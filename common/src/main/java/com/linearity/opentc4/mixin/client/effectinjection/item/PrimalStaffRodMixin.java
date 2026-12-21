package com.linearity.opentc4.mixin.client.effectinjection.item;

import com.linearity.opentc4.mixin.client.accessors.ItemRendererAccessor;
import com.linearity.opentc4.mixininjections.client.item.PrimalStaffRodItemInjection;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.renderers.item.AbstractWandCastingItemRenderer;
import thaumcraft.client.renderers.item.ItemRenderListener;
import thaumcraft.common.items.abstracts.IRenderableComponentItem;
import thaumcraft.common.items.wands.rods.staffrods.PrimalStaffRodItem;

import static thaumcraft.client.renderers.item.AbstractWandCastingItemRenderer.DEG_90_RAD;
import static thaumcraft.client.renderers.item.AbstractWandCastingItemRenderer.drawWandRune;

@Environment(EnvType.CLIENT)
@Mixin(PrimalStaffRodItem.class)
public abstract class PrimalStaffRodMixin implements IRenderableComponentItem {
    @Override
    public void opentc4$renderAsComponent(BakedModel model, ItemRendererAccessor renderer, ItemStack componentStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, @Nullable ResourceLocation renderType, ItemRenderListener.Context context) {
        PrimalStaffRodItemInjection.opentc4$renderAsComponent(model, renderer, componentStack, light, overlay, poseStack, consumer, renderType, context);
    }
}
