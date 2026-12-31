package com.linearity.opentc4.utils.jsonparse.annotations.impl;


import com.google.gson.JsonParseException;
import com.linearity.opentc4.utils.jsonparse.annotations.AnnotationChecker;
import com.linearity.opentc4.utils.jsonparse.annotations.ValidatedBy;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Set;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@ValidatedBy(ImmutableListValue.Checker.class)
public @interface ImmutableListValue {
    class Checker implements AnnotationChecker<ImmutableListValue> {
        @Override
        public Object checkAndReplace(
                ImmutableListValue annotation,
                Object value,
                String fieldPath
        ) throws JsonParseException {

            if (value instanceof List<?> set){
                return List.copyOf(set);
            }
            if (value == null){
                return List.of();
            }

            return value;
        }
    }
}
