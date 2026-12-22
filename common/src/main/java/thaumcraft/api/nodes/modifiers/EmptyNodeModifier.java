package thaumcraft.api.nodes.modifiers;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.common.lib.resourcelocations.NodeModifierResourceLocation;

public class EmptyNodeModifier extends NodeModifier{
    public static final EmptyNodeModifier INSTANCE = new EmptyNodeModifier();
    public static final NodeModifierResourceLocation ID = NodeModifierResourceLocation.of(OpenTC4.MOD_ID, "empty");

    protected EmptyNodeModifier(
            NodeModifierResourceLocation name
    ) {
        super(name);
    }

    private EmptyNodeModifier() {
        this(ID);
    }
    @Override
    public void onPeriodicReduceSize(INodeBlockEntity thisNode) {
        var level = thisNode.getLevel();
        if (level != null) {
            if (level.getRandom().nextInt(5) == 0) {
                thisNode.setNodeModifier(NodeModifiers.PALE);
            }
        }
    }

    @Override
    public int getRegenValue(INodeBlockEntity node) {
        return 600;
    }

}
