package thaumcraft.api.scan.node;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.api.nodes.NodeInfo;
import thaumcraft.api.scan.ScanThingsResult;

import java.util.List;

public class NodeScanManager {
    public static final ListenerManager<NodeScanListener> NODE_SCAN_LISTENERS = new ListenerManager<>();
    static {
        for (var e:NodeScanListeners.values()) {
            NODE_SCAN_LISTENERS.registerListener(e.listener);
        }
    }

    public static List<ScanThingsResult> onScanAuraNode(LivingEntity living, NodeInfo nodeInfo){
        var ctx = new NodeScanContext(living, nodeInfo);
        try {
            for (var listener:NODE_SCAN_LISTENERS.getListeners()) {
                listener.onScanAuraNode(ctx);
            }
        }catch (Exception e){
            OpenTC4.LOGGER.error("Error while trying to scan entity for {} {} {}", living, ctx, e);
        }
        return ctx.scanThingsResultList;
    }
}
