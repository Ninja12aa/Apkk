package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.m3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0896m3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f7446W = 2;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ String f7447X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ String f7448Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ F3 f7449Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ Object f7450a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0896m3(F3 f32, C0866j3 c0866j3, String str, String str2) {
        super(f32, true);
        this.f7450a0 = c0866j3;
        this.f7447X = str;
        this.f7448Y = str2;
        Objects.requireNonNull(f32);
        this.f7449Z = f32;
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void a() {
        switch (this.f7446W) {
            case 0:
                W2 w22 = this.f7449Z.f6832f;
                F2.C.h(w22);
                w22.clearConditionalUserProperty(this.f7447X, this.f7448Y, (Bundle) this.f7450a0);
                break;
            case 1:
                W2 w23 = this.f7449Z.f6832f;
                F2.C.h(w23);
                w23.getConditionalUserProperties(this.f7447X, this.f7448Y, (T2) this.f7450a0);
                break;
            default:
                W2 w24 = this.f7449Z.f6832f;
                F2.C.h(w24);
                w24.setCurrentScreenByScionActivityInfo((C0866j3) this.f7450a0, this.f7447X, this.f7448Y, this.f6736S);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public void b() {
        switch (this.f7446W) {
            case 1:
                ((T2) this.f7450a0).n(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0896m3(F3 f32, String str, String str2, Bundle bundle) {
        super(f32, true);
        this.f7447X = str;
        this.f7448Y = str2;
        this.f7450a0 = bundle;
        Objects.requireNonNull(f32);
        this.f7449Z = f32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0896m3(F3 f32, String str, String str2, T2 t22) {
        super(f32, true);
        this.f7447X = str;
        this.f7448Y = str2;
        this.f7450a0 = t22;
        Objects.requireNonNull(f32);
        this.f7449Z = f32;
    }
}
