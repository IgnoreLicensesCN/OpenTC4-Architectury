package com.linearity.opentc4.utils.compoundtag.accessors;

import net.minecraft.nbt.CompoundTag;

public interface CompoundTagReader<T> extends CompoundTagStringKeyOwner{
    T readFromCompoundTag(CompoundTag tag);
}
