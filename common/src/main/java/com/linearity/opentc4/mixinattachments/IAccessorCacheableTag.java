package com.linearity.opentc4.mixinattachments;

import com.linearity.opentc4.utils.compoundtag.accessors.*;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

//only for cacheing read-only object,unless you copy them before send them out of accessor
public interface IAccessorCacheableTag {
    <T,AccessorClass extends CompoundTagReader<T>> @Nullable T opentc4$getTagCache(AccessorClass accessor);
    <T extends WriteType,WriteType,AccessorClass extends CompoundTagWriter<WriteType>> void opentc4$setTagCache(AccessorClass accessor, T value);
    <T,AccessorClass extends CompoundTagRemover<T>> void opentc4$removeTagCache(AccessorClass accessor);

    @ApiStatus.Internal
    Map<String,Object> opentc4$getAccessorCachedObjects();
}
