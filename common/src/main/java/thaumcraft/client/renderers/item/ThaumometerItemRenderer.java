package thaumcraft.client.renderers.item;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.OpenTC4CommonProxy;
import com.linearity.opentc4.client.BakedQuadCachedBakedModel;
import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import com.linearity.opentc4.mixinattachments.ItemModelShaperAccessor;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.architectury.platform.Platform;
import dev.architectury.utils.Env;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.scan.ScanManager;
import thaumcraft.api.scan.ScanThingsResult;
import thaumcraft.common.lib.utils.EntityUtils;

import java.util.ArrayList;
import java.util.List;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;
import static thaumcraft.client.renderers.RenderConsts.*;

public class ThaumometerItemRenderer extends ItemRenderListener {

    public static final ThaumometerItemRenderer INSTANCE = new ThaumometerItemRenderer(100);

    //    private static final ResourceLocation SCANNER_OBJ = new ResourceLocation("thaumcraft", "textures/models/scanner.left");//loaded
    private static final ResourceLocation SCAN_SCREEN =
            new ResourceLocation(OpenTC4.MOD_ID, "textures/item/scanscreen.png");

    protected ThaumometerItemRenderer(int weight) {
        super(weight);
    }


    private static final float TOTAL_MULTIPLIER = 1f;
    private static final float GLASS_SCALE_MULTIPLIER = 1f;
    private static final float GLASS_Y_OFFSET = -0.07f;
    private static final float FRAME_SCALE_MULTIPLIER = 0.45f / 1.2f;

    private static final float CLOSING_OFFSET = .12f;
    private static final float VERTICAL_OFFSET = -.72f;
    private static final float HORIZONAL_OFFSET = -.22f;

    private static final float LEFT_HAND_CLOSING_OFFSET = -CLOSING_OFFSET;
    private static final float LEFT_HAND_HORIZONAL_OFFSET = -VERTICAL_OFFSET;
    private static final float LEFT_HAND_VERTICAL_OFFSET = -HORIZONAL_OFFSET;

    private static final float LEFT_HAND_FIX_CLOSING_OFFSET = .3f;
    private static final float LEFT_HAND_FIX_HORIZONAL_OFFSET = 0.00f;
    private static final float LEFT_HAND_FIX_VERTICAL_OFFSET = -.37f;

    public static final RenderType RENDER_TYPE = RenderType.entityTranslucent(SCAN_SCREEN);

