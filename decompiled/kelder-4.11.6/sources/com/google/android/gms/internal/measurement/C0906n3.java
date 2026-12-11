package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.n3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0906n3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f7461W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ String f7462X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ F3 f7463Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0906n3(F3 f32, String str, int i5) {
        super(f32, true);
        this.f7461W = i5;
        switch (i5) {
            case 1:
                this.f7462X = str;
                Objects.requireNonNull(f32);
                this.f7463Y = f32;
                super(f32, true);
                break;
            case 2:
                this.f7462X = str;
                Objects.requireNonNull(f32);
                this.f7463Y = f32;
                super(f32, true);
                break;
            default:
                this.f7462X = str;
                Objects.requireNonNull(f32);
                this.f7463Y = f32;
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void a() {
        switch (this.f7461W) {
            case 0:
                W2 w22 = this.f7463Y.f6832f;
                F2.C.h(w22);
                w22.setUserId(this.f7462X, this.f6736S);
                break;
            case 1:
                W2 w23 = this.f7463Y.f6832f;
                F2.C.h(w23);
                w23.beginAdUnitExposure(this.f7462X, this.f6737T);
                break;
            default:
                W2 w24 = this.f7463Y.f6832f;
                F2.C.h(w24);
                w24.endAdUnitExposure(this.f7462X, this.f6737T);
                break;
        }
    }
}
