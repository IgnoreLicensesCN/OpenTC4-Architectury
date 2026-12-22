package thaumcraft.api.nodes.modifiers;

import com.linearity.opentc4.utils.vanilla1710.MathHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.common.lib.resourcelocations.NodeModifierResourceLocation;
import thaumcraft.common.tiles.crafted.vis.visnet.EnergizedAuraNodeBlockEntity;

import java.util.*;


public abstract class NodeModifier {

    private static final Map<NodeModifierResourceLocation, NodeModifier> BY_ID = new HashMap<>();
    public static final Map<NodeModifierResourceLocation, NodeModifier> BY_ID_VIEW = Collections.unmodifiableMap(BY_ID);
    private static final List<NodeModifier> VALUES = new ArrayList<>();
    public static final List<NodeModifier> VALUES_VIEW = Collections.unmodifiableList(VALUES);

    private final NodeModifierResourceLocation id;

    public NodeModifier(
            NodeModifierResourceLocation name
    ) {
        this.id = name;
        register(this);
    }


    private static void register(NodeModifier modifier) {
        BY_ID.put(modifier.id, modifier);
        VALUES.add(modifier);
    }

    public static List<NodeModifier> values() {
        return Collections.unmodifiableList(VALUES);
    }

    public static NodeModifier valueOf(NodeModifierResourceLocation name) {
        NodeModifier modifier = BY_ID.get(name);
        if (modifier == null) {
            throw new IllegalArgumentException("No enum constant NodeModifier." + name);
        }
        return modifier;
    }

    public static NodeModifier valueOrEmpty(NodeModifierResourceLocation name) {
        return BY_ID.getOrDefault(name, NodeModifiers.EMPTY);
    }

    public NodeModifierResourceLocation id() {
        return id;
    }

    private Component nodeModifierName = null;

    protected Component initNodeModifierName() {
        return Component.translatable("node.modifier." + this.id().getNamespace() + "." + this.id().getPath()).withStyle(
                ChatFormatting.GOLD);
    }

    public final Component getNodeModifierName() {
        if (nodeModifierName == null) {
            nodeModifierName = initNodeModifierName();
        }
        return nodeModifierName;
    }

    @Override
    public String toString() {
        return id.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof NodeModifier mod)) return false;
        return Objects.equals(id, mod.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public abstract int getRegenValue(INodeBlockEntity node);

    //when doing a node attack:
    // if another node has aspectAmount more than this node's aspect capacity(for same aspect)
    // we will have a chance of 1/(1 + (int) ((double) aspectCapacityAmountOfThis / attackBiggerNodeChangeModifier))
    // to attack that 'bigger' node
    // this value will pick Math.max(NodeModifier's[default:1],NodeType's[default:1]) for a node
    public float getAttackBiggerNodeChangeModifier(){
        return 1;
    };

    public void onAttackAnotherNode(
            INodeBlockEntity thisNode,
            INodeBlockEntity beingAttacked,
            Aspect stoleAspect
    ) {

        var level = thisNode.getLevel();
        if (level == null) {
            level = beingAttacked.getLevel();
        }
        if (level == null) {
            return;
        }
        if (level.random.nextInt(3) == 0) {
            beingAttacked.setNodeVisBase(
                    stoleAspect,
                    (short) (beingAttacked.getNodeVisBase(stoleAspect) - 1)
            );
        }
    }

    public boolean allowToAttackAnotherNode(INodeBlockEntity thisNode) {
        return true;
    }


    public int getAttackAnotherNodePeriod(INodeBlockEntity thisNode) {
        return 2;
    }

    public void onPeriodicReduceSize(INodeBlockEntity thisNode) {

    }

    public int onSetupEnergizedNodeAspectAmount(
            EnergizedAuraNodeBlockEntity node,
            Aspect aspect,
            int centiVisAmount
    ) {
        return MathHelper.floor_double(MathHelper.sqrt_double(centiVisAmount));
    }
}