package thaumcraft.client.renderers.item;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.OpenTC4CommonProxy;
import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.architectury.platform.Platform;
import dev.architectury.utils.Env;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import lombok.Getter;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.listeners.aspects.entity.basic.EntityBasicAspectGetters;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.api.nodes.NodeModifier;
import thaumcraft.api.nodes.NodeType;
import thaumcraft.common.lib.utils.EntityUtils;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;
import static thaumcraft.api.listeners.aspects.block.basic.BlockBasicAspectGetterManager.getAspectsForBlock;
import static thaumcraft.api.listeners.aspects.item.bonus.ItemBonusAspectCalculator.getBonusAspects;

public class ThaumometerItemRenderer extends ItemRenderListener {

    public static final ThaumometerItemRenderer INSTANCE = new ThaumometerItemRenderer(100);

//    private static final ResourceLocation SCANNER_OBJ = new ResourceLocation("thaumcraft", "textures/models/scanner.left");//loaded
    private static final ResourceLocation SCAN_SCREEN = new ResourceLocation(OpenTC4.MOD_ID, "textures/item/scanscreen.png");

    protected ThaumometerItemRenderer(int weight) {
        super(weight);
    }


    private static final float TOTAL_MULTIPLIER = 1f;
    private static final float GLASS_SCALE_MULTIPLIER = 1f;
    private static final float GLASS_Y_OFFSET = -0.07f;
    private static final float FRAME_SCALE_MULTIPLIER = 0.45f/1.2f;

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


