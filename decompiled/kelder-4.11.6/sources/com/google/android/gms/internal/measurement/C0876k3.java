package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.k3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0876k3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f7410W = 0;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ String f7411X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ String f7412Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ boolean f7413Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ F3 f7414a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ Object f7415b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0876k3(F3 f32, String str, String str2, Object obj, boolean z2) {
        super(f32, true);
        this.f7411X = str;
        this.f7412Y = str2;
        this.f7415b0 = obj;
        this.f7413Z = z2;
        Objects.requireNonNull(f32);
        this.f7414a0 = f32;
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void a() {
        switch (this.f7410W) {
            case 0:
                W2 w22 = this.f7414a0.f6832f;
                F2.C.h(w22);
                w22.setUserProperty(this.f7411X, this.f7412Y, new O2.b(this.f7415b0), this.f7413Z, this.f6736S);
                break;
            default:
                W2 w23 = this.f7414a0.f6832f;
                F2.C.h(w23);
                w23.getUserProperties(this.f7411X, this.f7412Y, this.f7413Z, (T2) this.f7415b0);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public void b() {
        switch (this.f7410W) {
            case 1:
                ((T2) this.f7415b0).n(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0876k3(F3 f32, String str, String str2, boolean z2, T2 t22) {
        super(f32, true);
        this.f7411X = str;
        this.f7412Y = str2;
        this.f7413Z = z2;
        this.f7415b0 = t22;
        Objects.requireNonNull(f32);
        this.f7414a0 = f32;
    }
}
