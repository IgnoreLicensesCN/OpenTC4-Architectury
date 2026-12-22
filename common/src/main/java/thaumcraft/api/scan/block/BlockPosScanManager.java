package thaumcraft.api.scan.block;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.api.research.ResearchAndScannedInfo;
import thaumcraft.api.scan.ScanThingsResult;

import java.util.List;

public class BlockPosScanManager {
    public static final ListenerManager<BlockPosScanListener> BLOCK_POS_SCAN_LISTENERS = new ListenerManager<>();
    static {
        for (var listenerEnum: BlockPosScanListeners.values()){
            BLOCK_POS_SCAN_LISTENERS.registerListener(listenerEnum.listener);
        }
    }

    public static List<ScanThingsResult> onScanBlockPos(LivingEntity living, BlockPos pos) {
        var context = new BlockPosScanContext(living,living.level().getBlockState(pos),pos);
        try {
            for (var listener: BLOCK_POS_SCAN_LISTENERS.getListeners()){
                listener.onBlockScan(context);
            }
        }catch (Exception e){
            OpenTC4.LOGGER.error("Error while trying to scan blockPos for living {} {} {}", living.getUUID(), living.position(), living.getName(), e);
        }
        return context.scanThingsResults;
    }
}
