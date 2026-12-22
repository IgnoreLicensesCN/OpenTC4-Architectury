package thaumcraft.api.nodes.types;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.common.lib.resourcelocations.NodeTypeResourceLocation;

public class NodeTypes {
    public static final NodeType NORMAL = NormalNodeType.INSTANCE;
    public static final NodeType UNSTABLE = UnstableNodeType.INSTANCE;
    public static final NodeType DARK = DarkNodeType.INSTANCE;
    public static final NodeType TAINTED = TaintedNodeType.INSTANCE;
    public static final NodeType HUNGRY = HungryNodeType.INSTANCE;
    public static final NodeType PURE =
            new NodeType(NodeTypeResourceLocation.of(OpenTC4.MOD_ID, "pure"));
    public static final NodeType EMPTY = EmptyNodeType.INSTANCE;
}
