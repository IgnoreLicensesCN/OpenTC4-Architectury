package com.linearity.opentc4.utils.compoundtag.accessors.utility;

import com.linearity.annotations.ModifiableCopy;
import com.linearity.opentc4.mixinattachments.IAccessorCacheableTag;
import com.linearity.opentc4.utils.compoundtag.accessors.*;
import net.minecraft.nbt.CompoundTag;

//2026/10/18:if you want to access my tags,use this.I will cache some objects and save life with this.
//or cache would be invalid.
//if anyone see how i access tags and ignore them just #getCompound("someString") i may...spam in their github issue
//make sure what write inside wont be modified(or cache will be modified but tag wont)
public abstract class CacheableCompoundTagAccessor<T extends WriteType,WriteType>
        implements
        CompoundTagExistenceChecker<T>,
        CompoundTagReader<T>,
        CompoundTagWriter<WriteType>,
        CompoundTagRemover<T>
{
    public final String tagKey;

    @Override
    public String getKey() {
        return tagKey;
    }

    protected CacheableCompoundTagAccessor(String tagKey) {
        this.tagKey = tagKey;
    }

    public static class Wrapped<
            T extends WriteType,
            WriteType, AccessorClass extends
            CompoundTagExistenceChecker<T>
            & CompoundTagReader<T>
            & CompoundTagWriter<WriteType>
            & CompoundTagRemover<T>
    > extends CacheableCompoundTagAccessor<T,WriteType>{
        protected final AccessorClass accessorWrapped;
        public Wrapped(AccessorClass accessorWrapped) {
            super(accessorWrapped.getKey());
            this.accessorWrapped = accessorWrapped;
        }

        @Override
        public T readFromCompoundTagWithoutCache(CompoundTag tag) {
            return accessorWrapped.readFromCompoundTag(tag);
        }

        @Override
        public void writeToCompoundTagWithoutCache(CompoundTag tag, WriteType value) {
            accessorWrapped.writeToCompoundTag(tag, value);
        }

        @Override
        public boolean compoundTagHasKey(CompoundTag tag) {
            return accessorWrapped.compoundTagHasKey(tag);
        }

        @Override
        public void removeRealValueFromCompoundTag(CompoundTag tag) {
            accessorWrapped.removeFromCompoundTag(tag);
        }
    }
    public static abstract class WrappedAndCopyForReturn<T extends WriteType,WriteType,AccessorClass extends
            CompoundTagExistenceChecker<T>
            & CompoundTagReader<T>
            & CompoundTagWriter<WriteType>
            & CompoundTagRemover<T>> extends Wrapped<T,WriteType,AccessorClass> {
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

//    protected CacheableCompoundTagAccessor(String tagKey) {
//        super(tagKey);
//    }

    public abstract T readFromCompoundTagWithoutCache(CompoundTag tag);
    public abstract void writeToCompoundTagWithoutCache(CompoundTag tag, WriteType value);

    @Override
    public T readFromCompoundTag(CompoundTag tag) {
        return readFromCompoundTagWithCache(tag);
    }

    @Override
    public void writeToCompoundTag(CompoundTag tag, WriteType value) {
        writeToCompoundTagWithCache(tag, value);
    }

    protected void writeToCompoundTagWithCache(CompoundTag tag, WriteType value){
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
    public abstract void removeRealValueFromCompoundTag(CompoundTag tag);

    protected void removeCache(IAccessorCacheableTag tag) {
        tag.opentc4$removeTagCache(this);
    }
}
