package com.linearity.opentc4.client;

import com.linearity.colorannotation.annotation.RGBColor;
import com.linearity.opentc4.Color;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.StainedGlassPaneBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

import java.util.List;

import static net.minecraft.client.renderer.entity.ItemRenderer.getFoilBuffer;
import static net.minecraft.client.renderer.entity.ItemRenderer.getFoilBufferDirect;

@Environment(EnvType.CLIENT)
public class BlockAsItemRenderer {

    public static void guiGraphicsRenderBlockState(
            GuiGraphics guiGraphics,
            BlockState blockState,
            int i,
            int j
    ){
        guiGraphicsRenderBlockState(guiGraphics,blockState,null,i,j);
    }
    public static void guiGraphicsRenderBlockState(
            GuiGraphics guiGraphics,
            BlockState blockState,
            @Nullable BlockEntity beWithoutLevel,
            int i,
            int j
    ) {
        guiGraphicsRenderBlockState(
                guiGraphics,
                Minecraft.getInstance().player,
                Minecraft.getInstance().level,
                blockState,
                beWithoutLevel,
                i,
                j,
                0
        );
    }

    public static void guiGraphicsRenderBlockState(
            GuiGraphics guiGraphics,
            BlockState blockState,
            @Nullable BlockEntity beWithoutLevel,
            int i,
            int j,
            int k
    ) {
        guiGraphicsRenderBlockState(
                guiGraphics,
                Minecraft.getInstance().player,
                Minecraft.getInstance().level,
                blockState,
                beWithoutLevel,
                i,
                j,
                k
        );
    }

    public static void guiGraphicsRenderBlockState(
            GuiGraphics guiGraphics,
            BlockState blockState,
            @Nullable BlockEntity beWithoutLevel,
            int i,
            int j,
            int k,
            int l
    ) {
        guiGraphicsRenderBlockState(
                guiGraphics,
                Minecraft.getInstance().player,
                Minecraft.getInstance().level,
                blockState,
                beWithoutLevel,
                i,
                j,
                k,
                l
        );
    }

    public static void renderFakeItem(
            GuiGraphics guiGraphics,
            BlockState blockState,
            @Nullable BlockEntity beWithoutLevel,
            int i,
            int j
    ) {
        guiGraphicsRenderBlockState(
                guiGraphics,
                null,
                Minecraft.getInstance().level,
                blockState,
                beWithoutLevel,
                i,
                j,
                0
        );
    }

    public static void guiGraphicsRenderBlockState(
            GuiGraphics guiGraphics,
            LivingEntity livingEntity,
            BlockState blockState,
            @Nullable BlockEntity beWithoutLevel,
            int i,
            int j,
            int k
    ) {
        guiGraphicsRenderBlockState(
                guiGraphics,
                livingEntity,
                livingEntity.level(),
                blockState,
                beWithoutLevel,
                i,
                j,
                k
        );
    }

    public static void guiGraphicsRenderBlockState(
            GuiGraphics guiGraphics,
            @Nullable LivingEntity livingEntity,
            @Nullable Level level,
            BlockState blockState,
            @Nullable BlockEntity beWithoutLevel,
            int i,
            int j,
            int k
    ) {
        guiGraphicsRenderBlockState(guiGraphics, livingEntity, level, blockState,beWithoutLevel, i, j, k, 0);
    }

