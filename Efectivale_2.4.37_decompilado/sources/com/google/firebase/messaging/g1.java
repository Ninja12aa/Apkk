package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.firebase.messaging.g1;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class g1 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final Context f11050a;

    /* renamed from: b, reason: collision with root package name */
    private final Intent f11051b;

    /* renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f11052c;

    /* renamed from: d, reason: collision with root package name */
    private final Queue f11053d;

    /* renamed from: e, reason: collision with root package name */
    private WithinAppServiceBinder f11054e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f11055f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final Intent f11056a;

        /* renamed from: b, reason: collision with root package name */
        private final com.google.android.gms.tasks.d f11057b = new com.google.android.gms.tasks.d();

        a(Intent intent) {
            this.f11056a = intent;
        }

        void a(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> schedule = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.firebase.messaging.f1
                @Override // java.lang.Runnable
                public final void run() {
                    g1.a.this.d();
                }
            }, 9000L, TimeUnit.MILLISECONDS);
            c().c(scheduledExecutorService, new OnCompleteListener() { // from class: com.google.firebase.messaging.e1
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void a(com.google.android.gms.tasks.c cVar) {
                    schedule.cancel(false);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b() {
            this.f11057b.e(null);
        }

        com.google.android.gms.tasks.c c() {
            return this.f11057b.a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public /* synthetic */ void d() {
            String action = this.f11056a.getAction();
            StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 61);
            sb.append("Service took too long to process intent: ");
            sb.append(action);
            sb.append(" App may get closed.");
            Log.w("FirebaseMessaging", sb.toString());
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g1(Context context, String str) {
        this(context, "com.google.firebase.MESSAGING_EVENT", new ScheduledThreadPoolExecutor(0, new b2.b("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    private void a() {
        while (!this.f11053d.isEmpty()) {
            ((a) this.f11053d.poll()).b();
        }
    }

    private synchronized void b() {
        while (!this.f11053d.isEmpty()) {
            try {
                WithinAppServiceBinder withinAppServiceBinder = this.f11054e;
                if (withinAppServiceBinder != null && withinAppServiceBinder.isBinderAlive()) {
                    this.f11054e.b((a) this.f11053d.poll());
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
        if (!this.f11055f) {
            this.f11055f = true;
            try {
            } catch (SecurityException e6) {
                Log.e("FirebaseMessaging", "Exception while binding the service", e6);
            }
            if (z1.a.b().a(this.f11050a, this.f11051b, this, 65)) {
                return;
            }
            Log.e("FirebaseMessaging", "binding to the service failed");
            this.f11055f = false;
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized com.google.android.gms.tasks.c c(Intent intent) {
        a aVar;
        aVar = new a(intent);
        aVar.a(this.f11052c);
        this.f11053d.add(aVar);
        b();
        return aVar.c();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                "onServiceConnected: ".concat(String.valueOf(componentName));
            }
            this.f11055f = false;
            if (!(iBinder instanceof WithinAppServiceBinder)) {
                Log.e("FirebaseMessaging", "Invalid service connection: ".concat(String.valueOf(iBinder)));
                a();
            } else {
                this.f11054e = (WithinAppServiceBinder) iBinder;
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

    g1(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f11053d = new ArrayDeque();
        this.f11055f = false;
        Context applicationContext = context.getApplicationContext();
        this.f11050a = applicationContext;
        this.f11051b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f11052c = scheduledExecutorService;
    }
}
