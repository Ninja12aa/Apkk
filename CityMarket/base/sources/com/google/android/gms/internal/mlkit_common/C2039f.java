package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2039f extends AbstractC2049g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f18799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f18800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC2049g f18801e;

    public C2039f(AbstractC2049g abstractC2049g, int i10, int i11) {
        this.f18801e = abstractC2049g;
        this.f18799c = i10;
        this.f18800d = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2009c
    public final int c() {
        return this.f18801e.d() + this.f18799c + this.f18800d;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2009c
    public final int d() {
        return this.f18801e.d() + this.f18799c;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2009c
    public final Object[] f() {
        return this.f18801e.f();
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC2049g, java.util.List
    /* JADX INFO: renamed from: g */
    public final AbstractC2049g subList(int i10, int i11) {
        D8.c(i10, i11, this.f18800d);
        int i12 = this.f18799c;
        return this.f18801e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        D8.a(i10, this.f18800d);
        return this.f18801e.get(i10 + this.f18799c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18800d;
    }
}
