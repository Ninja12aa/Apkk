package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class d {

    /* renamed from: a, reason: collision with root package name */
    private final Float f10388a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f10389b;

    private d(Float f6, boolean z6) {
        this.f10389b = z6;
        this.f10388a = f6;
    }

    public static d a(Context context) {
        boolean z6 = false;
        Float f6 = null;
        try {
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver != null) {
                z6 = e(registerReceiver);
                f6 = d(registerReceiver);
            }
        } catch (IllegalStateException e6) {
            n3.e.f().e("An error occurred getting battery state.", e6);
        }
        return new d(f6, z6);
    }

    private static Float d(Intent intent) {
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra != -1 && intExtra2 != -1) {
            return Float.valueOf(intExtra / intExtra2);
        }
        return null;
    }

    private static boolean e(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra == -1) {
            return false;
        }
        if (intExtra != 2 && intExtra != 5) {
            return false;
        }
        return true;
    }

    public Float b() {
        return this.f10388a;
    }

    public int c() {
        Float f6;
        if (this.f10389b && (f6 = this.f10388a) != null) {
            if (f6.floatValue() < 0.99d) {
                return 2;
            }
            return 3;
        }
        return 1;
    }
}
