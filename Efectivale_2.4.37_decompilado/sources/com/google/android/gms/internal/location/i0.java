package com.google.android.gms.internal.location;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i0 extends j0 {

    /* renamed from: f, reason: collision with root package name */
    final transient int f7649f;

    /* renamed from: g, reason: collision with root package name */
    final transient int f7650g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ j0 f7651h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0(j0 j0Var, int i6, int i7) {
        this.f7651h = j0Var;
        this.f7649f = i6;
        this.f7650g = i7;
    }

    @Override // com.google.android.gms.internal.location.g0
    final int b() {
        return this.f7651h.c() + this.f7649f + this.f7650g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.location.g0
    public final int c() {
        return this.f7651h.c() + this.f7649f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.location.g0
    public final boolean e() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.location.g0
    public final Object[] f() {
        return this.f7651h.f();
    }

    @Override // com.google.android.gms.internal.location.j0
    /* renamed from: g */
    public final j0 subList(int i6, int i7) {
        d0.c(i6, i7, this.f7650g);
        j0 j0Var = this.f7651h;
        int i8 = this.f7649f;
        return j0Var.subList(i6 + i8, i7 + i8);
    }

    @Override // java.util.List
    public final Object get(int i6) {
        d0.a(i6, this.f7650g, "index");
        return this.f7651h.get(i6 + this.f7649f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7650g;
    }

    @Override // com.google.android.gms.internal.location.j0, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i6, int i7) {
        return subList(i6, i7);
    }
}
