package com.linearity.opentc4.utils;

import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class CacheInstanceSupplier<T> implements Supplier<T> {

    public final Supplier<T> supplier;

    public CacheInstanceSupplier(Supplier<T> supplier) {
        this.supplier = supplier;
    }

    protected @Nullable T instance;

    @Override
    public T get() {
        if (instance == null) {
            instance = supplier.get();
        }
        return instance;
    }
}
