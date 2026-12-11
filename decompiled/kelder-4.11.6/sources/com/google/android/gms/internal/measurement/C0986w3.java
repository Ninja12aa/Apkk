package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.w3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0986w3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ T2 f7643W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f7644X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ F3 f7645Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0986w3(F3 f32, T2 t22, int i5) {
        super(f32, true);
        this.f7643W = t22;
        this.f7644X = i5;
        Objects.requireNonNull(f32);
        this.f7645Y = f32;
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void a() {
        W2 w22 = this.f7645Y.f6832f;
        F2.C.h(w22);
        w22.getTestFlag(this.f7643W, this.f7644X);
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void b() {
        this.f7643W.n(null);
    }
}
