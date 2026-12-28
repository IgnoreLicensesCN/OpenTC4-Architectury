package thaumcraft.client.gui.thaumonomicon.researchrenders.pages;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.minecraft.client.gui.GuiGraphics;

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


        //well...if possible,dont cast into it or instanceof and force-modify
        public static class MutableParentProvidedContext extends ParentProvidedContext {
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
            public void resetChildOccupiedInfo(){
                setChildOccupiedWidth(0);
                setChildOccupiedHeight(0);
            }
        }
    }

    interface IParentProvidedContext {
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
        default double getTotalStartX(){
            var totalWidth = this.getProvidedWidthForChild();
            var centerWidth = this.getProvidedCenterXForChild();
            return (centerWidth - (totalWidth/2F));
        }
        //left-up corner
        default double getTotalStartY(){
            var totalHeight = this.getProvidedHeightForChild();
            var centerHeight = this.getProvidedCenterYForChild();
            return (centerHeight - (totalHeight/2F));
        }
        default double getCurrentStartX(){
            return getTotalStartX() + getChildOccupiedWidth();
        }
        default double getCurrentStartY(){
            return getTotalStartY() + getChildOccupiedHeight();
        }

        default void addChildOccupiedWidth(double addWith) {
            setChildOccupiedWidth(getChildOccupiedWidth() + addWith);
        }

        default void addChildOccupiedHeight(double addWith) {
            setChildOccupiedHeight(getChildOccupiedHeight() + addWith);
        }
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
            int mouseXInt,
            int mouseYInt,
            float partialTicks,
            IParentProvidedContext ctx
    );

    static void renderCurrentPagesProbablyChild(
            IRenderableResearchPage page,
            GuiGraphics guiGraphics,
            int mouseXInt,
            int mouseYInt,
            float partialTicks,
            IParentProvidedContext ctx
    ) {
        if (page instanceof IRenderableAsChildResearchPage childResearchPage) {
            childResearchPage.renderCurrentPagesAsChild(
                    guiGraphics,
                    mouseXInt,
                    mouseYInt,
                    partialTicks,
                    ctx
            );
        } else {
            page.renderCurrentPage(guiGraphics, mouseXInt, mouseYInt, partialTicks);
        }
    }
}
