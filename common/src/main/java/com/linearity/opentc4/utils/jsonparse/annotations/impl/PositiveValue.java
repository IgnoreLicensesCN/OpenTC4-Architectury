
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
@ValidatedBy(PositiveValue.Checker.class)
public @interface PositiveValue {
    class Checker implements AnnotationChecker<PositiveValue> {
        @Override
        public Object checkAndReplace(PositiveValue ann, Object val, String path) {
            if (val instanceof Number num) {
                if (!(num.doubleValue() > 0)) {
                    throw new JsonParseException("expect [" + path + "] > 0 but got" + num);
                }
            } else if (val != null) {
                throw new IllegalCallerException("expect type Number but got" + val.getClass());
            } else {
                throw new JsonParseException("expect type Number but got null");
            }
            return val;
        }
    }
}