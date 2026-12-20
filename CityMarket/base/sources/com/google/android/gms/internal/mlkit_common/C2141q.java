package com.google.android.gms.internal.mlkit_common;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2141q extends AbstractC2049g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f18898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f18899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f18900e;

    public C2141q(Object[] objArr, int i10, int i11) {
        this.f18898c = objArr;
        this.f18899d = i10;
        this.f18900e = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        D8.a(i10, this.f18900e);
        Object obj = this.f18898c[i10 + i10 + this.f18899d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18900e;
    }
}
