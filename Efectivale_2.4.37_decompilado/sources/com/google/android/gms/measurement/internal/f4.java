package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f4 {

    /* renamed from: a, reason: collision with root package name */
    private final zzfh$zza f8247a;

    public f4(zzfh$zza zzfh_zza) {
        t1.e.m(zzfh_zza);
        this.f8247a = zzfh_zza;
    }

    public final void a(Context context, Intent intent) {
        v4 H = v4.H(context, null, null);
        m3 b7 = H.b();
        if (intent == null) {
            b7.w().a("Receiver called with null intent");
            return;
        }
        H.d();
        String action = intent.getAction();
        b7.v().b("Local receiver got", action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            b7.v().a("Starting wakeful intent.");
            this.f8247a.a(context, className);
            return;
        }
        if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
            b7.w().a("Install Referrer Broadcasts are deprecated");
        }
    }
}
