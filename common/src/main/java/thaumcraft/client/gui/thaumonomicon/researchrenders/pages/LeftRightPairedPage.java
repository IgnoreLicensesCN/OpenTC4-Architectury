package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.NonNullParsedValue;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.PositiveValue;
import com.mojang.blaze3d.systems.RenderSystem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IClickableCategory.inRangeByCenterAndOffset;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage.*;

@Getter
@NoArgsConstructor
@AllArgsConstructor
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

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "left_right_paired_page");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    @NonNullParsedValue
    private ResourceLocation background = RESEARCH_PAGE_DEFAULT_BACKGROUND;
    @NonNullParsedValue
    private ResourceLocation prevPageIcon = RESEARCH_PAGE_DEFAULT_PREV_PAGE;
    @NonNullParsedValue
    private ResourceLocation nextPageIcon = RESEARCH_PAGE_DEFAULT_NEXT_PAGE;
    @NonNullParsedValue
    private ResourceLocation backToCategoriesIcon = RESEARCH_PAGE_DEFAULT_BACK_TO_CATEGORIES;
    @PositiveValue
    private int totalWidth = DEFAULT_TOTAL_WIDTH;
    @PositiveValue
    private int totalHeight = DEFAULT_TOTAL_HEIGHT;
    @PositiveValue
    private int givenInnerWidth = DEFAULT_GIVEN_INNER_WIDTH;
    @PositiveValue
    private int givenInnerHeight = DEFAULT_GIVEN_INNER_HEIGHT;
    @PositiveValue
    private int pageXOffset = DEFAULT_PAGE_X_OFFSET;
    @PositiveValue
    private int switchPageButtonWidth = DEFAULT_SWITCH_PAGE_WIDTH;
    @PositiveValue
    private int switchPageButtonHeight = DEFAULT_SWITCH_PAGE_HEIGHT;
    @PositiveValue
    private int backToCategoriesButtonWidth = DEFAULT_BACK_TO_CATEGORIES_WIDTH;
    @PositiveValue
    private int backToCategoriesButtonHeight = DEFAULT_BACK_TO_CATEGORIES_HEIGHT;
    @NoJsonSerialization
    public final @Nullable SimplePair<IRenderableResearchPage, IRenderableAsChildResearchPage.ParentProvidedContext.MutableParentProvidedContext>
    @NotNull [/*2*/] innerPages = SimplePair.getArrayOfLength(2);
    @NoJsonSerialization
    private boolean innerPagesInited = false;
    @Setter
    private IRenderableResearchPage leftPage = null;
    @Setter
    private IRenderableResearchPage rightPage = null;

    public Optional<IRenderableResearchPage> getLeftPageOptional() {
        var leftPair = innerPages[0];
        return leftPair == null ? Optional.empty() : leftPair.aOptional();
    }

    public Optional<IRenderableResearchPage> getRightPageOptional() {
        var rightPair = innerPages[1];
        return rightPair == null ? Optional.empty() : rightPair.aOptional();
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
        initInnerPage(givenInnerWidth, givenInnerHeight, pageXOffset, leftPage, rightPage);
    }

    private void initInnerPage(
            int givenInnerWidth,
            int givenInnerHeight,
            int pageXOffset,
            @Nullable IRenderableResearchPage leftPage,
            @Nullable IRenderableResearchPage rightPage
    ) {
        innerPagesInited = true;
        if (leftPage != null) {
            var ctxMutableLeft =
                    new ParentProvidedContext.MutableParentProvidedContext();
            ctxMutableLeft.setProvidedCenterXForChild(-pageXOffset + (DEFAULT_TOTAL_CENTER_X - givenInnerWidth) / 2F);
            ctxMutableLeft.setProvidedCenterYForChild(DEFAULT_TOTAL_CENTER_Y);
            ctxMutableLeft.setProvidedWidthForChild(givenInnerWidth);
            ctxMutableLeft.setProvidedHeightForChild(givenInnerHeight);
            innerPages[1] = new SimplePair<>(leftPage, ctxMutableLeft);
        }
        if (rightPage != null) {
            var ctxMutableRight =
                    new ParentProvidedContext.MutableParentProvidedContext();
            ctxMutableRight.setProvidedCenterXForChild(pageXOffset + (DEFAULT_TOTAL_CENTER_X + givenInnerWidth) / 2F);
            ctxMutableRight.setProvidedCenterYForChild(DEFAULT_TOTAL_CENTER_Y);
            ctxMutableRight.setProvidedWidthForChild(givenInnerWidth);
            ctxMutableRight.setProvidedHeightForChild(givenInnerHeight);
            innerPages[0] = new SimplePair<>(rightPage, ctxMutableRight);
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
        if (!innerPagesInited){
            initInnerPage(givenInnerWidth, givenInnerHeight, pageXOffset, leftPage, rightPage);
        }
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
        if (!innerPagesInited){
            initInnerPage(givenInnerWidth, givenInnerHeight, pageXOffset, leftPage, rightPage);
        }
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
