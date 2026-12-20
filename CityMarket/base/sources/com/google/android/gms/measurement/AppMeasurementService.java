package com.google.android.gms.measurement;

import S5.C1178s3;
import S5.L5;
import S5.M5;
import S5.N2;
import S5.Q5;
import S5.U3;
import S5.p6;
import android.app.Service;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import p017b1.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementService extends Service implements M5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Q5 f19460a;

    @Override // S5.M5
    public final boolean a(int i10) {
        return stopSelfResult(i10);
    }

    @Override // S5.M5
    public final void b(@NonNull Intent intent) {
        SparseArray<PowerManager.WakeLock> sparseArray = a.f16187a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return;
        }
        SparseArray<PowerManager.WakeLock> sparseArray2 = a.f16187a;
        synchronized (sparseArray2) {
            try {
                PowerManager.WakeLock wakeLock = sparseArray2.get(intExtra);
                if (wakeLock != null) {
                    wakeLock.release();
                    sparseArray2.remove(intExtra);
                } else {
                    Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // S5.M5
    public final void c(@NonNull JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    public final Q5 d() {
        if (this.f19460a == null) {
            this.f19460a = new Q5(this);
        }
        return this.f19460a;
    }

    @Override // android.app.Service
    public final IBinder onBind(@NonNull Intent intent) {
        Q5 q5D = d();
        q5D.getClass();
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new U3(p6.B(q5D.f7049a), null);
        }
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(action)));
        return null;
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

    @Override // android.app.Service
    public final int onStartCommand(@NonNull final Intent intent, int i10, final int i11) {
        final Q5 q5D = d();
        if (intent == null) {
            q5D.getClass();
            Log.w("FA", "AppMeasurementService started with null intent");
            return 2;
        }
        Context context = q5D.f7049a;
        final N2 n10 = C1178s3.a(context, null, null, null).f7580f;
        C1178s3.m(n10);
        String action = intent.getAction();
        n10.f7003n.c(Integer.valueOf(i11), action, "Local AppMeasurementService called. startId, action");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        Runnable runnable = new Runnable() { // from class: S5.P5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = q5D.f7049a;
                M5 m10 = (M5) context2;
                int i12 = i11;
                if (m10.a(i12)) {
                    n10.f7003n.b(Integer.valueOf(i12), "Local AppMeasurementService processed last upload request. StartId");
                    N2 n11 = C1178s3.a(context2, null, null, null).f7580f;
                    C1178s3.m(n11);
                    n11.f7003n.a("Completed wakeful intent.");
                    m10.b(intent);
                }
            }
        };
        p6 p6VarB = p6.B(context);
        p6VarB.e().q(new L5(q5D, p6VarB, runnable));
        return 2;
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
