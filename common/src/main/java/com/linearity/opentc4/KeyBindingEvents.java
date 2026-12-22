package com.linearity.opentc4;

import com.linearity.opentc4.mixininjections.client.item.ElementalPickaxeItemInjection;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import dev.architectury.event.events.client.ClientTickEvent;
import dev.architectury.registry.client.keymappings.KeyMappingRegistry;
import net.minecraft.Util;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.glfw.GLFW;
import thaumcraft.common.items.abstracts.wandabstraction.focus.IWandFocusBagItem;
import thaumcraft.common.items.abstracts.wandabstraction.focus.IWandFocusItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandFocusEngineItem;
import thaumcraft.common.lib.network.misc.IChangeFocusPacketC2S;
import thaumcraft.common.lib.network.misc.PacketChangeFocusC2S;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiFunction;

import static com.linearity.opentc4.mixininjections.client.item.ElementalPickaxeItemInjection.TC_ENTITY_TRANSLUCENT_RENDERTYPE_GEN;
import static com.linearity.opentc4.utils.equip.bauble.BaubleUtils.forEachBauble;
import static net.minecraft.client.renderer.RenderStateShard.*;
import static net.minecraft.client.renderer.RenderStateShard.NO_DEPTH_TEST;

public class KeyBindingEvents {

    public static final BiFunction<ResourceLocation, Boolean, RenderType>
            TC_HOVER_UI_RENDER_TYPE_GEN = Util.memoize(
            ((resourceLocation, boolean_) -> {
                RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                        .setShaderState(RENDERTYPE_GUI_OVERLAY_SHADER)
                        .setTextureState(new RenderStateShard.TextureStateShard(resourceLocation, false, false))
                        .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                        .setCullState(NO_CULL)
                        .setLightmapState(LIGHTMAP)
                        .setOverlayState(OVERLAY)
                        .setDepthTestState(NO_DEPTH_TEST)
                        .createCompositeState(boolean_);
                return RenderType.create("thaumcraft_hover_ui", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, true, true, compositeState);
            })
    );
    public static final ResourceLocation INNER_RADIAL = new ResourceLocation(
            OpenTC4.MOD_ID,
            "textures/misc/radial.png"
    );
    public static final RenderType PICKING_FOCUS_BACKGROUND_RENDER_TYPE =
            TC_ENTITY_TRANSLUCENT_RENDERTYPE_GEN.apply(
                    INNER_RADIAL,
                    true
            );
    public static final ResourceLocation OUTER_RADIAL = new ResourceLocation(
            OpenTC4.MOD_ID,
            "textures/misc/radial2.png"
    );
    public static final RenderType PICKING_FOCUS_BACKGROUND_RENDER_TYPE_2 =
            TC_ENTITY_TRANSLUCENT_RENDERTYPE_GEN.apply(
                    OUTER_RADIAL,
                    true
            );
    public static final KeyMapping keyH = new KeyMapping(
            "keys.thaumcraft.active_hover_harness",
            GLFW.GLFW_KEY_H,
            "keys.thaumcraft.category"
    );
    public static final KeyMapping keyG = new KeyMapping(
            "keys.thaumcraft.misc_wand_toggle",
            GLFW.GLFW_KEY_G,
            "keys.thaumcraft.category"
    );
    public static final KeyMapping KEY_CHANGE_FOCUS = new KeyMapping(
            "keys.thaumcraft.change_wand_focus",
            GLFW.GLFW_KEY_Y,
            "keys.thaumcraft.category"
    );

    public static void init() {
        KeyMappingRegistry.register(KEY_CHANGE_FOCUS);
        ClientTickEvent.CLIENT_POST.register(mc -> KeyBindingEvents.focusUITick());
    }

