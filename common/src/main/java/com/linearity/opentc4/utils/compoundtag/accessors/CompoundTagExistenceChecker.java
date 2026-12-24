package com.linearity.opentc4.utils.compoundtag.accessors;

import net.minecraft.nbt.CompoundTag;

public interface CompoundTagExistenceChecker<T> extends CompoundTagStringKeyOwner {
    boolean compoundTagHasKey(CompoundTag tag);
}
