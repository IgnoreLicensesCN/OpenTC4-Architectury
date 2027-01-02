package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.infusion;

import com.linearity.annotations.forvalue.RadianValue;
import com.linearity.opentc4.OpenTC4;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableAsChildResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.*;

import java.util.List;
import java.util.function.Supplier;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.craftingtable.AbstractCraftingTableRecipePageElement.AbstractCraftingTableRecipePageInfo.DEFAULT_OUTPUT_BACKGROUND_IMAGE;
import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.infusion.InfusionRecipePageElement.DisplayRecipe.EMPTY_COMPONENT;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public abstract class InfusionRecipePageElement implements ResearchPageRenderableElement {
    private ResearchPageRenderableElement titleRenderer = new OneLineComponentPageElement(
            Component.translatable("recipe.type.infusion")
    );
    private int outputBackgroundWidth = 32;
    private int outputBackgroundHeight = 32;
    private ResearchPageRenderableElement outputBackgroundRenderer =
            new ImageRenderableUpToDownElement(
                    getOutputBackgroundWidth(),
                    getOutputBackgroundHeight(),
                    DEFAULT_OUTPUT_BACKGROUND_IMAGE
            );
    private ItemStackElement outputStackRenderer = new ItemStackElement(true);
    private ItemStackElement centerStackRenderer = new ItemStackElement(true, 8, 0);
    private ItemStackElement inputStackRenderer =
            new ItemStackElement(true, Alignment.CENTER, Alignment.NONE, 0, 0);
    public static final ResourceLocation DEFAULT_INFUSION_INPUT_BACKGROUND_IMAGE =
            new ResourceLocation(
                    OpenTC4.MOD_ID,
                    "textures/gui/thaumonomicon/infusion_recipe_background.png"
            );
    private ResearchPageRenderableElement recipeInputPartBackgroundRenderer =
            new ImageRenderableUpToDownElement(56, 56, DEFAULT_INFUSION_INPUT_BACKGROUND_IMAGE);
    private OneLineComponentPageElement instabilityRenderer = new OneLineComponentPageElement();
    private OneLineComponentPageElement aspectRenderer =
            new OneLineComponentPageElement(2);
    private OneLineComponentPageElement additionalHintRenderer = new OneLineComponentPageElement();

    protected abstract @Nullable DisplayRecipe getDisplayRecipe();

    public static abstract class DisplayRecipe {

        public abstract List<Supplier<ItemStack>> getInputStack();

        public abstract Supplier<ItemStack> getCenterStack();

        public abstract Supplier<ItemStack> getOutputStack();

        public abstract int getInstability();

        public abstract AspectList<?> getRequiredAspects();

        public static final Component EMPTY_COMPONENT = Component.empty();

        public Component getAdditionalHint() {
            return EMPTY_COMPONENT;
        }

    }

    @Override
    public void renderCurrentElement(
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            float partialTicks,
            IRenderableAsChildResearchPage.IParentProvidedContext ctx
    ) {

        var recipe = getDisplayRecipe();
        var inStack = recipe == null ? List.<Supplier<ItemStack>>of() : recipe.getInputStack();
        var centerStack = recipe == null ? ItemStack.EMPTY : recipe.getCenterStack().get();
        var outputStack = recipe == null ? ItemStack.EMPTY : recipe.getOutputStack().get();
        var instability = recipe == null ? 0 : recipe.getInstability();
        var aspects = recipe == null ? UnmodifiableAspectList.empty() : recipe.getRequiredAspects();
        var additionalInfo = recipe == null ? EMPTY_COMPONENT : recipe.getAdditionalHint();
        var widthStored = ctx.getChildOccupiedWidth();
        getTitleRenderer().renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
        ctx.setChildOccupiedWidth(widthStored);
        var heightStored = ctx.getChildOccupiedHeight();
        {
            getOutputBackgroundRenderer().renderCurrentElement(
                    guiGraphics,
                    mouseX,
                    mouseY,
                    partialTicks,
                    ctx
            );
            ctx.setChildOccupiedWidth(widthStored);
            ctx.setChildOccupiedHeight(heightStored + getOutputBackgroundHeight() / 2F - 8);
            ItemStackElement outRenderer = getOutputStackRenderer();
            outRenderer.setItemStack(outputStack);
            outRenderer.renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
            ctx.setChildOccupiedWidth(widthStored);
            ctx.addChildOccupiedHeight(16);
        }
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);

        var heightStoredBeforeBackgroundRender = ctx.getChildOccupiedHeight();
        getRecipeInputPartBackgroundRenderer().renderCurrentElement(
                guiGraphics,
                mouseX,
                mouseY,
                partialTicks,
                ctx
        );
        var heightStoredAfterBackgroundRender = ctx.getChildOccupiedHeight();
        {
            var backgroundOccupiedHeightHalf =
                    Math.abs(heightStoredBeforeBackgroundRender - heightStoredAfterBackgroundRender) / 2.;
            ctx.setChildOccupiedHeight(heightStoredBeforeBackgroundRender + backgroundOccupiedHeightHalf);
            heightStored = ctx.getChildOccupiedHeight();
            getCenterStackRenderer().setItemStack(centerStack);
            getCenterStackRenderer().renderCurrentElement(
                    guiGraphics,
                    mouseX,
                    mouseY,
                    partialTicks,
                    ctx
            );
            ctx.setChildOccupiedWidth(0);
            ctx.setChildOccupiedHeight(heightStored);

            var inRenderer = getInputStackRenderer();
            @RadianValue double radPerItem = (Math.PI * 2 / inStack.size());
            for (int i = 0; i < inStack.size(); i += 1) {
                var currentRad = radPerItem * i - (Math.PI/2.);
                inRenderer.setItemStack(inStack.get(i).get());
                inRenderer.setOffsetX(backgroundOccupiedHeightHalf * Math.cos(currentRad) + 8);
                inRenderer.setOffsetY(backgroundOccupiedHeightHalf * Math.sin(currentRad));
                inRenderer.renderCurrentElement(guiGraphics, mouseX, mouseY, partialTicks, ctx);
                ctx.setChildOccupiedWidth(0);
                ctx.setChildOccupiedHeight(heightStored);
            }
            ctx.setChildOccupiedWidth(widthStored);
        }
        ctx.setChildOccupiedHeight(heightStoredAfterBackgroundRender + 8);
        {
            var instabilityRenderer = getInstabilityRenderer();
            int inst = Math.min(5, instability / 2);
            instabilityRenderer.setComponent(INSTABILITY_DESCRIPTIONS.getOrDefault(
                    inst,
                    INST_5_DESC
            ));
            instabilityRenderer.renderCurrentElement(
                    guiGraphics,
                    mouseX,
                    mouseY,
                    partialTicks,
                    ctx
            );
            ctx.setChildOccupiedWidth(widthStored);
        }
        {
            RenderSystem.depthMask(true);
            getAspectRenderer().setComponent(aspects.getAspectsToDisplay());
            getAspectRenderer().renderCurrentElement(
                    guiGraphics,
                    mouseX,
                    mouseY,
                    partialTicks,
                    ctx
            );
            ctx.setChildOccupiedWidth(widthStored);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask(false);
        }
        {
            getAdditionalHintRenderer().setComponent(additionalInfo);
            getAdditionalHintRenderer().renderCurrentElement(
                    guiGraphics,
                    mouseX,
                    mouseY,
                    partialTicks,
                    ctx
            );
            ctx.setChildOccupiedWidth(getRecipeInputPartBackgroundRenderer().willOccupyWidth());
        }
    }

    public static final Component INST_0_DESC = Component.translatable("tc.inst")
            .append(" ").append(Component.translatable("tc.inst.0"));
    public static final Component INST_1_DESC = Component.translatable("tc.inst")
            .append(" ").append(Component.translatable("tc.inst.1"));
    public static final Component INST_2_DESC = Component.translatable("tc.inst")
            .append(" ").append(Component.translatable("tc.inst.2"));
    public static final Component INST_3_DESC = Component.translatable("tc.inst")
            .append(" ").append(Component.translatable("tc.inst.3"));
    public static final Component INST_4_DESC = Component.translatable("tc.inst")
            .append(" ").append(Component.translatable("tc.inst.4"));
    public static final Component INST_5_DESC = Component.translatable("tc.inst")
            .append(" ").append(Component.translatable("tc.inst.5"));
    public static final Int2ObjectMap<Component> INSTABILITY_DESCRIPTIONS =
            new Int2ObjectOpenHashMap<>();

    static {
        INSTABILITY_DESCRIPTIONS.put(0, INST_0_DESC);
        INSTABILITY_DESCRIPTIONS.put(1, INST_1_DESC);
        INSTABILITY_DESCRIPTIONS.put(2, INST_2_DESC);
        INSTABILITY_DESCRIPTIONS.put(3, INST_3_DESC);
        INSTABILITY_DESCRIPTIONS.put(4, INST_4_DESC);
        INSTABILITY_DESCRIPTIONS.put(5, INST_5_DESC);
    }

    @Override
    public double willOccupyHeight() {
        return getRecipeInputPartBackgroundRenderer().willOccupyHeight()
                + getTitleRenderer().willOccupyHeight()
                + getOutputBackgroundHeight()
                + getInstabilityRenderer().willOccupyHeight()
                + getAspectRenderer().willOccupyHeight()
                ;
    }

    @Override
    public double willOccupyWidth() {
        return getRecipeInputPartBackgroundRenderer().willOccupyWidth();
    }
}
