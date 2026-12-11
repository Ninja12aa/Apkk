package com.google.android.gms.measurement;

import O0.a;
import U2.C0184d;
import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import g3.BinderC1413w0;
import g3.C1396q0;
import g3.InterfaceC1399r1;
import g3.N1;
import g3.W0;
import g3.X;
import r3.I;

/* loaded from: classes.dex */
public final class AppMeasurementService extends Service implements InterfaceC1399r1 {

    /* renamed from: S, reason: collision with root package name */
    public C0184d f8021S;

    @Override // g3.InterfaceC1399r1
    public final boolean a(int i5) {
        return stopSelfResult(i5);
    }

    @Override // g3.InterfaceC1399r1
    public final void b(Intent intent) {
        SparseArray sparseArray = a.f2802a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return;
        }
        SparseArray sparseArray2 = a.f2802a;
        synchronized (sparseArray2) {
            try {
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) sparseArray2.get(intExtra);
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

    @Override // g3.InterfaceC1399r1
    public final void c(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    public final C0184d d() {
        if (this.f8021S == null) {
            this.f8021S = new C0184d(25, this);
        }
        return this.f8021S;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        C0184d d4 = d();
        d4.getClass();
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BinderC1413w0(N1.C((Service) d4.f3142T));
        }
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(action)));
        return null;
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

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i5, int i6) {
        C0184d d4 = d();
        if (intent == null) {
            d4.getClass();
            Log.w("FA", "AppMeasurementService started with null intent");
            return 2;
        }
        Service service = (Service) d4.f3142T;
        X x6 = C1396q0.r(service, null, null, null).f9713X;
        C1396q0.i(x6);
        String action = intent.getAction();
        x6.f9403f0.c(Integer.valueOf(i6), "Local AppMeasurementService called. startId, action", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        W0 w02 = new W0(d4, i6, x6, intent);
        N1 C4 = N1.C(service);
        C4.k().L(new I(d4, C4, w02));
        return 2;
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
