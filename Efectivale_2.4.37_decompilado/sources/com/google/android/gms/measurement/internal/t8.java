package com.google.android.gms.measurement.internal;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class t8 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f8671a;

    public t8(Context context) {
        t1.e.m(context);
        this.f8671a = context;
    }

    private final m3 k() {
        return v4.H(this.f8671a, null, null).b();
    }

    public final int a(final Intent intent, int i6, final int i7) {
        v4 H = v4.H(this.f8671a, null, null);
        final m3 b7 = H.b();
        if (intent == null) {
            b7.w().a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        H.d();
        b7.v().c("Local AppMeasurementService called. startId, action", Integer.valueOf(i7), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            h(new Runnable() { // from class: com.google.android.gms.measurement.internal.r8
                @Override // java.lang.Runnable
                public final void run() {
                    t8.this.c(i7, b7, intent);
                }
            });
        }
        return 2;
    }

    public final IBinder b(Intent intent) {
        if (intent == null) {
            k().r().a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new o5(u9.f0(this.f8671a), null);
        }
        k().w().b("onBind received unknown action", action);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(int i6, m3 m3Var, Intent intent) {
        if (((zzjy) this.f8671a).a(i6)) {
            m3Var.v().b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i6));
            k().v().a("Completed wakeful intent.");
            ((zzjy) this.f8671a).b(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(m3 m3Var, JobParameters jobParameters) {
        m3Var.v().a("AppMeasurementJobService processed last upload request.");
        ((zzjy) this.f8671a).c(jobParameters, false);
    }

    public final void e() {
        v4 H = v4.H(this.f8671a, null, null);
        m3 b7 = H.b();
        H.d();
        b7.v().a("Local AppMeasurementService is starting up");
    }

    public final void f() {
        v4 H = v4.H(this.f8671a, null, null);
        m3 b7 = H.b();
        H.d();
        b7.v().a("Local AppMeasurementService is shutting down");
    }

    public final void g(Intent intent) {
        if (intent == null) {
            k().r().a("onRebind called with null intent");
        } else {
            k().v().b("onRebind called. action", intent.getAction());
        }
    }

    public final void h(Runnable runnable) {
        u9 f02 = u9.f0(this.f8671a);
        f02.a().z(new s8(this, f02, runnable));
    }

    public final boolean i(final JobParameters jobParameters) {
        v4 H = v4.H(this.f8671a, null, null);
        final m3 b7 = H.b();
        String string = jobParameters.getExtras().getString("action");
        H.d();
        b7.v().b("Local AppMeasurementJobService called. action", string);
        if ("com.google.android.gms.measurement.UPLOAD".equals(string)) {
            h(new Runnable() { // from class: com.google.android.gms.measurement.internal.q8
                @Override // java.lang.Runnable
                public final void run() {
                    t8.this.d(b7, jobParameters);
                }
            });
            return true;
        }
        return true;
    }

    public final boolean j(Intent intent) {
        if (intent == null) {
            k().r().a("onUnbind called with null intent");
            return true;
        }
        k().v().b("onUnbind called for intent. action", intent.getAction());
        return true;
    }
}