    public static void guiGraphicsRenderBlockState(
            GuiGraphics guiGraphics,
            @Nullable LivingEntity livingEntity,
            @Nullable Level level,
            BlockState blockState,
            @Nullable BlockEntity beWithoutLevel,
            int i,
            int j,
            int k,
            int l
    ) {
        if (!blockState.isAir()) {
            BakedModel bakedModel = Minecraft.getInstance().getItemRenderer()
                    .getItemModelShaper()
                    .getModelManager().getBlockModelShaper()
                    .getBlockModel(blockState);
            guiGraphics.pose().pushPose();
            guiGraphics.pose().translate(
                    (float) (i + 8),
                    (float) (j + 8),
                    (float) (150 + (bakedModel.isGui3d() ? l : 0))
            );

            try {
                guiGraphics.pose().mulPoseMatrix(new Matrix4f().scaling(1.0F, -1.0F, 1.0F));
                guiGraphics.pose().scale(16.0F, 16.0F, 16.0F);
                boolean bl = !bakedModel.usesBlockLight();
                if (bl) {
                    Lighting.setupForFlatItems();
                }

                renderBlockState(
                        blockState,
                        beWithoutLevel,
                        ItemDisplayContext.GUI,
                        false,
                        guiGraphics.pose(),
                        guiGraphics.bufferSource(),
                        0xf000f0,/*light*/
                        OverlayTexture.NO_OVERLAY,
                        bakedModel
                );
                guiGraphics.flush();
                if (bl) {
                    Lighting.setupFor3DItems();
                }
            } catch (Throwable var12) {
                CrashReport crashReport =
                        CrashReport.forThrowable(var12, "Rendering blockstate as item");
                CrashReportCategory crashReportCategory =
                        crashReport.addCategory("blockstate being rendered");
                crashReportCategory.setDetail(
                        "BlockState",
                        () -> String.valueOf(blockState)
                );
//                crashReportCategory.setDetail("Item Damage", (CrashReportDetail<String>)(() -> String.valueOf(blockState.getDamageValue())));
//                crashReportCategory.setDetail("Item NBT", (CrashReportDetail<String>)(() -> String.valueOf(blockState.getTag())));
//                crashReportCategory.setDetail("Item Foil", (CrashReportDetail<String>)(() -> String.valueOf(blockState.hasFoil())));
                throw new ReportedException(crashReport);
            }

            guiGraphics.pose().popPose();
        }
    }

    public static void renderBlockState(
            BlockState state,
            boolean bl,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int light,
            int overlay
    ){
        renderBlockState(state, bl, poseStack, multiBufferSource, light, overlay,-1);
    }
    public static void renderBlockState(
            BlockState state,
            boolean bl,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int light,
            int overlay,
            @RGBColor int itemColor
    ) {
        renderBlockState(
                state,
                bl,
                poseStack,
                multiBufferSource,
                light, overlay,
                Minecraft.getInstance()
                        .getItemRenderer()
                        .getItemModelShaper()
                        .getModelManager()
                        .getBlockModelShaper()
                        .getBlockModel(state),
                itemColor
        );
    }

    public static void renderBlockState(
            BlockState state,
            boolean bl,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int light,
            int overlay,
            BakedModel bakedModel,
            @RGBColor int itemColor
    ) {
        renderBlockState(
                state,
                null,
                bl,
                poseStack,
                multiBufferSource,
                light,
                overlay,
                bakedModel,
                itemColor
        );
    }

    public static void renderBlockState(
            BlockState state,
            @Nullable BlockEntity beWithoutLevel,
            boolean bl,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int light,
            int overlay,
            @RGBColor int itemColor
    ) {
        renderBlockState(
                state,
                beWithoutLevel,
                bl,
                poseStack,
                multiBufferSource,
                light, overlay,
                Minecraft.getInstance()
                        .getItemRenderer()
                        .getItemModelShaper()
                        .getModelManager()
                        .getBlockModelShaper()
                        .getBlockModel(state),
                itemColor
        );
    }

    public static void renderBlockState(
            BlockState state,
            @Nullable BlockEntity beWithoutLevel,
            boolean bl,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int light,
            int overlay,
            BakedModel bakedModel,
            @RGBColor int itemColor
    ) {
        renderBlockState(
                state,
                beWithoutLevel,
                bl,
                poseStack,
                multiBufferSource,
                light,
                overlay,
                bakedModel,
                false,
                itemColor
        );
    }

    public static void renderBlockState(
            BlockState state,
            @Nullable BlockEntity beWithoutLevel,
            boolean bl,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int light,
            int overlay,
            BakedModel bakedModel,
            boolean applyFoil/*enchanted effect*/,
            @RGBColor int itemColor
    ) {
        renderBlockState(
                state,
                beWithoutLevel,
                ItemDisplayContext.GUI,
                bl,
                poseStack,
                multiBufferSource,
                light,
                overlay,
                bakedModel,
                applyFoil,
                itemColor
        );
    }

