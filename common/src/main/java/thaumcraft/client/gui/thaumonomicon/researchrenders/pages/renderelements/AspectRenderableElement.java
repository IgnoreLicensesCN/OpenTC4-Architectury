package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.ObjectIntPair;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.PositiveValue;
import com.mojang.blaze3d.systems.RenderSystem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.CompoundAspect;
import thaumcraft.api.aspects.PrimalAspect;
import thaumcraft.api.listeners.aspects.item.basic.getters.ItemBasicAspectGetter;
import thaumcraft.api.research.ResearchAndScannedInfo;
import thaumcraft.api.scan.ThaumcraftScannedTypes;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IClickableCategory.inRangeByCenterAndOffset;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AspectRenderableElement implements ResearchPageRenderableElement {
    public @Nullable Aspect aspect;

    public AspectRenderableElement(@NotNull Aspect aspect) {
        this.aspect = aspect;
    }

    @NoJsonSerialization
    public List<ObjectIntPair<ItemStack>> stackAndOwnedAmountForAspect = new ArrayList<>();

    public static final float DEFAULT_LEFT_SCALE = 4;
    public static final float DEFAULT_RIGHT_SCALE = 2;

    @PositiveValue
    private float leftScale = DEFAULT_LEFT_SCALE;
    @PositiveValue
    private float rightScale = DEFAULT_RIGHT_SCALE;
    @PositiveValue
    private float mainScale = 1;
    @PositiveValue
    private int lineSpace = 16;

    private final int itemRenderOffsetX = 16;

    private final int itemRenderOffsetY = 16;

    @PositiveValue
    private int itemsPerLine = 6;


    public static final Map<Class<? extends Aspect>, BiFunction<Aspect, AspectRenderableElement, ResearchPageRenderableElement>>
            SHOW_ASPECT_RULE = new ConcurrentHashMap<>();

    static {
        SHOW_ASPECT_RULE.put(
                PrimalAspect.class, (a, aspectRenderableElement) ->
                        new RenderablePrimalAspectDescription(
                                (PrimalAspect) a,
                                aspectRenderableElement.getRightScale()
                                        * aspectRenderableElement.getMainScale()
                        )
        );
        SHOW_ASPECT_RULE.put(
                CompoundAspect.class, (a, aspectRenderableElement) ->
                        new RenderableCompoundAspectDescription(
                                (CompoundAspect) a,
                                aspectRenderableElement.getRightScale()
                                        * aspectRenderableElement.getMainScale()
                        )
        );
    }

    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
        var player = Minecraft.getInstance().player;
        if (player == null || aspect == null || !(aspect.hasDiscoveredBy(player))) {
            return;
        }
        RenderSystem.depthMask(true);
        var poseStack = guiGraphics.pose();

        poseStack.pushPose();
        poseStack.translate(ctx.getCurrentStartX(), ctx.getCurrentStartY(), 0);
        var leftWidthScaled = getLeftWidthScaled();
        var leftHeightScaled = getLeftHeightScaled();
        drawAspectWithName(
                guiGraphics,
                aspect,
                leftWidthScaled,
                leftHeightScaled,
                getLeftScale() * getMainScale()
        );
        {
            var gotRule = SHOW_ASPECT_RULE.get(aspect.getClass());
            if (gotRule != null) {
                var rightRenderer = getRightElement();
                if (rightRenderer != null) {
                    poseStack.pushPose();
                    poseStack.translate(leftWidthScaled, leftHeightScaled / 2F, 0);
                    ctx.addChildOccupiedWidth(leftWidthScaled);
                    ctx.addChildOccupiedHeight(leftHeightScaled / 2F);
                    rightRenderer.renderCurrentElement(
                            guiGraphics,
                            mouseX,
                            mouseY,
                            partialTicks,
                            ctx
                    );
                    ctx.addChildOccupiedHeight(-leftHeightScaled / 2F);
                    ctx.addChildOccupiedWidth(-leftWidthScaled);
                    poseStack.popPose();
                }
            }
        }
        poseStack.popPose();

        if (inRangeByCenterAndOffset(
                mouseY,
                ctx.getCurrentStartY() + leftHeightScaled / 2F,
                leftHeightScaled / 2F
        )
                && inRangeByCenterAndOffset(
                mouseX,
                ctx.getCurrentStartX() + leftWidthScaled / 2F,
                leftWidthScaled / 2F
        )
        ) {

            int i = 0;
            poseStack.pushPose();
            poseStack.translate(16 * getMainScale(), 16 * getMainScale(), 100);
            var current = stackAndOwnedAmountForAspect;
            for (var pair : current) {
                int lineNumber = (i / getItemsPerLine());
                int atIndexOfLine = i % getItemsPerLine();
                poseStack.pushPose();
                poseStack.translate(
                        mouseX + atIndexOfLine * getItemRenderOffsetX(),
                        mouseY + lineNumber * getItemRenderOffsetY(),
                        0
                );
                {
                    IRenderableAsChildResearchPage.renderItemStack(
                            guiGraphics, pair.left(),
                            0, 0,
                            getMainScale()
                    );
                }
                poseStack.popPose();
                i += 1;
            }
            i = 0;
            for (var pair : current) {
                int lineNumber = (i / getItemsPerLine());
                int atIndexOfLine = i % getItemsPerLine();
                poseStack.pushPose();
                poseStack.translate(
                        mouseX + atIndexOfLine * getItemRenderOffsetX(),
                        mouseY + lineNumber * getItemRenderOffsetY(),
                        0
                );
                poseStack.translate(4 * getMainScale(), 4 * getMainScale(), 200);
                poseStack.scale(getMainScale(), getMainScale(), 1);
                {
                    guiGraphics.drawString(
                            Minecraft.getInstance().font,
                            String.valueOf(pair.rightInt()),
                            0, 0,
                            0xFFFFFFFF,
                            true
                    );
                }
                poseStack.popPose();
                i += 1;
            }
            poseStack.popPose();
        }

        ctx.addChildOccupiedHeight(leftHeightScaled + getLineSpace() * getMainScale());
        RenderSystem.depthMask(false);
    }

    public static void drawAspectWithName(
            GuiGraphics guiGraphics,
            Aspect aspect,
            double widthScaled,
            double heightScaled,
            double partScaled
    ) {
        var poseStack = guiGraphics.pose();
        {
            poseStack.pushPose();
            poseStack.scale(
                    (float) (partScaled),
                    (float) (partScaled),
                    1
            );
            guiGraphics.drawString(
                    Minecraft.getInstance().font,
                    aspect.getImageComponent(),
                    0,
                    0,
                    0xFF999999,
                    false
            );
            poseStack.popPose();
        }
        {
            poseStack.pushPose();
            var aspName = aspect.getLatinNameString();
            poseStack.translate(
                    ((widthScaled / 2F)
                            - (Minecraft.getInstance().font.width(aspName) / 2F)
                    ),
                    heightScaled,
                    0
            );
            guiGraphics.drawString(
                    Minecraft.getInstance().font,
                    aspName,
                    0,
                    0,
                    0xFF999999,
                    false
            );
            poseStack.popPose();
        }
    }

    private double getLeftHeightScaled() {
        if (aspect == null) {
            return 0;
        }
        return Minecraft.getInstance().font.lineHeight * getLeftScale() * getMainScale();
    }

    private double getLeftWidthScaled() {
        if (aspect == null) {
            return 0;
        }
        var rightElement = getRightElement();
        double additionalWidthFromRight = 0;
        if (rightElement != null) {
            additionalWidthFromRight = rightElement.willOccupyWidth();
        }
        return Minecraft.getInstance().font.width(aspect.getImageComponent()) * getLeftScale() * getMainScale()
                + additionalWidthFromRight;
    }

    @Override
    public double willOccupyWidth() {
        if (aspect == null) {
            return 0;
        }
        var player = Minecraft.getInstance().player;
        if (player == null || !(aspect.hasDiscoveredBy(player))) {
            return 0;
        }
        return getLeftWidthScaled();
    }

    @Override
    public double willOccupyHeight() {
        if (aspect == null) {
            return 0;
        }
        var player = Minecraft.getInstance().player;
        if (player == null || !(aspect.hasDiscoveredBy(player))) {
            return 0;
        }
        var rightElement = getRightElement();
        double additionalHeightFromRight = 0;
        var leftOccupied = getLeftHeightScaled() + getLineSpace() * getMainScale();
        if (rightElement != null) {
            additionalHeightFromRight =
                    (rightElement.willOccupyHeight() / 2F) + leftOccupied / 2F;
        }
        return Math.max(leftOccupied, additionalHeightFromRight);
    }

    @NoJsonSerialization
    private @Nullable ResearchPageRenderableElement rightElement = null;
    @NoJsonSerialization
    private boolean initedRight = false;

    protected @Nullable ResearchPageRenderableElement getRightElement() {
        if (aspect == null) {
            return null;
        }
        if (!initedRight) {
            initedRight = true;
            rightElement = SHOW_ASPECT_RULE.get(aspect.getClass()).apply(aspect, this);
        }
        return rightElement;
    }

    @Override
    public void refreshAsElement(IRenderableAsChildResearchPage.IParentProvidedContext ctx) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        refreshFor(ResearchAndScannedInfo.getFromLiving(player), aspect);
    }

    protected void refreshFor(ResearchAndScannedInfo info, Aspect aspect) {
        List<ObjectIntPair<ItemStack>> toDisplay = new ArrayList<>();
        for (var itemID : info.scannedThings.get(ThaumcraftScannedTypes.ITEM)) {
            var item = BuiltInRegistries.ITEM.get(itemID);
            var aspects = ItemBasicAspectGetter.getBasicAspects(item, true);
            var amount = aspects.get(aspect);
            if (amount != 0) {
                toDisplay.add(new ObjectIntPair<>(item.getDefaultInstance(), amount));
            }
        }
        stackAndOwnedAmountForAspect = toDisplay;
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "aspect_renderable_element");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
