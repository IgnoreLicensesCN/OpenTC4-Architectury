package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IClickableCategory.inRangeByCenterAndOffset;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage.*;

@Getter
public class LeftRightPairedPage implements IRenderableResearchPage {
    public static final ResourceLocation RESEARCH_PAGE_DEFAULT_BACKGROUND = new ResourceLocation(
            OpenTC4.MOD_ID,
            "textures/gui/thaumonomicon/research_page_elements/research_page_paired_background.png"
    );
    public static final ResourceLocation RESEARCH_PAGE_DEFAULT_BACK_TO_CATEGORIES =
            new ResourceLocation(
                    OpenTC4.MOD_ID,
                    "textures/gui/thaumonomicon/research_page_elements/research_page_back_to_categories.png"
            );
    public static final ResourceLocation RESEARCH_PAGE_DEFAULT_PREV_PAGE = new ResourceLocation(
            OpenTC4.MOD_ID,
            "textures/gui/thaumonomicon/research_page_elements/research_page_prev_page.png"
    );
    public static final ResourceLocation RESEARCH_PAGE_DEFAULT_NEXT_PAGE = new ResourceLocation(
            OpenTC4.MOD_ID,
            "textures/gui/thaumonomicon/research_page_elements/research_page_next_page.png"
    );
    public static final int DEFAULT_TOTAL_WIDTH = 256;
    public static final int DEFAULT_TOTAL_HEIGHT = 181;
    public static final int DEFAULT_TOTAL_CENTER_X = 0;
    public static final int DEFAULT_TOTAL_CENTER_Y = 0;
    public static final int DEFAULT_SWITCH_PAGE_WIDTH = 12;
    public static final int DEFAULT_SWITCH_PAGE_HEIGHT = 9;
    public static final int DEFAULT_BACK_TO_CATEGORIES_WIDTH = 20;
    public static final int DEFAULT_BACK_TO_CATEGORIES_HEIGHT = 12;
    public static final int DEFAULT_GIVEN_INNER_WIDTH = 108;
    public static final int DEFAULT_GIVEN_INNER_HEIGHT = 166;
    public static final int DEFAULT_PAGE_X_OFFSET = 4;

