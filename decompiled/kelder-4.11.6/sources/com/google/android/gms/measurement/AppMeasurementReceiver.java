package com.google.android.gms.measurement;

import O0.a;
import U2.C0184d;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import g3.C1396q0;
import g3.X;

/* loaded from: classes.dex */
public final class AppMeasurementReceiver extends a {

    /* renamed from: c, reason: collision with root package name */
    public C0184d f8020c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.f8020c == null) {
            this.f8020c = new C0184d(22, this);
        }
        C0184d c0184d = this.f8020c;
        c0184d.getClass();
        X x6 = C1396q0.r(context, null, null, null).f9713X;
        C1396q0.i(x6);
        if (intent == null) {
            x6.f9398a0.a("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        x6.f9403f0.b(action, "Local receiver got");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                x6.f9398a0.a("Install Referrer Broadcasts are deprecated");
                return;
            }
            return;
        }
        Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
        className.setAction("com.google.android.gms.measurement.UPLOAD");
        x6.f9403f0.a("Starting wakeful intent.");
        ((AppMeasurementReceiver) c0184d.f3142T).getClass();
        SparseArray sparseArray = a.f2802a;
        synchronized (sparseArray) {
            try {
                int i5 = a.f2803b;
                int i6 = i5 + 1;
                a.f2803b = i6;
                if (i6 <= 0) {
                    a.f2803b = 1;
                }
                className.putExtra("androidx.contentpager.content.wakelockid", i5);
                ComponentName startService = context.startService(className);
                if (startService == null) {
                    return;
                }
                PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + startService.flattenToShortString());
                newWakeLock.setReferenceCounted(false);
                newWakeLock.acquire(60000L);
                sparseArray.put(i5, newWakeLock);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
