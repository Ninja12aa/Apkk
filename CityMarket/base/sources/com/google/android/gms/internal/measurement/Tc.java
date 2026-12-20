package com.google.android.gms.internal.measurement;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import io.flutter.Build;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Tc extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile C1714jc f17722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Sc f17723b;

    @SuppressLint({"UnprotectedReceiver"})
    @TargetApi(Build.API_LEVELS.API_33)
    public static void a(Context context, C1714jc c1714jc, Sc sc2) {
        if (f17723b == null) {
            synchronized (Tc.class) {
                try {
                    if (f17723b == null) {
                        if (c1714jc != null && !Objects.equals(context.getPackageName(), "com.google.android.gms")) {
                            if (android.os.Build.VERSION.SDK_INT >= 33) {
                                context.registerReceiver(new Tc(), new IntentFilter("com.google.android.gms.phenotype.UPDATE"), 2);
                            } else {
                                context.registerReceiver(new Tc(), new IntentFilter("com.google.android.gms.phenotype.UPDATE"));
                            }
                            f17722a = c1714jc;
                        }
                        f17723b = sc2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("com.google.android.gms.phenotype.PACKAGE_NAME");
        if (stringExtra == null) {
            return;
        }
        if (stringExtra.contains("../") || stringExtra.contains("/..")) {
            StringBuilder sb2 = new StringBuilder(stringExtra.length() + 68);
            sb2.append("Got an invalid config package for P/H that includes '..': ");
            sb2.append(stringExtra);
            sb2.append(". Exiting.");
            Log.w("PhUpdateBroadcastRecv", sb2.toString());
            return;
        }
        C1714jc c1714jc = f17722a;
        if (c1714jc == null) {
            Log.w("PhUpdateBroadcastRecv", "No callback registered for P/H UPDATE broadcast. Exiting.");
            return;
        }
        Wb wb2 = (Wb) c1714jc.f18098a.f18185a.get(stringExtra);
        if (wb2 != null) {
            int i10 = C1765mc.f18164a;
            wb2.f17799a.b();
        }
    }
}
