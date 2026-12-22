package thaumcraft.api.nodes.modifiers;

import com.linearity.opentc4.OpenTC4;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.common.lib.resourcelocations.NodeModifierResourceLocation;
import thaumcraft.common.tiles.crafted.vis.visnet.EnergizedAuraNodeBlockEntity;

public class FadingNodeModifier extends NodeModifier {
    public static final FadingNodeModifier INSTANCE = new FadingNodeModifier();
    public static final NodeModifierResourceLocation ID =
            NodeModifierResourceLocation.of(OpenTC4.MOD_ID, "fading");

    protected FadingNodeModifier(
            NodeModifierResourceLocation name
    ) {
        super(name);
    }

    private FadingNodeModifier() {
        this(ID);
    }

    @Override
    public int getRegenValue(INodeBlockEntity node) {
        return 0;
    }

    @Override
    public boolean allowToAttackAnotherNode(INodeBlockEntity thisNode) {
        return false;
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
                (int) (centiVisAmount * 0.5)
        );
    }

}
