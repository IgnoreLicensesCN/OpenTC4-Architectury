package com.linearity.opentc4.utils.jsonparse.annotations;

import com.google.gson.JsonParseException;

import java.lang.annotation.Annotation;

@FunctionalInterface
public interface AnnotationChecker<A extends Annotation> {
    Object checkAndReplace(A annotation, Object value, String fieldPath) throws JsonParseException;
}
