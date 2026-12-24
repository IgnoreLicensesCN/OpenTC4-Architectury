package com.linearity.opentc4.utils.compoundtag.accessors.architectury;

import com.linearity.opentc4.utils.compoundtag.accessors.CompoundTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.CompoundTagAccessorImpl;
import com.linearity.opentc4.utils.compoundtag.accessors.utility.SimpleCacheableCompoundTagAccessor;
import dev.architectury.fluid.FluidStack;
import net.minecraft.nbt.CompoundTag;

public class FluidStackTagAccessor extends SimpleCacheableCompoundTagAccessor<FluidStack> {
    private final CompoundTagAccessorImpl nameWrapTag;
    public FluidStackTagAccessor(String tagKey) {
        super(tagKey);
        this.nameWrapTag = new CompoundTagAccessorImpl(tagKey);
    }

    @Override
    public FluidStack readFromCompoundTagWithoutCache(CompoundTag tag) {
        return FluidStack.read(nameWrapTag.readFromCompoundTag(tag));
    }

    @Override
    public void writeToCompoundTagWithoutCache(CompoundTag tag, FluidStack value) {
        var wrappedTag = nameWrapTag.readFromCompoundTag(tag);
        value.write(wrappedTag);
        nameWrapTag.writeToCompoundTag(tag,wrappedTag);
    }

    @Override
    public boolean compoundTagHasKey(CompoundTag tag) {
        return nameWrapTag.compoundTagHasKey(tag);
    }

    @Override
    public void removeRealValueFromCompoundTag(CompoundTag tag) {
        nameWrapTag.removeFromCompoundTag(tag);
    }
}
