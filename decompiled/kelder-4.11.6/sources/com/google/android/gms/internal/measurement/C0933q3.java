package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.q3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0933q3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ long f7513W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ F3 f7514X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0933q3(F3 f32, long j) {
        super(f32, true);
        this.f7513W = j;
        Objects.requireNonNull(f32);
        this.f7514X = f32;
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void a() {
        W2 w22 = this.f7514X.f6832f;
        F2.C.h(w22);
        w22.setSessionTimeoutDuration(this.f7513W);
    }
}
