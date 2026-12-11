package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.y3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1004y3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f7676W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ C3 f7677X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ F3 f7678Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1004y3(F3 f32, C3 c32, int i5) {
        super(f32, true);
        this.f7676W = i5;
        switch (i5) {
            case 1:
                this.f7677X = c32;
                Objects.requireNonNull(f32);
                this.f7678Y = f32;
                super(f32, true);
                break;
            default:
                this.f7677X = c32;
                Objects.requireNonNull(f32);
                this.f7678Y = f32;
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void a() {
        switch (this.f7676W) {
            case 0:
                W2 w22 = this.f7678Y.f6832f;
                F2.C.h(w22);
                w22.registerOnMeasurementEventListener(this.f7677X);
                break;
            default:
                W2 w23 = this.f7678Y.f6832f;
                F2.C.h(w23);
                w23.unregisterOnMeasurementEventListener(this.f7677X);
                break;
        }
    }
}
