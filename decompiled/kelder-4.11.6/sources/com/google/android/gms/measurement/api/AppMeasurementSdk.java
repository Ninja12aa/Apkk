package com.google.android.gms.measurement.api;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.internal.measurement.C0906n3;
import com.google.android.gms.internal.measurement.C0959t3;
import com.google.android.gms.internal.measurement.C1013z3;
import com.google.android.gms.internal.measurement.F3;
import com.google.android.gms.internal.measurement.T2;

/* loaded from: classes.dex */
public class AppMeasurementSdk {

    /* renamed from: a, reason: collision with root package name */
    public final F3 f8022a;

    public AppMeasurementSdk(F3 f32) {
        this.f8022a = f32;
    }

    @Keep
    public static AppMeasurementSdk getInstance(Context context) {
        return F3.e(context, null).f6828b;
    }

    @Keep
    public void beginAdUnitExposure(String str) {
        F3 f32 = this.f8022a;
        f32.getClass();
        f32.c(new C0906n3(f32, str, 1));
    }

    @Keep
    public void endAdUnitExposure(String str) {
        F3 f32 = this.f8022a;
        f32.getClass();
        f32.c(new C0906n3(f32, str, 2));
    }

    @Keep
    public long generateEventId() {
        return this.f8022a.h();
    }

    @Keep
    public String getAppInstanceId() {
        F3 f32 = this.f8022a;
        f32.getClass();
        T2 t22 = new T2();
        f32.c(new C0959t3(f32, t22, 1));
        return t22.e(50L);
    }

    @Keep
    public String getGmpAppId() {
        F3 f32 = this.f8022a;
        f32.getClass();
        T2 t22 = new T2();
        f32.c(new C0959t3(f32, t22, 0));
        return t22.e(500L);
    }

    @Keep
    public void logEvent(String str, String str2, Bundle bundle) {
        F3 f32 = this.f8022a;
        f32.getClass();
        f32.c(new C1013z3(f32, null, null, str, str2, bundle, true, true));
    }
}
