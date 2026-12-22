package thaumcraft.api.nodes.types;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.common.lib.resourcelocations.NodeTypeResourceLocation;

public class NormalNodeType extends NodeType {
    public static final NormalNodeType INSTANCE = new NormalNodeType();
    public static final NodeTypeResourceLocation ID =
            NodeTypeResourceLocation.of(OpenTC4.MOD_ID, "normal");

    private NormalNodeType() {
        this(ID);
    }

    protected NormalNodeType(NodeTypeResourceLocation id) {
        super(id);
    }

    @Override
    public boolean nodeTypeTick(INodeBlockEntity thisNode) {
        return super.nodeTypeTick(thisNode);
    }
}
