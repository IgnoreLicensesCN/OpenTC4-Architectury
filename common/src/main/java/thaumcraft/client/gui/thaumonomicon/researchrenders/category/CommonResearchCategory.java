package thaumcraft.client.gui.thaumonomicon.researchrenders.category;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.fakefilesys.IReadableSingleTypedFakeFileSystem;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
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
    public final ResourceLocation sideIcon;
    public final List<String> renderableResearchItemStrings;
    public final IResearchDisplayPredication canDisplayCategory;

    public static final Codec<CommonResearchCategory> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    ResourceLocation.CODEC
                            .fieldOf("side_icon")
                            .orElse(THAUMONOMICON_CATEGORY_BASICS_ICON)
                            .forGetter(CommonResearchCategory::getSideIcon),
                    Codec.STRING.listOf()
                            .fieldOf("renderable_research_items")
                            .forGetter(CommonResearchCategory::getRenderableResearchItemStrings),
                    IResearchDisplayPredication.DISPATCHER.asDispatchCodec
                            .fieldOf("can_display")
                            .orElse(AlwaysSamePredication.TRUE)
                            .forGetter(CommonResearchCategory::getCanDisplayCategory),
                    CategoryGeometryData.CODEC
                            .fieldOf("category_geometry_data")
                            .orElse(CategoryGeometryData.DEFAULT)
                            .forGetter(CommonResearchCategory::getGeometryData),
                    CategoryResources.CODEC
                            .fieldOf("category_resources")
                            .orElse(CategoryResources.DEFAULT)
                            .forGetter(CommonResearchCategory::getCategoryResources)
            ).apply(i, CommonResearchCategory::new)
    );
    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "common_category");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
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

    private static final Pattern PATH_SPLITTER = Pattern.compile("[:/]");
    @Override
    public List<IRenderableResearchItem> getResearchesToRender() {
        if (renderableResearchItemsParsed == null) {
            final List<IRenderableResearchItem> remapped = new ArrayList<>();
            for (var str:renderableResearchItemStrings) {
                try {
                    IReadableSingleTypedFakeFileSystem.handleItemsWithWildcardInPath(
                            LOADED_RESEARCH_ITEMS_READABLE,
                            PATH_SPLITTER.split(str),
                            remapped::add
                    );
                }catch (PatternSyntaxException e) {
                    OpenTC4.RESOURCE_MANAGER_LOGGER.error("error while handling string pattern {}",str,e);
                }
            }
            renderableResearchItemsParsed = remapped;
        }
        return renderableResearchItemsParsed;
    }
}
