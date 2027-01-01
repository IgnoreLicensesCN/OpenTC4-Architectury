package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.craftingtable;

import com.mojang.blaze3d.systems.RenderSystem;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.OneLineComponentPageElement;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

import java.util.List;
import java.util.Objects;

@Getter
public abstract class AbstractArcaneCraftingTableRecipePageElement extends AbstractCraftingTableRecipePageElement {
    public AbstractArcaneCraftingTableRecipePageElement(
            AbstractCraftingTableRecipePageInfo info,float fontScale
    ) {
        super(info);
        this.fontScale = fontScale;
    }

    public static class DisplayArcaneRecipe {
        private final DisplayRecipe recipe;
        private final CentiVisList<?> cost;

        public DisplayArcaneRecipe(DisplayRecipe recipe, CentiVisList<?> cost) {
            this.recipe = recipe;
            this.cost = cost;
        }

        public DisplayRecipe recipe() {
            return recipe;
        }

        public CentiVisList<?> cost() {
            return cost;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) return true;
            if (obj == null || obj.getClass() != this.getClass()) return false;
            var that = (DisplayArcaneRecipe) obj;
            return Objects.equals(this.recipe, that.recipe) &&
                    Objects.equals(this.cost, that.cost);
        }

        @Override
        public int hashCode() {
            return Objects.hash(recipe, cost);
        }

        @Override
        public String toString() {
            return "DisplayArcaneRecipe[" +
                    "recipe=" + recipe + ", " +
                    "cost=" + cost + ']';
        }
    }

    public AbstractArcaneCraftingTableRecipePageElement(float fontScale) {
        this(AbstractCraftingTableRecipePageInfo.DEFAULT_ARCANE,fontScale);
    }
    public AbstractArcaneCraftingTableRecipePageElement(AbstractCraftingTableRecipePageInfo info){
        this(info,2);
    }
    public AbstractArcaneCraftingTableRecipePageElement() {
        this(2);
    }

    public abstract List<CentiVisList<?>> getCentiVisRequired();

    private float fontScale;

    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
        super.renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
        RenderSystem.depthMask(true);
        var centiVisLists = getCentiVisRequired();
        if (centiVisLists.isEmpty()) {
            return;
        }
        int currentSecond =
                Math.toIntExact(((System.currentTimeMillis() / 1000) % Integer.MAX_VALUE));
        var centiVisRequired = centiVisLists.get((currentSecond % centiVisLists.size()));

        var poseStack = guiGraphics.pose();
        var toRender = centiVisRequired.getAspectsToDisplay();
        var width = Minecraft.getInstance().font.width(toRender);
        poseStack.pushPose();
        poseStack.translate(
                ctx.getProvidedCenterXForChild() - width*getFontScale() / 2F,
                ctx.getCurrentStartY(),
                0
        );
        poseStack.scale(getScale()*getFontScale(),getScale()*getFontScale(),1);
        guiGraphics.drawString(
                Minecraft.getInstance().font,
                toRender,
                0,
                0,
                0xFFFFFFFF,
                false
        );
        poseStack.popPose();
        ctx.addChildOccupiedHeight(Minecraft.getInstance().font.lineHeight*getScale());
        RenderSystem.depthMask(false);
    }
    private static final ResearchPageRenderableElement DESC = new OneLineComponentPageElement(Component.translatable("recipe.type.arcane"));
    @Override
    protected ResearchPageRenderableElement getDescriptionComponent() {
        return DESC;
    }
}
