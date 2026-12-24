package com.linearity.opentc4.utils.compoundtag.accessors.basic.cached;

import com.linearity.opentc4.utils.compoundtag.accessors.utility.SimpleCacheableCompoundTagAccessor;
import net.minecraft.nbt.CompoundTag;

public class CachedByteArrayTagAccessor extends SimpleCacheableCompoundTagAccessor<byte[]> {
    public CachedByteArrayTagAccessor(String tagKey) {
        super(tagKey);
    }

    @Override
    public byte[] readFromCompoundTagWithoutCache(CompoundTag tag) {
        return tag.getByteArray(tagKey);
    }

    @Override
    public void writeToCompoundTagWithoutCache(CompoundTag tag, byte[] value) {
        tag.putByteArray(tagKey, value);
    }

    @Override
    public boolean compoundTagHasKey(CompoundTag tag) {
        return tag.contains(tagKey, CompoundTag.TAG_BYTE_ARRAY);
    }

    @Override
    public void removeRealValueFromCompoundTag(CompoundTag tag) {
        tag.remove(tagKey);
    }
}
