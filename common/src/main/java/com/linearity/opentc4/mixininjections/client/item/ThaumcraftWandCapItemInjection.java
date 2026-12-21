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
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Unique;
import thaumcraft.common.items.abstracts.IRenderableComponentItem;

import java.util.Objects;

import static thaumcraft.client.renderers.RenderConsts.DEG_36_RAD;
import static thaumcraft.client.renderers.item.AbstractWandCastingItemRenderer.*;

@Environment(EnvType.CLIENT)
public class ThaumcraftWandCapItemInjection {
    public static class WandCapResourceLocationField {
        public ResourceLocation opentc4$wandTop = null;
        public ResourceLocation opentc4$wandBottom = null;
        public ResourceLocation opentc4$staffTop = null;
        public ResourceLocation opentc4$staffBottom = null;
        public ResourceLocation opentc4$sceptreTop = null;
        public ResourceLocation opentc4$sceptreBottom = null;
    }

    public static ResourceLocation opentc4$getComponentModelResourceLocation(WandCapResourceLocationField resourceLocations,Item item, ItemStack stack, ItemStack parentStack, ResourceLocation parentExpectedType){
        if (Objects.equals(parentExpectedType, TYPE_WAND_CAP_TOP)){
            if (resourceLocations.opentc4$wandTop == null){
                resourceLocations.opentc4$wandTop = opentc4$initComponentModelResourceLocation(item,stack,parentStack,parentExpectedType);
            }
            return resourceLocations.opentc4$wandTop;
        }
        if (Objects.equals(parentExpectedType, TYPE_WAND_CAP_BOTTOM)){
            if (resourceLocations.opentc4$wandBottom == null){
                resourceLocations.opentc4$wandBottom = opentc4$initComponentModelResourceLocation(item,stack,parentStack,parentExpectedType);
            }
            return resourceLocations.opentc4$wandBottom;
        }
        if (Objects.equals(parentExpectedType, TYPE_STAFF_CAP_TOP)){
            if (resourceLocations.opentc4$staffTop == null){
                resourceLocations.opentc4$staffTop = opentc4$initComponentModelResourceLocation(item,stack,parentStack,parentExpectedType);
            }
            return resourceLocations.opentc4$staffTop;
        }
        if (Objects.equals(parentExpectedType, TYPE_STAFF_CAP_BOTTOM)){
            if (resourceLocations.opentc4$staffBottom == null){
                resourceLocations.opentc4$staffBottom = opentc4$initComponentModelResourceLocation(item,stack,parentStack,parentExpectedType);
            }
            return resourceLocations.opentc4$staffBottom;
        }
        if (Objects.equals(parentExpectedType, TYPE_SCEPTRE_CAP_TOP)){
            if (resourceLocations.opentc4$sceptreTop == null){
                resourceLocations.opentc4$sceptreTop = opentc4$initComponentModelResourceLocation(item,stack,parentStack,parentExpectedType);
            }
            return resourceLocations.opentc4$sceptreTop;
        }
        if (Objects.equals(parentExpectedType, TYPE_SCEPTRE_CAP_BOTTOM)){
            if (resourceLocations.opentc4$sceptreBottom == null){
                resourceLocations.opentc4$sceptreBottom = opentc4$initComponentModelResourceLocation(item,stack,parentStack,parentExpectedType);
            }
            return resourceLocations.opentc4$sceptreBottom;
        }

        if (resourceLocations.opentc4$wandTop == null){
            resourceLocations.opentc4$wandTop = opentc4$initComponentModelResourceLocation(item,stack,parentStack,parentExpectedType);
        }
        return resourceLocations.opentc4$wandTop;
    }


    public static ResourceLocation opentc4$initComponentModelResourceLocation(Item item, ItemStack stack, ItemStack parentStack, ResourceLocation parentExpectedType) {
        ResourceLocation itemID = item.arch$registryName();
        assert itemID != null;

        if (Objects.equals(parentExpectedType, TYPE_WAND_CAP_TOP)) {
            return new ResourceLocation(item.arch$registryName().getNamespace(), "models/misc/wand_caps/" + item.arch$registryName().getPath() + "/wand_cap_top.json");
        }
        if (Objects.equals(parentExpectedType, TYPE_WAND_CAP_BOTTOM)) {
            return new ResourceLocation(item.arch$registryName().getNamespace(), "models/misc/wand_caps/" + item.arch$registryName().getPath() + "/wand_cap_bottom.json");
        }
        if (Objects.equals(parentExpectedType, TYPE_STAFF_CAP_TOP)) {
            return new ResourceLocation(item.arch$registryName().getNamespace(), "models/misc/staff_caps/" + item.arch$registryName().getPath() + "/staff_cap_top.json");
        }
        if (Objects.equals(parentExpectedType, TYPE_STAFF_CAP_BOTTOM)) {
            return new ResourceLocation(item.arch$registryName().getNamespace(), "models/misc/staff_caps/" + item.arch$registryName().getPath() + "/staff_cap_bottom.json");
        }
        if (Objects.equals(parentExpectedType, TYPE_SCEPTRE_CAP_TOP)) {
            return new ResourceLocation(item.arch$registryName().getNamespace(), "models/misc/sceptre_caps/" + item.arch$registryName().getPath() + "/sceptre_cap_top.json");
        }
        if (Objects.equals(parentExpectedType, TYPE_SCEPTRE_CAP_BOTTOM)) {
            return new ResourceLocation(item.arch$registryName().getNamespace(), "models/misc/sceptre_caps/" + item.arch$registryName().getPath() + "/sceptre_cap_bottom.json");
        }
        return new ResourceLocation(item.arch$registryName().getNamespace(), "models/misc/wand_caps/" + item.arch$registryName().getPath() + "/wand_cap_top.json");
    }


    public static void opentc4$renderAsComponent(Item item, BakedModel model, ItemRendererAccessor renderer, ItemStack capStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, @Nullable ResourceLocation renderType, Context context){
        IRenderableComponentItem.renderModelListsAsComponent(model,renderer,capStack,light,overlay,poseStack,consumer,renderType,context);
        renderSceptreRune(item, model, renderer, capStack, light, overlay, poseStack, consumer, renderType, context);
    }

    public static void renderSceptreRune(Item item, BakedModel model, ItemRendererAccessor renderer, ItemStack capStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, @Nullable ResourceLocation renderType, Context context){
        if (Objects.equals(renderType, TYPE_SCEPTRE_CAP_TOP)) {
            var player = Minecraft.getInstance().player;
            if (player != null) {
                var randomOffset = System.identityHashCode(capStack) % 36 + Minecraft.getInstance().getFrameTime();
                float tickCount = player.tickCount + randomOffset;
                var particleVC = context.multiBufferSource.getBuffer(RenderType.entityTranslucent(TextureAtlas.LOCATION_PARTICLES));
                poseStack.pushPose();
                Matrix4f mat = poseStack.last().pose();
                mat.rotateY(tickCount * Mth.DEG_TO_RAD);
                for (int rot = 0; rot < 10; ++rot) {
                    mat.rotateY(DEG_36_RAD);
                    drawWandRune(particleVC, context, 0.16, -0.01F, -0.125F, rot, tickCount);
                }
                poseStack.popPose();
                context.multiBufferSource.getBuffer(WAND_COMPONENT_RENDER_TYPE);
            }
        }
    }


}
