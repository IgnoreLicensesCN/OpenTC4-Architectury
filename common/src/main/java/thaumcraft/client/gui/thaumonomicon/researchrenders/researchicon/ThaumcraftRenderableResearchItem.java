package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon;

import com.google.gson.annotations.SerializedName;
import com.linearity.colorannotation.annotation.ARGBColor;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.fakefilesys.IReadableSingleTypedFakeFileSystem;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.builder.IResearchPagesBuilder;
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
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.builder.IResearchPagesBuilder.Companion.LOADED_RESEARCH_PAGES_BUILDER_READABLE;

@Getter
@AllArgsConstructor
@NoArgsConstructor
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
                (suggest[0] - CURRENT_CATEGORY_ITEM_RENDER_AT_X) * CATEGORY_SCALE,
                (suggest[1] - CURRENT_CATEGORY_ITEM_RENDER_AT_Y) * CATEGORY_SCALE,
                0
        );
        poseStack.scale((float) CATEGORY_SCALE, (float) CATEGORY_SCALE, 1);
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
        poseStack.scale((float) CATEGORY_SCALE, (float) CATEGORY_SCALE, 1);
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
                (suggestedRenderPoint[0] - CURRENT_CATEGORY_ITEM_RENDER_AT_X) * CATEGORY_SCALE,
                getHoverRange() * CATEGORY_SCALE
        )
                && inRangeByCenterAndOffset(
                y,
                (suggestedRenderPoint[1] - CURRENT_CATEGORY_ITEM_RENDER_AT_Y) * CATEGORY_SCALE,
                getHoverRange() * CATEGORY_SCALE
        );
    }

    @Override
    public boolean onClick(
            double x,
            double y,
            float partialTicks
    ) {
        if (!inSelfRange(x, y)) return false;
        if (!pageBuildersToShow.isEmpty()) {
            var got = getPagesRemapped();
            if (got.isEmpty()) {
                OpenTC4.LOGGER.error(
                        "counld not find page for {}",
                        pageBuildersToShow,
                        new Exception()
                );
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

    @ImmutableListValue
    private List<IRenderableResearchDisplayIcon> iconsRenderPre = List.of();
    @ImmutableListValue
    private List<IRenderableResearchDisplayIcon> icons = List.of();
    @ImmutableListValue
    @SerializedName("hover_texts")
    private List<Component> renderableHoverTexts = List.of();
    @SerializedName("xcoord")
    private int coordXInResearch = 0;
    @SerializedName("ycoord")
    private int coordYInResearch = 0;
    private int clickRange = 10;
    @SerializedName("tip_background")
    private @ARGBColor int boxBackgroundColor = DEFAULT_TIP_BACKGROUND_COLOR;
    @SerializedName("to_pages_builders")
    private List<String> pageBuildersToShow = List.of();
    @NoJsonSerialization
    private @Nullable List<IResearchPagesBuilder> pageBuildersRemapped = null;

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    private static final Pattern PATH_SPLITTER = Pattern.compile("[:/]");

    //consider as lazy-load
    public @NotNull List<IRenderableResearchPage> getPagesRemapped() {
        if (pageBuildersRemapped == null) {
            pageBuildersRemapped = rebuildPageBuilders(pageBuildersToShow);
        }
        return rebuildPages(pageBuildersRemapped);
    }

    public static @NotNull List<IResearchPagesBuilder> rebuildPageBuilders(List<String> pageBuildersToShow) {
        if (TEST_LOG_FLAG) {
            OpenTC4.RESOURCE_MANAGER_LOGGER.warn(
                    "remapping {} with {}",
                    pageBuildersToShow,
                    LOADED_RESEARCH_PAGES_BUILDER_READABLE
            );
        }
        final List<IResearchPagesBuilder> pageBuildersConstructed = new ArrayList<>();
        for (var str : pageBuildersToShow) {
            try {
                IReadableSingleTypedFakeFileSystem.handleItemsWithWildcardInPath(
                        LOADED_RESEARCH_PAGES_BUILDER_READABLE,
                        PATH_SPLITTER.split(str),
                        pageBuildersConstructed::add
                );
            } catch (PatternSyntaxException e) {
                OpenTC4.RESOURCE_MANAGER_LOGGER.error(
                        "error while handling string pattern {}",
                        str,
                        e
                );
            }
        }
        return pageBuildersConstructed;
    }
    //todo:[maybe wont finished] faster add(combine list insteadof addAll,we need only readable)
    public static List<IRenderableResearchPage> rebuildPages(List<IResearchPagesBuilder> pageBuilders) {
        final List<IRenderableResearchPage> pagesConstructed = new ArrayList<>();
        for (var b : pageBuilders) {
            try {
                pagesConstructed.addAll(b.buildResearchPages());
            } catch (PatternSyntaxException e) {
                OpenTC4.RESOURCE_MANAGER_LOGGER.error(
                        "error while handling builder {}",
                        b,
                        e
                );
            }
        }
        return pagesConstructed;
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
                Objects.equals(this.pageBuildersToShow, that.pageBuildersToShow);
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
                pageBuildersToShow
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
                "pagesToShow=" + pageBuildersToShow + ']';
    }

}
