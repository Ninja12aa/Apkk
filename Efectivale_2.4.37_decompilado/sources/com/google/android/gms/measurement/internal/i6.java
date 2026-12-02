package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.onesignal.outcomes.OSOutcomeConstants;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i6 implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Bundle f8330b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ z6 f8331e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i6(z6 z6Var, Bundle bundle) {
        this.f8331e = z6Var;
        this.f8330b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z6 z6Var = this.f8331e;
        Bundle bundle = this.f8330b;
        z6Var.h();
        z6Var.i();
        t1.e.m(bundle);
        String g6 = t1.e.g(bundle.getString("name"));
        if (!z6Var.f8546a.o()) {
            z6Var.f8546a.b().v().a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            z6Var.f8546a.L().s(new zzac(bundle.getString(OSOutcomeConstants.APP_ID), "", new zzlc(g6, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), z6Var.f8546a.N().w0(bundle.getString(OSOutcomeConstants.APP_ID), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
