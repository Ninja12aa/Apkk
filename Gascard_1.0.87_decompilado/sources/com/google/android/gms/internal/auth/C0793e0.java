package com.google.android.gms.internal.auth;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0793e0 implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public final A f6603a;

    /* renamed from: b, reason: collision with root package name */
    public final o0 f6604b;

    public C0793e0(o0 o0Var, I i6, A a6) {
        this.f6604b = o0Var;
        this.f6603a = a6;
    }

    @Override // com.google.android.gms.internal.auth.k0
    public final boolean a(L l4, L l6) {
        this.f6604b.getClass();
        if (!l4.zzc.equals(l6.zzc)) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.auth.k0
    public final int b(L l4) {
        this.f6604b.getClass();
        return l4.zzc.hashCode();
    }

    @Override // com.google.android.gms.internal.auth.k0
    public final L c() {
        A a6 = this.f6603a;
        if (a6 instanceof L) {
            return ((L) a6).b();
        }
        return ((y0) ((L) a6).h(5)).a();
    }

    @Override // com.google.android.gms.internal.auth.k0
    public final void d(Object obj) {
        this.f6604b.getClass();
        n0 n0Var = ((L) obj).zzc;
        if (n0Var.f6652d) {
            n0Var.f6652d = false;
        }
        throw AbstractC0025m0.f(obj);
    }

    @Override // com.google.android.gms.internal.auth.k0
    public final void e(Object obj, byte[] bArr, int i6, int i7, D d6) {
        L l4 = (L) obj;
        if (l4.zzc == n0.f6648e) {
            l4.zzc = n0.a();
        }
        throw AbstractC0025m0.f(obj);
    }

    @Override // com.google.android.gms.internal.auth.k0
    public final boolean f(Object obj) {
        throw AbstractC0025m0.f(obj);
    }

    @Override // com.google.android.gms.internal.auth.k0
    public final void g(Object obj, Object obj2) {
        l0.a(this.f6604b, obj, obj2);
    }
}
