package com.linearity.opentc4.utils.compoundtag.accessors.utility;

import com.linearity.opentc4.utils.compoundtag.accessors.CompoundTagAccessor;
import net.minecraft.nbt.CompoundTag;

public abstract class InstanceConversionAccessor<O,C> extends CompoundTagAccessor<O> {
    protected final CompoundTagAccessor<C> convertedAccessor;
    protected InstanceConversionAccessor(String tagKey,CompoundTagAccessor<C> convertedAccessor) {
        super(tagKey);
        this.convertedAccessor = convertedAccessor;
    }

    protected abstract C instanceToConverted(O instance);
    protected abstract O convertedToInstance(C resourceLocation);

    @Override
    public O readFromCompoundTag(CompoundTag tag) {
        return convertedToInstance(convertedAccessor.readFromCompoundTag(tag));
    }

    @Override
    public void writeToCompoundTag(CompoundTag tag, O value) {
        convertedAccessor.writeToCompoundTag(tag,instanceToConverted(value));
    }

    @Override
    public void removeFromCompoundTag(CompoundTag tag) {
        convertedAccessor.removeFromCompoundTag(tag);
    }

    @Override
    public boolean compoundTagHasKey(CompoundTag tag) {
        return convertedAccessor.compoundTagHasKey(tag);
    }
}
