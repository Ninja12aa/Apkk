package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.onesignal.outcomes.OSOutcomeConstants;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Bundle f8308b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ z6 f8309e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h6(z6 z6Var, Bundle bundle) {
        this.f8309e = z6Var;
        this.f8308b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z6 z6Var = this.f8309e;
        Bundle bundle = this.f8308b;
        z6Var.h();
        z6Var.i();
        t1.e.m(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        t1.e.g(string);
        t1.e.g(string2);
        t1.e.m(bundle.get("value"));
        if (!z6Var.f8546a.o()) {
            z6Var.f8546a.b().v().a("Conditional property not set since app measurement is disabled");
            return;
        }
        zzlc zzlcVar = new zzlc(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            zzaw w02 = z6Var.f8546a.N().w0(bundle.getString(OSOutcomeConstants.APP_ID), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            z6Var.f8546a.L().s(new zzac(bundle.getString(OSOutcomeConstants.APP_ID), string2, zzlcVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), z6Var.f8546a.N().w0(bundle.getString(OSOutcomeConstants.APP_ID), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), w02, bundle.getLong("time_to_live"), z6Var.f8546a.N().w0(bundle.getString(OSOutcomeConstants.APP_ID), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
