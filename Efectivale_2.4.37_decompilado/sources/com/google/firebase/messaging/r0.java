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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class r0 {

    /* renamed from: e, reason: collision with root package name */
    private static r0 f11092e;

    /* renamed from: a, reason: collision with root package name */
    private String f11093a = null;

    /* renamed from: b, reason: collision with root package name */
    private Boolean f11094b = null;

    /* renamed from: c, reason: collision with root package name */
    private Boolean f11095c = null;

    /* renamed from: d, reason: collision with root package name */
    private final Queue f11096d = new ArrayDeque();

    private r0() {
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
                startService = b1.e(context, intent);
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
    public static synchronized r0 b() {
        r0 r0Var;
        synchronized (r0.class) {
            try {
                if (f11092e == null) {
                    f11092e = new r0();
                }
                r0Var = f11092e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return r0Var;
    }

    private synchronized String f(Context context, Intent intent) {
        ServiceInfo serviceInfo;
        String str;
        String str2;
        try {
            String str3 = this.f11093a;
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
                        this.f11093a = str2;
                    } else {
                        this.f11093a = serviceInfo.name;
                    }
                    return this.f11093a;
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
        return (Intent) this.f11096d.poll();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d(Context context) {
        boolean z6;
        if (this.f11095c == null) {
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f11095c = Boolean.valueOf(z6);
        }
        this.f11094b.booleanValue();
        return this.f11095c.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e(Context context) {
        boolean z6;
        if (this.f11094b == null) {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f11094b = Boolean.valueOf(z6);
        }
        this.f11094b.booleanValue();
        return this.f11094b.booleanValue();
    }

    public int g(Context context, Intent intent) {
        this.f11096d.offer(intent);
        Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
        intent2.setPackage(context.getPackageName());
        return a(context, intent2);
    }
}
