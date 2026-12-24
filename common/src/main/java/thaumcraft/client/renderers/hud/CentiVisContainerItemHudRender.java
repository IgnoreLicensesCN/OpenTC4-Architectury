package thaumcraft.client.renderers.hud;

import com.linearity.opentc4.Color;
import com.linearity.opentc4.OpenTC4;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.architectury.event.events.client.ClientGuiEvent;
import dev.architectury.event.events.client.ClientTickEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.common.items.abstracts.wandabstraction.focus.IWandFocusItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.ICentiVisContainerItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandFocusEngineItem;

import java.util.EnumMap;

public class CentiVisContainerItemHudRender {
    public static void init() {

        ClientGuiEvent.RENDER_HUD.register(CentiVisContainerItemHudRender::render);
        ClientTickEvent.CLIENT_POST.register(instance -> {
            var player = instance.player;
            if (player == null || player.tickCount%CHECK_PERIOD != 0) {
                return;
            }

            for (var hand : InteractionHand.values()) {
                if (player.getItemInHand(hand).getItem() instanceof ICentiVisContainerItem<?> centiVisContainerItem) {
                    handRecordedCentiVisLists.put(
                            hand,
                            centiVisContainerItem.getAllCentiVisOwning(player.getItemInHand(hand))
                    );
                }
            }
        });
    }

    private static final EnumMap<InteractionHand, CentiVisList<?>> handRecordedCentiVisLists =
            new EnumMap<>(InteractionHand.class);

    private static final ResourceLocation CENTIVIS_UP =
            new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/wand/centivis_up.png");
    private static final ResourceLocation CENTIVIS_DOWN =
            new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/wand/centivis_down.png");
    private static final ResourceLocation FOCUS_SLOT_PIC =
            new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/wand/focus_slot.png");
    private static final ResourceLocation CAPACITY_BAR_PIC =
            new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/wand/centivis_capacity_bar.png");
    private static final ResourceLocation CAPACITY_BAR_MAY_COST_PIC =
            new ResourceLocation(
                    OpenTC4.MOD_ID,
                    "textures/gui/wand/centivis_capacity_could_cost.png"
            );
    private static final ResourceLocation CAPACITY_BAR_INNER_PIC =
            new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/wand/centivis_bar.png");

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void render(GuiGraphics graphics, float tickDelta) {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        var mainHand = player.getMainHandItem();
        var offHand = player.getOffhandItem();
        int maxCentiVisCapacity = 1;
//        ObjectIntBiConsumer<? extends Aspect> maxCentivisResolver = (a, i) -> {
//            if (i > maxCentiVisCapacity[0]) {
//                maxCentiVisCapacity[0] = i;
//            }
//        };
        if (mainHand.getItem() instanceof ICentiVisContainerItem<?> centiVisContainerItem) {
            for (var pair:centiVisContainerItem.getAllCentiVisCapacity(mainHand)){
                if (pair.rightInt() > maxCentiVisCapacity){
                    maxCentiVisCapacity = pair.rightInt();
                }
            }
        }
        if (offHand.getItem() instanceof ICentiVisContainerItem<?> centiVisContainerItem) {
            for (var pair:centiVisContainerItem.getAllCentiVisCapacity(offHand)){
                if (pair.rightInt() > maxCentiVisCapacity){
                    maxCentiVisCapacity = pair.rightInt();
                }
            }
        }
        if (mainHand.getItem() instanceof ICentiVisContainerItem<?> centiVisContainerItem) {
            renderPart(
                    true,
                    mainHand,
                    centiVisContainerItem,
                    graphics,
                    tickDelta,
                    maxCentiVisCapacity
            );
        }
        if (offHand.getItem() instanceof ICentiVisContainerItem<?> centiVisContainerItem) {
            renderPart(
                    false,
                    offHand,
                    centiVisContainerItem,
                    graphics,
                    tickDelta,
                    maxCentiVisCapacity
            );
        }
    }

    private static final int FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE = 32;
    private static final int ARROW_SIZE = 8;
    private static final int CAPACITY_BAR_WIDTH = 32;
    private static final int CAPACITY_BAR_HEIGHT = 48;
    private static final int CAPACITY_BAR_INNER_START_AT = 8;
    private static final int CAPACITY_BAR_INNER_WIDTH = 10;
    private static final int CAPACITY_BAR_INNER_END_AT = CAPACITY_BAR_HEIGHT - 8;
    private static final int CAPACITY_BAR_INNER_HEIGHT =
            CAPACITY_BAR_INNER_END_AT - CAPACITY_BAR_INNER_START_AT;
    private static final int CHECK_PERIOD = 5;

