package com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.node;

import com.linearity.opentc4.utils.compoundtag.accessors.CompoundTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.resourcelocation.NodeTypeResourceLocationTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.utility.SimpleCacheableCompoundTagAccessor;
import net.minecraft.nbt.CompoundTag;
import thaumcraft.api.nodes.types.NodeType;

public class NodeTypeAccessor extends SimpleCacheableCompoundTagAccessor<NodeType> {
    private final NodeTypeResourceLocationTagAccessor resAccessor;
    protected NodeTypeAccessor(String tagKey) {
        super(tagKey);
        this.resAccessor = new NodeTypeResourceLocationTagAccessor(tagKey + "_res");
    }

    @Override
    public NodeType readFromCompoundTagWithoutCache(CompoundTag tag) {
        var nodeTypeRes = resAccessor.readFromCompoundTag(tag);
        return NodeType.valueOrEmpty(nodeTypeRes);
    }

    @Override
    public void writeToCompoundTagWithoutCache(CompoundTag tag, NodeType value) {
        resAccessor.writeToCompoundTag(tag,value.id());
    }

    @Override
    public boolean compoundTagHasKey(CompoundTag tag) {
        return resAccessor.compoundTagHasKey(tag);
    }

    @Override
    public void removeRealValueFromCompoundTag(CompoundTag tag) {
        resAccessor.removeFromCompoundTag(tag);
    }
}
