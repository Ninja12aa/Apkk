package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.firebase.messaging.h1;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class h1 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final Context f11066a;

    /* renamed from: b, reason: collision with root package name */
    private final Intent f11067b;

    /* renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f11068c;

    /* renamed from: d, reason: collision with root package name */
    private final Queue f11069d;

    /* renamed from: e, reason: collision with root package name */
    private WithinAppServiceBinder f11070e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f11071f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final Intent f11072a;

        /* renamed from: b, reason: collision with root package name */
        private final com.google.android.gms.tasks.d f11073b = new com.google.android.gms.tasks.d();

        a(Intent intent) {
            this.f11072a = intent;
        }

        void a(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> schedule = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.firebase.messaging.g1
                @Override // java.lang.Runnable
                public final void run() {
                    h1.a.this.d();
                }
            }, 9000L, TimeUnit.MILLISECONDS);
            c().c(scheduledExecutorService, new OnCompleteListener() { // from class: com.google.firebase.messaging.f1
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void a(com.google.android.gms.tasks.c cVar) {
                    schedule.cancel(false);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b() {
            this.f11073b.e(null);
        }

        com.google.android.gms.tasks.c c() {
            return this.f11073b.a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public /* synthetic */ void d() {
            String action = this.f11072a.getAction();
            StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 61);
            sb.append("Service took too long to process intent: ");
            sb.append(action);
            sb.append(" App may get closed.");
            Log.w("FirebaseMessaging", sb.toString());
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h1(Context context, String str) {
        this(context, "com.google.firebase.MESSAGING_EVENT", new ScheduledThreadPoolExecutor(0, new b2.b("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    private void a() {
        while (!this.f11069d.isEmpty()) {
            ((a) this.f11069d.poll()).b();
        }
    }

    private synchronized void b() {
        while (!this.f11069d.isEmpty()) {
            try {
                WithinAppServiceBinder withinAppServiceBinder = this.f11070e;
                if (withinAppServiceBinder != null && withinAppServiceBinder.isBinderAlive()) {
                    this.f11070e.b((a) this.f11069d.poll());
                } else {
                    d();
                    return;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void d() {
        if (!this.f11071f) {
            this.f11071f = true;
            try {
            } catch (SecurityException e6) {
                Log.e("FirebaseMessaging", "Exception while binding the service", e6);
            }
            if (z1.a.b().a(this.f11066a, this.f11067b, this, 65)) {
                return;
            }
            Log.e("FirebaseMessaging", "binding to the service failed");
            this.f11071f = false;
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized com.google.android.gms.tasks.c c(Intent intent) {
        a aVar;
        aVar = new a(intent);
        aVar.a(this.f11068c);
        this.f11069d.add(aVar);
        b();
        return aVar.c();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                "onServiceConnected: ".concat(String.valueOf(componentName));
            }
            this.f11071f = false;
            if (!(iBinder instanceof WithinAppServiceBinder)) {
                Log.e("FirebaseMessaging", "Invalid service connection: ".concat(String.valueOf(iBinder)));
                a();
            } else {
                this.f11070e = (WithinAppServiceBinder) iBinder;
                b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            "onServiceDisconnected: ".concat(String.valueOf(componentName));
        }
        b();
    }

    h1(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f11069d = new ArrayDeque();
        this.f11071f = false;
        Context applicationContext = context.getApplicationContext();
        this.f11066a = applicationContext;
        this.f11067b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f11068c = scheduledExecutorService;
    }
}
