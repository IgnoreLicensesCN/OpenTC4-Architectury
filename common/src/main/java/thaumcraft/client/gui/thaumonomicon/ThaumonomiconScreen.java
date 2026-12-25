package thaumcraft.client.gui.thaumonomicon;

import com.linearity.opentc4.OpenTC4;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;

public class ThaumonomiconScreen extends Screen {
    private static final Component title = Component.empty();
    public ThaumonomiconScreen() {
        super(title);
        refreshCategoriesToDisplay();
    }

    @Override
    public void render(GuiGraphics guiGraphics, int i, int j, float f) {
        super.render(guiGraphics, i, j, f);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
        var poseStack = guiGraphics.pose();
        poseStack.pushPose();
        {
            poseStack.translate(guiGraphics.guiWidth()/2F, guiGraphics.guiHeight()/2F, 0.0D);
            if (CURRENT_CATEGORY == null && !CATEGORIES_TO_DISPLAY.isEmpty()) {
                CURRENT_CATEGORY = CATEGORIES_TO_DISPLAY.getFirst();
            }
            if (CURRENT_CATEGORY != null){
                CURRENT_CATEGORY.renderCurrentCategory(guiGraphics, i, j, f);
            }
        }

        poseStack.popPose();
        RenderSystem.depthMask(true);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.disableBlend();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollDelta) {
        if (hasControlDown()){
            CATEGORY_SCALE = Math.clamp(CATEGORY_SCALE+CATEGORY_SCALE_STEP*scrollDelta,CATEGORY_SCALE_MIN,CATEGORY_SCALE_MAX);
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollDelta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        var guiWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        var guiHeight = Minecraft.getInstance().getWindow().getGuiScaledHeight();
        var mouseXWithOffset = mouseX - guiWidth/2F;
        var mouseYWithOffset = mouseY - guiHeight/2F;
        return CURRENT_CATEGORY.mouseClicked(mouseXWithOffset, mouseYWithOffset, button) || super.mouseClicked(mouseX, mouseY, button);
    }
}
