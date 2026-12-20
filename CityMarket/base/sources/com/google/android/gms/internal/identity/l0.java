package com.google.android.gms.internal.identity;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends k0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l0 f17241e = new l0(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f17242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f17243d;

    public l0(Object[] objArr, int i10) {
        this.f17242c = objArr;
        this.f17243d = i10;
    }

    @Override // com.google.android.gms.internal.identity.h0
    public final Object[] c() {
        return this.f17242c;
    }

    @Override // com.google.android.gms.internal.identity.h0
    public final int d() {
        return 0;
    }

    @Override // com.google.android.gms.internal.identity.h0
    public final int e() {
        return this.f17243d;
    }

    @Override // com.google.android.gms.internal.identity.h0
    public final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        e0.a(i10, this.f17243d);
        Object obj = this.f17242c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.identity.k0, com.google.android.gms.internal.identity.h0
    public final void h(Object[] objArr) {
        System.arraycopy(this.f17242c, 0, objArr, 0, this.f17243d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17243d;
    }
}
