package thaumcraft.client.gui.thaumonomicon.researchrenders.category;

import com.google.gson.annotations.SerializedName;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.fakefilesys.IReadableSingleTypedFakeFileSystem;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.completeness.AlwaysSamePredication;
import thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IRenderableResearchItem;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.THAUMONOMICON_CATEGORY_BASICS_ICON;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IRenderableResearchItem.Companion.LOADED_RESEARCH_ITEMS_READABLE;

@Getter
public class CommonResearchCategory extends CommonResearchCategoryDataOwner implements IThaumonomiconRenderableCategoryDefaultImpl {
    public ResourceLocation sideIcon = THAUMONOMICON_CATEGORY_BASICS_ICON;
    @SerializedName("renderable_research_items")
    public List<String> renderableResearchItemStrings = List.of();
    public IResearchDisplayPredication canDisplayCategory = AlwaysSamePredication.TRUE;

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "common_category");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    public CommonResearchCategory() {
        super(CategoryGeometryData.DEFAULT,CategoryResources.DEFAULT);
    }
    public CommonResearchCategory(
            ResourceLocation sideIcon,
            List<String> renderableResearchItemStrings,
            IResearchDisplayPredication canDisplayCategory,
            CategoryGeometryData geometryData,
            CategoryResources categoryResources
    ) {
        super(geometryData, categoryResources);
        this.sideIcon = sideIcon;
        this.renderableResearchItemStrings = renderableResearchItemStrings;
        this.canDisplayCategory = canDisplayCategory;
    }


    @Override
    public void renderCategoryIcon(
            GuiGraphics guiGraphics,
            int x,
            int y,
            float partialTicks,
            int sideIconWidth,
            int sideIconHeight
    ) {
        blitWithCenteredCoords(
                guiGraphics,
                getSideIcon(),
                x,
                y,
                sideIconWidth, sideIconHeight
        );
    }

    private @Nullable List<IRenderableResearchItem> renderableResearchItemsParsed = null;

    @Override
    public List<IRenderableResearchItem> getResearchesToRender() {
        if (renderableResearchItemsParsed == null) {
            final List<IRenderableResearchItem> remapped = new ArrayList<>();
            for (var str:renderableResearchItemStrings) {

                IReadableSingleTypedFakeFileSystem.handleItemsWithWildcardInPath(
                        LOADED_RESEARCH_ITEMS_READABLE,
                        str,
                        remapped::add
                );
            }
            if (remapped.isEmpty()) {
                OpenTC4.LOGGER.warn("No research items were found in the research category.",new Exception());
            }
            renderableResearchItemsParsed = remapped;
        }
        return renderableResearchItemsParsed;
    }
}
