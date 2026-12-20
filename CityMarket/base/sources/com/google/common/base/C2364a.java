package com.google.common.base;

import com.google.android.gms.internal.measurement.C1915va;
import com.google.common.collect.AbstractC2389m;

/* JADX INFO: renamed from: com.google.common.base.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Absent.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2364a<T> extends m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2364a<Object> f20516a = new C2364a<>();

    private C2364a() {
    }

    @Override // com.google.common.base.m
    public final T a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.common.base.m
    public final boolean b() {
        return false;
    }

    @Override // com.google.common.base.m
    public final Object c(C1915va c1915va) {
        return c1915va.get();
    }

    @Override // com.google.common.base.m
    public final Object d(AbstractC2389m abstractC2389m) {
        return abstractC2389m;
    }

    @Override // com.google.common.base.m
    public final T e() {
        return null;
    }

    @Override // com.google.common.base.m
    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // com.google.common.base.m
    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
