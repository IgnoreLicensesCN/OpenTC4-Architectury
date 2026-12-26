package thaumcraft.client.gui.thaumonomicon.researchrenders.category;

import com.linearity.opentc4.OpenTC4;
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

import java.util.List;
import java.util.Objects;

import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.THAUMONOMICON_CATEGORY_BASICS_ICON;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IThaumonomiconRenderableCategoryDefaultImpl.blitWithCenteredCoords;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon.IRenderableResearchItem.LOADED_RESEARCH_ITEMS;

@Getter
public class CommonResearchCategory extends CommonResearchCategoryDataOwner implements IThaumonomiconRenderableCategoryDefaultImpl {
    public final ResourceLocation sideIcon;
    public final List<ResourceLocation> renderableResearchItemResourceLocations;
    public final IResearchDisplayPredication canDisplayCategory;

    public static final Codec<CommonResearchCategory> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    ResourceLocation.CODEC
                            .fieldOf("side_icon")
                            .orElse(THAUMONOMICON_CATEGORY_BASICS_ICON)
                            .forGetter(CommonResearchCategory::getSideIcon),
                    ResourceLocation.CODEC.listOf()
                            .fieldOf("renderable_research_items")
                            .orElse(List.of())
                            .forGetter(CommonResearchCategory::getRenderableResearchItemResourceLocations),
                    IResearchDisplayPredication.DISPATCH_CODEC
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
    public ResourceLocation type() {
        return TYPE;
    }

    public CommonResearchCategory(
            ResourceLocation sideIcon,
            List<ResourceLocation> renderableResearchItemResourceLocations,
            IResearchDisplayPredication canDisplayCategory,
            CategoryGeometryData geometryData,
            CategoryResources categoryResources
    ) {
        super(geometryData, categoryResources);
        this.sideIcon = sideIcon;
        this.renderableResearchItemResourceLocations = renderableResearchItemResourceLocations;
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
            renderableResearchItemsParsed =
                    renderableResearchItemResourceLocations.stream().map(r -> {
                        var got = LOADED_RESEARCH_ITEMS.get(r);
                        if (got == null) {
                            OpenTC4.LOGGER.warn("didn't find loaded research item for {}", r);
                        }
                        return got;
                    }).filter(Objects::nonNull).toList();
        }
        return renderableResearchItemsParsed;
    }
}
