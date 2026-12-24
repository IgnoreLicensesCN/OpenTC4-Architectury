package com.linearity.opentc4.utils.compoundtag.accessors.utility.collection;

import com.linearity.opentc4.utils.compoundtag.accessors.*;
import net.minecraft.nbt.CompoundTag;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class ModifiableSetTagAccessor<T> extends CompoundTagAccessor<Set<T>> {
    protected final ModifiableListAccessor<T> accessorInternal;

    public <C extends CompoundTagExistenceChecker<T> &
            CompoundTagReader<T> &
            CompoundTagWriter<T> &
            CompoundTagRemover<T>
            > ModifiableSetTagAccessor(String tagKey, C accessor) {
        super(tagKey);
        this.accessorInternal = new ModifiableListAccessor<>(tagKey+"_set",accessor);
    }

    @Override
    public Set<T> readFromCompoundTag(CompoundTag tag) {
        var r = new HashSet<T>();
        accessorInternal.readFromCompoundTagInto(tag,r);
        return r;
    }

    @Override
    public void writeToCompoundTag(CompoundTag tag, Set<T> value) {
        this.writeToCompoundTag(tag,(Collection<T>) value);
    }

    public void writeToCompoundTag(CompoundTag tag, Collection<T> value) {
        accessorInternal.writeToCompoundTag(tag,value);
    }
    @Override
    public boolean compoundTagHasKey(CompoundTag tag) {
        return accessorInternal.compoundTagHasKey(tag);
    }

    public void readFromCompoundTagInto(CompoundTag tag, Set<T> intoSet) {
        accessorInternal.readFromCompoundTagInto(tag,intoSet);
    }

    @Override
    public void removeFromCompoundTag(CompoundTag tag) {
        accessorInternal.removeFromCompoundTag(tag);
    }
}
