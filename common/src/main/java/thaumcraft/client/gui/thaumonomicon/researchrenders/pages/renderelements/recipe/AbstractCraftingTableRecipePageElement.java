package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe;

import com.google.gson.annotations.SerializedName;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.NonNullParsedValue;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.PositiveValue;
import com.mojang.blaze3d.systems.RenderSystem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage.IParentProvidedContext;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public abstract class AbstractCraftingTableRecipePageElement implements ResearchPageRenderableElement {
    public record DisplayRecipe(Supplier<ItemStack>[] in, Supplier<ItemStack> out) {
        @SuppressWarnings("unchecked")
        static final Supplier<ItemStack>[] SUPPLIER_EMPTY_ARR = (Supplier<ItemStack>[]) new Supplier[0];
        public static final Supplier<ItemStack> EMPTY_SUPPLIER = () -> ItemStack.EMPTY;

        public DisplayRecipe(Ingredient[] in, ItemStack out) {
            this(
                    Arrays.stream(in).map(ingredient -> {
                        var arr = ingredient.getItems();
                        if (arr.length == 0) {
                            return EMPTY_SUPPLIER;
                        }
                        return (Supplier<ItemStack>) () -> {
                            int currentSecond =
                                    Math.toIntExact(((System.currentTimeMillis() / 1000) % Integer.MAX_VALUE));
                            return arr[currentSecond % arr.length];
                        };
                    }).toList().toArray(SUPPLIER_EMPTY_ARR), () -> out
            );
        }
    }

    @SerializedName("geometry_info")
    private AbstractCraftingTableRecipePageInfo info = AbstractCraftingTableRecipePageInfo.DEFAULT;

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class AbstractCraftingTableRecipePageInfo {
        public static final ResourceLocation DEFAULT_ARCANE_CRAFTING_BACKGROUND_IMAGE =
                new ResourceLocation(
                        OpenTC4.MOD_ID,
                        "textures/gui/thaumonomicon/arcane_crafting_recipe_background.png"
                );
        public static final ResourceLocation DEFAULT_CRAFTING_BACKGROUND_IMAGE =
                new ResourceLocation(
                        OpenTC4.MOD_ID,
                        "textures/gui/thaumonomicon/crafing_table_grid.png"
                );
        public static final ResourceLocation DEFAULT_OUTPUT_BACKGROUND_IMAGE = new ResourceLocation(
                OpenTC4.MOD_ID,
                "textures/gui/thaumonomicon/crafting_result_background.png"
        );
        public static final int DEFAULT_INGREDIENT_OFFSET_X = 35;
        public static final int DEFAULT_INGREDIENT_OFFSET_Y = 35;
        public static final int DEFAULT_RESULT_X = 0;
        public static final int DEFAULT_RESULT_Y = 16;
        public static final int DEFAULT_OUTPUT_BACKGROUND_WIDTH = 32;
        public static final int DEFAULT_OUTPUT_BACKGROUND_HEIGHT = 32;
        public static final int DEFAULT_BACKGROUND_IMAGE_WIDTH = 104;
        public static final int DEFAULT_BACKGROUND_IMAGE_HEIGHT = 104;
        public static final int DEFAULT_BACKGROUND_IMAGE_X = DEFAULT_RESULT_X;
        public static final int DEFAULT_BACKGROUND_IMAGE_Y =
                (DEFAULT_BACKGROUND_IMAGE_HEIGHT / 2) + DEFAULT_RESULT_Y;
        public static final float DEFAULT_SCALE = 1F;

        @NonNullParsedValue
        private ResourceLocation backgroundImage = DEFAULT_CRAFTING_BACKGROUND_IMAGE;
        @NonNullParsedValue
        private ResourceLocation outputBackgroundImage = DEFAULT_OUTPUT_BACKGROUND_IMAGE;
        @PositiveValue
        private int backgroundImageX = DEFAULT_BACKGROUND_IMAGE_X;
        @PositiveValue
        private int backgroundImageY = DEFAULT_BACKGROUND_IMAGE_Y;
        @PositiveValue
        private int backgroundImageWidth = DEFAULT_BACKGROUND_IMAGE_WIDTH;
        @PositiveValue
        private int backgroundImageHeight = DEFAULT_BACKGROUND_IMAGE_HEIGHT;
        @PositiveValue
        private int ingredientOffsetX = DEFAULT_INGREDIENT_OFFSET_X;
        @PositiveValue
        private int ingredientOffsetY = DEFAULT_INGREDIENT_OFFSET_Y;
        @PositiveValue
        private int outputBackgroundWidth = DEFAULT_OUTPUT_BACKGROUND_WIDTH;
        @PositiveValue
        private int outputBackgroundHeight = DEFAULT_OUTPUT_BACKGROUND_HEIGHT;
        @PositiveValue
        private float scale = DEFAULT_SCALE;
        public static final AbstractCraftingTableRecipePageInfo DEFAULT =
                new AbstractCraftingTableRecipePageInfo();
        public static final AbstractCraftingTableRecipePageInfo DEFAULT_ARCANE =
                new AbstractCraftingTableRecipePageInfo();

        static {
            DEFAULT_ARCANE.backgroundImage = DEFAULT_ARCANE_CRAFTING_BACKGROUND_IMAGE;
        }
    }

    public ResourceLocation getBackgroundImage() {
        return getInfo().getBackgroundImage();
    }

    public ResourceLocation getOutputBackgroundImage() {
        return getInfo().getOutputBackgroundImage();
    }

    public int getBackgroundImageX() {
        return getInfo().getBackgroundImageX();
    }

    public int getBackgroundImageY() {
        return getInfo().getBackgroundImageY();
    }

    public int getBackgroundImageWidth() {
        return getInfo().getBackgroundImageWidth();
    }

    public int getBackgroundImageHeight() {
        return getInfo().getBackgroundImageHeight();
    }

    public int getIngredientOffsetX() {
        return getInfo().getIngredientOffsetX();
    }

    public int getIngredientOffsetY() {
        return getInfo().getIngredientOffsetY();
    }

    public int getOutputBackgroundWidth() {
        return getInfo().getOutputBackgroundWidth();
    }

    public int getOutputBackgroundHeight() {
        return getInfo().getOutputBackgroundHeight();
    }

    public float getScale() {
        return getInfo().getScale();
    }

    protected abstract List<DisplayRecipe> getRecipesToShow();


    private static final Component DESC = Component.translatable("recipe.type.workbench");

    protected Component getDescriptionComponent() {
        return DESC;
    }
    //    protected abstract ResourceLocation getBackgroundImage();
//    protected abstract ResourceLocation getOutputBackgroundImage();
//    protected abstract int getCenterIngredientX();
//    protected abstract int getCenterIngredientY();
//    protected abstract int getResultX();
//    protected abstract int getResultY();
//    protected abstract int getIngredientOffsetX();
//    protected abstract int getIngredientOffsetY();
//    protected abstract int getBackgroundImageX();
//    protected abstract int getBackgroundImageY();
//    protected abstract int getBackgroundImageWidth();
//    protected abstract int getBackgroundImageHeight();
//    protected abstract int getOutputBackgroundWidth();
//    protected abstract int getOutputBackgroundHeight();
    protected int getRecipeDescriptionLineHeight() {
        return Minecraft.getInstance().font.lineHeight;
    }

    protected double getOccupiedWidth() {
        return getBackgroundImageWidth() * getScale();
    }

    protected double getOccupiedHeight() {
        return (getRecipeDescriptionLineHeight()
                + getBackgroundImageY()
                + (getBackgroundImageHeight()/2F)
        ) * getScale()/*result stack*/;
    }

    protected int tooltipDetectionRange() {
        return 8;
    }

    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IParentProvidedContext ctx
    ) {
        var poseStack = guiGraphics.pose();
        float scale = getScale();
        {
            poseStack.pushPose();
            var desc = getDescriptionComponent();
            poseStack.translate(
                    ctx.getProvidedCenterXForChild() - Minecraft.getInstance().font.width(desc) * scale / 2F,
                    ctx.getCurrentStartY(),
                    1
            );
            poseStack.scale(scale,scale,1);
            guiGraphics.drawString(
                    Minecraft.getInstance().font,
                    desc,
                    0/*startX*/,
                    /*y*/ 0,
                    0xFF000000,
                    false
            );
            poseStack.popPose();
            ctx.addChildOccupiedHeight(getRecipeDescriptionLineHeight()*getScale());
        }
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);

        var resultAbsX = ctx.getProvidedCenterXForChild();
        var resultAbsY = ctx.getCurrentStartY() + getOutputBackgroundHeight()*scale/2F;

        {
            poseStack.pushPose();
            poseStack.translate(
                    resultAbsX,
                    resultAbsY,
                    1
            );
            poseStack.scale(scale, scale, 1);
            blitWithCenteredCoords(
                    guiGraphics, getOutputBackgroundImage(),
                    0, 0,
                    getOutputBackgroundWidth(), getOutputBackgroundHeight()
            );
            poseStack.popPose();
        }
        ctx.addChildOccupiedHeight(getOutputBackgroundHeight()*scale/2F);

        {
            poseStack.pushPose();
            poseStack.translate(
                    ctx.getProvidedCenterXForChild(),
                    ctx.getCurrentStartY() + getBackgroundImageY()*getScale(),
                    1
            );
            poseStack.scale(scale,scale,1);
            blitWithCenteredCoords(
                    guiGraphics, getBackgroundImage(),
                    0, 0,
                    getBackgroundImageWidth(), getBackgroundImageHeight()
            );
            poseStack.popPose();
            ctx.addChildOccupiedHeight(getBackgroundImageY()*getScale()/* + getBackgroundImageHeight()*scale/2F*/);
        }


        var recipes = getRecipesToShow();
        if (recipes.isEmpty()) {
            return;
        }
        int currentSecond =
                Math.toIntExact(((System.currentTimeMillis() / 1000) % Integer.MAX_VALUE));
        var recipe = recipes.get((currentSecond % recipes.size()));
        var ingredientCenterX = ctx.getProvidedCenterXForChild();
        var ingredientCenterY = ctx.getCurrentStartY();
        var ingredientOffsetX = getIngredientOffsetX() * scale;
        var ingredientOffsetY = getIngredientOffsetY() * scale;
        for (int xOffset = -1; xOffset <= 1; xOffset++) {
            for (int yOffset = -1; yOffset <= 1; yOffset++) {

                var ingredientAtX = ingredientCenterX + ingredientOffsetX * xOffset;
                var ingredientAtY = ingredientCenterY + ingredientOffsetY * yOffset;
                var inRecipeIndex = (xOffset + 1) + 3 * (yOffset + 1);
//                ItemStack[] itemsArr = recipe.in()[inRecipeIndex].get().getItems();
//                if (itemsArr.length == 0){
//                    continue;
//                }
                IRenderableAsChildResearchPage.renderItemStack(
                        guiGraphics,
                        recipe.in()[inRecipeIndex].get(),
                        ingredientAtX,
                        ingredientAtY,
                        scale
                );
            }
        }
        IRenderableAsChildResearchPage.renderItemStackWithTooltip(
                guiGraphics,
                recipe.out().get(),
                mouseX,
                mouseY,
                tooltipDetectionRange(),
                resultAbsX,
                resultAbsY,
                scale
        );
        for (int xOffset = -1; xOffset <= 1; xOffset++) {
            for (int yOffset = -1; yOffset <= 1; yOffset++) {
                var ingredientAtX = ingredientCenterX + ingredientOffsetX * xOffset;
                var ingredientAtY = ingredientCenterY + ingredientOffsetY * yOffset;
                var inRecipeIndex = (xOffset + 1) + 3 * (yOffset + 1);
                IRenderableAsChildResearchPage.renderItemStackTooltip(
                        guiGraphics,
                        recipe.in()[inRecipeIndex].get(),
                        mouseX,
                        mouseY,
                        tooltipDetectionRange(),
                        ingredientAtX,
                        ingredientAtY
                );
            }
        }
        ctx.addChildOccupiedHeight(getBackgroundImageHeight()*scale/2F);
        ctx.addChildOccupiedWidth(getOccupiedWidth() * scale);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
    }

    @Override
    public double willOccupyHeight() {
        return getOccupiedHeight();
    }

    @Override
    public double willOccupyWidth() {
        return getOccupiedWidth();
    }
}
