package com.linearity.opentc4.utils.collectionlike;

import java.util.Objects;
import java.util.Optional;

public class SimplePair<A, B> {
    public static final SimplePair<?, ?>[] EMPTY_ARRAY = new SimplePair[0];
    private final A a;
    private final B b;

    public SimplePair(A a, B b) {
        this.a = a;
        this.b = b;
    }

    @SuppressWarnings("unchecked")
    public static <A, B> SimplePair<A, B>[] getEmptyArray() {
        return (SimplePair<A, B>[]) EMPTY_ARRAY;
    }

    @SuppressWarnings("unchecked")
    public static <A, B> SimplePair<A, B>[] arrayOf(A a, B b) {
        return (SimplePair<A, B>[]) new SimplePair[]{new SimplePair<>(a, b)};
    }

    @SuppressWarnings("unchecked")
    public static <A, B> SimplePair<A, B>[] arrayOf(A a1, B b1, A a2, B b2) {
        return (SimplePair<A, B>[]) new SimplePair[]{new SimplePair<>(a1, b1), new SimplePair<>(
                a2,
                b2
        )};
    }

    @SuppressWarnings("unchecked")
    public static <A, B> SimplePair<A, B>[] getArrayOfLength(int length) {
        return new SimplePair[length];
    }

    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    public SimplePair(Optional<A> aO, Optional<B> bO) {
        this(aO.orElse(null), bO.orElse(null));
    }

    public Optional<A> aOptional() {
        return Optional.ofNullable(a);
    }

    public Optional<B> bOptional() {
        return Optional.ofNullable(b);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        SimplePair<?, ?> that = (SimplePair<?, ?>) o;
        return Objects.equals(a, that.a) && Objects.equals(b, that.b);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(a);
        result = 31 * result + Objects.hashCode(b);
        return result;
    }

    public A a() {
        return a;
    }

    public B b() {
        return b;
    }

    @Override
    public String toString() {
        return "SimplePair[" +
                "a=" + a + ", " +
                "b=" + b + ']';
    }

}
