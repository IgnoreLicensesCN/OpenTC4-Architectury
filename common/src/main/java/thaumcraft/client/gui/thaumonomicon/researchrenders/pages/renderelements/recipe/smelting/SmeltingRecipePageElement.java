package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.smelting;

import com.linearity.opentc4.OpenTC4;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ImageRenderableUpToDownElement;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ItemStackElement;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.OneLineComponentPageElement;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

import java.util.Objects;
import java.util.function.Supplier;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public abstract class SmeltingRecipePageElement implements ResearchPageRenderableElement {
    public static class DisplayRecipe {
        private final Supplier<ItemStack> in;
        private final Supplier<ItemStack> out;

        public DisplayRecipe(Supplier<ItemStack> in, Supplier<ItemStack> out) {
            this.in = in;
            this.out = out;
        }

        public Supplier<ItemStack> in() {
            return in;
        }

        public Supplier<ItemStack> out() {
            return out;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == this) return true;
            if (obj == null || obj.getClass() != this.getClass()) return false;
            var that = (DisplayRecipe) obj;
            return Objects.equals(this.in, that.in) &&
                    Objects.equals(this.out, that.out);
        }

        @Override
        public int hashCode() {
            return Objects.hash(in, out);
        }

        @Override
        public String toString() {
            return "DisplayRecipe[" +
                    "in=" + in + ", " +
                    "out=" + out + ']';
        }


    }
    private ResearchPageRenderableElement titleRenderer = new OneLineComponentPageElement(Component.translatable("recipe.type.smelting"));
    public static final ResourceLocation SMELTING_BACKGROUND =
            new ResourceLocation(
                    OpenTC4.MOD_ID,
                    "textures/gui/thaumonomicon/smelting_recipe_background.png"
            );
    private ResearchPageRenderableElement smeltingBackgroundRenderer = new ImageRenderableUpToDownElement(
            112,126,SMELTING_BACKGROUND
    );
    private int inputYOffset = 72;

    private ItemStackElement inputRenderer = new ItemStackElement(true,4,-8);
    private ItemStackElement outputRenderer = new ItemStackElement(true,4,-8);
    protected abstract @Nullable DisplayRecipe getDisplayRecipe();
    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
        var widthStored = ctx.getChildOccupiedWidth();
        getTitleRenderer().renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
        ctx.setChildOccupiedWidth(widthStored);
        var heightStoredAtTitleRendered = ctx.getChildOccupiedHeight();

        getSmeltingBackgroundRenderer().renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
        var imageOccupiedWidth = ctx.getChildOccupiedWidth();
        ctx.setChildOccupiedWidth(widthStored);
        var heightStoredAfterImageRendered = ctx.getChildOccupiedHeight();
        ctx.setChildOccupiedHeight(heightStoredAtTitleRendered);

        ctx.addChildOccupiedHeight(getInputYOffset());
        {
            var recipe = getDisplayRecipe();
            if (recipe != null) {
                getInputRenderer().setItemStack(recipe.in().get());
                getInputRenderer().renderCurrentElement(
                        guiGraphics,
                        mouseX,
                        mouseY,
                        partialTicks,
                        ctx
                );
                ctx.setChildOccupiedWidth(widthStored);
                ctx.setChildOccupiedHeight(heightStoredAfterImageRendered);

                getOutputRenderer().setItemStack(recipe.out().get());
                getOutputRenderer().renderCurrentElement(
                        guiGraphics,
                        mouseX,
                        mouseY,
                        partialTicks,
                        ctx
                );
                ctx.setChildOccupiedWidth(widthStored);
            }
        }
        ctx.setChildOccupiedWidth(imageOccupiedWidth);
    }

    @Override
    public double willOccupyWidth() {
        return getSmeltingBackgroundRenderer().willOccupyWidth();
    }

    @Override
    public double willOccupyHeight() {
        return getTitleRenderer().willOccupyHeight() + getSmeltingBackgroundRenderer().willOccupyHeight();
    }
}
