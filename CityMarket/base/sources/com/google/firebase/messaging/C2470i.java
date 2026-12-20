package com.google.firebase.messaging;

import W5.InterfaceC1238c;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.medallia.digital.mobilesdk.W0;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.google.firebase.messaging.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FcmBroadcastProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class C2470i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f22337c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static O f22338d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f22340b;

    public C2470i(Context context) {
        this.f22339a = context;
        this.f22340b = new androidx.profileinstaller.e();
    }

    public C2470i(Context context, ExecutorService executorService) {
        this.f22339a = context;
        this.f22340b = executorService;
    }

    public static Task<Integer> a(Context context, Intent intent, boolean z10) {
        O o10;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (f22337c) {
            try {
                if (f22338d == null) {
                    f22338d = new O(context, "com.google.firebase.MESSAGING_EVENT");
                }
                o10 = f22338d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z10) {
            return o10.b(intent).g(new androidx.profileinstaller.e(), new androidx.camera.camera2.pipe.internal.j(15));
        }
        if (C.a().c(context)) {
            synchronized (M.f22288b) {
                try {
                    M.a(context);
                    boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if (!booleanExtra) {
                        M.f22289c.a(M.f22287a);
                    }
                    o10.b(intent).addOnCompleteListener(new B.q(intent, 19));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            o10.b(intent);
        }
        return W5.m.e(-1);
    }

    public final Task<Integer> b(final Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        final Context context = this.f22339a;
        boolean z10 = context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z11 = (intent.getFlags() & 268435456) != 0;
        if (z10 && !z11) {
            return a(context, intent, z11);
        }
        Callable callable = new Callable() { // from class: com.google.firebase.messaging.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                ServiceInfo serviceInfo;
                String str2;
                int i10;
                ComponentName componentNameStartService;
                Context context2 = context;
                Intent intent2 = intent;
                C cA = C.a();
                cA.getClass();
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Starting service");
                }
                cA.f22214d.offer(intent2);
                Intent intent3 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent3.setPackage(context2.getPackageName());
                synchronized (cA) {
                    try {
                        str = cA.f22211a;
                        if (str == null) {
                            ResolveInfo resolveInfoResolveService = context2.getPackageManager().resolveService(intent3, 0);
                            if (resolveInfoResolveService == null || (serviceInfo = resolveInfoResolveService.serviceInfo) == null) {
                                Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                            } else if (!context2.getPackageName().equals(serviceInfo.packageName) || (str2 = serviceInfo.name) == null) {
                                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + W0.f24417c + serviceInfo.name);
                            } else {
                                if (str2.startsWith(".")) {
                                    cA.f22211a = context2.getPackageName() + serviceInfo.name;
                                } else {
                                    cA.f22211a = serviceInfo.name;
                                }
                                str = cA.f22211a;
                            }
                            str = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (str != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Restricting intent to a specific service: ".concat(str));
                    }
                    intent3.setClassName(context2.getPackageName(), str);
                }
                try {
                    if (cA.c(context2)) {
                        componentNameStartService = M.c(context2, intent3);
                    } else {
                        componentNameStartService = context2.startService(intent3);
                        Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
                    }
                    if (componentNameStartService == null) {
                        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                        i10 = 404;
                    } else {
                        i10 = -1;
                    }
                } catch (IllegalStateException e10) {
                    Log.e("FirebaseMessaging", "Failed to start service while in background: " + e10);
                    i10 = 402;
                } catch (SecurityException e11) {
                    Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e11);
                    i10 = 401;
                }
                return Integer.valueOf(i10);
            }
        };
        Executor executor = this.f22340b;
        return W5.m.c(executor, callable).h(executor, new InterfaceC1238c() { // from class: com.google.firebase.messaging.h
            @Override // W5.InterfaceC1238c
            public final Object then(Task task) {
                if (((Integer) task.getResult()).intValue() != 402) {
                    return task;
                }
                return C2470i.a(context, intent, z11).g(new androidx.profileinstaller.e(), new android.support.v4.media.session.c(11));
            }
        });
    }
}
