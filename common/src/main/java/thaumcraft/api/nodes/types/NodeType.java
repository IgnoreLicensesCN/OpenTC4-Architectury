package thaumcraft.api.nodes.types;


import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.common.lib.resourcelocations.NodeTypeResourceLocation;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomeTags;
import thaumcraft.common.tiles.crafted.vis.visnet.EnergizedAuraNodeBlockEntity;

import java.util.*;

public class NodeType {
    private static final Map<NodeTypeResourceLocation, NodeType> BY_ID = new HashMap<>();
    public static final Map<NodeTypeResourceLocation, NodeType> BY_ID_VIEW =
            Collections.unmodifiableMap(BY_ID);
    private static final List<NodeType> VALUES = new ArrayList<>();
    public static final List<NodeType> VALUES_VIEW = Collections.unmodifiableList(VALUES);

    private final NodeTypeResourceLocation id;

    public NodeType(NodeTypeResourceLocation id) {
        Objects.requireNonNull(id, "id cannot be null");
        this.id = id;
        registerNodeType(this,id);
    }

    private void registerNodeType(NodeType type,NodeTypeResourceLocation id) {
        if (BY_ID.containsKey(id)) {
            throw new RuntimeException("Node type " + id + " is already registered");
        }
        BY_ID.put(id, type);
        VALUES.add(type);
    }

    public static List<NodeType> values() {
        return Collections.unmodifiableList(VALUES);
    }

    public static NodeType valueOf(NodeTypeResourceLocation name) {
        NodeType type = BY_ID.get(name);
        if (type == null) {
            throw new IllegalArgumentException("No enum constant NodeType." + name);
        }
        return type;
    }

    public static NodeType valueOrEmpty(NodeTypeResourceLocation name) {
        return BY_ID.getOrDefault(name, NodeTypes.EMPTY);
    }

    /**
     * 返回名称
     */
    public NodeTypeResourceLocation id() {
        return id;
    }

    @Override
    public String toString() {
        return id.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof NodeType type)) return false;
        return Objects.equals(id, type.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    //when doing a node attack:
    // if another node has aspectAmount more than this node's aspect capacity(for same aspect)
    // we will have a chance of 1/(1 + (int) ((double) aspectCapacityAmountOfThis / attackBiggerNodeChanceModifier))
    // to attack that 'bigger' node
    // this value will pick Math.max(NodeModifier's[default:1],NodeType's[default:1]) for a node
    public float getAttackBiggerNodeChanceModifier() {
        return 1;
    }

    public boolean allowToAttackAnotherNode(INodeBlockEntity thisNode) {
        return true;
    }

    public int getAttackAnotherNodePeriod(INodeBlockEntity thisNode) {
        return 2;
    }

    public boolean nodeTypeTick(INodeBlockEntity thisNode) {
        var level = thisNode.getLevel();
        if (!(level instanceof ServerLevel serverLevel)) return false;
        var pos = thisNode.getBlockPos();
        var biome = serverLevel.getBiome(pos);
        if (biome.is(ThaumcraftBiomeTags.TAINTED) && serverLevel.random.nextInt(500) == 0) {
            thisNode.setNodeType(NodeTypes.TAINTED);
            thisNode.nodeChange();
            return true;
        }
        return false;
    }

    public void nodeTypeTickEnergized(EnergizedAuraNodeBlockEntity node) {
        var centiVisBase = node.getCentiVisBase();
        var auraBase = node.getAuraBase();
        if (centiVisBase.isEmpty() && !auraBase.isEmpty()) {
            node.setupNode();
        }
        node.setCentiVisBase(node.getCentiVisBase());
    }

    public AspectList<Aspect> getScanAdditionalAspects() {
        return UnmodifiableAspectList.EMPTY;
    }

    public int onSetupEnergizedNodeAspectAmount(
            EnergizedAuraNodeBlockEntity node,
            Aspect aspect,
            int centiVisAmount
    ) {
        return centiVisAmount;
    }

    private Component nodeTypeName = null;

    protected Component initNodeTypeName() {
        return Component.translatable("node.type." + this.id().getNamespace() + "." + this.id().getPath()).withStyle(
                ChatFormatting.GOLD);
    }

    public final Component getNodeTypeName() {
        if (nodeTypeName == null) {
            nodeTypeName = initNodeTypeName();
        }
        return nodeTypeName;
    }
}