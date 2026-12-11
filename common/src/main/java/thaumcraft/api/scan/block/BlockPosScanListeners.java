package thaumcraft.api.scan.block;

import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import thaumcraft.api.listeners.aspects.block.basic.BlockBasicAspectGetterManager;
import thaumcraft.api.nodes.INodeInfoProviderBlockEntity;
import thaumcraft.api.research.ResearchAndScannedInfo;
import thaumcraft.api.scan.ScanManager;
import thaumcraft.api.scan.itemstack.ItemStackScanListeners;

import static thaumcraft.api.scan.ThaumcraftScannedTypes.BLOCK;

public enum BlockPosScanListeners {
    BLOCK_ITEM_SCAN(
            new BlockPosScanListener(0) {
                @Override
                public void onBlockScan(BlockPosScanContext context) {
                    blockItemScan(context);
                }
            }
    ),
    NODE_SCAN(new BlockPosScanListener(100) {
        @Override
        public void onBlockScan(BlockPosScanContext context) {
            nodeScan(context);
        }
    }),
    BLOCK_STATE_SCAN(new BlockPosScanListener(200) {
        @Override
        public void onBlockScan(BlockPosScanContext context) {
            blockStateScan(context);
        }
    })
    ;

    public static void nodeScan(BlockPosScanContext context) {
        var level = context.livingScanning.level();
        if (LevelBlockEntityAccessing.getExistingBlockEntity(level, context.pos) instanceof INodeInfoProviderBlockEntity nodeInfoProvider){
            if (ScanManager.NodeScanManager.onScanVisNode(context.livingScanning,nodeInfoProvider.getNodeInfo())){
                context.shouldBreak = true;
            }
        }
    }

    public static void blockItemScan(BlockPosScanContext context) {
        var item = context.bState.getBlock().asItem();
        if (item != Items.AIR) {
            if (ItemStackScanListeners.scanItemCommon(context.livingScanning,item)){
                context.shouldBreak = true;
            }
        }
    }

    public static void blockStateScan(BlockPosScanContext context) {
        if (context.bState != null && !context.bState.isAir()){
            if (scanBlockStateCommon(context.livingScanning,context.bState)){
                context.shouldBreak = true;
            }
        }
    }
    public static boolean scanBlockStateCommon(LivingEntity living, BlockState state) {
        var info = ResearchAndScannedInfo.getFromLiving(living);
        if (info == null) return false;
        var blockID = state.getBlock().arch$registryName();
        if (blockID == null) {
            return false;//oh wtf is it going on--not registered?I may have to log this
        }
        if (info.hasScannedForType(BLOCK,blockID)) {
            return false;
        }
        var basicAspects = BlockBasicAspectGetterManager.getAspectsForBlock(state);
        if (ScanManager.CommonScanManager.onMeetAspectsToScan(living, basicAspects)){
            info.addScannedForTypeAndTrySyncToPlayer(living,BLOCK,blockID);
            return true;
        }
        return false;
    }
    public final BlockPosScanListener listener;
    BlockPosScanListeners(BlockPosScanListener listener){
        this.listener = listener;
    }
}