    public static void renderPart(
            boolean isMainHand,
            ItemStack stack,
            ICentiVisContainerItem<?> centiVisContainerItem,
            GuiGraphics guiGraphics, float tickDelta, int maxCentiVisCapacity
    ) {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        float tickDeltaInPeriod = ((player.tickCount+tickDelta)%CHECK_PERIOD)/CHECK_PERIOD;
        var hand = Minecraft.getInstance().options.mainHand().get();
        boolean renderAtLeft = (hand == HumanoidArm.LEFT) == isMainHand;
//        if (hand == HumanoidArm.LEFT){
//            renderAtLeft = !renderAtLeft;
//        }
        int renderAtLeftSgn = renderAtLeft ? -1 : 1;
        int offset = 0;

        var guiWidth = guiGraphics.guiWidth();
        var guiHalfWidth = guiWidth / 2;
        var poseStack = guiGraphics.pose();
        poseStack.pushPose();
        {
            int renderFocusContainerAtX =
                    (guiHalfWidth) * renderAtLeftSgn + (renderAtLeft ? 0 : -1) * FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE;
            int renderFocusAtX =
                    renderFocusContainerAtX + (renderAtLeft ? 1 : 0) * FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE + (FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE * renderAtLeftSgn / 2);
            {
                var centiVisOwning = centiVisContainerItem.getAllCentiVisOwning(stack);
                var centiVisCapacity = centiVisContainerItem.getAllCentiVisCapacity(stack);
                final CentiVisList<?> centiVisCouldCost = getCentiVisCouldCost(stack);

                var centiVisLastRecorded = handRecordedCentiVisLists.getOrDefault(
                        isMainHand ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND,
                        UnmodifiableCentiVisList.empty()
                );

                if (centiVisCapacity.isEmpty()) {
                    return;
                }
                {
                    poseStack.pushPose();

                    RenderSystem.enableBlend();
                    RenderSystem.defaultBlendFunc();
                    RenderSystem.depthMask(false);
                    float rot = renderAtLeftSgn * 120 * Mth.DEG_TO_RAD / centiVisCapacity.size();
                    int[] rotationMultiplier = {0};
                    for (var pair:centiVisCapacity){
                        var asp = pair.left();
                        var capacityAmount = pair.rightInt();
                        {
                            int recordedCentiVis = centiVisLastRecorded.get(asp);
                            int currentCentiVis = centiVisOwning.get(asp);
                            float heightPercentCurrent = capacityAmount / (float) maxCentiVisCapacity;
                            float innerHeightPercent =
                                    (Mth.lerp(tickDeltaInPeriod,recordedCentiVis,currentCentiVis) / (float) capacityAmount);
                            if (heightPercentCurrent > 0) {
                                {
                                    final float outerX1, outerY1, outerX2, outerY2, outerX3, outerY3,
                                            outerX4, outerY4;
                                    final float outerX5, outerY5, outerX6, outerY6, outerX7, outerY7,
                                            outerX8, outerY8;//arrow increase/decrease
                                    final float innerX1, innerY1, innerX2, innerY2, innerX3, innerY3,
                                            innerX4, innerY4;
                                    {
                                        var rad =
                                                -renderAtLeftSgn * (rot * rotationMultiplier[0]) + Math.PI + (renderAtLeft ? 0 : Math.PI / 2);
                                        float cosA = (float) Math.cos(rad);
                                        float sinA = (float) Math.sin(rad);
                                        //just boring rotation...like your analytic geometry teacher did
                                        {
                                            float x1 = -CAPACITY_BAR_WIDTH / 2F;
                                            float y1 = -FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE / 2F;
                                            float x2 = x1 + CAPACITY_BAR_WIDTH;
                                            float y2 = y1;
                                            float x3 = x2;
                                            float y3 =
                                                    -(heightPercentCurrent * CAPACITY_BAR_HEIGHT) + y1;
                                            float x4 = x1;
                                            float y4 = y3;

                                            float x5 = -ARROW_SIZE / 2F;
                                            float y5 = y4 - ARROW_SIZE;
                                            float x6 = x5 + ARROW_SIZE;
                                            float y6 = y5;
                                            float x7 = x6;
                                            float y7 = y6 - ARROW_SIZE;
                                            float x8 = x5;
                                            float y8 = y7;
                                            outerX1 = x1 * cosA - y1 * sinA;
                                            outerY1 = x1 * sinA + y1 * cosA;
                                            outerX2 = x2 * cosA - y2 * sinA;
                                            outerY2 = x2 * sinA + y2 * cosA;
                                            outerX3 = x3 * cosA - y3 * sinA;
                                            outerY3 = x3 * sinA + y3 * cosA;
                                            outerX4 = x4 * cosA - y4 * sinA;
                                            outerY4 = x4 * sinA + y4 * cosA;
                                            outerX5 = x5 * cosA - y5 * sinA;
                                            outerY5 = x5 * sinA + y5 * cosA;
                                            outerX6 = x6 * cosA - y6 * sinA;
                                            outerY6 = x6 * sinA + y6 * cosA;
                                            outerX7 = x7 * cosA - y7 * sinA;
                                            outerY7 = x7 * sinA + y7 * cosA;
                                            outerX8 = x8 * cosA - y8 * sinA;
                                            outerY8 = x8 * sinA + y8 * cosA;
                                        }
                                        {
                                            float x1 = -CAPACITY_BAR_INNER_WIDTH / 2F;
                                            float y1 =
                                                    -CAPACITY_BAR_INNER_START_AT * heightPercentCurrent - FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE / 2F;
                                            float x2 = x1 + CAPACITY_BAR_INNER_WIDTH;
                                            float y2 = y1;
                                            float x3 = x2;
                                            float y3 =
                                                    -innerHeightPercent * CAPACITY_BAR_INNER_HEIGHT * heightPercentCurrent + y1;
                                            float x4 = x1;
                                            float y4 = y3;
                                            innerX1 = x1 * cosA - y1 * sinA;
                                            innerY1 = x1 * sinA + y1 * cosA;
                                            innerX2 = x2 * cosA - y2 * sinA;
                                            innerY2 = x2 * sinA + y2 * cosA;
                                            innerX3 = x3 * cosA - y3 * sinA;
                                            innerY3 = x3 * sinA + y3 * cosA;
                                            innerX4 = x4 * cosA - y4 * sinA;
                                            innerY4 = x4 * sinA + y4 * cosA;
                                        }
                                    }

                                    float xBaseGotoCenterOffset =
                                            renderAtLeft
                                                    ? FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE / 2F
                                                    : guiWidth - FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE / 2F;
                                    float yBaseGotoCenterOffset =
                                            FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE / 2F;
                                    var m4f = poseStack.last().pose();
                                    //inner bar
                                    {
                                        float r = Color.getRedFromRGB(asp.color) / 255F;
                                        float g = Color.getGreenFromRGB(asp.color) / 255F;
                                        float b = Color.getBlueFromRGB(asp.color) / 255F;
                                        RenderSystem.setShaderTexture(0, CAPACITY_BAR_INNER_PIC);
                                        RenderSystem.setShader(GameRenderer::getPositionColorTexShader);
                                        var bufferBuilder = Tesselator.getInstance().getBuilder();
                                        bufferBuilder.begin(
                                                VertexFormat.Mode.QUADS,
                                                DefaultVertexFormat.POSITION_COLOR_TEX
                                        );
                                        bufferBuilder
                                                .vertex(
                                                        m4f, innerX1 + xBaseGotoCenterOffset,
                                                        innerY1 + yBaseGotoCenterOffset,
                                                        0
                                                )
                                                .color(r, g, b, 1)
                                                .uv(1, 0)
                                                .endVertex();
                                        bufferBuilder
                                                .vertex(
                                                        m4f, innerX2 + xBaseGotoCenterOffset,
                                                        innerY2 + yBaseGotoCenterOffset,
                                                        0
                                                )
                                                .color(r, g, b, 1)
                                                .uv(0, 0)
                                                .endVertex();
                                        bufferBuilder
                                                .vertex(
                                                        m4f, innerX3 + xBaseGotoCenterOffset,
                                                        innerY3 + yBaseGotoCenterOffset,
                                                        0
                                                )
                                                .color(r, g, b, 1)
                                                .uv(0, 1)
                                                .endVertex();
                                        bufferBuilder
                                                .vertex(
                                                        m4f, innerX4 + xBaseGotoCenterOffset,
                                                        innerY4 + yBaseGotoCenterOffset,
                                                        0
                                                )
                                                .color(r, g, b, 1)
                                                .uv(1, 1)
                                                .endVertex();
                                        BufferUploader.drawWithShader(bufferBuilder.end());
                                    }
                                    //outer bar(container) and arrow
                                    {
                                        {
                                            RenderSystem.setShaderTexture(
                                                    0,
                                                    centiVisCouldCost.get(asp) > 0 ? CAPACITY_BAR_MAY_COST_PIC : CAPACITY_BAR_PIC
                                            );
                                            RenderSystem.setShader(GameRenderer::getPositionTexShader);
                                            var bufferBuilder = Tesselator.getInstance().getBuilder();
                                            bufferBuilder.begin(
                                                    VertexFormat.Mode.QUADS,
                                                    DefaultVertexFormat.POSITION_TEX
                                            );
                                            bufferBuilder.vertex(
                                                    m4f, outerX1 + xBaseGotoCenterOffset,
                                                    outerY1 + yBaseGotoCenterOffset,
                                                    0
                                            ).uv(1, 0).endVertex();
                                            bufferBuilder.vertex(
                                                    m4f, outerX2 + xBaseGotoCenterOffset,
                                                    outerY2 + yBaseGotoCenterOffset,
                                                    0
                                            ).uv(0, 0).endVertex();
                                            bufferBuilder.vertex(
                                                    m4f, outerX3 + xBaseGotoCenterOffset,
                                                    outerY3 + yBaseGotoCenterOffset,
                                                    0
                                            ).uv(0, 1).endVertex();
                                            bufferBuilder.vertex(
                                                    m4f, outerX4 + xBaseGotoCenterOffset,
                                                    outerY4 + yBaseGotoCenterOffset,
                                                    0
                                            ).uv(1, 1).endVertex();
                                            BufferUploader.drawWithShader(bufferBuilder.end());
                                        }
                                        //arrow
                                        {
                                            final ResourceLocation arrowResourceLocation;
                                            if (recordedCentiVis < currentCentiVis) {
                                                arrowResourceLocation = CENTIVIS_UP;
                                            } else if (recordedCentiVis > currentCentiVis) {
                                                arrowResourceLocation = CENTIVIS_DOWN;
                                            }else {
                                                arrowResourceLocation = null;
                                            }
                                            if (arrowResourceLocation != null) {
                                                RenderSystem.setShaderTexture(
                                                        0,
                                                        arrowResourceLocation
                                                );
                                                RenderSystem.setShader(GameRenderer::getPositionTexShader);
                                                var bufferBuilder =
                                                        Tesselator.getInstance().getBuilder();
                                                bufferBuilder.begin(
                                                        VertexFormat.Mode.QUADS,
                                                        DefaultVertexFormat.POSITION_TEX
                                                );
                                                bufferBuilder.vertex(
                                                        m4f, outerX5 + xBaseGotoCenterOffset,
                                                        outerY5 + yBaseGotoCenterOffset,
                                                        0
                                                ).uv(0, 1).endVertex();
                                                bufferBuilder.vertex(
                                                        m4f, outerX6 + xBaseGotoCenterOffset,
                                                        outerY6 + yBaseGotoCenterOffset,
                                                        0
                                                ).uv(1, 1).endVertex();
                                                bufferBuilder.vertex(
                                                        m4f, outerX7 + xBaseGotoCenterOffset,
                                                        outerY7 + yBaseGotoCenterOffset,
                                                        0
                                                ).uv(1, 0).endVertex();
                                                bufferBuilder.vertex(
                                                        m4f, outerX8 + xBaseGotoCenterOffset,
                                                        outerY8 + yBaseGotoCenterOffset,
                                                        0
                                                ).uv(0, 0).endVertex();
                                                BufferUploader.drawWithShader(bufferBuilder.end());
                                            }
                                        }
                                    }

//                                    poseStack.popPose();
                                }
                                rotationMultiplier[0] += 1;
                            }
                        }
                    }
                    RenderSystem.depthMask(true);
                    RenderSystem.disableBlend();
                    poseStack.popPose();
                }
            }
            if (centiVisContainerItem instanceof IWandFocusEngineItem engineItem && engineItem.canApplyFocus(
                    stack)) {
                var focus = engineItem.getFocusItemStack(stack);

                RenderSystem.enableBlend();
                RenderSystem.defaultBlendFunc();
                RenderSystem.depthMask(false);


                poseStack.translate(guiHalfWidth, 0, 0);//goto center
                guiGraphics.blit(
                        FOCUS_SLOT_PIC,
                        renderFocusContainerAtX,
                        0/* + 32*renderAtLeftSgn*/,
                        0,
                        0,
                        FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE,
                        FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE,
                        FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE,
                        FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE
                );
                {
                    poseStack.pushPose();
                    poseStack.translate(0, 0, 100);
                    guiGraphics.renderItem(
                            focus,
                            -8 + renderFocusAtX,
                            -8 + (FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE / 2)
                    );
                    poseStack.popPose();
                }
                RenderSystem.depthMask(true);
                RenderSystem.disableBlend();
            }
        }
        poseStack.popPose();
    }

    private static CentiVisList<?> getCentiVisCouldCost(
            ItemStack stack
    ) {
        final CentiVisList<?> centiVisCouldCost;
        if (stack.getItem() instanceof IWandFocusEngineItem engineItem && engineItem.canApplyFocus(
                stack)) {
            var focus = engineItem.getFocusItemStack(stack);
            if (focus.getItem() instanceof IWandFocusItem<?> wandFocusItem) {
                centiVisCouldCost = wandFocusItem.getCentiVisCost(
                        focus,
                        wandFocusItem.getAppliedFocusUpgrades(focus)
                );
            } else {
                centiVisCouldCost = UnmodifiableCentiVisList.of();
            }
        } else {
            centiVisCouldCost = UnmodifiableCentiVisList.of();
        }
        return centiVisCouldCost;
    }
}
