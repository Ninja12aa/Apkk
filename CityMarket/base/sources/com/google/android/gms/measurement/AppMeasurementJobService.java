package com.google.android.gms.measurement;

import S5.C1078f;
import S5.L5;
import S5.M5;
import S5.N2;
import S5.Q5;
import S5.p6;
import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.C1860s6;
import com.google.android.gms.internal.measurement.R5;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements M5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Q5 f19458a;

    @Override // S5.M5
    public final boolean a(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // S5.M5
    public final void b(@NonNull Intent intent) {
    }

    @Override // S5.M5
    @TargetApi(24)
    public final void c(@NonNull JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    public final Q5 d() {
        if (this.f19458a == null) {
            this.f19458a = new Q5(this);
        }
        return this.f19458a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.v("FA", d().f7049a.getClass().getSimpleName().concat(" is starting up."));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Log.v("FA", d().f7049a.getClass().getSimpleName().concat(" is shutting down."));
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(@NonNull Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(@NonNull final JobParameters jobParameters) {
        final Q5 q5D = d();
        q5D.getClass();
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", String.format("onStartJob (jobId: %d) received action: %s", Integer.valueOf(jobParameters.getJobId()), string));
        boolean zEquals = Objects.equals(string, "com.google.android.gms.measurement.UPLOAD");
        Context context = q5D.f7049a;
        if (zEquals) {
            C3247p.h(string);
            p6 p6VarB = p6.B(context);
            final N2 n2C = p6VarB.c();
            C1078f c1078f = p6VarB.f7517m.f7577c;
            n2C.f7003n.b(string, "Local AppMeasurementJobService called. action");
            p6VarB.e().q(new L5(q5D, p6VarB, new Runnable() { // from class: S5.N5
                @Override // java.lang.Runnable
                public final void run() {
                    Q5 q10 = q5D;
                    q10.getClass();
                    n2C.f7003n.a("AppMeasurementJobService processed last upload request.");
                    ((M5) q10.f7049a).c(jobParameters);
                }
            }));
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        C3247p.h(string);
        C1860s6 c1860s6C = C1860s6.c(context, null);
        Runnable runnable = new Runnable() { // from class: S5.O5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                Q5 q10 = q5D;
                q10.getClass();
                JobParameters jobParameters2 = jobParameters;
                int jobId = jobParameters2.getJobId();
                StringBuilder sb2 = new StringBuilder(String.valueOf(jobId).length() + 76);
                sb2.append("[sgtm] AppMeasurementJobService processed last Scion upload request. jobId: ");
                sb2.append(jobId);
                Log.v("FA", sb2.toString());
                ((M5) q10.f7049a).c(jobParameters2);
            }
        };
        c1860s6C.getClass();
        c1860s6C.a(new R5(c1860s6C, runnable));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(@NonNull JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(@NonNull Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }
}
