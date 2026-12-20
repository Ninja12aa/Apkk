package com.google.android.gms.internal.identity;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f17237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f17238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f17239e;

    public j0(k0 k0Var, int i10, int i11) {
        this.f17239e = k0Var;
        this.f17237c = i10;
        this.f17238d = i11;
    }

    @Override // com.google.android.gms.internal.identity.h0
    public final Object[] c() {
        return this.f17239e.c();
    }

    @Override // com.google.android.gms.internal.identity.h0
    public final int d() {
        return this.f17239e.d() + this.f17237c;
    }

    @Override // com.google.android.gms.internal.identity.h0
    public final int e() {
        return this.f17239e.d() + this.f17237c + this.f17238d;
    }

    @Override // com.google.android.gms.internal.identity.h0
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        e0.a(i10, this.f17238d);
        return this.f17239e.get(i10 + this.f17237c);
    }

    @Override // com.google.android.gms.internal.identity.k0, java.util.List
    /* JADX INFO: renamed from: i */
    public final k0 subList(int i10, int i11) {
        e0.b(i10, i11, this.f17238d);
        int i12 = this.f17237c;
        return this.f17239e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f17238d;
    }
}
