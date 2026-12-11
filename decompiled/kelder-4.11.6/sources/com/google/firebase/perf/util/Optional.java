package com.google.firebase.perf.util;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class Optional<T> {
    private final T value;

    private Optional() {
        this.value = null;
    }

    public static <T> Optional<T> absent() {
        return new Optional<>();
    }

    public static <T> Optional<T> fromNullable(T t3) {
        return t3 == null ? absent() : of(t3);
    }

    public static <T> Optional<T> of(T t3) {
        return new Optional<>(t3);
    }

    public T get() {
        T t3 = this.value;
        if (t3 != null) {
            return t3;
        }
        throw new NoSuchElementException("No value present");
    }

    public boolean isAvailable() {
        return this.value != null;
    }

    private Optional(T t3) {
        if (t3 != null) {
            this.value = t3;
            return;
        }
        throw new NullPointerException("value for optional is empty.");
    }
}
