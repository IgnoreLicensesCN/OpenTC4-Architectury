package thaumcraft.api.nodes.modifiers;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.common.lib.resourcelocations.NodeModifierResourceLocation;
import thaumcraft.common.tiles.crafted.vis.visnet.EnergizedAuraNodeBlockEntity;

public class BrightNodeModifier extends NodeModifier {
    public static final NodeModifierResourceLocation ID =
            NodeModifierResourceLocation.of(OpenTC4.MOD_ID, "bright");
    public static final BrightNodeModifier INSTANCE = new BrightNodeModifier();

    protected BrightNodeModifier(
            NodeModifierResourceLocation name
    ) {
        super(name);
    }

    private BrightNodeModifier() {
        this(ID);
    }

    @Override
    public int getAttackAnotherNodePeriod(INodeBlockEntity thisNode) {
        return 1;
    }

    @Override
    public void onPeriodicReduceSize(INodeBlockEntity thisNode) {
        var level = thisNode.getLevel();
        if (level != null) {
            if (level.getRandom().nextInt(5) == 0) {
                thisNode.setNodeModifier(NodeModifiers.EMPTY);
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
                (int) (centiVisAmount * 1.2)
        );
    }

    @Override
    public int getRegenValue(INodeBlockEntity node) {
        return super.getRegenValue(node) * 2 / 3;
    }

    @Override
    public float getAttackBiggerNodeChanceModifier() {
        return super.getAttackBiggerNodeChanceModifier() * 1.5F;
    }
}
