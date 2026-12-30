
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
@ValidatedBy(InRangeValue.Checker.class) // 指向自己的内部校验器
public @interface InRangeValue {
    double min() default Double.MIN_VALUE;

    double max() default Double.MAX_VALUE;

    class Checker implements AnnotationChecker<InRangeValue> {
        @Override
        public Object checkAndReplace(InRangeValue ann, Object val, String path) {
            if (val instanceof Number num) {
                if (!(num.doubleValue() >= ann.min())) {
                    throw new JsonParseException("expect [" + path + "]>= " + ann.min() + " but got" + num);
                }
                if (!(num.doubleValue() <= ann.max())) {
                    throw new JsonParseException("expect [" + path + "]<= " + ann.max() + " but got" + num);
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