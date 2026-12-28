package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon;

import com.linearity.colorannotation.annotation.ARGBColor;
import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ExtraCodecs;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.IRenderableResearchDisplayIcon;
import thaumcraft.common.ThaumcraftSounds;

import java.util.List;
import java.util.Objects;

import static thaumcraft.client.gui.thaumonomicon.ResearchTipRenderUtil.renderComponentTooltip;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IClickableCategory.inRangeByCenterAndOffset;

public class ThaumcraftRenderableResearchItem implements IRenderableResearchItem, IHoverRangeProvidedResearchItem {


    private static final @ARGBColor int DEFAULT_TIP_BACKGROUND_COLOR = 0xc0000000;

    @Override
    public void suggestedRenderAt(int[]/*{x,y}*/ fillResultIn) {
        fillResultIn[0] = coordXInResearch;
        fillResultIn[1] = coordYInResearch;
    }

    @Override
    public void renderPre(
            GuiGraphics graphics,
            double x,
            double y,
            float partialTicks,
            double renderAtResearchItemX,
            double renderAtResearchItemY
    ) {
        for (var icon : iconsRenderPre) {
            icon.render(graphics, x, y, partialTicks);
        }
    }

    @Override
    public void render(
            GuiGraphics graphics,
            double x,
            double y,
            float partialTicks,
            double renderAtResearchItemX,
            double renderAtResearchItemY
    ) {
        for (var icon : icons) {
            icon.render(graphics, x, y, partialTicks);
        }
    }

    @Override
    public void renderOnHover(
            GuiGraphics graphics,
            double offsetX,
            double offsetY,
            float partialTicks,
            double mouseAtResearchItemX,
            double mouseAtResearchItemY
    ) {
        int[] suggestedRenderAt = {0, 0};
        suggestedRenderAt(suggestedRenderAt);
        if (!(inRangeByCenterAndOffset(
                mouseAtResearchItemX,
                suggestedRenderAt[0]
                , getHoverRange() * CATEGORY_SCALE
        )
                && inRangeByCenterAndOffset(
                mouseAtResearchItemY,
                suggestedRenderAt[1],
                getHoverRange() * CATEGORY_SCALE
        ))) {
//            OpenTC4.LOGGER.warn(
//                    "{},{},\n{},{},\n{},{}",
//                    mouseAtResearchItemX, mouseAtResearchItemY,
//                    offsetX,offsetY,
//                    CURRENT_CATEGORY_ITEM_RENDER_AT_X, CURRENT_CATEGORY_ITEM_RENDER_AT_Y
//            );
            return;
        }

        var poseStack = graphics.pose();
        poseStack.pushPose();
        poseStack.translate(
                mouseAtResearchItemX - CURRENT_CATEGORY_ITEM_RENDER_AT_X,
                mouseAtResearchItemY - CURRENT_CATEGORY_ITEM_RENDER_AT_Y,
                1
        );
//        poseStack.scale((float) CATEGORY_SCALE, (float) CATEGORY_SCALE,1);
        renderComponentTooltip(
                graphics,
                poseStack,
                Minecraft.getInstance().font,
                renderableHoverTexts,
                0,
                0,
                boxBackgroundColor
        );
        poseStack.popPose();
    }

    @Override
    public boolean onClick(
            double x,
            double y,
            float partialTicks,
            double clickedAtResearchItemX,
            double clickedAtResearchItemY
    ) {
        int[] suggestedRenderPoint = COORD_PICKING_THREAD_LOCAL_ARRAY.get();
        suggestedRenderAt(suggestedRenderPoint);
        if (!(inRangeByCenterAndOffset(
                clickedAtResearchItemX,
                suggestedRenderPoint[0]
                , getHoverRange() * CATEGORY_SCALE
        )
                && inRangeByCenterAndOffset(
                clickedAtResearchItemY,
                suggestedRenderPoint[1],
                getHoverRange() * CATEGORY_SCALE
        ))) {
            return false;
        }
        if (!pagesToShow.isEmpty()) {
            var got = getPagesRemapped();
            if (got.isEmpty()) {
                OpenTC4.LOGGER.error("counld not find page for {}", pagesToShow, new Exception());
                playClickFailedSound();
                return true;
            }
            jumpToPages(got, 0);
            var player = Minecraft.getInstance().player;
            if (player != null) {
                player.level().playLocalSound(
                        player.blockPosition(),
                        ThaumcraftSounds.PAGE,
                        player.getSoundSource(),
                        0.66F,
                        1.0F,
                        false
                );
            }
            return true;
        } else {
            playClickFailedSound();
        }
        return true;
    }

