package com.google.android.gms.measurement;

import B2.k;
import F2.C;
import I3.a;
import U2.C0184d;
import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.internal.measurement.C0915o3;
import com.google.android.gms.internal.measurement.F3;
import g3.InterfaceC1399r1;
import g3.N1;
import g3.X;
import java.util.Objects;
import r3.I;

@TargetApi(24)
/* loaded from: classes.dex */
public final class AppMeasurementJobService extends JobService implements InterfaceC1399r1 {

    /* renamed from: S, reason: collision with root package name */
    public C0184d f8019S;

    @Override // g3.InterfaceC1399r1
    public final boolean a(int i5) {
        throw new UnsupportedOperationException();
    }

    @Override // g3.InterfaceC1399r1
    public final void b(Intent intent) {
    }

    @Override // g3.InterfaceC1399r1
    public final void c(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    public final C0184d d() {
        if (this.f8019S == null) {
            this.f8019S = new C0184d(25, this);
        }
        return this.f8019S;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.v("FA", ((Service) d().f3142T).getClass().getSimpleName().concat(" is starting up."));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Log.v("FA", ((Service) d().f3142T).getClass().getSimpleName().concat(" is shutting down."));
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        C0184d d4 = d();
        d4.getClass();
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", "onStartJob received action: ".concat(String.valueOf(string)));
        boolean equals = Objects.equals(string, "com.google.android.gms.measurement.UPLOAD");
        Service service = (Service) d4.f3142T;
        if (equals) {
            C.h(string);
            N1 C4 = N1.C(service);
            X f6 = C4.f();
            a aVar = C4.f9229d0.f9710U;
            f6.f9403f0.b(string, "Local AppMeasurementJobService called. action");
            C4.k().L(new I(d4, C4, new k(d4, f6, jobParameters, 12)));
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        C.h(string);
        F3 e6 = F3.e(service, null);
        H.k kVar = new H.k(17, d4, jobParameters);
        e6.getClass();
        e6.c(new C0915o3(e6, kVar, 1));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }
}
