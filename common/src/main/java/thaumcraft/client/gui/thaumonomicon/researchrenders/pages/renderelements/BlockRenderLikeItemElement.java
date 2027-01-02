package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.NonNullParsedValue;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.PositiveValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage.renderBlockState;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage.renderItemStackTooltip;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class BlockRenderLikeItemElement implements ResearchPageRenderableElement{
    @PositiveValue
    private float scale = 1;
    @NonNullParsedValue
    private Alignment alignmentX = Alignment.CENTER;
    @NonNullParsedValue
    private Alignment alignmentY = Alignment.NONE;
    @PositiveValue
    private double hoverRange = 8;

    public BlockRenderLikeItemElement(List<BlockState> blockStates) {
        this.blockStates = blockStates;
    }

    @Setter
    @NonNullParsedValue
    private List<BlockState> blockStates = List.of(Blocks.AIR.defaultBlockState());
    private boolean enableTooltip = false;
    @Setter
    private double offsetX = 8;
    @Setter
    private double offsetY = 8;

    public BlockRenderLikeItemElement(BlockState blockState) {
        this.blockStates = List.of(blockState);
    }

    public BlockRenderLikeItemElement(
            List<BlockState> blockStates,
            Alignment alignmentX,
            Alignment alignmentY,
            boolean enableTooltip
    ) {
        this.alignmentX = alignmentX;
        this.alignmentY = alignmentY;
        this.blockStates = blockStates;
        this.enableTooltip = enableTooltip;
    }

    public BlockRenderLikeItemElement(
            float scale,
            Alignment alignmentX,
            Alignment alignmentY,
            double hoverRange,
            BlockState blockState,
            boolean enableTooltip
    ) {
        this.scale = scale;
        this.alignmentX = alignmentX;
        this.alignmentY = alignmentY;
        this.hoverRange = hoverRange;
        this.blockStates = List.of(blockState);
        this.enableTooltip = enableTooltip;
    }

    public BlockRenderLikeItemElement(Alignment alignmentX, Alignment alignmentY) {
        this.alignmentX = alignmentX;
        this.alignmentY = alignmentY;
    }


    public BlockRenderLikeItemElement(boolean enableTooltip) {
        this.enableTooltip = enableTooltip;
    }

    public BlockRenderLikeItemElement(boolean enableTooltip, Alignment alignmentX, Alignment alignmentY) {
        this.alignmentX = alignmentX;
        this.alignmentY = alignmentY;
        this.enableTooltip = enableTooltip;
    }

    public BlockRenderLikeItemElement(boolean enableTooltip, int offsetX, int offsetY) {
        this.enableTooltip = enableTooltip;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
    }

    public BlockRenderLikeItemElement(
            boolean enableTooltip,
            Alignment alignmentX,
            Alignment alignmentY,
            int offsetX,
            int offsetY
    ) {
        this.enableTooltip = enableTooltip;
        this.alignmentX = alignmentX;
        this.alignmentY = alignmentY;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
    }

    private static final Map<Item,ItemStack> ITEMSTACK_FOR_TOOLTIP = new ConcurrentHashMap<>();
    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
        var width = willOccupyWidth();
        var height = willOccupyHeight();
        var renderAtX = ctx.getXForAlignment(width, getAlignmentX()) + getOffsetX()*getScale();
        var renderAtY = ctx.getYForAlignment(height, getAlignmentY()) + getOffsetY()*getScale();
        BlockState blockStateCurrent = getBlockStateCurrent();
        if (blockStateCurrent != null) {
            renderBlockState(guiGraphics, blockStateCurrent, renderAtX, renderAtY, getScale());
            if (isEnableTooltip()) {
                var item = blockStateCurrent.getBlock().asItem();

                var stack = ITEMSTACK_FOR_TOOLTIP.get(item);
                if (stack == null) {
                    if (item != Items.AIR) {
                        stack = item.getDefaultInstance();
                    } else {
                        stack = Items.BARRIER.getDefaultInstance();
                        stack.setHoverName(blockStateCurrent.getBlock().getName());
                    }
                    ITEMSTACK_FOR_TOOLTIP.put(item, stack);
                }
                if (!stack.isEmpty()) {
                    renderItemStackTooltip(
                            guiGraphics,
                            stack,
                            mouseX, mouseY,
                            getHoverRange(),
                            renderAtX, renderAtY
                    );
                }
            }
        }
        ctx.addChildOccupiedWidth(width);
        ctx.addChildOccupiedHeight(height);
    }

    private BlockState getBlockStateCurrent() {
        return pickByTime(getBlockStates());
    }

    @Override
    public double willOccupyWidth() {
        return 16*getScale();
    }

    @Override
    public double willOccupyHeight() {
        return 16*getScale();
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"block_like_item_renderable");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
