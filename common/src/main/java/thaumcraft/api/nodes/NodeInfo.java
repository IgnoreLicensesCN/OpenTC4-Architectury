package thaumcraft.api.nodes;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.nodes.modifiers.NodeModifier;
import thaumcraft.api.nodes.modifiers.NodeModifiers;
import thaumcraft.api.nodes.types.NodeType;
import thaumcraft.api.nodes.types.NodeTypes;

@Getter
@AllArgsConstructor
public class NodeInfo {
    public static final ResourceLocation EMPTY_ID = new ResourceLocation("a_b","c_d");
    public static final NodeInfo EMPTY = new NodeInfo(EMPTY_ID, NodeTypes.EMPTY,
            NodeModifiers.EMPTY,UnmodifiableAspectList.EMPTY,UnmodifiableAspectList.EMPTY);
    @NotNull
    protected ResourceLocation nodeId;
    @NotNull
    protected NodeType nodeType;
    @NotNull
    protected NodeModifier nodeModifier;
    @NotNull
    protected AspectList<Aspect> nodeAspects;
    @NotNull
    protected AspectList<Aspect> nodeAspectsBase;

    public ModifiableNodeInfo modifiable(){
        return new ModifiableNodeInfo(nodeId,nodeType,nodeModifier,nodeAspects,nodeAspectsBase);
    }

    @Override
    public String toString() {
        return "NodeInfo{" +
                "nodeId=" + getNodeId() +
                ", nodeType=" + getNodeType() +
                ", nodeModifier=" + getNodeModifier() +
                ", nodeAspects=" + getNodeAspects() +
                ", nodeAspectsBase=" + getNodeAspectsBase() +
                '}';
    }
}
