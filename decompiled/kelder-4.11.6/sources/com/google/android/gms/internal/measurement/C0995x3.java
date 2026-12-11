package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.x3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0995x3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ boolean f7661W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ F3 f7662X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0995x3(F3 f32, boolean z2) {
        super(f32, true);
        this.f7661W = z2;
        Objects.requireNonNull(f32);
        this.f7662X = f32;
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void a() {
        W2 w22 = this.f7662X.f6832f;
        F2.C.h(w22);
        w22.setDataCollectionEnabled(this.f7661W);
    }
}
