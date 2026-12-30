package com.linearity.opentc4.utils.jsonparse.annotations.impl;

import com.google.gson.JsonParseException;
import com.linearity.opentc4.utils.jsonparse.annotations.AnnotationChecker;
import com.linearity.opentc4.utils.jsonparse.annotations.ValidatedBy;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@ValidatedBy(NonNullParsedValue.Checker.class)
public @interface NonNullParsedValue {
    class Checker implements AnnotationChecker<NonNullParsedValue> {
        @Override
        public Object checkAndReplace(
                NonNullParsedValue annotation,
                Object value,
                String fieldPath
        ) throws JsonParseException {
            if (value == null){
                throw new JsonParseException("expected " + fieldPath + " not null but got null");
            }
            return value;
        }
    }
}
