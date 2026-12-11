package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.z3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1013z3 extends A3 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Long f7692W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Long f7693X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ String f7694Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ String f7695Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ Bundle f7696a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ boolean f7697b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ boolean f7698c0;

    /* renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ F3 f7699d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1013z3(F3 f32, Long l6, Long l7, String str, String str2, Bundle bundle, boolean z2, boolean z6) {
        super(f32, true);
        this.f7692W = l6;
        this.f7693X = l7;
        this.f7694Y = str;
        this.f7695Z = str2;
        this.f7696a0 = bundle;
        this.f7697b0 = z2;
        this.f7698c0 = z6;
        Objects.requireNonNull(f32);
        this.f7699d0 = f32;
    }

    @Override // com.google.android.gms.internal.measurement.A3
    public final void a() {
        Long l6 = this.f7692W;
        long longValue = l6 == null ? this.f6736S : l6.longValue();
        long j = this.f7693X == null ? this.f6737T : 0L;
        W2 w22 = this.f7699d0.f6832f;
        F2.C.h(w22);
        w22.logEventWithElapsedTime(this.f7694Y, this.f7695Z, this.f7696a0, this.f7697b0, this.f7698c0, longValue, j);
    }
}
