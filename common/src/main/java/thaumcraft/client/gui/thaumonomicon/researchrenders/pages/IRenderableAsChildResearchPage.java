package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import com.mojang.blaze3d.systems.RenderSystem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.Alignment;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static com.ibm.icu.text.PluralRules.Operand.i;
import static com.linearity.opentc4.client.BlockAsItemRenderer.guiGraphicsRenderBlockState;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IClickableCategory.inRangeByCenterAndOffset;

public interface IRenderableAsChildResearchPage extends IRenderableResearchPage {

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    class ParentProvidedContext implements IParentProvidedContext {

        protected double providedCenterXForChild;
        protected double providedCenterYForChild;
        protected double providedWidthForChild;


        protected double providedHeightForChild;
        @Setter
        public double childOccupiedWidth;
        @Setter
        public double childOccupiedHeight;

        @Override
        public IParentProvidedContext copy() {
            return new MutableParentProvidedContext(
                    providedCenterXForChild,
                    providedCenterYForChild,
                    providedWidthForChild,
                    providedHeightForChild,
                    childOccupiedWidth,
                    childOccupiedHeight
            );
        }

        //well...if possible,dont cast into it or instanceof and force-modify
        public static class MutableParentProvidedContext extends ParentProvidedContext {
            public MutableParentProvidedContext(
                    double providedCenterXForChild,
                    double providedCenterYForChild,
                    double providedWidthForChild,
                    double providedHeightForChild,
                    double childOccupiedWidth,
                    double childOccupiedHeight
            ) {
                super(
                        providedCenterXForChild,
                        providedCenterYForChild,
                        providedWidthForChild,
                        providedHeightForChild,
                        childOccupiedWidth,
                        childOccupiedHeight
                );
            }

            public MutableParentProvidedContext() {
            }

            public void setProvidedCenterXForChild(double providedCenterXForChild) {
                this.providedCenterXForChild = providedCenterXForChild;
            }

            public void setProvidedCenterYForChild(double providedCenterYForChild) {
                this.providedCenterYForChild = providedCenterYForChild;
            }

            public void setProvidedWidthForChild(double providedWidthForChild) {
                this.providedWidthForChild = providedWidthForChild;
            }

            public void setProvidedHeightForChild(double providedHeightForChild) {
                this.providedHeightForChild = providedHeightForChild;
            }

            public void resetChildOccupiedInfo() {
                setChildOccupiedWidth(0);
                setChildOccupiedHeight(0);
            }
        }
    }

    interface IParentProvidedContext {
        default double getXForAlignment(double elementWidth, Alignment alignmentX){
            return switch (alignmentX){
                case NONE,START -> this.getCurrentStartX();
                case CENTER -> this.getCurrentCenterX() - elementWidth/2F;
                case END -> this.getTotalStartX() + this.getProvidedWidthForChild() -elementWidth;
            };
        }
        default double getYForAlignment(double elementHeight, Alignment alignmentY){
            return switch (alignmentY){
                case NONE,START -> getCurrentStartY();
                case CENTER -> getCurrentCenterY() - elementHeight/2F;
                case END -> getTotalStartY() + getProvidedHeightForChild() - elementHeight;
            };
        }

        IParentProvidedContext EMPTY = new IParentProvidedContext() {
            @Override
            public double getProvidedCenterXForChild() {
                return 0;
            }

            @Override
            public double getProvidedCenterYForChild() {
                return 0;
            }

            @Override
            public double getProvidedWidthForChild() {
                return 0;
            }

            @Override
            public double getProvidedHeightForChild() {
                return 0;
            }

            @Override
            public double getChildOccupiedWidth() {
                return 0;
            }

            @Override
            public double getChildOccupiedHeight() {
                return 0;
            }

            @Override
            public void setChildOccupiedWidth(double childOccupiedWidth) {

            }

            @Override
            public void setChildOccupiedHeight(double childOccupiedHeight) {

            }

            @Override
            public IParentProvidedContext copy() {
                return new ParentProvidedContext.MutableParentProvidedContext();
            }
        };

        double getProvidedCenterXForChild();

        double getProvidedCenterYForChild();

        double getProvidedWidthForChild();

