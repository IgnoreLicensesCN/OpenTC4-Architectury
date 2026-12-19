package com.linearity.opentc4.mixin.client.effectinjection.item;

import com.linearity.opentc4.mixin.client.accessors.ItemRendererAccessor;
import com.linearity.opentc4.mixinattachments.BakedQuadCachedItem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import thaumcraft.common.items.abstracts.IRenderableComponentItem;
import thaumcraft.common.items.wands.componentbase.ThaumcraftWandCapItem;

import java.util.Objects;

import static thaumcraft.client.renderers.item.AbstractWandCastingItemRenderer.*;

@Environment(EnvType.CLIENT)
@Mixin(ThaumcraftWandCapItem.class)
public class ThaumcraftWandCapItemMixin implements BakedQuadCachedItem, IRenderableComponentItem {
    @Unique
    private ResourceLocation opentc4$wandTop = null;
    @Unique
    private ResourceLocation opentc4$wandBottom = null;
    @Unique
    private ResourceLocation opentc4$staffTop = null;
    @Unique
    private ResourceLocation opentc4$staffBottom = null;
    @Unique
    private ResourceLocation opentc4$sceptreTop = null;
    @Unique
    private ResourceLocation opentc4$sceptreBottom = null;

    @Override
    public ResourceLocation opentc4$getComponentModelResourceLocation(ItemStack stack, ItemStack parentStack, @Nullable ResourceLocation parentExpectedType) {
        if (Objects.equals(parentExpectedType, TYPE_WAND_CAP_TOP)){
            if (opentc4$wandTop == null){
                opentc4$wandTop = opentc4$initComponentModelResourceLocation(stack,parentStack,parentExpectedType);
            }
            return opentc4$wandTop;
        }
        if (Objects.equals(parentExpectedType, TYPE_WAND_CAP_BOTTOM)){
            if (opentc4$wandBottom == null){
                opentc4$wandBottom = opentc4$initComponentModelResourceLocation(stack,parentStack,parentExpectedType);
            }
            return opentc4$wandBottom;
        }
        if (Objects.equals(parentExpectedType, TYPE_STAFF_CAP_TOP)){
            if (opentc4$staffTop == null){
                opentc4$staffTop = opentc4$initComponentModelResourceLocation(stack,parentStack,parentExpectedType);
            }
            return opentc4$staffTop;
        }
        if (Objects.equals(parentExpectedType, TYPE_STAFF_CAP_BOTTOM)){
            if (opentc4$staffBottom == null){
                opentc4$staffBottom = opentc4$initComponentModelResourceLocation(stack,parentStack,parentExpectedType);
            }
            return opentc4$staffBottom;
        }
        if (Objects.equals(parentExpectedType, TYPE_SCEPTRE_CAP_TOP)){
            if (opentc4$sceptreTop == null){
                opentc4$sceptreTop = opentc4$initComponentModelResourceLocation(stack,parentStack,parentExpectedType);
            }
            return opentc4$sceptreTop;
        }
        if (Objects.equals(parentExpectedType, TYPE_SCEPTRE_CAP_BOTTOM)){
            if (opentc4$sceptreBottom == null){
                opentc4$sceptreBottom = opentc4$initComponentModelResourceLocation(stack,parentStack,parentExpectedType);
            }
            return opentc4$sceptreBottom;
        }

        if (opentc4$wandTop == null){
            opentc4$wandTop = opentc4$initComponentModelResourceLocation(stack,parentStack,parentExpectedType);
        }
        return opentc4$wandTop;
    }

    @Override
    public ResourceLocation opentc4$initComponentModelResourceLocation(ItemStack stack, ItemStack parentStack, @Nullable ResourceLocation parentExpectedType) {
        var item = (Item)(Object)this;
        if (Objects.equals(parentExpectedType, TYPE_WAND_CAP_TOP)){
            return new ResourceLocation(item.arch$registryName().getNamespace(),"models/misc/wand_caps/"+item.arch$registryName().getPath()+"/wand_cap_top.json");
        }
        if (Objects.equals(parentExpectedType, TYPE_WAND_CAP_BOTTOM)){
            return new ResourceLocation(item.arch$registryName().getNamespace(),"models/misc/wand_caps/"+item.arch$registryName().getPath()+"/wand_cap_bottom.json");
        }
        if (Objects.equals(parentExpectedType, TYPE_STAFF_CAP_TOP)){
            return new ResourceLocation(item.arch$registryName().getNamespace(),"models/misc/staff_caps/"+item.arch$registryName().getPath()+"/staff_cap_top.json");
        }
        if (Objects.equals(parentExpectedType, TYPE_STAFF_CAP_BOTTOM)){
            return new ResourceLocation(item.arch$registryName().getNamespace(),"models/misc/staff_caps/"+item.arch$registryName().getPath()+"/staff_cap_bottom.json");
        }
        if (Objects.equals(parentExpectedType, TYPE_SCEPTRE_CAP_TOP)){
            return new ResourceLocation(item.arch$registryName().getNamespace(),"models/misc/sceptre_caps/"+item.arch$registryName().getPath()+"/sceptre_cap_top.json");
        }
        if (Objects.equals(parentExpectedType, TYPE_SCEPTRE_CAP_BOTTOM)){
            return new ResourceLocation(item.arch$registryName().getNamespace(),"models/misc/sceptre_caps/"+item.arch$registryName().getPath()+"/sceptre_cap_bottom.json");
        }
        return new ResourceLocation(item.arch$registryName().getNamespace(),"models/misc/wand_caps/"+item.arch$registryName().getPath()+"/wand_cap_top.json");
    }


    @Unique
    private static final float ROT_STEP = (float) Math.toRadians(36.0F);
    @Override
    public void opentc4$renderAsComponent(BakedModel model, ItemRendererAccessor renderer, ItemStack capStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, @Nullable ResourceLocation renderType, Context context) {
        IRenderableComponentItem.super.opentc4$renderAsComponent(model, renderer, capStack, light, overlay, poseStack, consumer, renderType, context);
        if (Objects.equals(renderType, TYPE_SCEPTRE_CAP_TOP)){
            var player = Minecraft.getInstance().player;
            if (player != null){
                var randomOffset = System.identityHashCode(capStack) % 36 + Minecraft.getInstance().getFrameTime();
                float tickCount = player.tickCount + randomOffset;
                var particleVC = context.multiBufferSource.getBuffer(RenderType.entityTranslucent(TextureAtlas.LOCATION_PARTICLES));
                poseStack.pushPose();
                Matrix4f mat = poseStack.last().pose();
                mat.rotateY(tickCount * Mth.DEG_TO_RAD);
                for(int rot = 0; rot < 10; ++rot) {
                    mat.rotateY(ROT_STEP);
                    drawWandRune(particleVC,context,0.16, -0.01F, -0.125F, rot, tickCount);
                }
                poseStack.popPose();
                context.multiBufferSource.getBuffer(WAND_COMPONENT_RENDER_TYPE);
            }
        }
    }
}
