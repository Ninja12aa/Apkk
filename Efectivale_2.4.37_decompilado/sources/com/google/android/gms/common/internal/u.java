package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import t1.c0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class u implements ServiceConnection, zzt {

    /* renamed from: a, reason: collision with root package name */
    private final Map f7459a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private int f7460b = 2;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7461c;

    /* renamed from: d, reason: collision with root package name */
    private IBinder f7462d;

    /* renamed from: e, reason: collision with root package name */
    private final c0 f7463e;

    /* renamed from: f, reason: collision with root package name */
    private ComponentName f7464f;

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ w f7465g;

    public u(w wVar, c0 c0Var) {
        this.f7465g = wVar;
        this.f7463e = c0Var;
    }

    public final int a() {
        return this.f7460b;
    }

    public final ComponentName b() {
        return this.f7464f;
    }

    public final IBinder c() {
        return this.f7462d;
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f7459a.put(serviceConnection, serviceConnection2);
    }

    public final void e(String str, Executor executor) {
        z1.a aVar;
        Context context;
        c0 c0Var;
        Context context2;
        z1.a aVar2;
        Context context3;
        Handler handler;
        Handler handler2;
        long j6;
        this.f7460b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (a2.m.l()) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            w wVar = this.f7465g;
            aVar = wVar.f7471j;
            context = wVar.f7468g;
            c0Var = this.f7463e;
            context2 = wVar.f7468g;
        } catch (Throwable th) {
            th = th;
        }
        try {
            boolean d6 = aVar.d(context, str, c0Var.b(context2), this, 4225, executor);
            this.f7461c = d6;
            if (d6) {
                handler = this.f7465g.f7469h;
                Message obtainMessage = handler.obtainMessage(1, this.f7463e);
                handler2 = this.f7465g.f7469h;
                j6 = this.f7465g.f7473l;
                handler2.sendMessageDelayed(obtainMessage, j6);
            } else {
                this.f7460b = 2;
                try {
                    w wVar2 = this.f7465g;
                    aVar2 = wVar2.f7471j;
                    context3 = wVar2.f7468g;
                    aVar2.c(context3, this);
                } catch (IllegalArgumentException unused) {
                }
            }
            StrictMode.setVmPolicy(vmPolicy);
        } catch (Throwable th2) {
            th = th2;
            Throwable th3 = th;
            StrictMode.setVmPolicy(vmPolicy);
            throw th3;
        }
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.f7459a.remove(serviceConnection);
    }

    public final void g(String str) {
        Handler handler;
        z1.a aVar;
        Context context;
        c0 c0Var = this.f7463e;
        handler = this.f7465g.f7469h;
        handler.removeMessages(1, c0Var);
        w wVar = this.f7465g;
        aVar = wVar.f7471j;
        context = wVar.f7468g;
        aVar.c(context, this);
        this.f7461c = false;
        this.f7460b = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.f7459a.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.f7459a.isEmpty();
    }

    public final boolean j() {
        return this.f7461c;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.f7465g.f7467f;
        synchronized (hashMap) {
            try {
                handler = this.f7465g.f7469h;
                handler.removeMessages(1, this.f7463e);
                this.f7462d = iBinder;
                this.f7464f = componentName;
                Iterator it = this.f7459a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f7460b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        HashMap hashMap;
        Handler handler;
        hashMap = this.f7465g.f7467f;
        synchronized (hashMap) {
            try {
                handler = this.f7465g.f7469h;
                handler.removeMessages(1, this.f7463e);
                this.f7462d = null;
                this.f7464f = componentName;
                Iterator it = this.f7459a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f7460b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
