package com.linearity.opentc4.utils.collectionlike;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.function.Function;

//yeah not a full impl...maybe i need HKT?
@AllArgsConstructor
public class Class2FunctionInputMap<OutputClass> {
    @Getter(/*warning:not safe*/)
    private final Map<Class<?>, Function<?,OutputClass>> innerMap;
    public Class2FunctionInputMap() {
        this(new IdentityHashMap<>());
    }

    @SuppressWarnings("unchecked")
    public <T> Function<T,OutputClass> get(Class<T> clazz) {
        return (Function<T,OutputClass>) innerMap.get(clazz);
    }
    public <T> Function<T,OutputClass> getOrTryCast(Class<T> clazz) {
        var got = get(clazz);
        if (got == null) {
            for (var entry : innerMap.entrySet()) {
                if (entry.getKey().isAssignableFrom(clazz)) {
                    return (Function<T,OutputClass>) entry.getValue();
                }
            }
        }

        return got;
    }

    public <T> void put(Class<T> clazz, Function<T,OutputClass> function) {
        innerMap.put(clazz, function);
    }

    public void clear() {
        innerMap.clear();
    }

}
