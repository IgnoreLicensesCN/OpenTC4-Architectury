package thaumcraft.client.gui.thaumonomicon.researchrenders;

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
import net.minecraft.world.item.ItemStack;
import thaumcraft.client.gui.thaumonomicon.researchrenders.icontype.RenderableResearchIcon;
import thaumcraft.client.gui.thaumonomicon.researchrenders.icontype.usuallyforeground.ItemStackIcon;

import java.util.List;

import static thaumcraft.client.gui.thaumonomicon.ResearchTipRenderUtil.renderComponentTooltip;

@Getter
@AllArgsConstructor
public class ThaumcraftRenderableResearchItem implements RenderableResearchItem {
    public final List<RenderableResearchIcon> icons/*list order -> render order*/;
    public final List<Component> renderableHoverTexts;
    public final int coordXInResearch;
    public final int coordYInResearch;
    public final @ARGBColor int boxBackgroundColor;
    public static final Codec<ThaumcraftRenderableResearchItem> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                            RenderableResearchIcon.DISPATCH_CODEC.listOf().fieldOf("icons").orElse(List.of()).forGetter(ThaumcraftRenderableResearchItem::getIcons),
                    ExtraCodecs.COMPONENT.listOf().fieldOf("hover_texts").orElse(List.of()).forGetter(ThaumcraftRenderableResearchItem::getRenderableHoverTexts),
                            Codec.INT.fieldOf("xcoord").orElse(0).forGetter(ThaumcraftRenderableResearchItem::getCoordXInResearch),
                            Codec.INT.fieldOf("ycoord").orElse(0).forGetter(ThaumcraftRenderableResearchItem::getCoordYInResearch),
                            Codec.INT.fieldOf("background").orElse(0xc0000000).forGetter(ThaumcraftRenderableResearchItem::getBoxBackgroundColor)
                    )
                    .apply(instance, ThaumcraftRenderableResearchItem::new)
    );
    @Override
    public void render(GuiGraphics graphics, int x, int y, float partialTicks) {
        for (var icon : icons){
            icon.render(graphics, x, y, partialTicks);
        }
    }

    @Override
    public void renderOnHover(GuiGraphics graphics, int x, int y, float partialTicks) {
        renderComponentTooltip(graphics,Minecraft.getInstance().font,renderableHoverTexts,x,y, boxBackgroundColor);
    }
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"thaumcraft_renderable_research_item");

    @Override
    public ResourceLocation type() {
        return TYPE;
    }
}
