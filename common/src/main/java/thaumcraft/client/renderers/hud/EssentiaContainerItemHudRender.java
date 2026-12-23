package thaumcraft.client.renderers.hud;

import com.linearity.opentc4.Color;
import com.linearity.opentc4.OpenTC4;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.architectury.event.events.client.ClientGuiEvent;
import it.unimi.dsi.fastutil.objects.ObjectIntBiConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.items.abstracts.wandabstraction.wand.ICentiVisContainerItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandFocusEngineItem;

public class EssentiaContainerItemHudRender {
    public static void init() {

        ClientGuiEvent.RENDER_HUD.register(EssentiaContainerItemHudRender::render);
    }

    private static final ResourceLocation FOCUS_SLOT_PIC =
            new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/wand/focus_slot.png");
    private static final ResourceLocation CAPACITY_BAR_PIC =
            new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/wand/centivis_capacity_bar.png");
    private static final ResourceLocation CAPACITY_BAR_INNER_PIC =
            new ResourceLocation(OpenTC4.MOD_ID, "textures/gui/wand/centivis_bar.png");

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void render(GuiGraphics graphics, float tickDelta) {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        var mainHand = player.getMainHandItem();
        var offHand = player.getOffhandItem();
        int[] maxCentiVisCapacity = {1};
        ObjectIntBiConsumer<? extends Aspect> maxCentivisResolver = (a, i) -> {
            if (i > maxCentiVisCapacity[0]) {
                maxCentiVisCapacity[0] = i;
            }
        };
        if (mainHand.getItem() instanceof ICentiVisContainerItem centiVisContainerItem) {
            centiVisContainerItem.getAllCentiVisCapacity(mainHand).forEach(maxCentivisResolver);
        }
        if (offHand.getItem() instanceof ICentiVisContainerItem centiVisContainerItem) {
            centiVisContainerItem.getAllCentiVisCapacity(offHand).forEach(maxCentivisResolver);
        }
        if (mainHand.getItem() instanceof ICentiVisContainerItem<?> centiVisContainerItem) {
            renderPart(
                    true,
                    mainHand,
                    centiVisContainerItem,
                    graphics,
                    tickDelta,
                    maxCentiVisCapacity[0]
            );
        }
        if (offHand.getItem() instanceof ICentiVisContainerItem<?> centiVisContainerItem) {
            renderPart(
                    false,
                    offHand,
                    centiVisContainerItem,
                    graphics,
                    tickDelta,
                    maxCentiVisCapacity[0]
            );
        }
    }

    private static final int FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE = 32;
    private static final int CAPACITY_BAR_WIDTH = 32;
    private static final int CAPACITY_BAR_HEIGHT = 48;
    private static final int CAPACITY_BAR_INNER_START_AT = 8;
    private static final int CAPACITY_BAR_INNER_WIDTH = 10;
    private static final int CAPACITY_BAR_INNER_END_AT = CAPACITY_BAR_HEIGHT - 8;
    private static final int CAPACITY_BAR_INNER_HEIGHT =
            CAPACITY_BAR_INNER_END_AT - CAPACITY_BAR_INNER_START_AT;

