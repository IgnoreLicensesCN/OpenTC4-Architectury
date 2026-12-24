package com.linearity.opentc4.utils.compoundtag.accessors.utility;

public abstract class SimpleCacheableCompoundTagAccessor<T> extends CacheableCompoundTagAccessor<T,T>{
    protected SimpleCacheableCompoundTagAccessor(String tagKey) {
        super(tagKey);
    }
}
