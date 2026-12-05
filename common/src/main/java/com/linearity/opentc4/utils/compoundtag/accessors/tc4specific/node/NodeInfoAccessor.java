package com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.node;

import com.linearity.opentc4.utils.compoundtag.accessors.CompoundTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.CompoundTagAccessorImpl;
import com.linearity.opentc4.utils.compoundtag.accessors.resourcelocation.ResourceLocationTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.aspect.ModifiableAspectListAccessor;
import net.minecraft.nbt.CompoundTag;
import thaumcraft.api.nodes.NodeInfo;

public class NodeInfoAccessor extends CompoundTagAccessor<NodeInfo> {
    private final ResourceLocationTagAccessor nodeIdAccessor;
    private final NodeTypeAccessor nodeTypeAccessor;
    private final NodeModifierAccessor nodeModifierAccessor;
    private final ModifiableAspectListAccessor nodeAspectsAccessor;
    private final ModifiableAspectListAccessor nodeAspectsBaseAccessor;
    private final CompoundTagAccessorImpl wrappedAccessor;

    public NodeInfoAccessor(String tagKey) {
        super(tagKey);
        this.nodeIdAccessor = new ResourceLocationTagAccessor(tagKey + "_id");
        this.nodeTypeAccessor = new NodeTypeAccessor(tagKey + "_type");
        this.nodeModifierAccessor = new NodeModifierAccessor(tagKey + "_modifier");
        this.nodeAspectsAccessor = new ModifiableAspectListAccessor(tagKey + "_aspects");
        this.nodeAspectsBaseAccessor = new ModifiableAspectListAccessor(tagKey + "_aspects_base");
        this.wrappedAccessor = new CompoundTagAccessorImpl(tagKey + "_wrapped");
    }

    @Override
    public NodeInfo readFromCompoundTag(CompoundTag tag) {
        tag = wrappedAccessor.readFromCompoundTag(tag);
        return new NodeInfo(
                nodeIdAccessor.readFromCompoundTag(tag),
                nodeTypeAccessor.readFromCompoundTag(tag),
                nodeModifierAccessor.readFromCompoundTag(tag),
                nodeAspectsAccessor.readFromCompoundTag(tag),
                nodeAspectsBaseAccessor.readFromCompoundTag(tag)
        );
    }

    @Override
    public void writeToCompoundTag(CompoundTag tag, NodeInfo value) {
        var innerTag = new CompoundTag();
        nodeIdAccessor.writeToCompoundTag(innerTag, value.nodeId);
        nodeTypeAccessor.writeToCompoundTag(innerTag, value.nodeType);
        nodeModifierAccessor.writeToCompoundTag(innerTag, value.nodeModifier);
        nodeAspectsAccessor.writeToCompoundTag(innerTag, value.nodeAspects);
        nodeAspectsBaseAccessor.writeToCompoundTag(innerTag, value.nodeAspectsBase);
        wrappedAccessor.writeToCompoundTag(tag,innerTag);
    }

    @Override
    public boolean compoundTagHasKey(CompoundTag tag) {
        return wrappedAccessor.compoundTagHasKey(tag);
    }

    @Override
    public void removeFromCompoundTag(CompoundTag tag) {
        wrappedAccessor.removeFromCompoundTag(tag);
    }
}
