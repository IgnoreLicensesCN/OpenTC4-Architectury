package thaumcraft.client.renderers;

import dev.architectury.registry.client.rendering.BlockEntityRendererRegistry;
import thaumcraft.client.gui.thaumonomicon.researchrenders.RenderableResearchItem;
import thaumcraft.client.gui.thaumonomicon.researchrenders.icontype.RenderableResearchIcon;
import thaumcraft.client.renderers.block.EldritchVoidRenderer;
import thaumcraft.client.renderers.block.HungryChestRenderer;
import thaumcraft.client.renderers.block.InfusionMatrixRenderer;
import thaumcraft.client.renderers.block.SimplePedestalItemRenderer;
import thaumcraft.client.renderers.hud.CentiVisContainerItemHudRender;
import thaumcraft.client.renderers.item.itembe.HungryChestItemRenderer;
import thaumcraft.client.renderers.item.itembe.InfusionMatrixItemRenderer;
import thaumcraft.common.items.ThaumcraftItemInstances;
import thaumcraft.common.tiles.ThaumcraftBlockEntities;

import java.util.concurrent.atomic.AtomicLong;

import static thaumcraft.client.renderers.item.itembe.BlockEntityProviderWithoutLevelProviderByItemContext.RENDERABLE_BE_PROVIDERS_FOR_ITEMS;
import static thaumcraft.client.renderers.material.BlockEntityMaterialInject.BLOCK_ENTITIES_TO_MATERIALS;
import static thaumcraft.client.renderers.material.BlockEntityMaterialInject.HUNGRY_CHEST_MATERIAL;

public class ThaumcraftRenderers {
    public static final AtomicLong LAST_RELOAD_MODEL_TIMESTAMP = new AtomicLong(0);

    public static void init(){
        initBlocks();
        initItems();
        CentiVisContainerItemHudRender.init();
        RenderableResearchItem.init();
    }
    public static void initBlocks(){
        BlockEntityRendererRegistry.register(
                ThaumcraftBlockEntities.BlockEntityTypeInstances.HUNGRY_CHEST(),
                HungryChestRenderer::new
        );
        BLOCK_ENTITIES_TO_MATERIALS.put(
                ThaumcraftBlockEntities.BlockEntityTypeInstances.HUNGRY_CHEST(),
                HUNGRY_CHEST_MATERIAL
        );
        BlockEntityRendererRegistry.register(
                ThaumcraftBlockEntities.BlockEntityTypeInstances.ELDRITCH_VOID(),
                EldritchVoidRenderer::new
        );
        BlockEntityRendererRegistry.register(
                ThaumcraftBlockEntities.BlockEntityTypeInstances.ARCANE_PEDESTAL(),
                SimplePedestalItemRenderer::new
        );
        BlockEntityRendererRegistry.register(
                ThaumcraftBlockEntities.BlockEntityTypeInstances.WAND_RECHARGE_PEDESTAL(),
                SimplePedestalItemRenderer::new
        );
        BlockEntityRendererRegistry.register(
                ThaumcraftBlockEntities.BlockEntityTypeInstances.INFUSION_MATRIX(),
                InfusionMatrixRenderer::new
        );
    }
    public static void initItems(){
        RENDERABLE_BE_PROVIDERS_FOR_ITEMS.put(ThaumcraftItemInstances.HUNGRY_CHEST(),HungryChestItemRenderer.INSTANCE);
        RENDERABLE_BE_PROVIDERS_FOR_ITEMS.put(ThaumcraftItemInstances.INFUSION_MATRIX(), InfusionMatrixItemRenderer.INSTANCE);
    }
}