    @Override
    public boolean render(Context context) {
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
        if (!(bakedModel instanceof BakedQuadCachedBakedModel)) {
            context.bakedModel =
                    ((ItemModelShaperAccessor) Minecraft.getInstance().getItemRenderer().getItemModelShaper()).opentc4$getItemModelTryCache(
                            context.itemStack);
            bakedModel = context.bakedModel;
        }
        var player = OpenTC4CommonProxy.INSTANCE.getLocalPlayer();
        switch (itemDisplayContext) {
            case FIRST_PERSON_RIGHT_HAND, FIRST_PERSON_LEFT_HAND -> {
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
            default -> {
            }
        }


        poseStack.pushPose();

        switch (itemDisplayContext) {
            case FIRST_PERSON_RIGHT_HAND, THIRD_PERSON_RIGHT_HAND, FIRST_PERSON_LEFT_HAND,
                 THIRD_PERSON_LEFT_HAND,
                 GUI -> {
                poseStack.mulPose(ROT_X90);
                poseStack.mulPose(Axis.YP.rotationDegrees(30));
            }
            default -> {
            }
        }
        if (player != null) {
            if (player.isUsingItem() && stack == player.getUseItem()) {
                switch (itemDisplayContext) {
                    case FIRST_PERSON_RIGHT_HAND, THIRD_PERSON_RIGHT_HAND -> {
                        poseStack.translate(HORIZONAL_OFFSET, CLOSING_OFFSET, VERTICAL_OFFSET);
                    }
                    case FIRST_PERSON_LEFT_HAND, THIRD_PERSON_LEFT_HAND -> {
                        poseStack.translate(
                                LEFT_HAND_HORIZONAL_OFFSET + LEFT_HAND_FIX_HORIZONAL_OFFSET,
                                LEFT_HAND_CLOSING_OFFSET + LEFT_HAND_FIX_CLOSING_OFFSET,
                                LEFT_HAND_VERTICAL_OFFSET + LEFT_HAND_FIX_VERTICAL_OFFSET
                        );
                    }
                    default -> {
                    }
                }
            }
        }

        poseStack.scale(TOTAL_MULTIPLIER, TOTAL_MULTIPLIER, TOTAL_MULTIPLIER);

        poseStack.scale(
                GLASS_SCALE_MULTIPLIER,
                GLASS_SCALE_MULTIPLIER,
                GLASS_SCALE_MULTIPLIER
        );
        poseStack.translate(0, GLASS_Y_OFFSET, 0);

        renderPointingThings(context);
        VertexConsumer consumer = bufferSource.getBuffer(RENDER_TYPE);
        renderScanScreen(poseStack, consumer, light, overlay);
        poseStack.translate(0, -GLASS_Y_OFFSET, 0);

        poseStack.scale(
                FRAME_SCALE_MULTIPLIER / GLASS_SCALE_MULTIPLIER,
                FRAME_SCALE_MULTIPLIER / GLASS_SCALE_MULTIPLIER,
                FRAME_SCALE_MULTIPLIER / GLASS_SCALE_MULTIPLIER
        );
        consumer = bufferSource.getBuffer(RenderType.entitySolid(TextureAtlas.LOCATION_BLOCKS));
        getItemRenderer().opentc4$renderModelLists(
                bakedModel, stack, light, overlay, poseStack, consumer
        );//dont forget to render left part :)
        poseStack.popPose();
        return true;
    }

    protected @Nullable BlockPos getScanningBlockPos(Entity p) {
        if (p == null) {
            return null;
        }
        HitResult mop = p.pick(5, 0, true);
        if (mop instanceof BlockHitResult blockHitResult) {
            return blockHitResult.getBlockPos();
        }
        return null;
    }

    private static class ScanInfoFakeFields implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<ItemStack> {
        public int lastUpdatedTickCount = 0;
        public final List<Component> toRender = new ArrayList<>();
        @Getter
        private AspectList<?> aspectsToRender = UnmodifiableAspectList.empty();

        public void reset() {
            toRender.clear();
            setAspectsToRender(UnmodifiableAspectList.empty());
        }


        public IntArrayList aspectAmountsToRender = new IntArrayList();
        public @Nullable MutableComponent aspectComponentsToRender = null;

        public void setAspectsToRender(AspectList<?> aspects) {
            this.aspectsToRender = aspects;
            aspectComponentsToRender = Component.empty();
            aspectAmountsToRender.clear();
            for (var pair : aspects) {
                var asp = pair.left();
                var amt = pair.rightInt();
                assert aspectComponentsToRender != null;
                aspectComponentsToRender.append(asp.getImageComponentWithMark(String.valueOf(
                        amt)));
            }
        }

        public void setUnknownAspectToRender() {
            aspectComponentsToRender = Aspect.UNKNOWN.getImageComponent().copy();
        }
    }


    protected void updateComponentsForRendering(
            LivingEntity pointerProvider,
            ScanInfoFakeFields fakeField
    ) {
        var level = Minecraft.getInstance().level;
//        var player = Minecraft.getInstance().player;
        if (level == null) {
            return;
        }
        if (fakeField.lastUpdatedTickCount == pointerProvider.tickCount) {
            return;
        }

        fakeField.reset();
        fakeField.lastUpdatedTickCount = pointerProvider.tickCount;

        List<ScanThingsResult> results = null;
        var scanningEntity = getPointedEntity(pointerProvider);
        if (scanningEntity != null) {
            results = ScanManager.onScanEntity(pointerProvider, scanningEntity);
        } else {
            BlockPos scanningBlockPos = getScanningBlockPos(pointerProvider);
            if (scanningBlockPos != null) {
                results = ScanManager.onScanBlockPos(pointerProvider, scanningBlockPos);
            }
        }
        if (results != null && !results.isEmpty()) {
            for (var result : results) {
                fakeField.toRender.addAll(result.providingInfo());
                var canGain = result.aspectsCanGain();
                if (!canGain.isEmpty()) {
                    if (result.livingNotScanned(pointerProvider)) {
                        fakeField.toRender.add(Aspect.UNKNOWN.getImageComponent());
                    }else {
                        fakeField.toRender.add(result.aspectsCanGain().getAspectsToDisplay());
                    }
                }

            }
        }
    }

    protected void renderPointingThings(Context context) {
//        var stack = context.itemStack;
        var level = Minecraft.getInstance().level;
//        var player = Minecraft.getInstance().player;
        LivingEntity pointerProvider = opentc4$getOrCreateCachedObjectFrom(
                context.itemStack,
                ItemStackHeldByEntityFakeField.class,
                ItemStackHeldByEntityFakeField::new
        ).holderRef.get();
        if (pointerProvider == null) {
            return;
        }

        if (pointerProvider.getItemInHand(InteractionHand.MAIN_HAND) != context.itemStack && pointerProvider.getItemInHand(
                InteractionHand.OFF_HAND) != context.itemStack) {
            return;
        }

        var fakeField = opentc4$getOrCreateCachedObjectFrom(
                context.itemStack,
                ScanInfoFakeFields.class,
                ScanInfoFakeFields::new
        );
        updateComponentsForRendering(pointerProvider, fakeField);
        renderContents(
                context,
                fakeField.toRender
        );
    }

    private static final float SCREEN_TEXT_BASE_SCALE = 0.01f;
    private static final float BASE_LINE_HEIGHT_OFFSET = -0.5F;
    private static final float SCREEN_TEXT_FLOATING_OFFSET = 20;

    protected void renderContents(
            Context context,
            List<Component> components
    ) {
        var mc = Minecraft.getInstance();
        var player = mc.player;
        if (player == null) {
            return;
        }
        if (components.isEmpty()) {
            return;
        }
        int lines = components.size();

        var font = mc.font;
        var lineHeight = font.lineHeight;
        var poseStack = context.poseStack;

        poseStack.pushPose();

        float scale = SCREEN_TEXT_BASE_SCALE;

        poseStack.scale(scale, scale, scale);

        poseStack.mulPose(ROT_X90);
        poseStack.mulPose(ROT_Z30);
        poseStack.scale(1.0f, 1.0f, -1.0f);
        poseStack.translate(0, 0, SCREEN_TEXT_FLOATING_OFFSET);

        poseStack.scale(0.75F, 0.75F, 0.75F);
        float lineCountBasedScale = lines <= 7 ? 1 : 7F/(float)lines;
        poseStack.scale(lineCountBasedScale, lineCountBasedScale, 1);
        for (int lineIndex = 0; lineIndex < lines; lineIndex++) {
            var line = components.get(lineIndex);
            int width = font.width(line);
            font.drawInBatch(
                    line,
                    -width / 2.0f,
                    lineHeight * (lineIndex - (lines / 2.F)) + lineHeight * BASE_LINE_HEIGHT_OFFSET,
                    0xFFFFFFFF,
                    false,
                    poseStack.last().pose(),
                    context.multiBufferSource,
                    Font.DisplayMode.NORMAL,
                    0,
                    0xF000F0
            );
        }
        poseStack.popPose();
    }

    protected @Nullable Entity getPointedEntity(Entity p) {
        var hitResult = EntityUtils.getPointedEntity(p, 10.0F);
        return hitResult == null ? null : hitResult.getEntity();
    }

    protected void renderScanScreen(
            PoseStack poseStack,
            VertexConsumer consumer,
            int light,
            int overlay
    ) {
        var player = OpenTC4CommonProxy.INSTANCE.getLocalPlayer();
        if (player == null) {
            return;
        }
        poseStack.pushPose();

        poseStack.translate(0.0, 0.11, 0.0);

        poseStack.mulPose(ROT_X90);
        poseStack.mulPose(ROT_Z90);

        float width = 1.f;
        float height = 1.f;

        // 半透明 alpha
        float alpha = (float) (190 + Math.sin(player.tickCount * 0.1) * 10 + 10) / 255f;


        consumer.vertex(poseStack.last().pose(), -width / 2, -height / 2, 0f).color(
                        1f,
                        1f,
                        1f,
                        alpha
                ).uv(0f, 0f)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(0xF000F0)
                .normal(0f, 0f, 1f)
                .endVertex();
        consumer.vertex(poseStack.last().pose(), width / 2, -height / 2, 0f).color(
                        1f,
                        1f,
                        1f,
                        alpha
                ).uv(1f, 0f)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(0xF000F0)
                .normal(0f, 0f, 1f)
                .endVertex();
        consumer.vertex(poseStack.last().pose(), width / 2, height / 2, 0f).color(1f, 1f, 1f, alpha)
                .uv(1f, 1f)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(0xF000F0)
                .normal(0f, 0f, 1f)
                .endVertex();
        consumer.vertex(poseStack.last().pose(), -width / 2, height / 2, 0f).color(
                        1f,
                        1f,
                        1f,
                        alpha
                ).uv(0f, 1f)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(0xF000F0)
                .normal(0f, 0f, 1f)
                .endVertex();

        poseStack.popPose();
    }


}
