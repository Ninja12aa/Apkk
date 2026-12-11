package com.google.android.gms.internal.measurement;

import android.content.Intent;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.o3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0915o3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f7473W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ F3 f7474X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ Object f7475Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0915o3(F3 f32, Object obj, int i5) {
        super(f32, true);
        this.f7473W = i5;
        this.f7475Y = obj;
        this.f7474X = f32;
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void a() {
        switch (this.f7473W) {
            case 0:
                W2 w22 = this.f7474X.f6832f;
                F2.C.h(w22);
                w22.setMeasurementEnabled(((Boolean) this.f7475Y).booleanValue(), this.f6736S);
                break;
            case 1:
                W2 w23 = this.f7474X.f6832f;
                F2.C.h(w23);
                w23.retrieveAndUploadBatches(new BinderC0950s3(this, (H.k) this.f7475Y));
                break;
            case 2:
                W2 w24 = this.f7474X.f6832f;
                F2.C.h(w24);
                w24.setEventInterceptor((B3) this.f7475Y);
                break;
            default:
                W2 w25 = this.f7474X.f6832f;
                F2.C.h(w25);
                w25.setSgtmDebugInfo((Intent) this.f7475Y);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0915o3(F3 f32, B3 b32) {
        super(f32, true);
        this.f7473W = 2;
        this.f7475Y = b32;
        Objects.requireNonNull(f32);
        this.f7474X = f32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0915o3(F3 f32, Boolean bool) {
        super(f32, true);
        this.f7473W = 0;
        this.f7475Y = bool;
        Objects.requireNonNull(f32);
        this.f7474X = f32;
    }
}
