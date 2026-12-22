package thaumcraft.api.scan.node;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.api.nodes.NodeInfo;
import thaumcraft.api.scan.ScanThingsResult;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
public class NodeScanContext {
    public final List<ScanThingsResult> scanThingsResultList = new ArrayList<>();
    public final LivingEntity livingScanning;
    public final NodeInfo nodeInfo;


    @Override
    public String toString() {
        return "NodeScanContext{" +
                "scanThingsResultList=" + scanThingsResultList +
                ", livingScanning=" + livingScanning +
                ", nodeInfo=" + nodeInfo +
                '}';
    }
}