        poseStack.pushPose();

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
        renderScanScreen(poseStack, consumer,light,overlay);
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
        HitResult mop = p.pick(5,0,true);
        if (mop instanceof BlockHitResult blockHitResult) {
            return blockHitResult.getBlockPos();
        }
        return null;
    }
    private static class PlayerScanInfoFakeFields implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<Entity> {
        public int lastUpdatedTickCount = 0;
        public @Nullable Component nameToRender = null;
        public @Nullable MutableComponent additionalToRender = null;
        @Getter
        private AspectList<?> aspectsToRender = UnmodifiableAspectList.empty();

        public void reset(){
            nameToRender = null;
            additionalToRender = null;
            setAspectsToRender(UnmodifiableAspectList.empty());
        }


        public IntArrayList aspectAmountsToRender = new IntArrayList();
        public @Nullable MutableComponent aspectComponentsToRender = null;

        public void setAspectsToRender(AspectList<?> aspects) {
            this.aspectsToRender = aspects;
            aspectComponentsToRender = Component.empty();
            aspectAmountsToRender.clear();
            aspects.forEach(
                    (asp,amt) -> {
                        assert aspectComponentsToRender != null;
                        aspectComponentsToRender.append(asp.getImageComponent());
                        aspectAmountsToRender.add(amt);
                    }
            );
        }
    }
    protected void updateComponentsForRendering(){
        var level = Minecraft.getInstance().level;
        var player = Minecraft.getInstance().player;
        if (player == null || level == null){
            return;
        }
        var fakeField = opentc4$getOrCreateCachedObjectFrom(player,PlayerScanInfoFakeFields.class,PlayerScanInfoFakeFields::new);
        if (fakeField.lastUpdatedTickCount == player.tickCount){
            return;
        }
        fakeField.reset();
        fakeField.lastUpdatedTickCount = player.tickCount;

        var scanningEntity = getPointedEntity(player);
        if (scanningEntity != null){
            if (scanningEntity instanceof ItemEntity itemEntity){
                fakeField.nameToRender = itemEntity.getItem().getDisplayName();
                fakeField.setAspectsToRender(getBonusAspects(itemEntity.getItem(),false));
                return;
            }
            var entityBasicAspects = EntityBasicAspectGetters.getBasicAspectsForEntityType(scanningEntity.getType());
            fakeField.nameToRender = scanningEntity.getName();
            fakeField.setAspectsToRender(entityBasicAspects);
            return;
        }
        BlockPos scanningBlockPos = getScanningBlockPos(player);
        if (scanningBlockPos != null){
            var state = level.getBlockState(scanningBlockPos);
            AspectList<?> toDisplay = getAspectsForBlock(state);


            if (state.getBlock().asItem() instanceof Item item){
                fakeField.nameToRender = state.getBlock().getName();
                fakeField.setAspectsToRender(getBonusAspects(item.getDefaultInstance(),false));
                return;
            }
            if (LevelBlockEntityAccessing.getExistingBlockEntity(level,scanningBlockPos) instanceof INodeBlockEntity nodeBlockEntity){
                toDisplay = nodeBlockEntity.getAspects();
                var type = nodeBlockEntity.getNodeType();
                var modifier = nodeBlockEntity.getNodeModifier();
                var nodeInfoComponent = Component.empty();
                if (type != NodeType.NORMAL){
                    if (fakeField.additionalToRender == null){
                        fakeField.additionalToRender = Component.empty();
                    }
                    fakeField.additionalToRender.append(Component.translatable("node.type." + type.name().getNamespace() + "." + type.name().getPath()).withStyle(ChatFormatting.GOLD));
                }
                if (modifier != NodeModifier.EMPTY){
                    if (fakeField.additionalToRender == null){
                        fakeField.additionalToRender = Component.empty();
                    }
                    fakeField.additionalToRender.append(Component.translatable("node.modifier." + type.name().getNamespace() + "." + type.name().getPath()).withStyle(ChatFormatting.GOLD));
                }
                fakeField.additionalToRender = nodeInfoComponent;
            }//TODO:[maybe wont finished]block bonus aspect API

            fakeField.nameToRender = state.getBlock().getName();
            fakeField.setAspectsToRender(toDisplay);
        }
    }

    protected void renderPointingThings(Context context) {
//        var stack = context.itemStack;
        var level = Minecraft.getInstance().level;
        var player = Minecraft.getInstance().player;
        if (player == null){
            return;
        }

        if (player.getMainHandItem() != context.itemStack && player.getOffhandItem() != context.itemStack) {
            return;
        }
        var fakeField = opentc4$getOrCreateCachedObjectFrom(player,PlayerScanInfoFakeFields.class,PlayerScanInfoFakeFields::new);
        updateComponentsForRendering();
        renderContents(context,fakeField.nameToRender,fakeField.additionalToRender, fakeField.getAspectsToRender());
    }
    private static final float SCREEN_TEXT_BASE_SCALE = 0.005f;
    private static final float SCREEN_ADDITIONAL_Y_OFFSET = 0.24f;

    private static final float SCREEN_ASPECT_AMOUNT_TEXT_SCALE = 0.5F;
    protected void renderContents(
            @NotNull Context context,
            @Nullable Component name,
            @Nullable Component additional,
            @NotNull AspectList<?> aspects
    ){
        var mc = Minecraft.getInstance();
        var player = mc.player;
        if (player == null) {
            return;
        }
        var fakeField = opentc4$getOrCreateCachedObjectFrom(player,PlayerScanInfoFakeFields.class,PlayerScanInfoFakeFields::new);
        int lines = 0;
        int aspectLines = 0;

        int nameLineAt = 0;
        int additionalLineAt = 0;
        int aspectLineStart = 0;
        if (name != null){
            lines++;
            nameLineAt = lines;
        }
        if (additional != null){
            lines++;
            additionalLineAt = lines;
        }
        if (!aspects.isEmpty()){
            aspectLines++;
            aspectLineStart = lines;
        }

        var font = mc.font;
        var lineHeight = font.lineHeight * 10;
        var poseStack = context.poseStack;

        poseStack.pushPose();

        float scale = SCREEN_TEXT_BASE_SCALE;
//        if (width > SCREEN_TEXT_MAX_WIDTH) {
//            scale *= SCREEN_TEXT_MAX_WIDTH / width;
//        }

        poseStack.translate(0.0f, SCREEN_ADDITIONAL_Y_OFFSET, 0);
        poseStack.scale(scale, scale, scale);

        poseStack.mulPose(Axis.XP.rotationDegrees(90));
        poseStack.mulPose(Axis.ZP.rotationDegrees(30));
//        poseStack.pushPose();
        if (name != null){
            int width = font.width(name);
            font.drawInBatch(
                    name,
                    -width / 2.0f,
                    -lineHeight*(nameLineAt - ((aspectLines + lines)/2.F)),
                    0xFFFFFFFF,
                    false,
                    poseStack.last().pose(),
                    context.multiBufferSource,
                    Font.DisplayMode.NORMAL,
                    0,
                    0xF000F0
            );
        }
        if (additional != null){
            int width = font.width(additional);
            font.drawInBatch(
                    additional,
                    -width / 2.0f,
                    -lineHeight*(additionalLineAt - ((aspectLines + lines)/2.F)),
                    0xFFFFFFFF,
                    false,
                    poseStack.last().pose(),
                    context.multiBufferSource,
                    Font.DisplayMode.NORMAL,
                    0,
                    0xF000F0
            );
        }
        if (fakeField.aspectComponentsToRender != null && !aspects.isEmpty()){
            int width = font.width(fakeField.aspectComponentsToRender);
            int perWidth = width / aspects.size();
            font.drawInBatch(
                    fakeField.aspectComponentsToRender,
                    -width / 2.0f,
                    -lineHeight*(aspectLineStart - ((aspectLines + lines)/2.F)),
                    0xFFFFFFFF,
                    false,
                    poseStack.last().pose(),
                    context.multiBufferSource,
                    Font.DisplayMode.NORMAL,
                    0,
                    0xF000F0
            );
            poseStack.scale(SCREEN_ASPECT_AMOUNT_TEXT_SCALE, SCREEN_ASPECT_AMOUNT_TEXT_SCALE, SCREEN_ASPECT_AMOUNT_TEXT_SCALE);
            for (int i:fakeField.aspectAmountsToRender){
                font.drawInBatch(
                        Component.literal(String.valueOf(i)),
                        perWidth+(-width / 2.0f),
                        -lineHeight*(additionalLineAt - ((aspectLines + lines)/2.F)),
                        0xFFFFFFFF,
                        false,
                        poseStack.last().pose(),
                        context.multiBufferSource,
                        Font.DisplayMode.NORMAL,
                        0,
                        0xF000F0
                );
            }
            poseStack.scale(1/SCREEN_ASPECT_AMOUNT_TEXT_SCALE, 1/SCREEN_ASPECT_AMOUNT_TEXT_SCALE, 1/SCREEN_ASPECT_AMOUNT_TEXT_SCALE);

        }
//        poseStack.popPose();
        poseStack.popPose();
    }

    protected void renderAspects(Context context,AspectList<?> asps){
        var player = Minecraft.getInstance().player;
        if (player == null){
            return;
        }
        if (asps.isEmpty()){
            return;
        }
        if (asps.forEachWithBreak((asp,amt) -> !asp.hasDiscoveredBy(player))){
            return;
        }
        //TODO
    }

    protected @Nullable Entity getPointedEntity(Entity p) {
        var hitResult = EntityUtils.getPointedEntity(p, 10.0F);
        return hitResult == null?null:hitResult.getEntity();
    }
    protected void renderScanScreen(PoseStack poseStack, VertexConsumer consumer, int light, int overlay) {
        var player = OpenTC4CommonProxy.INSTANCE.getLocalPlayer();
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
