package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon;

import com.linearity.colorannotation.annotation.ARGBColor;
import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.displayicontype.IRenderableResearchDisplayIcon;

import java.util.List;

public class AspectsResearchItem extends ThaumcraftRenderableResearchItem{

    public AspectsResearchItem(
            List<IRenderableResearchDisplayIcon> iconsRenderPre,
            List<IRenderableResearchDisplayIcon> icons,
            List<Component> renderableHoverTexts,
            int coordXInResearch,
            int coordYInResearch,
            int clickRange,
            @ARGBColor int boxBackgroundColor,
            List<ResourceLocation> pagesToShow
    ) {
        super(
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

    public static final Codec<AspectsResearchItem> CODEC = createCode(AspectsResearchItem::new);
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID, "aspect_research_item");
    @Override
    public ResourceLocation type() {
        return TYPE;
    }

    @Override
    public @NotNull List<IRenderableResearchPage> getPagesRemapped() {
        return super.getPagesRemapped();//TODO:Modify(add discovered aspects inside)
    }
}
