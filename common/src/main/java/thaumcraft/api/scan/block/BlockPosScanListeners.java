package thaumcraft.api.scan.block;

import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import thaumcraft.api.listeners.aspects.block.basic.BlockBasicAspectGetterManager;
import thaumcraft.api.listeners.aspects.fluid.basic.FluidBasicAspectGetterManager;
import thaumcraft.api.nodes.INodeInfoProviderBlockEntity;
import thaumcraft.api.scan.ScanManager;
import thaumcraft.api.scan.ScanThingsResult;
import thaumcraft.common.blocks.ThaumcraftBlocks;

import java.util.List;

import static thaumcraft.api.scan.ThaumcraftScannedTypes.BLOCK;
import static thaumcraft.api.scan.ThaumcraftScannedTypes.FLUID;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.REFLECTS_SELF;

public enum BlockPosScanListeners {
//    BLOCK_ITEM_SCAN(
//            new BlockPosScanListener(0) {
//                @Override
//                public void onBlockScan(BlockPosScanContext context) {
//                    blockItemScan(context);
//                }
//            }
//    ),
    BLOCK_STATE_SCAN(new BlockPosScanListener(100) {
        @Override
        public void onBlockScan(BlockPosScanContext context) {
            blockStateScan(context);
        }
    }),
    NODE_SCAN(new BlockPosScanListener(200) {
        @Override
        public void onBlockScan(BlockPosScanContext context) {
            nodeScan(context);
        }
    }),
    FLUID_SCAN(new BlockPosScanListener(300) {
        @Override
        public void onBlockScan(BlockPosScanContext context) {
            fluidScan(context);
        }
    }),
    MIRROR_SCAN(new  BlockPosScanListener(400) {
        @Override
        public void onBlockScan(BlockPosScanContext context) {
            mirrorScan(context);
        }
    })
    ;

    public static void mirrorScan(BlockPosScanContext context) {
        var state = context.bState;
        if (state.is(ThaumcraftBlocks.Tags.REFLECTS_SELF) && state.getBlock().asItem() != Items.AIR && !state.getBlock().asItem().getDefaultInstance().is(REFLECTS_SELF)) {
            context.scanThingsResults.addAll(ScanManager.onScanEntity(context.livingScanning,context.livingScanning,false));
        }
    }

    public static void nodeScan(BlockPosScanContext context) {
        var level = context.livingScanning.level();
        if (LevelBlockEntityAccessing.getExistingBlockEntity(
                level,
                context.pos
        ) instanceof INodeInfoProviderBlockEntity nodeInfoProvider) {
            context.scanThingsResults.addAll(ScanManager.onScanAuraNode(
                    context.livingScanning,
                    nodeInfoProvider.getNodeInfo()
            ));
        }
    }

    public static void blockItemScan(BlockPosScanContext context) {
        var item = context.bState.getBlock().asItem();
        if (item != Items.AIR) {
            context.scanThingsResults.addAll(ScanManager.onScanItemStack(
                    context.livingScanning,
                    item.getDefaultInstance()
            ));
        }
    }

    public static void blockStateScan(BlockPosScanContext context) {
        BlockState blockState = context.bState;
        if (blockState != null && !blockState.isAir()) {
            var aspects = BlockBasicAspectGetterManager.getAspectsForBlock(blockState);
            if (!aspects.isEmpty()) {
                var blockID = blockState.getBlock().arch$registryName();
                context.scanThingsResults.add(
                        new ScanThingsResult(
                                BLOCK,
                                blockID,
                                aspects,
                                List.of(blockState.getBlock().getName())
                        )
                );
            }else {
                blockItemScan(context);
            }
        }
    }

    public static void fluidScan(BlockPosScanContext context) {

        BlockState blockState = context.bState;
        if (blockState != null && !blockState.isAir()) {
            var fluidState = blockState.getFluidState();
            if (!fluidState.isEmpty()) {
                var fluidType = fluidState.getType();
                var id = fluidType.arch$registryName();
                assert id != null;
                context.scanThingsResults.add(
                        new ScanThingsResult(
                                FLUID,
                                id,
                                FluidBasicAspectGetterManager.getAspectsForFluid(fluidState),
                                List.of(Component.translatable("fluid_type.minecraft." + id.getNamespace() + "." + id.getPath()))
                        )
                );
            }
        }
    }

    public final BlockPosScanListener listener;

    BlockPosScanListeners(BlockPosScanListener listener) {
        this.listener = listener;
    }
}
