package com.google.android.gms.measurement;

import S5.C1082f3;
import S5.C1178s3;
import S5.InterfaceC1074e3;
import S5.N2;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.medallia.digital.mobilesdk.C2527f4;
import p017b1.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementReceiver extends a implements InterfaceC1074e3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1082f3 f19459c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NonNull Context context, @NonNull Intent intent) {
        if (this.f19459c == null) {
            this.f19459c = new C1082f3(this);
        }
        C1082f3 c1082f3 = this.f19459c;
        c1082f3.getClass();
        N2 n10 = C1178s3.a(context, null, null, null).f7580f;
        C1178s3.m(n10);
        if (intent == null) {
            n10.f6998i.a("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        n10.f7003n.b(action, "Local receiver got");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                n10.f6998i.a("Install Referrer Broadcasts are deprecated");
                return;
            }
            return;
        }
        Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
        className.setAction("com.google.android.gms.measurement.UPLOAD");
        n10.f7003n.a("Starting wakeful intent.");
        ((AppMeasurementReceiver) c1082f3.f7286a).getClass();
        SparseArray<PowerManager.WakeLock> sparseArray = a.f16187a;
        synchronized (sparseArray) {
            try {
                int i10 = a.f16188b;
                int i11 = i10 + 1;
                a.f16188b = i11;
                if (i11 <= 0) {
                    a.f16188b = 1;
                }
                className.putExtra("androidx.contentpager.content.wakelockid", i10);
                ComponentName componentNameStartService = context.startService(className);
                if (componentNameStartService == null) {
                    return;
                }
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + componentNameStartService.flattenToShortString());
                wakeLockNewWakeLock.setReferenceCounted(false);
                wakeLockNewWakeLock.acquire(C2527f4.b.f24736b);
                sparseArray.put(i10, wakeLockNewWakeLock);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
