package thaumcraft.api.nodes.types;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.common.lib.resourcelocations.NodeTypeResourceLocation;

public class EmptyNodeType extends NodeType {
    public static final NodeTypeResourceLocation
            ID = NodeTypeResourceLocation.of(OpenTC4.MOD_ID, "empty");
    public static final EmptyNodeType INSTANCE = new EmptyNodeType();

    private EmptyNodeType() {
        this(ID);
    }

    protected EmptyNodeType(NodeTypeResourceLocation id) {
        super(id);
    }
}
