package thaumcraft.api.nodes;

import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.nodes.modifiers.NodeModifier;
import thaumcraft.api.nodes.modifiers.NodeModifiers;
import thaumcraft.api.nodes.types.NodeType;
import thaumcraft.api.nodes.types.NodeTypes;

public class NodeInfo {
    public static final ResourceLocation EMPTY_ID = new ResourceLocation("a_b","c_d");
    public static final NodeInfo EMPTY = new NodeInfo(EMPTY_ID, NodeTypes.EMPTY,
            NodeModifiers.EMPTY,UnmodifiableAspectList.EMPTY,UnmodifiableAspectList.EMPTY);
    public @NotNull ResourceLocation nodeId;
    public @NotNull NodeType nodeType;
    public @NotNull NodeModifier nodeModifier;
    public @NotNull AspectList<Aspect> nodeAspects;
    public @NotNull AspectList<Aspect> nodeAspectsBase;
    public NodeInfo(
            @NotNull ResourceLocation nodeId,
            @NotNull NodeType nodeType,
            @NotNull NodeModifier nodeModifier,
            @NotNull AspectList<Aspect> nodeAspects,
            @NotNull AspectList<Aspect> nodeAspectsBase
    ) {
        this.nodeId = nodeId;
        this.nodeType = nodeType;
        this.nodeModifier = nodeModifier;
        this.nodeAspects = nodeAspects;
        this.nodeAspectsBase = nodeAspectsBase;
    }

    @Override
    public String toString() {
        return "NodeInfo{" +
                "nodeId=" + nodeId +
                ", nodeType=" + nodeType +
                ", nodeModifier=" + nodeModifier +
                ", nodeAspects=" + nodeAspects +
                ", nodeAspectsBase=" + nodeAspectsBase +
                '}';
    }
}
