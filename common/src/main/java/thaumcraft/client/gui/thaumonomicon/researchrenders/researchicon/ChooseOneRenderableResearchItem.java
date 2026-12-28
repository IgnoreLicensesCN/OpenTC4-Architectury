package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.category.collapsedefaultinterface.IClickableCategory.inRangeByCenterAndOffset;

public class ChooseOneRenderableResearchItem implements IRenderableResearchItem {
    private static final Codec<SimplePair<IResearchDisplayPredication, IRenderableResearchItem>>
            LIST_ITEM_CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    IResearchDisplayPredication.DISPATCH_CODEC.optionalFieldOf("condition")
                            .forGetter(SimplePair<IResearchDisplayPredication, @Nullable IRenderableResearchItem>::aOptional
                            ),
                    IRenderableResearchItem.DISPATCH_CODEC.optionalFieldOf("renderable")
                            .forGetter(SimplePair<IResearchDisplayPredication, @Nullable IRenderableResearchItem>::bOptional)
            ).apply(
                    i,
                    SimplePair<IResearchDisplayPredication, @Nullable IRenderableResearchItem>::new
            )
    );
    public static final Codec<ChooseOneRenderableResearchItem> CODEC =
            RecordCodecBuilder.create(
                    i -> i.group(
                            LIST_ITEM_CODEC.listOf().fieldOf("renderables").forGetter(
                                    ChooseOneRenderableResearchItem::renderSituations)
                    ).apply(i, ChooseOneRenderableResearchItem::new)
            );

    @Override
    public void suggestedRenderAt(int[] fillResultIn) {
        var renderable = getInnerRenderable();
        if (renderable != null) {
            renderable.suggestedRenderAt(fillResultIn);
        } else {
            fillResultIn[0] = Integer.MIN_VALUE;
            fillResultIn[1] = Integer.MIN_VALUE;
        }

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
        var renderable = getInnerRenderable();
        if (renderable != null) {
            renderable.renderPre(
                    graphics,
                    x,
                    y,
                    partialTicks,
                    renderAtResearchItemX,
                    renderAtResearchItemY
            );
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
        var renderable = getInnerRenderable();
        if (renderable != null) {
            renderable.render(
                    graphics,
                    x,
                    y,
                    partialTicks,
                    renderAtResearchItemX,
                    renderAtResearchItemY
            );
        }
    }

    @Override
    public void renderOnHover(
            GuiGraphics graphics,
            double x,
            double y,
            float partialTicks,
            double mouseAtResearchItemX,
            double mouseAtResearchItemY
    ) {
        int[] suggestedRenderPoint = COORD_PICKING_THREAD_LOCAL_ARRAY.get();
        suggestedRenderAt(suggestedRenderPoint);

        var renderable = getInnerRenderable();
        if (renderable != null) {
            if (renderable instanceof IHoverRangeProvidedResearchItem hoverRanged) {
                if (!(inRangeByCenterAndOffset(
                        mouseAtResearchItemX,
                        suggestedRenderPoint[0],
                        hoverRanged.getHoverRange()
                )
                        && inRangeByCenterAndOffset(
                        mouseAtResearchItemY,
                        suggestedRenderPoint[1],
                        hoverRanged.getHoverRange()
                ))) {
                    return;
                }
            }
            renderable.renderOnHover(
                    graphics,
                    x,
                    y,
                    partialTicks,
                    mouseAtResearchItemX,
                    mouseAtResearchItemY
            );
        }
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
        var renderable = getInnerRenderable();
        if (renderable != null) {
            return renderable.onClick(
                    x,
                    y,
                    partialTicks,
                    clickedAtResearchItemX,
                    clickedAtResearchItemY
            );
        }
        return false;
    }

    public @Nullable IRenderableResearchItem getInnerRenderable() {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return null;
        }
        return getInnerRenderable(player);
    }

    public @Nullable IRenderableResearchItem getInnerRenderable(LivingEntity livingEntity) {
        if (renderSituations.isEmpty()) {
            return null;
        }
        for (var entry : renderSituations) {
            if (entry.a() == null) {
                continue;
            }
            if (entry.a().entityPassesPredication(livingEntity)) {
                return entry.b();
            }
        }
        return null;
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "choose_first_met_condition");
    private final List<SimplePair<IResearchDisplayPredication, @Nullable IRenderableResearchItem>>
            renderSituations;

    public ChooseOneRenderableResearchItem(
            List<SimplePair<IResearchDisplayPredication, @Nullable IRenderableResearchItem>> renderSituations
    ) {
        this.renderSituations = renderSituations;
    }

    @Override
    public ResourceLocation type() {
        return TYPE;
    }

    public List<SimplePair<IResearchDisplayPredication, @Nullable IRenderableResearchItem>> renderSituations() {
        return renderSituations;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (ChooseOneRenderableResearchItem) obj;
        return Objects.equals(this.renderSituations, that.renderSituations);
    }

    @Override
    public int hashCode() {
        return Objects.hash(renderSituations);
    }

    @Override
    public String toString() {
        return "ChooseOneRenderableResearchItem[" +
                "renderSituations=" + renderSituations + ']';
    }

}
