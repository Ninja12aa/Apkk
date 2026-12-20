package com.google.android.gms.internal.mlkit_common;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2105m extends AbstractC2049g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2105m f18854e = new C2105m(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f18855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f18856d;

    public C2105m(Object[] objArr, int i10) {
        this.f18855c = objArr;
        this.f18856d = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2049g, com.google.android.gms.internal.mlkit_common.AbstractC2009c
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.f18855c;
        int i10 = this.f18856d;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2009c
    public final int c() {
        return this.f18856d;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2009c
    public final int d() {
        return 0;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2009c
    public final Object[] f() {
        return this.f18855c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        D8.a(i10, this.f18856d);
        Object obj = this.f18855c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18856d;
    }
}
