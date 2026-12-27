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
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPages;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.IRenderableResearchDisplayIcon;
import thaumcraft.common.ThaumcraftSounds;

import java.util.List;
import java.util.Optional;

import static thaumcraft.client.gui.thaumonomicon.ResearchTipRenderUtil.renderComponentTooltip;
import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.*;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IClickableCategory.inRangeByCenterAndOffset;

/**
 * @param icons list order -> render order
 */
public record ThaumcraftRenderableResearchItem(
        List<IRenderableResearchDisplayIcon> iconsRenderPre,//usually lines connect to other researches
        List<IRenderableResearchDisplayIcon> icons,
        List<Component>
        renderableHoverTexts,
        int coordXInResearch,
        int coordYInResearch,
        int clickRange,
        @ARGBColor int boxBackgroundColor,
        @Nullable ResourceLocation pagesToShow) implements IRenderableResearchItem, IHoverRangeProvidedResearchItem {
    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    public ThaumcraftRenderableResearchItem(
            List<IRenderableResearchDisplayIcon> iconsPre,
            List<IRenderableResearchDisplayIcon> icons,
            List<Component> renderableHoverTexts,
            int coordXInResearch, int coordYInResearch,
            int clickRange, @ARGBColor int boxBackgroundColor,
            Optional<ResourceLocation> pagesToShow
    ) {
        this(
                iconsPre,
                icons,
                renderableHoverTexts,
                coordXInResearch,
                coordYInResearch,
                clickRange,
                boxBackgroundColor,
                pagesToShow.orElse(null)
        );
    }

    public Optional<ResourceLocation> optionalPagesToShow() {
        return Optional.ofNullable(pagesToShow());
    }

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
                , getHoverRange()*CATEGORY_SCALE
        )
                && inRangeByCenterAndOffset(
                mouseAtResearchItemY,
                suggestedRenderAt[1],
                getHoverRange()*CATEGORY_SCALE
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
        poseStack.translate(mouseAtResearchItemX - CURRENT_CATEGORY_ITEM_RENDER_AT_X, mouseAtResearchItemY - CURRENT_CATEGORY_ITEM_RENDER_AT_Y, 1);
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
                , getHoverRange()*CATEGORY_SCALE
        )
                && inRangeByCenterAndOffset(
                clickedAtResearchItemY,
                suggestedRenderPoint[1],
                getHoverRange()*CATEGORY_SCALE
        ))) {
            return false;
        }
        if (pagesToShow != null) {
            var got = IRenderableResearchPages.LOADED_RESEARCH_PAGES.get(pagesToShow);
            if (got == null) {
                OpenTC4.LOGGER.error("counld not find page for {}", pagesToShow, new Exception());
                playClickFailedSound();
                return true;
            }
            ThaumonomiconScreenManager.CURRENT_VIEWING_RESEARCH = got;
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
    public static final Codec<ThaumcraftRenderableResearchItem> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                            IRenderableResearchDisplayIcon.DISPATCH_CODEC.listOf().fieldOf("icons_render_pre")
                                    .orElse(List.of())
                                    .forGetter(ThaumcraftRenderableResearchItem::iconsRenderPre),
                            IRenderableResearchDisplayIcon.DISPATCH_CODEC.listOf().fieldOf("icons")
                                    .orElse(List.of())
                                    .forGetter(ThaumcraftRenderableResearchItem::icons),
                            ExtraCodecs.COMPONENT.listOf().fieldOf("hover_texts")
                                    .orElse(List.of())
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
                            ResourceLocation.CODEC.optionalFieldOf("to_pages")
                                    .orElse(Optional.empty())
                                    .forGetter(ThaumcraftRenderableResearchItem::optionalPagesToShow)
                    )
                    .apply(instance, ThaumcraftRenderableResearchItem::new)
    );

    @Override
    public ResourceLocation type() {
        return TYPE;
    }
}
