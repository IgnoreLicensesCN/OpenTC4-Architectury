package thaumcraft.api.scan.node;

import lombok.AllArgsConstructor;
import org.jetbrains.annotations.NotNull;

@AllArgsConstructor
public abstract class NodeScanListener implements Comparable<NodeScanListener>{
    public final int weight;

    public abstract void onScanAuraNode(NodeScanContext ctx);

    @Override
    public int compareTo(@NotNull NodeScanListener o) {
        return Integer.compare(weight, o.weight);
    }
}
