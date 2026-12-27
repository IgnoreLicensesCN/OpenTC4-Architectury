package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.IResearchDisplayPredication;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;

@Getter
@AllArgsConstructor
public class MultiRenderableResearchItem implements IRenderableResearchItem {
    public final List<SimplePair<IResearchDisplayPredication,@Nullable IRenderableResearchItem>> renderSituations;

    private static final Codec<SimplePair<IResearchDisplayPredication, IRenderableResearchItem>>
            LIST_ITEM_CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    IResearchDisplayPredication.DISPATCH_CODEC.optionalFieldOf("condition")
                            .orElse(Optional.empty())
                            .forGetter(SimplePair<IResearchDisplayPredication,@Nullable IRenderableResearchItem>::aOptional
                    ),
                    IRenderableResearchItem.DISPATCH_CODEC.optionalFieldOf("renderable")
                            .orElse(Optional.empty())
                            .forGetter(SimplePair<IResearchDisplayPredication,@Nullable IRenderableResearchItem>::bOptional)
            ).apply(i, SimplePair<IResearchDisplayPredication,@Nullable IRenderableResearchItem>::new)
    );
    public static final Codec<MultiRenderableResearchItem> CODEC =
            RecordCodecBuilder.create(
                    i -> i.group(
                            LIST_ITEM_CODEC.listOf().fieldOf("renderables").forGetter(
                                    MultiRenderableResearchItem::getRenderSituations)
                    ).apply(i, MultiRenderableResearchItem::new)
            );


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
    public void renderPre(GuiGraphics graphics, double x, double y, float partialTicks, double renderAtResearchItemX, double renderAtResearchItemY) {
        renderPreReusable.resetWith(graphics,x,y,partialTicks,renderAtResearchItemX, renderAtResearchItemY);
        forInnerRenderable(renderPreReusable);
        renderPreReusable.clear();
    }

    @Override
    public void render(GuiGraphics graphics, double x, double y, float partialTicks, double renderAtResearchItemX, double renderAtResearchItemY) {
        renderReusable.resetWith(graphics,x,y,partialTicks,renderAtResearchItemX, renderAtResearchItemY);
        forInnerRenderable(renderReusable);
        renderReusable.clear();
    }

    @Override
    public void renderOnHover(GuiGraphics graphics, double x, double y, float partialTicks, double mouseAtResearchItemX, double mouseAtResearchItemY) {
        renderHoverReusable.resetWith(graphics, x, y, partialTicks, mouseAtResearchItemX, mouseAtResearchItemY);
        forInnerRenderable(renderHoverReusable);
        renderHoverReusable.clear();
    }

    private final AbstractRenderReusableConsumer renderHoverReusable = new AbstractRenderReusableConsumer(IRenderableResearchItem::renderOnHover);
    private final AbstractRenderReusableConsumer renderPreReusable = new AbstractRenderReusableConsumer(IRenderableResearchItem::renderPre);
    private final AbstractRenderReusableConsumer renderReusable = new AbstractRenderReusableConsumer(IRenderableResearchItem::render);
    private final OnClickReusablePredicate onClickReusable = new OnClickReusablePredicate();

    @RequiredArgsConstructor
    public static class AbstractRenderReusableConsumer implements Consumer<IRenderableResearchItem> {
        @Override
        public void accept(IRenderableResearchItem iRenderableResearchItem) {
            innerConsumer.applyWith(iRenderableResearchItem,gui,x,y,partialTicks,atResearchItemX,atResearchItemY);
        }

        public interface InnerConsumer {
            void applyWith(IRenderableResearchItem renderable,GuiGraphics gui,double x, double y, float partialTicks, double atResearchItemX, double atResearchItemY);
        }
        public GuiGraphics gui;
        public double x,y;
        public float partialTicks;
        public double atResearchItemX,atResearchItemY;
        public final InnerConsumer innerConsumer;

        public void resetWith(GuiGraphics gui,double x, double y, float partialTicks, double atResearchItemX, double atResearchItemY){
            this.gui = gui;
            this.x = x;
            this.y = y;
            this.partialTicks = partialTicks;
            this.atResearchItemX = atResearchItemX;
            this.atResearchItemY = atResearchItemY;
        }
        public void clear(){
            this.gui = null;
            this.x=0;
            this.y=0;
            this.partialTicks=0;
            this.atResearchItemX=0;
            this.atResearchItemY=0;
        }
    }
    public static class OnClickReusablePredicate implements Predicate<IRenderableResearchItem> {
        public double x,y;
        public float partialTicks;
        public double clickedAtResearchItemX,clickedAtResearchItemY;
        public void resetWith(double x, double y, float partialTicks, double clickedAtResearchItemX, double clickedAtResearchItemY){
            this.x = x;
            this.y = y;
            this.partialTicks = partialTicks;
            this.clickedAtResearchItemX = clickedAtResearchItemX;
            this.clickedAtResearchItemY = clickedAtResearchItemY;
        }

        @Override
        public boolean test(IRenderableResearchItem iRenderableResearchItem) {
            return iRenderableResearchItem.onClick(x,y,partialTicks,clickedAtResearchItemX,clickedAtResearchItemY);
        }
    }
    @Override
    public boolean onClick(double x, double y, float partialTicks, double clickedAtResearchItemX, double clickedAtResearchItemY) {
        onClickReusable.resetWith(x, y, partialTicks, clickedAtResearchItemX, clickedAtResearchItemY);
        return forInnerRenderable(onClickReusable);
    }

    public boolean forInnerRenderable(Predicate<IRenderableResearchItem> action) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return false;
        }
        return forInnerRenderable(player,action);
    }
    public boolean forInnerRenderable(LivingEntity livingEntity, Predicate<IRenderableResearchItem> action) {
        for (var entry : renderSituations) {
            if (entry.a() == null){
                continue;
            }
            if (entry.a().entityPassesPredication(livingEntity)) {
                if (entry.b() != null) {
                    if (action.test(entry.b())){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public void forInnerRenderable(Consumer<IRenderableResearchItem> action) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        forInnerRenderable(player,action);
    }
    public void forInnerRenderable(LivingEntity livingEntity, Consumer<IRenderableResearchItem> action) {
        for (var entry : renderSituations) {
            if (entry.a() == null){
                continue;
            }
            if (entry.a().entityPassesPredication(livingEntity)) {
                if (entry.b() != null) {
                    action.accept(entry.b());
                }
            }
        }
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID, "all_met_condition");

    @Override
    public ResourceLocation type() {
        return TYPE;
    }
}
