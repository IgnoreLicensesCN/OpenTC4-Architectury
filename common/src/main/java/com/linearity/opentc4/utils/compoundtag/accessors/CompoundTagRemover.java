package com.linearity.opentc4.utils.compoundtag.accessors;

import net.minecraft.nbt.CompoundTag;

public interface CompoundTagRemover<T> extends CompoundTagStringKeyOwner{
    void removeFromCompoundTag(CompoundTag tag);
}