    private static int KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS = Integer.MIN_VALUE;
    private static final List<SimplePair<IChangeFocusPacketC2S, ItemStack>> PACKETS_CAN_PICK =
            new CopyOnWriteArrayList<>();
    private static final SimplePair<IChangeFocusPacketC2S, ItemStack>[] EMPTY_PACKET_PAIR_ARR =
            new SimplePair[0];
    private static ItemStack CURRENT_FOCUS_STACK_TO_DISPLAY = ItemStack.EMPTY;
    private static final int FOCUS_GUI_FULL_EXPAND_REQUIRED_TICKS = 20;
    private static int SELECTED_PACKET_INDEX = Integer.MIN_VALUE;

    private static final boolean TEST_FLAG = true;

    public static void focusUITick() {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        if (Minecraft.getInstance().screen == null) {
            if (KEY_CHANGE_FOCUS.isDown()) {
                if (KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS < 0) {
                    if (player.isShiftKeyDown()) {
                        unloadFocus(player);
                        KEY_CHANGE_FOCUS.consumeClick();
                        return;
                    }
                    KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS = 0;
                }
                if (PACKETS_CAN_PICK.isEmpty()) {
                    if (!updatePreparedChangeFocusPackets(player)) {
                        KEY_CHANGE_FOCUS.consumeClick();
                        return;
                    }
                }
                if (Minecraft.getInstance().mouseHandler.isMouseGrabbed()) {
                    Minecraft.getInstance().mouseHandler.releaseMouse();
                }
                KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS += 1;
                KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS = Math.min(FOCUS_GUI_FULL_EXPAND_REQUIRED_TICKS, KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS);
//                if (TEST_FLAG) {
//                    OpenTC4.LOGGER.warn(
//                            "KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS update to {}",
//                            KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS
//                    );
//                }
            } else {
                if (KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS >= 0) {
                    if (!Minecraft.getInstance().mouseHandler.isMouseGrabbed()) {
                        try {
                            if (SELECTED_PACKET_INDEX >= 0 && SELECTED_PACKET_INDEX < PACKETS_CAN_PICK.size()) {
                                PACKETS_CAN_PICK.get(SELECTED_PACKET_INDEX).a().sendToServer();
                                PACKETS_CAN_PICK.clear();
                                KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS = Integer.MIN_VALUE;
                            }
                        } catch (Exception e) {
                            OpenTC4.LOGGER.error(
                                    "Error while trying to grab and send change focus packets!",
                                    e
                            );
                        }
                        SELECTED_PACKET_INDEX = Integer.MIN_VALUE;
                        Minecraft.getInstance().mouseHandler.grabMouse();
                    }
                    KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS -= 1;
                }else {
                    SELECTED_PACKET_INDEX = Integer.MIN_VALUE;
                    if (!PACKETS_CAN_PICK.isEmpty()) {
                        PACKETS_CAN_PICK.clear();
                    }
                }
            }
        }else {
            KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS = Integer.MIN_VALUE;
            SELECTED_PACKET_INDEX = Integer.MIN_VALUE;
            if (!PACKETS_CAN_PICK.isEmpty()) {
                PACKETS_CAN_PICK.clear();
            }
        }
    }