    public static void renderPart(
            boolean isMainHand,
            ItemStack stack,
            ICentiVisContainerItem<?> centiVisContainerItem,
            GuiGraphics guiGraphics, float tickDelta, int maxCentiVisCapacity
    ) {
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
                    centiVisCapacity.forEach((asp, capacityAmount) -> {
                        float heightPercentCurrent = capacityAmount / (float) maxCentiVisCapacity;
                        float innerHeightPercent = (centiVisOwning.get(asp) / (float) capacityAmount);
                        if (heightPercentCurrent > 0) {
                            {
//                                    poseStack.pushPose();
//                                    poseStack.translate(renderFocusContainerAtX,0,0);
//                                    poseStack.translate(renderFocusAtX,FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE,0);
                                final float outerX1, outerY1, outerX2, outerY2, outerX3, outerY3,
                                        outerX4, outerY4;
                                final float innerX1, innerY1, innerX2, innerY2, innerX3, innerY3,
                                        innerX4, innerY4;
                                {
                                    var rad =
                                            -renderAtLeftSgn * (rot * rotationMultiplier[0]) + Math.PI + (renderAtLeft ? 0 : Math.PI / 2);
                                    float cosA = (float) Math.cos(rad);
                                    float sinA = (float) Math.sin(rad);
                                    {
                                        float x1 = -CAPACITY_BAR_WIDTH / 2F;
                                        float y1 = -FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE / 2F;
                                        float x2 = x1 + CAPACITY_BAR_WIDTH;
                                        float y2 = y1;
                                        float x3 = x2;
                                        float y3 = -(heightPercentCurrent * CAPACITY_BAR_HEIGHT) + y1;
                                        float x4 = x1;
                                        float y4 = y3;
                                        outerX1 = x1 * cosA - y1 * sinA;
                                        outerY1 = x1 * sinA + y1 * cosA;
                                        outerX2 = x2 * cosA - y2 * sinA;
                                        outerY2 = x2 * sinA + y2 * cosA;
                                        outerX3 = x3 * cosA - y3 * sinA;
                                        outerY3 = x3 * sinA + y3 * cosA;
                                        outerX4 = x4 * cosA - y4 * sinA;
                                        outerY4 = x4 * sinA + y4 * cosA;
                                    }
                                    {
                                        float x1 = -CAPACITY_BAR_INNER_WIDTH / 2F;
                                        float y1 =
                                                -CAPACITY_BAR_INNER_START_AT*heightPercentCurrent - FOCUS_CONTAINER_IMAGE_DISPLAY_SIZE / 2F;
                                        float x2 = x1 + CAPACITY_BAR_INNER_WIDTH;
                                        float y2 = y1;
                                        float x3 = x2;
                                        float y3 =
                                                -innerHeightPercent * CAPACITY_BAR_INNER_HEIGHT*heightPercentCurrent + y1;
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
                                            .uv(0, 1)
                                            .endVertex();
                                    bufferBuilder
                                            .vertex(
                                                    m4f, innerX2 + xBaseGotoCenterOffset,
                                                    innerY2 + yBaseGotoCenterOffset,
                                                    0
                                            )
                                            .color(r, g, b, 1)
                                            .uv(1, 1)
                                            .endVertex();
                                    bufferBuilder
                                            .vertex(
                                                    m4f, innerX3 + xBaseGotoCenterOffset,
                                                    innerY3 + yBaseGotoCenterOffset,
                                                    0
                                            )
                                            .color(r, g, b, 1)
                                            .uv(1, 0)
                                            .endVertex();
                                    bufferBuilder
                                            .vertex(
                                                    m4f, innerX4 + xBaseGotoCenterOffset,
                                                    innerY4 + yBaseGotoCenterOffset,
                                                    0
                                            )
                                            .color(r, g, b, 1)
                                            .uv(0, 0)
                                            .endVertex();
                                    BufferUploader.drawWithShader(bufferBuilder.end());
                                }
                                //outer bar(container)
                                {
                                    RenderSystem.setShaderTexture(0, CAPACITY_BAR_PIC);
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
                                    ).uv(0, 1).endVertex();
                                    bufferBuilder.vertex(
                                            m4f, outerX2 + xBaseGotoCenterOffset,
                                            outerY2 + yBaseGotoCenterOffset,
                                            0
                                    ).uv(1, 1).endVertex();
                                    bufferBuilder.vertex(
                                            m4f, outerX3 + xBaseGotoCenterOffset,
                                            outerY3 + yBaseGotoCenterOffset,
                                            0
                                    ).uv(1, 0).endVertex();
                                    bufferBuilder.vertex(
                                            m4f, outerX4 + xBaseGotoCenterOffset,
                                            outerY4 + yBaseGotoCenterOffset,
                                            0
                                    ).uv(0, 0).endVertex();
                                    BufferUploader.drawWithShader(bufferBuilder.end());
                                }

//                                    poseStack.popPose();
                            }
                            rotationMultiplier[0] += 1;
                        }
                    });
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
}