    public static void renderBlockState(
            BlockState state,
            @Nullable BlockEntity beWithoutLevel,
            ItemDisplayContext itemDisplayContext,
            boolean bl,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int light,
            int overlay,
            BakedModel bakedModel
    ){
        renderBlockState(
                state,
                beWithoutLevel,
                ItemDisplayContext.GUI,
                bl,
                poseStack,
                multiBufferSource,
                light,
                overlay,
                bakedModel,
                false,
                -1
        );
    }
    public static void renderBlockState(
            BlockState state,
            @Nullable BlockEntity beWithoutLevel,
            ItemDisplayContext itemDisplayContext,
            boolean bl,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int light,
            int overlay,
            BakedModel bakedModel,
            boolean applyFoil,
            @RGBColor int itemColor
    ) {
        if (!state.isAir()) {
            poseStack.pushPose();

            var transforms = bakedModel.getTransforms();
            if (transforms == ItemTransforms.NO_TRANSFORMS) {
                BakedModel itemModel =
                        Minecraft.getInstance()
                                .getItemRenderer()
                                .getItemModelShaper()
                                .getItemModel(Items.STONE);
                assert itemModel != null;
                transforms = itemModel.getTransforms();
            }
            transforms.getTransform(itemDisplayContext).apply(bl, poseStack);
            poseStack.translate(-0.5F, -0.5F, -0.5F);

            if (beWithoutLevel != null) {
                Minecraft.getInstance().getBlockEntityRenderDispatcher().renderItem(
                        beWithoutLevel,
                        poseStack,
                        multiBufferSource,
                        light,
                        overlay
                );
            } else if (!bakedModel.isCustomRenderer() /*&& (!itemStack.is(Items.TRIDENT)*//*true*//* || bl2)*/) {
                boolean bl3;
                if (itemDisplayContext != ItemDisplayContext.GUI && !itemDisplayContext.firstPerson()
                    /*&& itemStack.getItem() instanceof BlockItem*//*true*/
                ) {
                    Block block = state.getBlock();
                    bl3 =
                            !(block instanceof HalfTransparentBlock) && !(block instanceof StainedGlassPaneBlock);
                } else {
                    bl3 = true;
                }

                RenderType renderType = ItemBlockRenderTypes.getRenderType(state, bl3);
                VertexConsumer vertexConsumer;
                if (bl3) {
                    vertexConsumer =
                            getFoilBufferDirect(multiBufferSource, renderType, true, applyFoil);
                } else {
                    vertexConsumer = getFoilBuffer(multiBufferSource, renderType, true, applyFoil);
                }

                renderModelLists(bakedModel, light, overlay, poseStack, vertexConsumer, itemColor);
            }

            poseStack.popPose();
        }
    }

    private static void renderModelLists(
            BakedModel bakedModel,
            int light,
            int overlay,
            PoseStack poseStack,
            VertexConsumer vertexConsumer,
            @RGBColor int itemColor
    ) {
        RandomSource randomSource = RandomSource.create();

        for (Direction direction : Direction.values()) {
            randomSource.setSeed(42L);
            renderQuadList(
                    poseStack,
                    vertexConsumer,
                    bakedModel.getQuads(null, direction, randomSource),
                    light,
                    overlay,
                    itemColor
            );
        }

        randomSource.setSeed(42L);
        renderQuadList(
                poseStack,
                vertexConsumer,
                bakedModel.getQuads(null, null, randomSource),
                light,
                overlay,
                itemColor
        );
    }

    private static void renderQuadList(
            PoseStack poseStack,
            VertexConsumer vertexConsumer,
            List<BakedQuad> list,
            int light,
            int overlay,
            @RGBColor int itemColor
    ) {

        PoseStack.Pose pose = poseStack.last();

        for (BakedQuad bakedQuad : list) {
            vertexConsumer.putBulkData(
                    pose,
                    bakedQuad,
                    Color.getRedFromRGB(itemColor) / 255.0F,
                    Color.getGreenFromRGB(itemColor) / 255.0F,
                    Color.getBlueFromRGB(itemColor) / 255.0F,
                    light,
                    overlay
            );
        }
    }
}
