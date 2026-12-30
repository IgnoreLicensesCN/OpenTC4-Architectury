package com.linearity.opentc4.utils.jsonparse.annotations.impl;


import com.google.gson.JsonParseException;
import com.linearity.opentc4.utils.jsonparse.annotations.AnnotationChecker;
import com.linearity.opentc4.utils.jsonparse.annotations.ValidatedBy;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Set;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@ValidatedBy(ImmutableSetValue.Checker.class)
public @interface ImmutableSetValue {
    class Checker implements AnnotationChecker<ImmutableSetValue> {
        @Override
        public Object checkAndReplace(
                ImmutableSetValue annotation,
                Object value,
                String fieldPath
        ) throws JsonParseException {
            
            if (value instanceof Set<?> set){
                return Set.copyOf(set);
            }

            return value;
        }
    }
}
