package com.google.firebase.messaging;

import W5.C1246k;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: WithinAppServiceConnection.java */
/* JADX INFO: loaded from: classes.dex */
public class O implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f22293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f22294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f22295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public N f22296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22297f;

    /* JADX INFO: compiled from: WithinAppServiceConnection.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Intent f22298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1246k<Void> f22299b = new C1246k<>();

        public a(Intent intent) {
            this.f22298a = intent;
        }
    }

    public O(Context context, String str) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new p386y5.b("Firebase-FirebaseInstanceIdServiceConnection"));
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this(context, str, scheduledThreadPoolExecutor);
    }

    public O(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f22295d = new ArrayDeque();
        this.f22297f = false;
        Context applicationContext = context.getApplicationContext();
        this.f22292a = applicationContext;
        this.f22293b = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f22294c = scheduledExecutorService;
    }

    public final synchronized void a() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f22295d.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                N n10 = this.f22296e;
                if (n10 == null || !n10.isBinderAlive()) {
                    c();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f22296e.a((a) this.f22295d.poll());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized W5.K b(Intent intent) {
        a aVar;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            aVar = new a(intent);
            ScheduledExecutorService scheduledExecutorService = this.f22294c;
            aVar.f22299b.f8920a.b(scheduledExecutorService, new B.q(scheduledExecutorService.schedule(new F6.m(aVar, 22), 20L, TimeUnit.SECONDS), 20));
            this.f22295d.add(aVar);
            a();
        } catch (Throwable th) {
            throw th;
        }
        return aVar.f22299b.f8920a;
    }

    public final void c() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb2 = new StringBuilder("binder is dead. start connection? ");
            sb2.append(!this.f22297f);
            Log.d("FirebaseMessaging", sb2.toString());
        }
        if (this.f22297f) {
            return;
        }
        this.f22297f = true;
        try {
            if (p355w5.a.b().a(this.f22292a, this.f22293b, this, 65)) {
                return;
            } else {
                Log.e("FirebaseMessaging", "binding to the service failed");
            }
            while (true) {
                ArrayDeque arrayDeque = this.f22295d;
                if (arrayDeque.isEmpty()) {
                    return;
                } else {
                    ((a) arrayDeque.poll()).f22299b.d(null);
                }
            }
        } catch (SecurityException e10) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e10);
        }
        this.f22297f = false;
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f22297f = false;
            if (iBinder instanceof N) {
                this.f22296e = (N) iBinder;
                a();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            while (true) {
                ArrayDeque arrayDeque = this.f22295d;
                if (arrayDeque.isEmpty()) {
                    return;
                } else {
                    ((a) arrayDeque.poll()).f22299b.d(null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        a();
    }
}
