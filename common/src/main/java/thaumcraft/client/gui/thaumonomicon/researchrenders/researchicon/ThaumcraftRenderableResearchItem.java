package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon;

import com.linearity.colorannotation.annotation.ARGBColor;
import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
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

import static thaumcraft.client.gui.thaumonomicon.ResearchTipRenderUtil.renderComponentTooltip;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IClickableCategory.inRangeByCenterAndOffset;

@Getter
@AllArgsConstructor
public class ThaumcraftRenderableResearchItem implements IRenderableResearchItem,IHoverRangeProvidedResearchItem {
    public final List<IRenderableResearchDisplayIcon> icons/*list order -> render order*/;
    public final List<Component> renderableHoverTexts;
    public final int coordXInResearch;
    public final int coordYInResearch;
    public final int clickRange;
    public final @ARGBColor int boxBackgroundColor;
    public final @Nullable ResourceLocation/*IRenderableResearchPages*/ pagesToShow;
    private static final @ARGBColor int DEFAULT_TIP_BACKGROUND_COLOR = 0xc0000000;
    public static final Codec<ThaumcraftRenderableResearchItem> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                            IRenderableResearchDisplayIcon.DISPATCH_CODEC.listOf().fieldOf("icons").orElse(List.of()).forGetter(ThaumcraftRenderableResearchItem::getIcons),
                    ExtraCodecs.COMPONENT.listOf().fieldOf("hover_texts").orElse(List.of()).forGetter(ThaumcraftRenderableResearchItem::getRenderableHoverTexts),
                            Codec.INT.fieldOf("xcoord").orElse(0).forGetter(ThaumcraftRenderableResearchItem::getCoordXInResearch),
                            Codec.INT.fieldOf("ycoord").orElse(0).forGetter(ThaumcraftRenderableResearchItem::getCoordYInResearch),
                            Codec.INT.fieldOf("click_range").orElse(10).forGetter(ThaumcraftRenderableResearchItem::getClickRange),
                            Codec.INT.fieldOf("background").orElse(DEFAULT_TIP_BACKGROUND_COLOR).forGetter(ThaumcraftRenderableResearchItem::getBoxBackgroundColor),
                            ResourceLocation.CODEC.fieldOf("to_page").orElse(null).forGetter(ThaumcraftRenderableResearchItem::getPagesToShow)
                    )
                    .apply(instance, ThaumcraftRenderableResearchItem::new)
    );

    @Override
    public void suggestedRenderAt(int[]/*{x,y}*/ fillResultIn) {
        fillResultIn[0] = coordXInResearch;;
        fillResultIn[1] = coordYInResearch;
    }

    @Override
    public void render(GuiGraphics graphics, int x, int y, float partialTicks,double renderAtResearchItemX, double renderAtResearchItemY) {
        for (var icon : icons){
            icon.render(graphics, x, y, partialTicks);
        }
    }

    @Override
    public void renderOnHover(GuiGraphics graphics, int x, int y, float partialTicks, double mouseAtResearchItemX, double mouseAtResearchItemY) {
        renderComponentTooltip(graphics,Minecraft.getInstance().font,renderableHoverTexts,x,y, boxBackgroundColor);
    }

    @Override
    public boolean onClick(double x, double y, float partialTicks, double clickedAtResearchItemX, double clickedAtResearchItemY) {
        int[] suggestedRenderPoint = COORD_PICKING_THREAD_LOCAL_ARRAY.get();
        suggestedRenderAt(suggestedRenderPoint);
        if (!(inRangeByCenterAndOffset(clickedAtResearchItemX,suggestedRenderPoint[0],getClickRange())
                && inRangeByCenterAndOffset(clickedAtResearchItemY,suggestedRenderPoint[1],getClickRange()))){
            return false;
        }
        if (pagesToShow != null){
            var got = IRenderableResearchPages.LOADED_RESEARCH_PAGES.get(pagesToShow);
            if (got == null){
                OpenTC4.LOGGER.error("counld not find page for {}",pagesToShow,new Exception());
                playClickFailedSound();
                return true;
            }
            ThaumonomiconScreenManager.CURRENT_VIEWING_RESEARCH = got;
            var player = Minecraft.getInstance().player;
            if (player != null) {
                player.level().playLocalSound(player.blockPosition(), ThaumcraftSounds.PAGE, player.getSoundSource(), 0.66F, 1.0F,false);
            }
            return true;
        }else {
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

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"thaumcraft_renderable_research_item");

    @Override
    public ResourceLocation type() {
        return TYPE;
    }
}
