package thaumcraft.client.renderers.item;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.OpenTC4CommonProxy;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.architectury.platform.Platform;
import dev.architectury.utils.Env;
import net.fabricmc.api.EnvType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class ThaumometerItemRenderer extends ItemRenderListener {

    public static final ThaumometerItemRenderer INSTANCE = new ThaumometerItemRenderer(100);

//    private static final ResourceLocation SCANNER_OBJ = new ResourceLocation("thaumcraft", "textures/models/scanner.left");//loaded
    private static final ResourceLocation SCAN_SCREEN = new ResourceLocation(OpenTC4.MOD_ID, "textures/item/scanscreen.png");

    public ThaumometerItemRenderer(int weight) {
        super(weight);
    }


    //TODO:Render aspects.
    @Override
    public boolean render(/*ItemStack stack, ItemDisplayContext context, boolean bl, PoseStack poseStack,
                       MultiBufferSource bufferSource, int light, int overlay, BakedModel bakedModel*/Context context) {
        if (Platform.getEnvironment() != Env.CLIENT) {
            return false;
        }
        var stack = context.itemStack;
        var itemDisplayContext = context.itemDisplayContext;
        var poseStack = context.poseStack;
        var bufferSource = context.multiBufferSource;
        var light = context.light;
        var overlay = context.overlay;
        var bakedModel = context.bakedModel;
        var player = OpenTC4CommonProxy.INSTANCE.getLocalPlayer();
        switch (itemDisplayContext){
            case FIRST_PERSON_RIGHT_HAND,FIRST_PERSON_LEFT_HAND -> {
                if (player != null) {
                    if (player.isUsingItem()) {
                        var mainStack = player.getMainHandItem();
                        var offStack = player.getOffhandItem();
                        var usingItem = player.getUseItem();
                        if ((usingItem == offStack && stack == mainStack)
                                || (usingItem == mainStack && stack == offStack)
                        ) {
                            return false;
                        }
                    }
                }
            }
            default -> {}
        }


        final float totalMultiplier = 1f;
        final float glassScaleMultiplier = 1f;
        final float glassYOffset = -0.07f;
        final float frameScaleMultiplier = 0.45f/1.2f;

        final float closingOffset = .12f;
        final float verticalOffset = -.72f;
        final float horizonalOffset = -.22f;

        final float leftHandClosingOffset = -closingOffset;
        final float leftHandHorizonalOffset = -verticalOffset;
        final float leftHandVerticalOffset = -horizonalOffset;

        final float leftHandFixClosingOffset = .3f;
        final float leftHandFixHorizonalOffset = 0.00f;
        final float leftHandFixVerticalOffset = -.37f;


        poseStack.pushPose();

        // 基础平移/缩放
        switch (itemDisplayContext) {
            case FIRST_PERSON_RIGHT_HAND, THIRD_PERSON_RIGHT_HAND, FIRST_PERSON_LEFT_HAND, THIRD_PERSON_LEFT_HAND,
                 GUI -> {
                poseStack.mulPose(Axis.XP.rotationDegrees(90));
                poseStack.mulPose(Axis.YP.rotationDegrees(30));
            }
            default -> {}
        }
        if (player != null) {
            if (player.isUsingItem() && stack == player.getUseItem()) {
                switch (itemDisplayContext) {
                    case FIRST_PERSON_RIGHT_HAND, THIRD_PERSON_RIGHT_HAND -> {
                        poseStack.translate(horizonalOffset, closingOffset, verticalOffset);
                    }
                    case FIRST_PERSON_LEFT_HAND, THIRD_PERSON_LEFT_HAND -> {
                        poseStack.translate(
                                leftHandHorizonalOffset + leftHandFixHorizonalOffset,
                                leftHandClosingOffset + leftHandFixClosingOffset,
                                leftHandVerticalOffset + leftHandFixVerticalOffset);
                    }
                    default -> {
                    }
                }
            }
        }

        poseStack.scale(totalMultiplier, totalMultiplier, totalMultiplier);
        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityTranslucent(SCAN_SCREEN));

        poseStack.scale(
                glassScaleMultiplier,
                glassScaleMultiplier,
                glassScaleMultiplier
        );
        poseStack.translate(0, glassYOffset, 0);
        renderScanScreen(poseStack, consumer,light,overlay);
        poseStack.translate(0, -glassYOffset, 0);

        poseStack.scale(
                frameScaleMultiplier/glassScaleMultiplier,
                frameScaleMultiplier/glassScaleMultiplier,
                frameScaleMultiplier/glassScaleMultiplier
        );
        consumer = bufferSource.getBuffer(RenderType.entitySolid(TextureAtlas.LOCATION_BLOCKS));
        getItemRenderer().opentc4$renderModelLists(
                bakedModel, stack, light, overlay, poseStack, consumer
        );//dont forget to render left part :)
        poseStack.popPose();
        return true;
    }
    private void renderScanScreen(PoseStack poseStack, VertexConsumer consumer, int light, int overlay) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        poseStack.pushPose();

        // 移到 scanner 屏幕中心
        poseStack.translate(0.0, 0.11, 0.0);

        // 固定旋转：X 轴旋转 90 度，Z 轴旋转 90 度（你可以调整）
        poseStack.mulPose(axisAngle(new Vector3f(1, 0, 0), 90f));
        poseStack.mulPose(axisAngle(new Vector3f(0, 0, 1), 90f));

        // 保持纵横比
        float width = 1.f;
        float height = 1.f;

        // 半透明 alpha
        float alpha = (float)(190 + Math.sin(player.tickCount * 0.1) * 10 + 10) / 255f;

        ResourceLocation scanscreen = new ResourceLocation("thaumcraft", "textures/item/scanscreen.png");
        RenderSystem.setShaderTexture(0, scanscreen);


        // 绘制 quad
        consumer.vertex(poseStack.last().pose(), -width/2, -height/2, 0f).color(1f,1f,1f, alpha).uv(0f,0f)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(0xF000F0) // 或传入 render() 的 light
                .normal(0f, 0f, 1f) // 面向正
                .endVertex();
        consumer.vertex(poseStack.last().pose(), width/2, -height/2, 0f).color(1f,1f,1f, alpha).uv(1f,0f)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(0xF000F0) // 或传入 render() 的 light
                .normal(0f, 0f, 1f) // 面向正
                .endVertex();
        consumer.vertex(poseStack.last().pose(), width/2, height/2, 0f).color(1f,1f,1f, alpha)
                .uv(1f,1f)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(0xF000F0) // 或传入 render() 的 light
                .normal(0f, 0f, 1f) // 面向正
                .endVertex();
        consumer.vertex(poseStack.last().pose(), -width/2, height/2, 0f).color(1f,1f,1f, alpha).uv(0f,1f)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(0xF000F0) // 或传入 render() 的 light
                .normal(0f, 0f, 1f) // 面向正
                .endVertex();

        poseStack.popPose();
    }

    /**
     * 辅助方法：创建旋转 Quaternionf
     */
    private static Quaternionf axisAngle(Vector3f axis, float degrees) {
        float rad = (float) Math.toRadians(degrees / 2);
        float sin = (float) Math.sin(rad);
        float cos = (float) Math.cos(rad);
        return new Quaternionf(axis.x() * sin, axis.y() * sin, axis.z() * sin, cos);
    }



}
