package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe;

import com.linearity.opentc4.OpenTC4;
import com.mojang.blaze3d.systems.RenderSystem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.*;

import java.util.function.Supplier;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.AbstractCraftingTableRecipePageElement.AbstractCraftingTableRecipePageInfo.DEFAULT_OUTPUT_BACKGROUND_IMAGE;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public abstract class CrucibleRecipePageElement implements ResearchPageRenderableElement {
    public record CrucibleDisplayRecipe(Supplier<ItemStack>[] in, Supplier<ItemStack> out, AspectList<?> aspects){ }
    protected abstract @Nullable CrucibleDisplayRecipe currentDisplayRecipe();
    private ComponentRenderableUpToDownElement component;
    private float aspectScale = 2;
    private ItemStackElement inStackRenderer = new ItemStackElement(1, Alignment.START,Alignment.NONE,8,ItemStack.EMPTY,true);
    private ItemStackElement outStackRenderer = new ItemStackElement(1, Alignment.CENTER,Alignment.NONE,8,ItemStack.EMPTY,true);
    private int outputBackgroundWidth = 32;
    private int outputBackgroundHeight = 32;
    private ResearchPageRenderableElement outputBackgroundRenderer = new ImageRenderableUpToDownElement(getOutputBackgroundWidth(),getOutputBackgroundHeight(),DEFAULT_OUTPUT_BACKGROUND_IMAGE);
    private ResearchPageRenderableElement titleRenderer = new OneLineComponentPageElement(Component.translatable("recipe.type.crucible"));
    public static final ResourceLocation DEFAULT_INPUT_STACK_IMAGE =
            new ResourceLocation(
                    OpenTC4.MOD_ID,
                    "textures/gui/thaumonomicon/crucible_recipe_put_item_in.png"
            );
    public static final ResourceLocation DEFAULT_ASPECT_BACKGROUND_IMAGE =
            new ResourceLocation(
                    OpenTC4.MOD_ID,
                    "textures/gui/thaumonomicon/crucible_recipe_background.png"
            );
    private ResearchPageRenderableElement inHintRenderer = new ImageRenderableUpToDownElement(Alignment.CENTER, Alignment.NONE,16,16,DEFAULT_INPUT_STACK_IMAGE);
    private ResearchPageRenderableElement aspectsBackgroundRenderer = new ImageRenderableUpToDownElement(Alignment.CENTER, Alignment.CENTER,112,96,DEFAULT_ASPECT_BACKGROUND_IMAGE);
    private int aspectComponentAreaWidth = 80;
    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
        var currentRecipe = currentDisplayRecipe();
        if (currentRecipe == null){
            return;
        }
        var inStack = pickByTime(currentRecipe.in()).get();
        if (inStack.isEmpty()) {
            return;
        }
        var out = currentRecipe.out().get();
        var widthStored = ctx.getChildOccupiedWidth();

        getTitleRenderer().renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
        ctx.setChildOccupiedWidth(widthStored);
        var heightStored = ctx.getChildOccupiedHeight();
        {
            getOutputBackgroundRenderer().renderCurrentElement(
                    guiGraphics,
                    mouseX,
                    mouseY,
                    partialTicks,
                    ctx
            );
            ctx.setChildOccupiedWidth(widthStored);
            ctx.setChildOccupiedHeight(heightStored+getOutputBackgroundHeight()/2F-8);
            ItemStackElement outRenderer = getOutStackRenderer();
            outRenderer.setItemStack(out);
            outRenderer.renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
            ctx.setChildOccupiedWidth(widthStored);
            ctx.addChildOccupiedHeight(16);
        }
        ItemStackElement inRenderer = getInStackRenderer();
        inRenderer.setItemStack(inStack);
        heightStored = ctx.getChildOccupiedHeight();
        widthStored = ctx.getChildOccupiedWidth();
        ctx.setChildOccupiedWidth((ctx.getProvidedCenterXForChild()-ctx.getTotalStartX())-24);
        inRenderer.renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
        ctx.setChildOccupiedWidth(widthStored);
        ctx.setChildOccupiedHeight(heightStored);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
        getInHintRenderer().renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
        ctx.setChildOccupiedWidth(widthStored);

        var currentCenterX = ctx.getCurrentCenterX();
        var currentCenterY = ctx.getCurrentCenterY();

        Font font = Minecraft.getInstance().font;
        var splits = font.split(currentRecipe.aspects().getAspectsToDisplay().copy(), (int)Math.ceil(getAspectComponentAreaWidth()/getAspectScale()));
        var needHeight = splits.size() * font.lineHeight * getAspectScale();

        {
            RenderSystem.depthMask(true);
            var poseStack = guiGraphics.pose();
            poseStack.pushPose();
            poseStack.translate(currentCenterX, currentCenterY - needHeight / 2F, 200);
            for (var s : splits) {
                poseStack.pushPose();
                poseStack.translate(-font.width(s)*getAspectScale() / 2F, 0, 0);
                poseStack.scale(getAspectScale(),getAspectScale(),1);
                guiGraphics.drawString(
                        font,
                        s,
                        0, 0,
                        0xFFFFFFFF,
                        false
                );
                poseStack.popPose();
                poseStack.translate(0, font.lineHeight*getAspectScale(), 0);
            }
            poseStack.popPose();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask(false);
        }

        getAspectsBackgroundRenderer().renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
        ctx.setChildOccupiedWidth(widthStored);

//        inStackRenderer
    }

    @Override
    public double willOccupyWidth() {
        return getOutputBackgroundRenderer().willOccupyWidth();
    }

    @Override
    public double willOccupyHeight() {
        return getInStackRenderer().willOccupyHeight()
                + getInHintRenderer().willOccupyHeight()
                + getOutStackRenderer().willOccupyHeight()
                + getTitleRenderer().willOccupyHeight()
                 + getOutputBackgroundRenderer().willOccupyHeight();
    }

//    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"crucible_recipe");
//    @Override
//    public ResourceLocation opentc4$type() {
//        return TYPE;
//    }
}
