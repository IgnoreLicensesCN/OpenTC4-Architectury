package com.linearity.opentc4.mixininjections.client.item;

import com.linearity.opentc4.mixin.client.accessors.ItemRendererAccessor;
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
import thaumcraft.client.renderers.item.AbstractWandCastingItemRenderer;
import thaumcraft.client.renderers.item.ItemRenderListener;
import thaumcraft.common.items.abstracts.IRenderableComponentItem;

import static thaumcraft.client.renderers.item.AbstractWandCastingItemRenderer.DEG_90_RAD;
import static thaumcraft.client.renderers.item.AbstractWandCastingItemRenderer.drawWandRune;

@Environment(EnvType.CLIENT)
public class PrimalStaffRodItemInjection {
    public static void opentc4$renderAsComponent(BakedModel model, ItemRendererAccessor renderer, ItemStack componentStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, @Nullable ResourceLocation renderType, ItemRenderListener.Context context) {
        IRenderableComponentItem.renderModelListsAsComponent(model, renderer, componentStack, light, overlay, poseStack, consumer, renderType, context);
        PrimalStaffRodItemInjection.renderRune(model, renderer, componentStack, light, overlay, poseStack, consumer, renderType, context);
    }
    public static void renderRune(BakedModel model, ItemRendererAccessor renderer, ItemStack componentStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, @Nullable ResourceLocation renderType, ItemRenderListener.Context context){
        if(Minecraft.getInstance().player != null) {
            var particleVC = context.multiBufferSource.getBuffer(RenderType.entityTranslucent(TextureAtlas.LOCATION_PARTICLES));
            poseStack.pushPose();
            var m4f = poseStack.last().pose();
            for (int rot = 0; rot < 4; ++rot) {
                float tickCount = Minecraft.getInstance().getFrameTime() + Minecraft.getInstance().player.tickCount + (System.identityHashCode(componentStack) % 16);
                m4f.rotateY(DEG_90_RAD);
                for (int a = 0; a < 14; ++a) {
                    int rune = (a + rot * 3) % 16;
                    drawWandRune(particleVC, context, 0.36F + a * 0.14F, -0.01F, -0.08, rune, tickCount * 1.5F);
                }
            }
            poseStack.popPose();
            context.multiBufferSource.getBuffer(AbstractWandCastingItemRenderer.WAND_COMPONENT_RENDER_TYPE);
        }
    }
}
