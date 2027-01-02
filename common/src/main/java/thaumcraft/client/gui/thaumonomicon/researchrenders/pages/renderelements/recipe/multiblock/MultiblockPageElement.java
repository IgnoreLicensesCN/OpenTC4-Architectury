package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.multiblock;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.mojang.blaze3d.systems.RenderSystem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec2;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ImageRenderableUpToDownElement;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.OneLineComponentPageElement;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public abstract class MultiblockPageElement implements ResearchPageRenderableElement {
    public static final ResearchPageRenderableElement[][][] EMPTY_MULTIPART_TO_RENDER =
            new ResearchPageRenderableElement[0][][];
    public static final SimplePair<CentiVisList<?>, ResearchPageRenderableElement[][][]>
            EMPTY_RENDERABLES = new SimplePair<>(
            UnmodifiableCentiVisList.of(),
            EMPTY_MULTIPART_TO_RENDER
    );
    private ResearchPageRenderableElement titleRenderer = new OneLineComponentPageElement(
            Component.translatable("recipe.type.construct")
    );

    protected abstract @Nullable ResearchPageRenderableElement[/*y*/][/*x*/][/*z*/] getBlocksToRender();

    protected abstract CentiVisList<?> getCentiVisCost();


    private Vec2 yOffset2d = new Vec2(0, 36);
    private Vec2 xOffset2d = new Vec2(16, -8);
    private Vec2 zOffset2d = new Vec2(xOffset2d.x, -xOffset2d.y);

    public static final ResourceLocation MULTIPART_BACKGROUND_IMAGE = new ResourceLocation(
            OpenTC4.MOD_ID,
            "textures/gui/thaumonomicon/multiblock_recipe_background.png"
    );
    private ResearchPageRenderableElement bottomBackgroundRenderer =
            new ImageRenderableUpToDownElement(
                    64, 44,
                    MULTIPART_BACKGROUND_IMAGE
            );
    private OneLineComponentPageElement costRenderer = new OneLineComponentPageElement(2);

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
        var heightStored = ctx.getChildOccupiedHeight();
        var renderArray = getBlocksToRender();
        var y2d = getYOffset2d();
        var x2d = getXOffset2d();
        var z2d = getZOffset2d();
        double maxY = 0;
        var centeredOffset = (ctx.getProvidedCenterXForChild()-ctx.getTotalStartX())-(getRenderContentWillOccupyWidth())/2F;
        for (int yIndex = 0; yIndex < renderArray.length; yIndex++) {
            var arrayAtY = renderArray[yIndex];
            if (arrayAtY == null) {
                continue;
            }
            for (int xIndex = 0; xIndex < arrayAtY.length; xIndex++) {
                var arrayAtXY = arrayAtY[xIndex];
                if (arrayAtXY == null) {
                    continue;
                }
                for (int zIndex = 0; zIndex < arrayAtXY.length; zIndex++) {
                    var element = arrayAtXY[zIndex];
                    if (element == null) {
                        continue;
                    }
                    var currentX = y2d.x * yIndex + x2d.x * xIndex + z2d.x * zIndex - 8;
                    var currentY = (y2d.y * (renderArray.length - yIndex - 1)) + x2d.y * xIndex + z2d.y * zIndex + 16;
                    maxY = Math.max(currentY, maxY);
                    ctx.setChildOccupiedWidth(widthStored + currentX + centeredOffset);
                    ctx.setChildOccupiedHeight(heightStored + currentY);
                    element.renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
                }
            }
        }
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        ctx.setChildOccupiedWidth(widthStored);
        ctx.setChildOccupiedHeight(heightStored + maxY - y2d.y);
        getBottomBackgroundRenderer().renderCurrentElement(
                guiGraphics,
                mouseX,
                mouseY,
                partialTicks,
                ctx
        );

        ctx.setChildOccupiedWidth(widthStored);
        RenderSystem.depthMask(true);
        getCostRenderer().setComponent(getCentiVisCost().getAspectsToDisplay());
        getCostRenderer().renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
        ctx.setChildOccupiedWidth((getRenderContentWillOccupyWidth()));

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
    }

    @Override
    public double willOccupyWidth() {
        return getBottomBackgroundRenderer().willOccupyWidth();
    }

    @NoJsonSerialization
    private double renderContentOccupyHeight = Integer.MIN_VALUE;
    private double renderContentOccupyWidth = Integer.MIN_VALUE;

    protected double getRenderContentWillOccupyWidth(){
        if (renderContentOccupyWidth == Integer.MIN_VALUE){
            getRenderContentWillOccupyHeight();
        }
        return renderContentOccupyWidth;
    }
    protected double getRenderContentWillOccupyHeight() {
        if (renderContentOccupyHeight == Integer.MIN_VALUE || renderContentOccupyWidth == Integer.MIN_VALUE) {
            var y2d = getYOffset2d();
            var x2d = getXOffset2d();
            var z2d = getZOffset2d();
            var maxY = 0.;
            var maxX = 0.;
            var renderArray = getBlocksToRender();
            for (int yIndex = 0; yIndex < renderArray.length; yIndex++) {
                var arrayAtY = renderArray[yIndex];
                if (arrayAtY == null) {
                    continue;
                }
                for (int xIndex = 0; xIndex < arrayAtY.length; xIndex++) {
                    var arrayAtXY = arrayAtY[xIndex];
                    if (arrayAtXY == null) {
                        continue;
                    }
                    for (int zIndex = 0; zIndex < arrayAtXY.length; zIndex++) {
                        var element = arrayAtXY[zIndex];
                        if (element == null) {
                            continue;
                        }
                        var currentX = y2d.x * xIndex + x2d.x * xIndex + z2d.x * zIndex;
                        var currentY =
                                (y2d.y * (renderArray.length - yIndex - 1)) + x2d.y * xIndex + z2d.y * zIndex;
                        maxY = Math.max(currentY, maxY);
                        maxX = Math.max(currentX, maxX);
                    }
                }
            }
            renderContentOccupyHeight = maxY;
            renderContentOccupyWidth = maxX;
        }
        return renderContentOccupyHeight;
    }

    @Override
    public double willOccupyHeight() {
        return getRenderContentWillOccupyHeight()
                + getTitleRenderer().willOccupyHeight()
                + getBottomBackgroundRenderer().willOccupyHeight()
                + getCostRenderer().willOccupyHeight();
    }

}
