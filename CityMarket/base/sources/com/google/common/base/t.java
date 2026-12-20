package com.google.common.base;

import com.google.android.gms.internal.measurement.C1915va;
import com.google.common.collect.AbstractC2389m;

/* JADX INFO: compiled from: Present.java */
/* JADX INFO: loaded from: classes.dex */
public final class t<T> extends m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f20538a;

    public t(T t10) {
        this.f20538a = t10;
    }

    @Override // com.google.common.base.m
    public final T a() {
        return this.f20538a;
    }

    @Override // com.google.common.base.m
    public final boolean b() {
        return true;
    }

    @Override // com.google.common.base.m
    public final Object c(C1915va c1915va) {
        return this.f20538a;
    }

    @Override // com.google.common.base.m
    public final Object d(AbstractC2389m abstractC2389m) {
        return this.f20538a;
    }

    @Override // com.google.common.base.m
    public final T e() {
        return this.f20538a;
    }

    @Override // com.google.common.base.m
    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            return this.f20538a.equals(((t) obj).f20538a);
        }
        return false;
    }

    @Override // com.google.common.base.m
    public final int hashCode() {
        return this.f20538a.hashCode() + 1502476572;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f20538a);
        return androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 13, "Optional.of(", strValueOf, ")");
    }
}
