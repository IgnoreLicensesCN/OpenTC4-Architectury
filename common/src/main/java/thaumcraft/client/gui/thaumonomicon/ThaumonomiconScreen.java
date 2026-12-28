package thaumcraft.client.gui.thaumonomicon;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPage;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;

public class ThaumonomiconScreen extends Screen {
    private static final Component title = Component.empty();

    public ThaumonomiconScreen() {
        super(title);

        refreshCategoriesToDisplay();
        if (CURRENT_CATEGORY != null) {
            CURRENT_CATEGORY.refresh();
        }
        if (!CURRENT_VIEWING_RESEARCH_PAGES().isEmpty()) {
            CURRENT_VIEWING_RESEARCH_PAGES().forEach(IRenderableResearchPage::refresh);
        }
    }

    @Override
    public void render(@NotNull GuiGraphics guiGraphics, int i, int j, float f) {
        super.render(guiGraphics, i, j, f);


        var currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage.renderCurrentPage(guiGraphics, i, j, f);
            return;
        }
        if (CURRENT_CATEGORY == null && !CATEGORIES_TO_DISPLAY.isEmpty()) {
            CURRENT_CATEGORY = CATEGORIES_TO_DISPLAY.getFirst();
        }
        if (CURRENT_CATEGORY != null) {
            CURRENT_CATEGORY.renderCurrentCategory(guiGraphics, i, j, f);
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollDelta) {
        if (hasControlDown()) {
            if (CATEGORY_SCALE < 1) {
                CATEGORY_SCALE =
                        1 / ((1 / CATEGORY_SCALE) + CATEGORY_SCALE_STEP * scrollDelta * (-1));
            } else {
                CATEGORY_SCALE = (CATEGORY_SCALE + CATEGORY_SCALE_STEP * scrollDelta);
            }
            CATEGORY_SCALE = Math.clamp(CATEGORY_SCALE, CATEGORY_SCALE_MIN, CATEGORY_SCALE_MAX);
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollDelta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        var guiWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        var guiHeight = Minecraft.getInstance().getWindow().getGuiScaledHeight();
        var mouseXWithOffset = mouseX - guiWidth / 2F;
        var mouseYWithOffset = mouseY - guiHeight / 2F;
        var currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.mouseClicked(mouseXWithOffset, mouseYWithOffset, button);
        }
        if (CURRENT_CATEGORY != null) {
            var inResult = CURRENT_CATEGORY.mouseClicked(mouseXWithOffset, mouseYWithOffset, button);
            if (inResult) {
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(
            double mouseX,
            double mouseY,
            int button,
            double deltaX,
            double deltaY
    ) {
        var guiWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        var guiHeight = Minecraft.getInstance().getWindow().getGuiScaledHeight();
        var mouseXWithOffset = mouseX - guiWidth / 2F;
        var mouseYWithOffset = mouseY - guiHeight / 2F;

        var currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.mouseDragged(mouseXWithOffset, mouseYWithOffset, button, deltaX, deltaY);
        }

        if (CURRENT_CATEGORY != null) {
            var inResult = CURRENT_CATEGORY.mouseDragged(
                    mouseXWithOffset,
                    mouseYWithOffset,
                    button,
                    deltaX,
                    deltaY
            );
            if (inResult) {
                return true;
            }
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }
}
