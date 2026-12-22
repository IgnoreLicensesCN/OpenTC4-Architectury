package thaumcraft.api.nodes.modifiers;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.common.lib.resourcelocations.NodeModifierResourceLocation;
import thaumcraft.common.tiles.crafted.vis.visnet.EnergizedAuraNodeBlockEntity;

public class PaleNodeModifier extends NodeModifier{
    public static final NodeModifierResourceLocation ID = NodeModifierResourceLocation.of(OpenTC4.MOD_ID, "pale");
    public static final PaleNodeModifier INSTANCE = new PaleNodeModifier();

    protected PaleNodeModifier(
            NodeModifierResourceLocation name
    ) {
        super(name);
    }

    private PaleNodeModifier() {
        this(ID);
    }
    @Override
    public void onAttackAnotherNode(
            INodeBlockEntity thisNode,
            INodeBlockEntity beingAttacked,
            Aspect stoleAspect
    ) {
        var level = thisNode.getLevel();
        if (level == null) {
            level = beingAttacked.getLevel();
        }
        if (level != null && !level.isClientSide) {
            if (level.random.nextInt(100) == 0) {
                thisNode.setNodeModifier(NodeModifiers.EMPTY);
                thisNode.setRegenerationTickPeriod(-1);//feature:attack another node to remove "pale"(chance:1/100)
            }
        }
        super.onAttackAnotherNode(thisNode, beingAttacked, stoleAspect);
    }

    @Override
    public int getAttackAnotherNodePeriod(INodeBlockEntity thisNode) {
        return 3;
    }

    @Override
    public boolean allowToAttackAnotherNode(INodeBlockEntity thisNode) {
        var level = thisNode.getLevel();
        if (level != null) {
            return !level.random.nextBoolean();
        }
        return true;
    }

    @Override
    public void onPeriodicReduceSize(INodeBlockEntity thisNode) {
        var level = thisNode.getLevel();
        if (level != null) {
            if (level.getRandom().nextInt(25) == 0) {
                thisNode.setNodeModifier(NodeModifiers.FADING);
            }
        }
    }

    @Override
    public int onSetupEnergizedNodeAspectAmount(
            EnergizedAuraNodeBlockEntity node,
            Aspect aspect,
            int centiVisAmount
    ) {
        return super.onSetupEnergizedNodeAspectAmount(
                node,
                aspect,
                (int) (centiVisAmount * 0.8)
        );
    }

    @Override
    public int getRegenValue(INodeBlockEntity node) {
        return super.getRegenValue(node)*3/2;
    }
}