    public static void playClickFailedSound() {
        var player = Minecraft.getInstance().player;
        if (player != null) {
            player.level().playLocalSound(
                    player.blockPosition(),
                    ThaumcraftSounds.CAMERA_CLACK,
                    player.getSoundSource(),
                    0.4F,
                    1.0F,
                    false
            );
        }
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "thaumcraft_renderable_research_item");
    public static <T extends ThaumcraftRenderableResearchItem> Codec<T> createCode(
            ThaumcraftRenderableResearchItemConstructor<T> constructor
    ){
        return RecordCodecBuilder.create(
                instance -> instance.group(
                                IRenderableResearchDisplayIcon.DISPATCH_CODEC
                                        .listOf()
                                        .optionalFieldOf("icons_render_pre",List.of())
                                        .forGetter(ThaumcraftRenderableResearchItem::iconsRenderPre),
                                IRenderableResearchDisplayIcon.DISPATCH_CODEC.listOf().fieldOf("icons")
                                        .orElse(List.of())
                                        .forGetter(ThaumcraftRenderableResearchItem::icons),
                                ExtraCodecs.COMPONENT.listOf()
                                        .fieldOf("hover_texts")
                                        .forGetter(ThaumcraftRenderableResearchItem::renderableHoverTexts),
                                Codec.INT.fieldOf("xcoord")
                                        .orElse(0)
                                        .forGetter(
                                                ThaumcraftRenderableResearchItem::coordXInResearch),
                                Codec.INT.fieldOf("ycoord")
                                        .orElse(0)
                                        .forGetter(ThaumcraftRenderableResearchItem::coordYInResearch),
                                Codec.INT.fieldOf("click_range")
                                        .orElse(10)
                                        .forGetter(ThaumcraftRenderableResearchItem::clickRange),
                                Codec.INT.fieldOf("tip_background")
                                        .orElse(DEFAULT_TIP_BACKGROUND_COLOR)
                                        .forGetter(ThaumcraftRenderableResearchItem::boxBackgroundColor),
                                ResourceLocation.CODEC.listOf()
                                        .optionalFieldOf("to_pages",List.of())
                                        .forGetter(ThaumcraftRenderableResearchItem::pagesToShow)
                        )
                        .apply(instance, constructor::construct)
        );
    }
    public static final Codec<ThaumcraftRenderableResearchItem> CODEC = createCode(ThaumcraftRenderableResearchItem::new);
    private final List<IRenderableResearchDisplayIcon> iconsRenderPre;
    private final List<IRenderableResearchDisplayIcon> icons;
    private final List<Component> renderableHoverTexts;
    private final int coordXInResearch;
    private final int coordYInResearch;
    private final int clickRange;
    private final @ARGBColor int boxBackgroundColor;
    private final List<ResourceLocation> pagesToShow;
    private @Nullable List<IRenderableResearchPage> pagesRemapped = null;

    public interface ThaumcraftRenderableResearchItemConstructor<T extends ThaumcraftRenderableResearchItem> {
        T construct(
                List<IRenderableResearchDisplayIcon> iconsRenderPre,
//usually lines connect to other researches
                List<IRenderableResearchDisplayIcon> icons,
                List<Component>
                        renderableHoverTexts,
                int coordXInResearch,
                int coordYInResearch,
                int clickRange,
                @ARGBColor int boxBackgroundColor,
                List<ResourceLocation> pagesToShow
        );
    }
    /**
     * @param icons list order -> render order
     */
    public ThaumcraftRenderableResearchItem(
            List<IRenderableResearchDisplayIcon> iconsRenderPre,
//usually lines connect to other researches
            List<IRenderableResearchDisplayIcon> icons,
            List<Component>
                    renderableHoverTexts,
            int coordXInResearch,
            int coordYInResearch,
            int clickRange,
            @ARGBColor int boxBackgroundColor,
            List<ResourceLocation> pagesToShow
    ) {
        this.iconsRenderPre = iconsRenderPre;
        this.icons = icons;
        this.renderableHoverTexts = renderableHoverTexts;
        this.coordXInResearch = coordXInResearch;
        this.coordYInResearch = coordYInResearch;
        this.clickRange = clickRange;
        this.boxBackgroundColor = boxBackgroundColor;
        this.pagesToShow = pagesToShow;
    }

    @Override
    public ResourceLocation type() {
        return TYPE;
    }

    public List<IRenderableResearchDisplayIcon> iconsRenderPre() {
        return iconsRenderPre;
    }

    public List<IRenderableResearchDisplayIcon> icons() {
        return icons;
    }

    public List<Component> renderableHoverTexts() {
        return renderableHoverTexts;
    }

    public int coordXInResearch() {
        return coordXInResearch;
    }

    public int coordYInResearch() {
        return coordYInResearch;
    }

    public int clickRange() {
        return clickRange;
    }

    public @ARGBColor int boxBackgroundColor() {
        return boxBackgroundColor;
    }

    public List<ResourceLocation> pagesToShow() {
        return pagesToShow;
    }

    public @NotNull List<IRenderableResearchPage> getPagesRemapped() {
        if (pagesRemapped == null) {
            if (TEST_LOG_FLAG){
                OpenTC4.RESOURCE_MANAGER_LOGGER.warn("remapping {} with {}",pagesToShow,IRenderableResearchPage.LOADED_RESEARCH_PAGES);
            }
            pagesRemapped = pagesToShow.stream().map(IRenderableResearchPage.LOADED_RESEARCH_PAGES::get).toList();
        }
        return pagesRemapped;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (ThaumcraftRenderableResearchItem) obj;
        return Objects.equals(this.iconsRenderPre, that.iconsRenderPre) &&
                Objects.equals(this.icons, that.icons) &&
                Objects.equals(this.renderableHoverTexts, that.renderableHoverTexts) &&
                this.coordXInResearch == that.coordXInResearch &&
                this.coordYInResearch == that.coordYInResearch &&
                this.clickRange == that.clickRange &&
                this.boxBackgroundColor == that.boxBackgroundColor &&
                Objects.equals(this.pagesToShow, that.pagesToShow);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                iconsRenderPre,
                icons,
                renderableHoverTexts,
                coordXInResearch,
                coordYInResearch,
                clickRange,
                boxBackgroundColor,
                pagesToShow
        );
    }

    @Override
    public String toString() {
        return "ThaumcraftRenderableResearchItem[" +
                "iconsRenderPre=" + iconsRenderPre + ", " +
                "icons=" + icons + ", " +
                "renderableHoverTexts=" + renderableHoverTexts + ", " +
                "coordXInResearch=" + coordXInResearch + ", " +
                "coordYInResearch=" + coordYInResearch + ", " +
                "clickRange=" + clickRange + ", " +
                "boxBackgroundColor=" + boxBackgroundColor + ", " +
                "pagesToShow=" + pagesToShow + ']';
    }

}
