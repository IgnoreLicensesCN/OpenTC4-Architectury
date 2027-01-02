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
import net.minecraft.world.item.ItemStack;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage.renderItemStack;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage.renderItemStackTooltip;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ItemStackElement implements ResearchPageRenderableElement{
    @PositiveValue
    private float scale = 1;
    @NonNullParsedValue
    private Alignment alignmentX = Alignment.CENTER;
    @NonNullParsedValue
    private Alignment alignmentY = Alignment.NONE;
    @PositiveValue
    private double hoverRange = 8;
    @Setter
    @NonNullParsedValue
    private ItemStack itemStack = ItemStack.EMPTY;
    private boolean enableTooltip = false;
    @Setter
    private double offsetX = 8;
    @Setter
    private double offsetY = 8;

    public ItemStackElement(
            float scale,
            Alignment alignmentX,
            Alignment alignmentY,
            double hoverRange,
            ItemStack itemStack,
            boolean enableTooltip
    ) {
        this.scale = scale;
        this.alignmentX = alignmentX;
        this.alignmentY = alignmentY;
        this.hoverRange = hoverRange;
        this.itemStack = itemStack;
        this.enableTooltip = enableTooltip;
    }

    public ItemStackElement(Alignment alignmentX, Alignment alignmentY) {
        this.alignmentX = alignmentX;
        this.alignmentY = alignmentY;
    }


    public ItemStackElement(boolean enableTooltip) {
        this.enableTooltip = enableTooltip;
    }

    public ItemStackElement(ItemStack itemStack) {
        this.itemStack = itemStack;
    }

    public ItemStackElement(
            ItemStack itemStack,
            Alignment alignmentY,
            Alignment alignmentX,
            boolean enableTooltip
    ) {
        this.itemStack = itemStack;
        this.alignmentY = alignmentY;
        this.alignmentX = alignmentX;
        this.enableTooltip = enableTooltip;
    }

    public ItemStackElement(boolean enableTooltip, Alignment alignmentX, Alignment alignmentY) {
        this.alignmentX = alignmentX;
        this.alignmentY = alignmentY;
        this.enableTooltip = enableTooltip;
    }

    public ItemStackElement(boolean enableTooltip, int offsetX, int offsetY) {
        this.enableTooltip = enableTooltip;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
    }

    public ItemStackElement(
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

    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {
        ItemStack stack = getItemStack();
        if (stack.isEmpty()) {
            return;
        }
        var width = willOccupyWidth();
        var height = willOccupyHeight();
        var renderAtX = ctx.getXForAlignment(width, getAlignmentX()) + getOffsetX()*getScale();
        var renderAtY = ctx.getYForAlignment(height, getAlignmentY()) + getOffsetY()*getScale();
        renderItemStack(guiGraphics, stack,renderAtX,renderAtY,getScale());
        if (isEnableTooltip()){
            renderItemStackTooltip(
                    guiGraphics,
                    stack,
                    mouseX,mouseY,
                    getHoverRange(),
                    renderAtX,renderAtY
            );
        }
        ctx.addChildOccupiedWidth(width);
        ctx.addChildOccupiedHeight(height);
    }

    @Override
    public double willOccupyWidth() {
        return 16*getScale();
    }

    @Override
    public double willOccupyHeight() {
        return 16*getScale();
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"itemstack_renderable");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
