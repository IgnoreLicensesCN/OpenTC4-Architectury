package com.linearity.opentc4.utils.compoundtag.accessors.utility;

import com.linearity.annotations.ModifiableCopy;
import com.linearity.opentc4.mixinattachments.IAccessorCacheableTag;
import com.linearity.opentc4.utils.compoundtag.accessors.CompoundTagAccessor;
import net.minecraft.nbt.CompoundTag;

//2026/10/18:if you want to access my tags,use this.I will cache some objects and save life with this.
//or cache would be invalid.
//if anyone see how i access tags and ignore them just #getCompound("someString") i may...spam in their github issue
//make sure what write inside wont be modified(or cache will be modified but tag wont)
public abstract class CacheableCompoundTagAccessor<T> extends CompoundTagAccessor<T> {
    public static class Wrapped<T,AccessorClass extends CompoundTagAccessor<T>> extends CacheableCompoundTagAccessor<T>{
        protected final AccessorClass accessorWrapped;
        public Wrapped(AccessorClass accessorWrapped) {
            super(accessorWrapped.tagKey);
            this.accessorWrapped = accessorWrapped;
        }

        @Override
        public T readFromCompoundTagWithoutCache(CompoundTag tag) {
            return accessorWrapped.readFromCompoundTag(tag);
        }

        @Override
        public void writeToCompoundTagWithoutCache(CompoundTag tag, T value) {
            accessorWrapped.writeToCompoundTag(tag, value);
        }

        @Override
        public boolean compoundTagHasKey(CompoundTag tag) {
            return accessorWrapped.compoundTagHasKey(tag);
        }

        @Override
        public void removeFromCompoundTag(CompoundTag tag) {
            accessorWrapped.removeFromCompoundTag(tag);
            super.removeFromCompoundTag(tag);
        }
    }
    public static abstract class WrappedAndCopyForReturn<T,AccessorClass extends CompoundTagAccessor<T>> extends Wrapped<T,AccessorClass> {
        public WrappedAndCopyForReturn(AccessorClass accessorWrapped) {
            super(accessorWrapped);
        }
        public abstract T copyResult(T toCopy);

        @Override
        @ModifiableCopy
        public T readFromCompoundTag(CompoundTag tag) {
            return copyResult(super.readFromCompoundTag(tag));
        }
    }

    protected CacheableCompoundTagAccessor(String tagKey) {
        super(tagKey);
    }

    public abstract T readFromCompoundTagWithoutCache(CompoundTag tag);
    public abstract void writeToCompoundTagWithoutCache(CompoundTag tag, T value);

    @Override
    public T readFromCompoundTag(CompoundTag tag) {
        return readFromCompoundTagWithCache(tag);
    }

    @Override
    public void writeToCompoundTag(CompoundTag tag, T value) {
        writeToCompoundTagWithCache(tag, value);
    }

    protected void writeToCompoundTagWithCache(CompoundTag tag, T value){
        writeToCompoundTagWithoutCache(tag, value);
        var cacheableTag = (IAccessorCacheableTag)tag;
        cacheableTag.opentc4$setTagCache(this, value);
    };
    public T readFromCompoundTagWithCache(CompoundTag tag) {
        var cacheableTag = (IAccessorCacheableTag)tag;
        T result = cacheableTag.opentc4$getTagCache(this);
        if (result != null) {
            return result;
        }
        result = readFromCompoundTagWithoutCache(tag);

        cacheableTag.opentc4$setTagCache(this,result);
        return result;
    }

    @Override
    public void removeFromCompoundTag(CompoundTag tag) {
        removeCache((IAccessorCacheableTag) tag);
    }

    protected void removeCache(IAccessorCacheableTag tag) {
        tag.opentc4$removeTagCache(this);
    }
}
