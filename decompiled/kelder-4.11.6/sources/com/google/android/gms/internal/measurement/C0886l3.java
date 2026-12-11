package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.l3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0886l3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f7427W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Bundle f7428X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ F3 f7429Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0886l3(F3 f32, Bundle bundle, int i5) {
        super(f32, true);
        this.f7427W = i5;
        switch (i5) {
            case 1:
                this.f7428X = bundle;
                Objects.requireNonNull(f32);
                this.f7429Y = f32;
                super(f32, true);
                break;
            case 2:
                this.f7428X = bundle;
                Objects.requireNonNull(f32);
                this.f7429Y = f32;
                super(f32, true);
                break;
            default:
                this.f7428X = bundle;
                Objects.requireNonNull(f32);
                this.f7429Y = f32;
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void a() {
        switch (this.f7427W) {
            case 0:
                W2 w22 = this.f7429Y.f6832f;
                F2.C.h(w22);
                w22.setConditionalUserProperty(this.f7428X, this.f6736S);
                break;
            case 1:
                W2 w23 = this.f7429Y.f6832f;
                F2.C.h(w23);
                w23.setConsentThirdParty(this.f7428X, this.f6736S);
                break;
            default:
                W2 w24 = this.f7429Y.f6832f;
                F2.C.h(w24);
                w24.setDefaultEventParameters(this.f7428X);
                break;
        }
    }
}