        double getProvidedHeightForChild();

        double getChildOccupiedWidth();

        double getChildOccupiedHeight();

        void setChildOccupiedWidth(double childOccupiedWidth);

        void setChildOccupiedHeight(double childOccupiedHeight);

        //left-up corner
        default double getTotalStartX() {
            var totalWidth = this.getProvidedWidthForChild();
            var centerWidth = this.getProvidedCenterXForChild();
            return (centerWidth - (totalWidth / 2F));
        }

        //left-up corner
        default double getTotalStartY() {
            var totalHeight = this.getProvidedHeightForChild();
            var centerHeight = this.getProvidedCenterYForChild();
            return (centerHeight - (totalHeight / 2F));
        }

        default double getCurrentStartX() {
            return getTotalStartX() + getChildOccupiedWidth();
        }

        default double getCurrentStartY() {
            return getTotalStartY() + getChildOccupiedHeight();
        }

        default double getCurrentCenterX() {
            return getProvidedCenterXForChild() + (getChildOccupiedWidth() / 2);
        }

        default double getCurrentCenterY() {
            return getProvidedCenterYForChild() + (getChildOccupiedHeight() / 2);
        }

        default void addChildOccupiedWidth(double addWith) {
            setChildOccupiedWidth(getChildOccupiedWidth() + addWith);
        }

        default void addChildOccupiedHeight(double addWith) {
            setChildOccupiedHeight(getChildOccupiedHeight() + addWith);
        }

        IParentProvidedContext copy();
    }

    @Override
    default void refresh() {
        refreshAsChild(IParentProvidedContext.EMPTY);
    }

    void refreshAsChild(IParentProvidedContext ctx);

    static void refreshProbablyChild(
            IRenderableResearchPage probablyCanBeAsChildPage,
            IParentProvidedContext ctx
    ) {
        if (probablyCanBeAsChildPage instanceof IRenderableAsChildResearchPage childResearchPage) {
            childResearchPage.refreshAsChild(ctx);
        } else {
            probablyCanBeAsChildPage.refresh();
        }
    }

    @Override
    default boolean mouseClicked(double mouseX, double mouseY, int button) {
        return mouseClickedAsChild(mouseX, mouseY, button, IParentProvidedContext.EMPTY);
    }

    boolean mouseClickedAsChild(
            double mouseX,
            double mouseY,
            int button,
            IParentProvidedContext ctx
    );