    public static final Codec<LeftRightPairedPage> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    ResourceLocation.CODEC
                            .fieldOf("background")
                            .orElse(RESEARCH_PAGE_DEFAULT_BACKGROUND)
                            .forGetter(LeftRightPairedPage::getBackground),
                    ResourceLocation.CODEC
                            .fieldOf("prev_page_icon")
                            .orElse(RESEARCH_PAGE_DEFAULT_PREV_PAGE)
                            .forGetter(LeftRightPairedPage::getPrevPageIcon),
                    ResourceLocation.CODEC
                            .fieldOf("next_page_icon")
                            .orElse(RESEARCH_PAGE_DEFAULT_NEXT_PAGE)
                            .forGetter(LeftRightPairedPage::getNextPageIcon),
                    ResourceLocation.CODEC
                            .fieldOf("back_to_categories_icon")
                            .orElse(RESEARCH_PAGE_DEFAULT_BACK_TO_CATEGORIES)
                            .forGetter(LeftRightPairedPage::getBackToCategoriesIcon),
                    ExtraCodecs.POSITIVE_INT
                            .fieldOf("width")
                            .orElse(DEFAULT_TOTAL_WIDTH)
                            .forGetter(LeftRightPairedPage::getTotalWidth),
                    ExtraCodecs.POSITIVE_INT
                            .fieldOf("height")
                            .orElse(DEFAULT_TOTAL_HEIGHT)
                            .forGetter(LeftRightPairedPage::getTotalHeight),
                    ExtraCodecs.POSITIVE_INT
                            .fieldOf("each_page_inner_width")
                            .orElse(DEFAULT_GIVEN_INNER_WIDTH)
                            .forGetter(LeftRightPairedPage::getGivenInnerWidth),
                    ExtraCodecs.POSITIVE_INT
                            .fieldOf("each_page_inner_height")
                            .orElse(DEFAULT_GIVEN_INNER_HEIGHT)
                            .forGetter(LeftRightPairedPage::getGivenInnerHeight),
                    ExtraCodecs.POSITIVE_INT
                            .fieldOf("page_x_offset")
                            .orElse(DEFAULT_PAGE_X_OFFSET)
                            .forGetter(LeftRightPairedPage::getPageXOffset),
                    ExtraCodecs.POSITIVE_INT
                            .fieldOf("switch_page_button_width")
                            .orElse(DEFAULT_SWITCH_PAGE_WIDTH)
                            .forGetter(LeftRightPairedPage::getSwitchPageButtonWidth),
                    ExtraCodecs.POSITIVE_INT
                            .fieldOf("switch_page_button_height")
                            .orElse(DEFAULT_SWITCH_PAGE_HEIGHT)
                            .forGetter(LeftRightPairedPage::getSwitchPageButtonHeight),
                    ExtraCodecs.POSITIVE_INT
                            .fieldOf("back_to_categories_width")
                            .orElse(DEFAULT_BACK_TO_CATEGORIES_WIDTH)
                            .forGetter(LeftRightPairedPage::getSwitchPageButtonHeight),
                    ExtraCodecs.POSITIVE_INT
                            .fieldOf("back_to_categories_height")
                            .orElse(DEFAULT_BACK_TO_CATEGORIES_HEIGHT)
                            .forGetter(LeftRightPairedPage::getSwitchPageButtonHeight),
                    IRenderableResearchPage.DISPATCH_CODEC
                            .optionalFieldOf("left_page")
                            .forGetter(LeftRightPairedPage::getLeftPageOptional),
                    IRenderableResearchPage.DISPATCH_CODEC
                            .optionalFieldOf("right_page")
                            .forGetter(LeftRightPairedPage::getRightPageOptional)
            ).apply(i, LeftRightPairedPage::new)
    );
    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "left_right_paired_page");

    @Override
    public ResourceLocation type() {
        return TYPE;
    }

    public final ResourceLocation background;
    public final ResourceLocation prevPageIcon;
    public final ResourceLocation nextPageIcon;
    public final ResourceLocation backToCategoriesIcon;
    public final int totalWidth;
    public final int totalHeight;
    public final int givenInnerWidth;
    public final int givenInnerHeight;
    public final int pageXOffset;
    public final int switchPageButtonWidth;
    public final int switchPageButtonHeight;
    public final int backToCategoriesButtonWidth;
    public final int backToCategoriesButtonHeight;
    public final
    @Nullable SimplePair<IRenderableResearchPage, IRenderableAsChildResearchPage.ParentProvidedContext.MutableParentProvidedContext>
    @NotNull [/*2*/] innerPages;

    public Optional<IRenderableResearchPage> getLeftPageOptional() {
        var leftPair = innerPages[0];
        return leftPair == null ? Optional.empty() : leftPair.aOptional();
    }

    public Optional<IRenderableResearchPage> getRightPageOptional() {
        var rightPair = innerPages[1];
        return rightPair == null ? Optional.empty() : rightPair.aOptional();
    }

    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    public LeftRightPairedPage(
            ResourceLocation background,
            ResourceLocation prevPageIcon,
            ResourceLocation nextPageIcon,
            ResourceLocation backToCategoriesIcon,
            int totalWidth, int totalHeight,
            int givenInnerWidth, int givenInnerHeight,
            int pageXOffset,
            int switchPageButtonWidth, int switchPageButtonHeight,
            int backToCategoriesButtonWidth, int backToCategoriesButtonHeight,
            Optional<IRenderableResearchPage> leftPage, Optional<IRenderableResearchPage> rightPage
    ) {
        this(
                background, prevPageIcon, nextPageIcon, backToCategoriesIcon,
                totalWidth, totalHeight,
                givenInnerWidth, givenInnerHeight,
                pageXOffset,
                switchPageButtonWidth, switchPageButtonHeight,
                backToCategoriesButtonWidth, backToCategoriesButtonHeight,
                leftPage.orElse(null), rightPage.orElse(null)
        );
    }

    public LeftRightPairedPage(
            ResourceLocation background,
            ResourceLocation prevPageIcon,
            ResourceLocation nextPageIcon,
            ResourceLocation backToCategoriesIcon,
            int totalWidth, int totalHeight,
            int givenInnerWidth, int givenInnerHeight,
            int pageXOffset,
            int switchPageButtonWidth, int switchPageButtonHeight,
            int backToCategoriesButtonWidth, int backToCategoriesButtonHeight,
            @Nullable IRenderableResearchPage leftPage, @Nullable IRenderableResearchPage rightPage
    ) {
        this.background = background;
        this.prevPageIcon = prevPageIcon;
        this.nextPageIcon = nextPageIcon;
        this.backToCategoriesIcon = backToCategoriesIcon;
        this.totalWidth = totalWidth;
        this.totalHeight = totalHeight;
        this.pageXOffset = pageXOffset;
        this.switchPageButtonWidth = switchPageButtonWidth;
        this.switchPageButtonHeight = switchPageButtonHeight;
        this.backToCategoriesButtonWidth = backToCategoriesButtonWidth;
        this.backToCategoriesButtonHeight = backToCategoriesButtonHeight;
        this.givenInnerWidth = givenInnerWidth;
        this.givenInnerHeight = givenInnerHeight;
        innerPages = SimplePair.getArrayOfLength(2);
        if (leftPage != null) {
            var ctxMutableLeft =
                    new IRenderableAsChildResearchPage.ParentProvidedContext.MutableParentProvidedContext();
            ctxMutableLeft.setProvidedCenterXForChild(-pageXOffset + (DEFAULT_TOTAL_CENTER_X - (givenInnerWidth)) / 2F);
            ctxMutableLeft.setProvidedCenterYForChild(DEFAULT_TOTAL_CENTER_Y);
            ctxMutableLeft.setProvidedWidthForChild(givenInnerWidth);
            ctxMutableLeft.setProvidedHeightForChild(givenInnerHeight);
            innerPages[0] = new SimplePair<>(leftPage, ctxMutableLeft);
        }
        if (rightPage != null) {
            var ctxMutableRight =
                    new IRenderableAsChildResearchPage.ParentProvidedContext.MutableParentProvidedContext();
            ctxMutableRight.setProvidedCenterXForChild(pageXOffset + (DEFAULT_TOTAL_CENTER_X + (givenInnerWidth)) / 2F);
            ctxMutableRight.setProvidedCenterYForChild(DEFAULT_TOTAL_CENTER_Y);
            ctxMutableRight.setProvidedWidthForChild(givenInnerWidth);
            ctxMutableRight.setProvidedHeightForChild(givenInnerHeight);
            innerPages[1] = new SimplePair<>(rightPage, ctxMutableRight);
        }
    }

    protected double getPrevPageCenterX() {
        return (DEFAULT_TOTAL_CENTER_X - (getTotalWidth() / 2F));
    }

    protected double getPrevPageCenterY() {
        return (getTotalHeight() / 2F) - (getSwitchPageButtonHeight() / 2F);
    }

    protected double getNextPageCenterX() {
        return (DEFAULT_TOTAL_CENTER_X + (getTotalWidth() / 2F));
    }

    protected double getNextPageCenterY() {
        return getPrevPageCenterY();
    }

    protected double getBackToCategoriesCenterX() {
        return DEFAULT_TOTAL_CENTER_X;
    }

    protected double getBackToCategoriesCenterY() {
        return (getTotalHeight() / 2F) + (getBackToCategoriesButtonHeight() / 2F);
    }

    protected boolean checkAndPerformPrevClicked(double mouseX, double mouseY, int button) {
        if (button != 0 || !hasPrevPage()) {
            return false;
        }
        if (!(inRangeByCenterAndOffset(
                mouseX,
                getPrevPageCenterX(),
                getSwitchPageButtonWidth() / 2F
        )
                && inRangeByCenterAndOffset(
                mouseY,
                getPrevPageCenterY(),
                getSwitchPageButtonHeight() / 2F
        ))) {
            return false;
        }
        prevPage();
        return true;
    }

    protected boolean checkAndPerformNextClicked(double mouseX, double mouseY, int button) {
        if (button != 0 || !hasNextPage()) {
            return false;
        }
        if (!(inRangeByCenterAndOffset(
                mouseX,
                getNextPageCenterX(),
                getSwitchPageButtonWidth() / 2F
        )
                && inRangeByCenterAndOffset(
                mouseY,
                getNextPageCenterY(),
                getSwitchPageButtonHeight() / 2F
        ))) {
            return false;
        }
        nextPage();
        return true;
    }

    protected boolean checkAndPerformBackClicked(double mouseX, double mouseY, int button) {
        if (button != 0) {
            return false;
        }
        if (!(inRangeByCenterAndOffset(
                mouseX,
                getBackToCategoriesCenterX(),
                getBackToCategoriesButtonWidth() / 2F
        )
                && inRangeByCenterAndOffset(
                mouseY,
                getBackToCategoriesCenterY(),
                getBackToCategoriesButtonHeight() / 2F
        ))) {
            return false;
        }
        tryBackToCategories();
        return true;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (checkAndPerformPrevClicked(mouseX, mouseY, button)) {
            return true;
        }
        if (checkAndPerformNextClicked(mouseX, mouseY, button)) {
            return true;
        }
        if (checkAndPerformBackClicked(mouseX, mouseY, button)) {
            return true;
        }
        for (var inner : innerPages) {
            if (inner == null) {
                continue;
            }
            inner.b().resetChildOccupiedInfo();
            if (mouseClickedProbablyChild(inner.a(), mouseX, mouseY, button, inner.b())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean mouseDragged(
            double mouseX,
            double mouseY,
            int button,
            double deltaX,
            double deltaY
    ) {
        for (var inner : innerPages) {
            if (inner == null) {
                continue;
            }
            inner.b().resetChildOccupiedInfo();
            if (mouseDraggedProbablyChild(
                    inner.a(),
                    mouseX,
                    mouseY,
                    button,
                    deltaX,
                    deltaY,
                    inner.b()
            )) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void renderCurrentPage(
            GuiGraphics guiGraphics,
            int mouseXInt,
            int mouseYInt,
            float partialTicks
    ) {

        var mc = Minecraft.getInstance();
        var window = mc.getWindow();
        var mouseHandler = mc.mouseHandler;
        var guiWidth = guiGraphics.guiWidth();
        var guiHeight = guiGraphics.guiHeight();
        double mouseX = mouseHandler.xpos() * guiWidth / mc.getWindow().getScreenWidth();
        double mouseY = mouseHandler.ypos() * guiHeight / window.getScreenHeight();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
        var poseStack = guiGraphics.pose();
        poseStack.pushPose();
        poseStack.translate(guiGraphics.guiWidth() / 2F, guiGraphics.guiHeight() / 2F, 0.0D);
        blitWithCenteredCoords(
                guiGraphics,
                background,
                DEFAULT_TOTAL_CENTER_X,
                DEFAULT_TOTAL_CENTER_Y,
                getTotalWidth(), getTotalHeight()
        );
        {
            poseStack.pushPose();
            poseStack.translate(getBackToCategoriesCenterX(), getBackToCategoriesCenterY(), 1);
            blitWithCenteredCoords(
                    guiGraphics,
                    getBackToCategoriesIcon(),
                    0, 0,
                    getBackToCategoriesButtonWidth(), getBackToCategoriesButtonHeight()
            );
            poseStack.popPose();
        }
        if (hasPrevPage()) {
            poseStack.pushPose();
            poseStack.translate(getPrevPageCenterX(), getPrevPageCenterY(), 1);
            blitWithCenteredCoords(
                    guiGraphics,
                    getPrevPageIcon(),
                    0, 0,
                    getSwitchPageButtonWidth(), getSwitchPageButtonHeight()
            );
            poseStack.popPose();
        }
        if (hasNextPage()) {
            poseStack.pushPose();
            poseStack.translate(getNextPageCenterX(), getNextPageCenterY(), 1);
            blitWithCenteredCoords(
                    guiGraphics,
                    getNextPageIcon(),
                    0, 0,
                    getSwitchPageButtonWidth(), getSwitchPageButtonHeight()
            );
            poseStack.popPose();
        }

        for (var inner : innerPages) {
            if (inner == null) {
                continue;
            }
            inner.b().resetChildOccupiedInfo();
            renderCurrentPagesProbablyChild(
                    inner.a(),
                    guiGraphics,
                    mouseX - guiWidth / 2F, mouseY - guiHeight / 2F,
                    partialTicks,
                    inner.b()
            );
        }

        poseStack.popPose();

        RenderSystem.depthMask(true);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
    }

    @Override
    public void refresh() {
        for (var inner : innerPages) {
            if (inner == null) {
                continue;
            }
            inner.b().resetChildOccupiedInfo();
            refreshProbablyChild(
                    inner.a(),
                    inner.b()
            );
        }
    }

    private static boolean hasNextPage() {
        return CURRENT_VIEWING_RESEARCH_PAGE_INDEX() < CURRENT_VIEWING_RESEARCH_PAGES().size() - 1;
    }

    private static boolean hasPrevPage() {
        return CURRENT_VIEWING_RESEARCH_PAGE_INDEX() > 0;
    }

}
