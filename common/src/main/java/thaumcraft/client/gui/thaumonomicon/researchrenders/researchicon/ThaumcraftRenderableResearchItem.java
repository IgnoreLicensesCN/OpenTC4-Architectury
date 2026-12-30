package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon;

import com.linearity.colorannotation.annotation.ARGBColor;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.fakefilesys.IReadableSingleTypedFakeFileSystem;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

import static thaumcraft.client.gui.thaumonomicon.ResearchTipRenderUtil.renderComponentTooltip;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IClickableCategory.inRangeByCenterAndOffset;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPage.Companion.LOADED_RESEARCH_PAGES_READABLE;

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
            float partialTicks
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
            float partialTicks
    ) {
        int[] suggest = COORD_PICKING_THREAD_LOCAL_ARRAY.get();
        suggestedRenderAt(suggest);
        var poseStack = graphics.pose();
        poseStack.pushPose();
        poseStack.translate(
                (suggest[0] - CURRENT_CATEGORY_ITEM_RENDER_AT_X)*CATEGORY_SCALE,
                (suggest[1] - CURRENT_CATEGORY_ITEM_RENDER_AT_Y)*CATEGORY_SCALE,
                0
        );
        poseStack.scale((float) CATEGORY_SCALE, (float) CATEGORY_SCALE,1);
        for (var icon : icons) {
            icon.render(graphics, x, y, partialTicks);
        }
        poseStack.popPose();
    }

    @Override
    public void renderOnHover(
            GuiGraphics graphics,
            double mouseX,
            double mouseY,
            float partialTicks
    ) {
        if (!inSelfRange(mouseX, mouseY)) return;

        var poseStack = graphics.pose();
        poseStack.pushPose();
        poseStack.translate(
                mouseX,
                mouseY,
                1
        );
        poseStack.scale((float) CATEGORY_SCALE, (float) CATEGORY_SCALE,1);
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
    //

    private boolean inSelfRange(double x, double y) {
        int[] suggestedRenderPoint = COORD_PICKING_THREAD_LOCAL_ARRAY.get();
        suggestedRenderAt(suggestedRenderPoint);
        return inRangeByCenterAndOffset(
                x,
                (suggestedRenderPoint[0] - CURRENT_CATEGORY_ITEM_RENDER_AT_X)* CATEGORY_SCALE ,
                getHoverRange()* CATEGORY_SCALE
        )
                && inRangeByCenterAndOffset(
                y,
                (suggestedRenderPoint[1] - CURRENT_CATEGORY_ITEM_RENDER_AT_Y)* CATEGORY_SCALE,
                getHoverRange()* CATEGORY_SCALE
        );
    }

    @Override
    public boolean onClick(
            double x,
            double y,
            float partialTicks
    ) {
        if (!inSelfRange(x, y)) return false;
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
    ) {
        return RecordCodecBuilder.create(
                instance -> instance.group(
                                IRenderableResearchDisplayIcon.DISPATCHER.asDispatchCodec
                                        .listOf()
                                        .optionalFieldOf("icons_render_pre", List.of())
                                        .forGetter(ThaumcraftRenderableResearchItem::iconsRenderPre),
                                IRenderableResearchDisplayIcon.DISPATCHER.asDispatchCodec.listOf()
                                        .optionalFieldOf("icons", List.of())
                                        .forGetter(ThaumcraftRenderableResearchItem::icons),
                                ExtraCodecs.COMPONENT.listOf()
                                        .optionalFieldOf("hover_texts",List.of())
                                        .forGetter(ThaumcraftRenderableResearchItem::renderableHoverTexts),
                                Codec.INT.optionalFieldOf("xcoord",0)
                                        .forGetter(ThaumcraftRenderableResearchItem::coordXInResearch),
                                Codec.INT.optionalFieldOf("ycoord",0)
                                        .forGetter(ThaumcraftRenderableResearchItem::coordYInResearch),
                                Codec.INT.optionalFieldOf("click_range",10)
                                        .forGetter(ThaumcraftRenderableResearchItem::clickRange),
                                Codec.INT.optionalFieldOf("tip_background",DEFAULT_TIP_BACKGROUND_COLOR)
                                        .forGetter(ThaumcraftRenderableResearchItem::boxBackgroundColor),
                                Codec.STRING.listOf()
                                        .optionalFieldOf("to_pages",List.of())
                                        .forGetter(ThaumcraftRenderableResearchItem::pagesToShow)
                        )
                        .apply(instance, constructor::construct)
        );
    }

    public static final Codec<ThaumcraftRenderableResearchItem> CODEC =
            createCode(ThaumcraftRenderableResearchItem::new);
    private final List<IRenderableResearchDisplayIcon> iconsRenderPre;
    private final List<IRenderableResearchDisplayIcon> icons;
    private final List<Component> renderableHoverTexts;
    private final int coordXInResearch;
    private final int coordYInResearch;
    private final int clickRange;
    private final @ARGBColor int boxBackgroundColor;
    private final List<String> pagesToShow;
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
                List<String> pagesToShow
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
            List<String> pagesToShow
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
    public ResourceLocation opentc4$type() {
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

    public List<String> pagesToShow() {
        return pagesToShow;
    }
    private static final Pattern PATH_SPLITTER = Pattern.compile("[:/]");

    //consider as lazy-load
    public @NotNull List<IRenderableResearchPage> getPagesRemapped() {
        if (pagesRemapped == null) {
            if (TEST_LOG_FLAG) {
                OpenTC4.RESOURCE_MANAGER_LOGGER.warn(
                        "remapping {} with {}",
                        pagesToShow,
                        LOADED_RESEARCH_PAGES_READABLE
                );
            }
            final List<IRenderableResearchPage> pagesRemapped = new ArrayList<>();
            for (var str:pagesToShow) {
                try {
                    IReadableSingleTypedFakeFileSystem.handleItemsWithWildcardInPath(
                            LOADED_RESEARCH_PAGES_READABLE,
                            PATH_SPLITTER.split(str),
                            pagesRemapped::add
                            );
                }catch (PatternSyntaxException e) {
                    OpenTC4.RESOURCE_MANAGER_LOGGER.error("error while handling string pattern {}",str,e);
                }
            }
            this.pagesRemapped = pagesRemapped;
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
