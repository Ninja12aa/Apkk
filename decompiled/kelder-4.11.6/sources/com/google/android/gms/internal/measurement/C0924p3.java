package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.p3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0924p3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ F3 f7489W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0924p3(F3 f32) {
        super(f32, true);
        Objects.requireNonNull(f32);
        this.f7489W = f32;
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void a() {
        F3 f32 = this.f7489W;
        if (f32.f6833g >= 170) {
            W2 w22 = f32.f6832f;
            F2.C.h(w22);
            w22.resetAnalyticsDataWithElapsedTime(this.f6736S, this.f6737T);
        } else {
            W2 w23 = f32.f6832f;
            F2.C.h(w23);
            w23.resetAnalyticsData(this.f6736S);
        }
    }
}