    public static void prepareAndRenderFocusChange(
            GuiGraphics guiGraphics,
            float deltaFrameTime
    ) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        renderFocusChange(guiGraphics,deltaFrameTime);
    }

    private static void unloadFocus(LocalPlayer player) {
        {
            var handStack = player.getMainHandItem();
            if (handStack.getItem() instanceof IWandFocusEngineItem focusEngine && focusEngine.canApplyFocus(
                    handStack)
                    && !focusEngine.getFocusItemStack(handStack).isEmpty()) {
                new PacketChangeFocusC2S(true).sendToServer();
                return;
            }
        }
        {
            var handStack = player.getOffhandItem();
            if (handStack.getItem() instanceof IWandFocusEngineItem focusEngine && focusEngine.canApplyFocus(
                    handStack)
                    && !focusEngine.getFocusItemStack(handStack).isEmpty()) {
                new PacketChangeFocusC2S(false).sendToServer();
            }
        }
    }

    public static boolean updatePreparedChangeFocusPackets(Player player) {
        PACKETS_CAN_PICK.clear();
        List<SimplePair<IChangeFocusPacketC2S, ItemStack>> results = new ArrayList<>();
        boolean isMainHand = false;
        {
            var handStack = player.getMainHandItem();
            if (handStack.getItem() instanceof IWandFocusEngineItem focusEngine
                    && focusEngine.canApplyFocus(handStack)) {
                CURRENT_FOCUS_STACK_TO_DISPLAY = focusEngine.getFocusItemStack(handStack);
                isMainHand = true;
            }
        }
        if (!isMainHand) {
            var handStack = player.getOffhandItem();
            if (!(handStack.getItem() instanceof IWandFocusEngineItem focusEngine
                    && focusEngine.canApplyFocus(handStack))) {
                return false;
            }
            CURRENT_FOCUS_STACK_TO_DISPLAY = focusEngine.getFocusItemStack(handStack);
        }
        for (int slotIndex = 0; slotIndex < player.getInventory().getContainerSize(); slotIndex++) {
            prepareItemStackAndPacketToChange(
                    "",
                    slotIndex,
                    player.getInventory().getItem(slotIndex),
                    isMainHand,
                    results
            );
        }
        final boolean changeWandForMainHand = isMainHand;
        forEachBauble(
                player, (slot, stack, item) -> {
                    prepareItemStackAndPacketToChange(
                            slot.slotType(),
                            slot.index(),
                            stack,
                            changeWandForMainHand,
                            results
                    );
                    return false;
                }
        );
        PACKETS_CAN_PICK.addAll(results);
        return true;
    }

    private static void prepareItemStackAndPacketToChange(
            String slotType, int slotIndex,
            ItemStack stack,
            boolean changeWandForMainHand,
            List<SimplePair<IChangeFocusPacketC2S, ItemStack>> fillin
    ) {
        if (stack.getItem() instanceof IWandFocusItem) {
            PACKETS_CAN_PICK.add(new SimplePair<>(
                    new PacketChangeFocusC2S(changeWandForMainHand, slotType, slotIndex, -1),
                    stack
            ));
        } else if (stack.getItem() instanceof IWandFocusBagItem bag) {
            var stacksInBag = bag.getStacksWithSlotOrder(stack);
            for (int inBagIndex = 0; inBagIndex < stacksInBag.size(); inBagIndex++) {
                var inBagStack = stacksInBag.get(inBagIndex);
                if (inBagStack.getItem() instanceof IWandFocusItem) {
                    fillin.add(new SimplePair<>(
                            new PacketChangeFocusC2S(
                                    changeWandForMainHand,
                                    slotType,
                                    slotIndex, inBagIndex
                            ),
                            inBagStack
                    ));
                }
            }
        }
    }

    public static void renderFocusChange(
            GuiGraphics guiGraphics,
            float deltaFrameTime
    ) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        if (!KEY_CHANGE_FOCUS.isDown()) {
            renderFocusUI(
                    guiGraphics,
                    deltaFrameTime,
                    KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS - deltaFrameTime
            );
            return;
        }
        renderFocusUI(
                guiGraphics,
                deltaFrameTime,
                KEY_CHANGE_FOCUS_PRESSED_PROGRESS_TICKS + deltaFrameTime
        );
    }

    private static final float UI_MULTIPLIER = 1;
    private static final float FOCUS_COUNT_ADDITIONAL_SIZE_MULTIPLIER = 2.5F;
    private static void renderFocusUI(
            GuiGraphics guiGraphics,
            float deltaFrameTime,
            float progressTicks
    ) {

        if (progressTicks <= 0) {
            return;
        }
        var mc = Minecraft.getInstance();
        var player = mc.player;
        var window = mc.getWindow();
        var mouseHandler = mc.mouseHandler;
        if (player == null) {
            return;
        }
        var ticks = player.tickCount + deltaFrameTime;

        var guiWidth = guiGraphics.guiWidth();
        var guiHeight = guiGraphics.guiHeight();
//        int screenWidth = window.getScreenWidth();
//        int screenHeight = window.getScreenHeight();
        double mouseX = mouseHandler.xpos() * guiWidth / mc.getWindow().getScreenWidth();
        double mouseY = mouseHandler.ypos() * guiHeight/window.getScreenHeight();
        float scale = Math.min(1, progressTicks / (float)FOCUS_GUI_FULL_EXPAND_REQUIRED_TICKS);
        var poseStack = guiGraphics.pose();
        poseStack.pushPose();//stack A
        poseStack.translate(guiWidth / 2F, guiHeight / 2F, 0);//goto center
        float width = (16.0F + (float) PACKETS_CAN_PICK.size()*FOCUS_COUNT_ADDITIONAL_SIZE_MULTIPLIER) * UI_MULTIPLIER;
//        poseStack.scale(1/(float)screenWidth, 1/(float)screenWidth, 1);

        {
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask(false);
            RenderSystem.setShaderColor(0.5F, 0.5F, 0.5F, 0.5F);
            poseStack.pushPose();
            poseStack.translate(0,0,-200);
            poseStack.scale(scale, scale, 1.0F);
            int innerBGSize = (int) (width * 2.75F);
            int outerBGSize = (int) (width * 2.55F);
            var m4f = poseStack.last().pose();
            m4f.rotateZ(((ticks % 720F) / 2.0F) * Mth.DEG_TO_RAD);
            guiGraphics.blit(INNER_RADIAL, -innerBGSize/2, -innerBGSize/2, 0, 0, innerBGSize, innerBGSize, innerBGSize, innerBGSize);
            m4f.rotateZ(-((ticks % 720F)) * Mth.DEG_TO_RAD);
            guiGraphics.blit(OUTER_RADIAL, -outerBGSize/2, -outerBGSize/2, 0, 0, outerBGSize, outerBGSize, outerBGSize, outerBGSize);
            poseStack.popPose();
            RenderSystem.depthMask(true);
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
            RenderSystem.disableBlend();
        }
        if (!CURRENT_FOCUS_STACK_TO_DISPLAY.isEmpty()) {
            guiGraphics.renderItem(
                    CURRENT_FOCUS_STACK_TO_DISPLAY,
                    -8, -8
            );
        }
        var packets = PACKETS_CAN_PICK.toArray(EMPTY_PACKET_PAIR_ARR);
        int packetsSize = packets.length;
        if (packetsSize == 0) {
            poseStack.pushPose();//end stack A
            return;
        }
        {
            poseStack.pushPose();
            var rotationAfterRender = 360 / (float) packetsSize;
            float currentRot = -90.0F * scale;
            int pickedIndex = Integer.MIN_VALUE;
            for (int packetIndex = 0; packetIndex < packetsSize; packetIndex++) {
                var packetPair = packets[packetIndex];

                double itemXCoord = Math.cos((currentRot + (rotationAfterRender*packetIndex))*Mth.DEG_TO_RAD) * width * scale;
                double itemYCoord = Math.sin((currentRot + (rotationAfterRender*packetIndex))*Mth.DEG_TO_RAD) * width * scale;

                var mouseXOffsetToPicked =
                        (int) (mouseX - guiWidth/2F - itemXCoord);
                var mouseYOffsetToPicked =
                        (int) (mouseY - guiHeight/2F - itemYCoord);
                poseStack.pushPose();
                poseStack.translate(itemXCoord, itemYCoord, 200);
                guiGraphics.renderItem(packetPair.b(), -8, -8);
                if (-10 < mouseXOffsetToPicked && mouseXOffsetToPicked < 10 && -10 < mouseYOffsetToPicked && mouseYOffsetToPicked < 10) {
                    pickedIndex = packetIndex;
                    guiGraphics.renderTooltip(
                            mc.font,
                            packetPair.b(),
                            -8, -8
                    );
                }
                poseStack.popPose();
            }

            SELECTED_PACKET_INDEX = pickedIndex;

            poseStack.popPose();
        }
        poseStack.popPose();//end stack A
    }
}