    static boolean mouseClickedProbablyChild(
            IRenderableResearchPage page,
            double mouseX,
            double mouseY,
            int button,
            IParentProvidedContext ctx
    ) {
        if (page instanceof IRenderableAsChildResearchPage childResearchPage) {
            return childResearchPage.mouseClickedAsChild(mouseX, mouseY, button, ctx);
        }
        return page.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    default boolean mouseDragged(
            double mouseX,
            double mouseY,
            int button,
            double deltaX,
            double deltaY
    ) {
        return mouseDraggedAsChild(
                mouseX,
                mouseY,
                button,
                deltaX,
                deltaY,
                IParentProvidedContext.EMPTY
        );
    }

    boolean mouseDraggedAsChild(
            double mouseX,
            double mouseY,
            int button,
            double deltaX,
            double deltaY,
            IParentProvidedContext ctx
    );

    static boolean mouseDraggedProbablyChild(
            IRenderableResearchPage page,
            double mouseX,
            double mouseY,
            int button,
            double deltaX,
            double deltaY,
            IParentProvidedContext ctx
    ) {
        if (page instanceof IRenderableAsChildResearchPage childResearchPage) {
            return childResearchPage.mouseDraggedAsChild(
                    mouseX,
                    mouseY,
                    button,
                    deltaX,
                    deltaY,
                    ctx
            );
        }
        return page.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    default void renderCurrentPage(
            GuiGraphics guiGraphics,
            int mouseXInt,
            int mouseYInt,
            float partialTicks
    ) {
        renderCurrentPagesAsChild(
                guiGraphics,
                mouseXInt,
                mouseYInt,
                partialTicks,
                IParentProvidedContext.EMPTY
        );
    }

    void renderCurrentPagesAsChild(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IParentProvidedContext ctx
    );

    static void renderCurrentPagesProbablyChild(
            IRenderableResearchPage page,
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IParentProvidedContext ctx
    ) {
        if (page instanceof IRenderableAsChildResearchPage childResearchPage) {
            childResearchPage.renderCurrentPagesAsChild(
                    guiGraphics,
                    mouseX,
                    mouseY,
                    partialTicks,
                    ctx
            );
        } else {
            page.renderCurrentPage(guiGraphics, (int) mouseX, (int) mouseY, partialTicks);
        }
    }

    Map<BlockState,ItemStack> STATE_REDIRECT_MAP = new ConcurrentHashMap<>();
    static ItemStack getItemStackRenderableFromCache(BlockState state) {
        return STATE_REDIRECT_MAP.computeIfAbsent(
                state,s -> {
                    var i = s.getBlock().asItem();
                    if (i == Items.AIR){
                        return ItemStack.EMPTY;
                    }
                    if (s.getBlock().defaultBlockState() == s){
                        return i.getDefaultInstance();
                    }
                    return ItemStack.EMPTY;
                }
        );
    }
    static void renderBlockState(
            GuiGraphics guiGraphics,
            BlockState blockState,
            double renderAtX, double renderAtY,
            float scale
    ) {
        var cached = getItemStackRenderableFromCache(blockState);
        if (!cached.isEmpty()) {
            renderItemStack(guiGraphics, cached, renderAtX, renderAtY, scale);
        }

        renderAtX -= 8;
        renderAtY -= 8;
        var poseStack = guiGraphics.pose();
        poseStack.pushPose();
        poseStack.translate(renderAtX, renderAtY, 0);
        poseStack.scale(scale, scale, 1);
        guiGraphicsRenderBlockState(guiGraphics,blockState,0,0);
//        guiGraphics.renderItem(itemStack, 0, 0);
        poseStack.popPose();
    }
    static void renderItemStack(
            GuiGraphics guiGraphics,
            ItemStack itemStack,
            double renderAtX, double renderAtY,
            float scale
    ) {
        renderAtX -= 8;
        renderAtY -= 8;
        var poseStack = guiGraphics.pose();
        poseStack.pushPose();
        poseStack.translate(renderAtX, renderAtY, 0);
        poseStack.scale(scale, scale, 1);
        guiGraphics.renderItem(itemStack, 0, 0);
        if (itemStack.getCount() != 1) {
            RenderSystem.depthMask(true);
            String string2 = String.valueOf(itemStack.getCount());
            poseStack.translate(0.0F, 0.0F, 200.0F);
            var font = Minecraft.getInstance().font;
            guiGraphics.drawString(font,
                    string2, 0 + 19 - 2 - font.width(string2), 0 + 6 + 3, 0xFFFFFF, true);
            RenderSystem.depthMask(false);
        }
        poseStack.popPose();
    }

    static void renderItemStackWithTooltip(
            GuiGraphics guiGraphics,
            ItemStack itemStack,
            double mouseX, double mouseY,
            double checkRange,
            double renderAtX, double renderAtY,
            float scale
    ) {
        renderItemStack(guiGraphics, itemStack, renderAtX, renderAtY, scale);
        renderItemStackTooltip(
                guiGraphics,
                itemStack,
                mouseX,
                mouseY,
                checkRange,
                renderAtX,
                renderAtY
        );
    }

    static void renderItemStackTooltip(
            GuiGraphics guiGraphics,
            ItemStack itemStack,
            double mouseX,
            double mouseY,
            double checkRange,
            double renderAtX,
            double renderAtY
    ) {
        var poseStack = guiGraphics.pose();
        if (inRangeByCenterAndOffset(mouseX, renderAtX, checkRange) && inRangeByCenterAndOffset(
                mouseY,
                renderAtY,
                checkRange
        )) {

            RenderSystem.depthMask(true);
            poseStack.pushPose();
            poseStack.translate(renderAtX, renderAtY, 300);
            guiGraphics.renderTooltip(Minecraft.getInstance().font, itemStack, 0, 0);
            poseStack.popPose();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask(false);
        }
    }
}
