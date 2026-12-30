package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.ObjectIntPair;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.PositiveValue;
import com.mojang.blaze3d.systems.RenderSystem;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.CompoundAspect;
import thaumcraft.api.aspects.PrimalAspect;
import thaumcraft.api.listeners.aspects.item.basic.getters.ItemBasicAspectGetter;
import thaumcraft.api.research.ResearchAndScannedInfo;
import thaumcraft.api.scan.ThaumcraftScannedTypes;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IClickableCategory.inRangeByCenterAndOffset;

@Getter
public class AspectRenderableResearchPage implements IRenderableAsChildResearchPage{
    public List<Aspect> aspects = new ArrayList<>();
    @NoJsonSerialization
    public Map<Aspect,List<ObjectIntPair<ItemStack>>> stackAndOwnedAmountForAspect = new ConcurrentHashMap<>();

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

    private int itemRenderOffsetX = 16;

    private int itemRenderOffsetY = 16;

    @PositiveValue
    private int itemsPerLine = 6;


    private static final Component PRIMAL_DESC = Component.translatable("aspect.thaumcraft.primal").withStyle(s -> s.withColor(0x444444));
    public static final Map<Class<? extends Aspect>, Function<Aspect, Component>> SHOW_ASPECT_RULE = new ConcurrentHashMap<>();
    static {
        SHOW_ASPECT_RULE.put(PrimalAspect.class,(a) -> PRIMAL_DESC);
        SHOW_ASPECT_RULE.put(CompoundAspect.class,(a) -> Component.literal("=")
                .append(getNameMarkedAspect(((CompoundAspect) a).components.aspectA()))
                .append("+")
                .append(getNameMarkedAspect(((CompoundAspect) a).components.aspectB()))
        );
    }

    private static Component getNameMarkedAspect(Aspect a) {
        return a.getImageComponentWithMark(a.getLatinNameString());
    }

    @Override
    public void renderCurrentPagesAsChild(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IParentProvidedContext ctx
    ) {
        RenderSystem.depthMask(true);
        var poseStack = guiGraphics.pose();
        int lineHeight = Minecraft.getInstance().font.lineHeight;
        for (var aspect : aspects) {
            var leftComponent = aspect.getImageComponent();
            poseStack.pushPose();
            poseStack.translate(ctx.getCurrentStartX(),ctx.getCurrentStartY(),0);
            var leftWidthScaled = Minecraft.getInstance().font.width(leftComponent) * getLeftScale() * getMainScale();
            float leftHeightScaled = lineHeight * getLeftScale() * getMainScale();
            {
                {
                    poseStack.pushPose();
                    poseStack.scale(
                            getLeftScale() * getMainScale(),
                            getLeftScale() * getMainScale(),
                            1
                    );
                    guiGraphics.drawString(
                            Minecraft.getInstance().font,
                            leftComponent,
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
                            ((leftWidthScaled / 2F)
                                    - (Minecraft.getInstance().font.width(aspName) / 2F)
                            ),
                            leftHeightScaled,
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
            {
                var gotRule = SHOW_ASPECT_RULE.get(aspect.getClass());
                if (gotRule != null) {
                    {
                        poseStack.pushPose();
                        poseStack.translate(
                                leftWidthScaled,
                                lineHeight * ((getLeftScale() - getRightScale()) / 2F) * getMainScale(),
                                0
                        );
                        poseStack.scale(
                                getRightScale() * getMainScale(),
                                getRightScale() * getMainScale(),
                                1
                        );
                        guiGraphics.drawString(
                                Minecraft.getInstance().font,
                                gotRule.apply(aspect),
                                0, 0,
                                0xFF999999,
                                false
                        );
                        poseStack.popPose();
                    }
                }
            }
            poseStack.popPose();

            if (inRangeByCenterAndOffset(mouseY,
                    ctx.getCurrentStartY() + leftHeightScaled/2F,
                    leftHeightScaled/2F)
                    && inRangeByCenterAndOffset(mouseX,
                    ctx.getCurrentStartX() + leftWidthScaled/2F,
                    leftWidthScaled/2F
            )
            ){

                int i = 0;
                poseStack.pushPose();
                poseStack.translate(16*getMainScale(),16*getMainScale(),100);
                var current = stackAndOwnedAmountForAspect.getOrDefault(aspect,List.of());
                for (var pair:current){
                    int lineNumber = (i / getItemsPerLine());
                    int atIndexOfLine = i % getItemsPerLine();
                    poseStack.pushPose();
                    poseStack.translate(
                            mouseX + atIndexOfLine*getItemRenderOffsetX(),
                            mouseY + lineNumber*getItemRenderOffsetY(),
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
                for (var pair:current){
                    int lineNumber = (i / getItemsPerLine());
                    int atIndexOfLine = i % getItemsPerLine();
                    poseStack.pushPose();
                    poseStack.translate(
                            mouseX + atIndexOfLine*getItemRenderOffsetX(),
                            mouseY + lineNumber*getItemRenderOffsetY(),
                            0
                    );
                    poseStack.translate(4*getMainScale(), 4*getMainScale(),200);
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

            ctx.addChildOccupiedHeight(leftHeightScaled + getLineSpace()*getMainScale());
        }
        RenderSystem.depthMask(false);
    }


    @Override
    public void refreshAsChild(IParentProvidedContext ctx) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        for (var aspect : aspects) {
            refreshFor(ResearchAndScannedInfo.getFromLiving(player), aspect);
        }
    }

    protected void refreshFor(ResearchAndScannedInfo info,Aspect aspect) {
        List<ObjectIntPair<ItemStack>> toDisplay = new ArrayList<>();
        for (var itemID:info.scannedThings.get(ThaumcraftScannedTypes.ITEM)){
            var item = BuiltInRegistries.ITEM.get(itemID);
            var aspects = ItemBasicAspectGetter.getBasicAspects(item,true);
            var amount = aspects.get(aspect);
            if (amount != 0){
                toDisplay.add(new ObjectIntPair<>(item.getDefaultInstance(), amount));
            }
        }
        stackAndOwnedAmountForAspect.put(aspect,toDisplay);
    }

    @Override
    public boolean mouseClickedAsChild(
            double mouseX,
            double mouseY,
            int button,
            IParentProvidedContext ctx
    ) {
        return false;
    }

    @Override
    public boolean mouseDraggedAsChild(
            double mouseX,
            double mouseY,
            int button,
            double deltaX,
            double deltaY,
            IParentProvidedContext ctx
    ) {
        return false;
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID, "aspect_renderable_page");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
