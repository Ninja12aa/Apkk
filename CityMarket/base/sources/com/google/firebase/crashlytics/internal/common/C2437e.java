package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BatteryState.java */
/* JADX INFO: loaded from: classes.dex */
public class C2437e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f21572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f21573b;

    private C2437e(Float f10, boolean z10) {
        this.f21573b = z10;
        this.f21572a = f10;
    }

    public static C2437e a(Context context) {
        boolean z10 = false;
        Float fValueOf = null;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                if (intExtra != -1 && (intExtra == 2 || intExtra == 5)) {
                    z10 = true;
                }
                int intExtra2 = intentRegisterReceiver.getIntExtra("level", -1);
                int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
                if (intExtra2 != -1 && intExtra3 != -1) {
                    fValueOf = Float.valueOf(intExtra2 / intExtra3);
                }
            }
        } catch (IllegalStateException e10) {
            p293s7.f.f35828b.c("An error occurred getting battery state.", e10);
        }
        return new C2437e(fValueOf, z10);
    }
}
