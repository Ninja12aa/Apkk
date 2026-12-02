package com.google.android.gms.internal.auth;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y0 implements Cloneable {

    /* renamed from: H, reason: collision with root package name */
    public final z0 f6683H;

    /* renamed from: L, reason: collision with root package name */
    public L f6684L;

    public y0() {
        z0 z0Var;
        z0Var = z0.zzb;
        this.f6683H = z0Var;
        if (!z0Var.g()) {
            this.f6684L = z0Var.b();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public final L a() {
        if (!this.f6684L.g()) {
            return this.f6684L;
        }
        L l4 = this.f6684L;
        l4.getClass();
        C0799h0.f6619c.a(l4.getClass()).d(l4);
        l4.d();
        return this.f6684L;
    }

    public final Object clone() {
        y0 y0Var = (y0) this.f6683H.h(5);
        y0Var.f6684L = a();
        return y0Var;
    }
}
