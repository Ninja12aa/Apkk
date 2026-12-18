package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class s0 {

    /* renamed from: e, reason: collision with root package name */
    private static s0 f11103e;

    /* renamed from: a, reason: collision with root package name */
    private String f11104a = null;

    /* renamed from: b, reason: collision with root package name */
    private Boolean f11105b = null;

    /* renamed from: c, reason: collision with root package name */
    private Boolean f11106c = null;

    /* renamed from: d, reason: collision with root package name */
    private final Queue f11107d = new ArrayDeque();

    private s0() {
    }

    private int a(Context context, Intent intent) {
        ComponentName startService;
        String f6 = f(context, intent);
        if (f6 != null) {
            if (Log.isLoggable("FirebaseMessaging", 3) && f6.length() != 0) {
                "Restricting intent to a specific service: ".concat(f6);
            }
            intent.setClassName(context.getPackageName(), f6);
        }
        try {
            if (e(context)) {
                startService = c1.e(context, intent);
            } else {
                startService = context.startService(intent);
            }
            if (startService == null) {
                Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                return 404;
            }
            return -1;
        } catch (IllegalStateException e6) {
            Log.e("FirebaseMessaging", "Failed to start service while in background: ".concat(e6.toString()));
            return 402;
        } catch (SecurityException e7) {
            Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e7);
            return ErrorResponseEnum.SESSION_EXPIRED;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized s0 b() {
        s0 s0Var;
        synchronized (s0.class) {
            try {
                if (f11103e == null) {
                    f11103e = new s0();
                }
                s0Var = f11103e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return s0Var;
    }

    private synchronized String f(Context context, Intent intent) {
        ServiceInfo serviceInfo;
        String str;
        String str2;
        try {
            String str3 = this.f11104a;
            if (str3 != null) {
                return str3;
            }
            ResolveInfo resolveService = context.getPackageManager().resolveService(intent, 0);
            if (resolveService != null && (serviceInfo = resolveService.serviceInfo) != null) {
                if (context.getPackageName().equals(serviceInfo.packageName) && (str = serviceInfo.name) != null) {
                    if (str.startsWith(".")) {
                        String valueOf = String.valueOf(context.getPackageName());
                        String valueOf2 = String.valueOf(serviceInfo.name);
                        if (valueOf2.length() != 0) {
                            str2 = valueOf.concat(valueOf2);
                        } else {
                            str2 = new String(valueOf);
                        }
                        this.f11104a = str2;
                    } else {
                        this.f11104a = serviceInfo.name;
                    }
                    return this.f11104a;
                }
                String str4 = serviceInfo.packageName;
                String str5 = serviceInfo.name;
                StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 94 + String.valueOf(str5).length());
                sb.append("Error resolving target intent service, skipping classname enforcement. Resolved service was: ");
                sb.append(str4);
                sb.append("/");
                sb.append(str5);
                Log.e("FirebaseMessaging", sb.toString());
                return null;
            }
            Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Intent c() {
        return (Intent) this.f11107d.poll();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d(Context context) {
        boolean z6;
        if (this.f11106c == null) {
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f11106c = Boolean.valueOf(z6);
        }
        this.f11105b.booleanValue();
        return this.f11106c.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e(Context context) {
        boolean z6;
        if (this.f11105b == null) {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f11105b = Boolean.valueOf(z6);
        }
        this.f11105b.booleanValue();
        return this.f11105b.booleanValue();
    }

    public int g(Context context, Intent intent) {
        this.f11107d.offer(intent);
        Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
        intent2.setPackage(context.getPackageName());
        return a(context, intent2);
    }
}
