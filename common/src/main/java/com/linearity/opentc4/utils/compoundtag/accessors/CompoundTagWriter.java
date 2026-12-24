package com.linearity.opentc4.utils.compoundtag.accessors;

import net.minecraft.nbt.CompoundTag;

public interface CompoundTagWriter<T> extends CompoundTagStringKeyOwner{
    void writeToCompoundTag(CompoundTag tag, T value);
}
