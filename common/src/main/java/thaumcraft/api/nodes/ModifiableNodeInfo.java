package thaumcraft.api.nodes;

import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.nodes.modifiers.NodeModifier;
import thaumcraft.api.nodes.types.NodeType;

public class ModifiableNodeInfo extends NodeInfo{

    public ModifiableNodeInfo(
            @NotNull ResourceLocation nodeId,
            @NotNull NodeType nodeType,
            @NotNull NodeModifier nodeModifier,
            @NotNull AspectList<Aspect> nodeAspects,
            @NotNull AspectList<Aspect> nodeAspectsBase
    ) {
        super(nodeId, nodeType, nodeModifier, nodeAspects, nodeAspectsBase);
    }

    public void setNodeAspectsBase(@NotNull AspectList<Aspect> nodeAspectsBase) {
        this.nodeAspectsBase = nodeAspectsBase;
    }
    public void setNodeAspects(@NotNull AspectList<Aspect> nodeAspects) {
        this.nodeAspects = nodeAspects;
    }

    public void setNodeModifier(@NotNull NodeModifier nodeModifier) {
        this.nodeModifier = nodeModifier;
    }

    public void setNodeType(@NotNull NodeType nodeType) {
        this.nodeType = nodeType;
    }

    public void setNodeId(@NotNull ResourceLocation nodeId) {
        this.nodeId = nodeId;
    }
}
