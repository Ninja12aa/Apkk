package com.google.android.gms.internal.location;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k0 extends j0 {

    /* renamed from: h, reason: collision with root package name */
    static final j0 f7655h = new k0(new Object[0], 0);

    /* renamed from: f, reason: collision with root package name */
    final transient Object[] f7656f;

    /* renamed from: g, reason: collision with root package name */
    private final transient int f7657g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k0(Object[] objArr, int i6) {
        this.f7656f = objArr;
        this.f7657g = i6;
    }

    @Override // com.google.android.gms.internal.location.j0, com.google.android.gms.internal.location.g0
    final int a(Object[] objArr, int i6) {
        System.arraycopy(this.f7656f, 0, objArr, 0, this.f7657g);
        return this.f7657g;
    }

    @Override // com.google.android.gms.internal.location.g0
    final int b() {
        return this.f7657g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.location.g0
    public final int c() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.location.g0
    public final boolean e() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.location.g0
    public final Object[] f() {
        return this.f7656f;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        d0.a(i6, this.f7657g, "index");
        Object obj = this.f7656f[i6];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7657g;
    }
}
