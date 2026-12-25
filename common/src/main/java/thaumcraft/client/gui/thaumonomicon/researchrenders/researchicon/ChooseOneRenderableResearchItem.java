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

import static thaumcraft.client.gui.thaumonomicon.collapsedefaultinterface.IClickableCategory.inRangeByCenterAndOffset;

public record ChooseOneRenderableResearchItem(
        List<SimplePair<IResearchDisplayPredication,@Nullable IRenderableResearchItem>> renderSituations
) implements IRenderableResearchItem {
    private static final Codec<SimplePair<IResearchDisplayPredication, IRenderableResearchItem>>
            LIST_ITEM_CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    IResearchDisplayPredication.DISPATCH_CODEC.fieldOf("condition").forGetter(
                            SimplePair<IResearchDisplayPredication,@Nullable IRenderableResearchItem>::a
                    ),
                    IRenderableResearchItem.DISPATCH_CODEC.fieldOf("renderable").orElse(null).forGetter(SimplePair<IResearchDisplayPredication,@Nullable IRenderableResearchItem>::b)
            ).apply(i, SimplePair<IResearchDisplayPredication,@Nullable IRenderableResearchItem>::new)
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
        }else {
            fillResultIn[0] = Integer.MIN_VALUE;
            fillResultIn[1] = Integer.MIN_VALUE;
        }

    }

    @Override
    public void render(GuiGraphics graphics, int x, int y, float partialTicks,double renderAtResearchItemX, double renderAtResearchItemY) {
        var renderable = getInnerRenderable();
        if (renderable != null) {
            renderable.render(graphics, x, y, partialTicks,renderAtResearchItemX,renderAtResearchItemY);
        }
    }

    @Override
    public void renderOnHover(GuiGraphics graphics, int x, int y, float partialTicks, double mouseAtResearchItemX, double mouseAtResearchItemY) {
        int[] suggestedRenderPoint = COORD_PICKING_THREAD_LOCAL_ARRAY.get();
        suggestedRenderAt(suggestedRenderPoint);
        if (!(inRangeByCenterAndOffset(mouseAtResearchItemX,suggestedRenderPoint[0],1)
                && inRangeByCenterAndOffset(mouseAtResearchItemY,suggestedRenderPoint[1],1))){
            return;
        }
        var renderable = getInnerRenderable();
        if (renderable != null) {
            renderable.renderOnHover(graphics, x, y, partialTicks,mouseAtResearchItemX,mouseAtResearchItemY);
        }
    }

    @Override
    public void onClick(GuiGraphics graphics, int x, int y, float partialTicks,double clickedAtResearchItemX, double clickedAtResearchItemY) {
        int[] suggestedRenderPoint = COORD_PICKING_THREAD_LOCAL_ARRAY.get();
        suggestedRenderAt(suggestedRenderPoint);
        if (!(inRangeByCenterAndOffset(clickedAtResearchItemX,suggestedRenderPoint[0],1)
                && inRangeByCenterAndOffset(clickedAtResearchItemY,suggestedRenderPoint[1],1))){
            return;
        }
        var renderable = getInnerRenderable();
        if (renderable != null) {
            renderable.onClick(graphics, x, y, partialTicks,clickedAtResearchItemX,clickedAtResearchItemY);
        }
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
            if (entry.a() == null){
                continue;
            }
            if (entry.a().entityPassesPredication(livingEntity)) {
                return entry.b();
            }
        }
        return null;
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID, "choose_first_met_condition");

    @Override
    public ResourceLocation type() {
        return TYPE;
    }
}
