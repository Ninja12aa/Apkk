package com.google.android.gms.cloudmessaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class o implements ServiceConnection {

    /* renamed from: c, reason: collision with root package name */
    p f6994c;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ u f6997f;

    /* renamed from: a, reason: collision with root package name */
    int f6992a = 0;

    /* renamed from: b, reason: collision with root package name */
    final Messenger f6993b = new Messenger(new g2.e(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.gms.cloudmessaging.h
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            o oVar = o.this;
            int i6 = message.arg1;
            synchronized (oVar) {
                try {
                    r rVar = (r) oVar.f6996e.get(i6);
                    if (rVar == null) {
                        StringBuilder sb = new StringBuilder(50);
                        sb.append("Received response for unknown request: ");
                        sb.append(i6);
                        Log.w("MessengerIpcClient", sb.toString());
                        return true;
                    }
                    oVar.f6996e.remove(i6);
                    oVar.f();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        rVar.c(new s(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    rVar.a(data);
                    return true;
                } finally {
                }
            }
        }
    }));

    /* renamed from: d, reason: collision with root package name */
    final Queue f6995d = new ArrayDeque();

    /* renamed from: e, reason: collision with root package name */
    final SparseArray f6996e = new SparseArray();

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ o(u uVar, n nVar) {
        this.f6997f = uVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void a(int i6, String str) {
        b(i6, str, null);
    }

    final synchronized void b(int i6, String str, Throwable th) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                String valueOf = String.valueOf(str);
                if (valueOf.length() != 0) {
                    "Disconnected: ".concat(valueOf);
                }
            }
            int i7 = this.f6992a;
            if (i7 != 0) {
                if (i7 != 1 && i7 != 2) {
                    if (i7 != 3) {
                        return;
                    }
                    this.f6992a = 4;
                    return;
                }
                this.f6992a = 4;
                z1.a.b().c(u.a(this.f6997f), this);
                s sVar = new s(i6, str, th);
                Iterator it = this.f6995d.iterator();
                while (it.hasNext()) {
                    ((r) it.next()).c(sVar);
                }
                this.f6995d.clear();
                for (int i8 = 0; i8 < this.f6996e.size(); i8++) {
                    ((r) this.f6996e.valueAt(i8)).c(sVar);
                }
                this.f6996e.clear();
                return;
            }
            throw new IllegalStateException();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void c() {
        u.e(this.f6997f).execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.j
            @Override // java.lang.Runnable
            public final void run() {
                final r rVar;
                final o oVar = o.this;
                while (true) {
                    synchronized (oVar) {
                        try {
                            if (oVar.f6992a == 2) {
                                if (oVar.f6995d.isEmpty()) {
                                    oVar.f();
                                    return;
                                } else {
                                    rVar = (r) oVar.f6995d.poll();
                                    oVar.f6996e.put(rVar.f7000a, rVar);
                                    u.e(oVar.f6997f).schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.m
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            o.this.e(rVar.f7000a);
                                        }
                                    }, 30L, TimeUnit.SECONDS);
                                }
                            } else {
                                return;
                            }
                        } finally {
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        new StringBuilder(String.valueOf(rVar).length() + 8);
                    }
                    Context a7 = u.a(oVar.f6997f);
                    Messenger messenger = oVar.f6993b;
                    Message obtain = Message.obtain();
                    obtain.what = rVar.f7002c;
                    obtain.arg1 = rVar.f7000a;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", rVar.b());
                    bundle.putString("pkg", a7.getPackageName());
                    bundle.putBundle("data", rVar.f7003d);
                    obtain.setData(bundle);
                    try {
                        oVar.f6994c.a(obtain);
                    } catch (RemoteException e6) {
                        oVar.a(2, e6.getMessage());
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void d() {
        if (this.f6992a == 1) {
            a(1, "Timed out while binding");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void e(int i6) {
        r rVar = (r) this.f6996e.get(i6);
        if (rVar != null) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("Timing out request: ");
            sb.append(i6);
            Log.w("MessengerIpcClient", sb.toString());
            this.f6996e.remove(i6);
            rVar.c(new s(3, "Timed out waiting for response", null));
            f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void f() {
        if (this.f6992a == 2 && this.f6995d.isEmpty() && this.f6996e.size() == 0) {
            this.f6992a = 3;
            z1.a.b().c(u.a(this.f6997f), this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized boolean g(r rVar) {
        boolean z6;
        int i6 = this.f6992a;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    return false;
                }
                this.f6995d.add(rVar);
                c();
                return true;
            }
            this.f6995d.add(rVar);
            return true;
        }
        this.f6995d.add(rVar);
        if (this.f6992a == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.q(z6);
        this.f6992a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (!z1.a.b().a(u.a(this.f6997f), intent, this, 1)) {
                a(0, "Unable to bind to service");
            } else {
                u.e(this.f6997f).schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.this.d();
                    }
                }, 30L, TimeUnit.SECONDS);
            }
        } catch (SecurityException e6) {
            b(0, "Unable to bind to service", e6);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        u.e(this.f6997f).execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.l
            @Override // java.lang.Runnable
            public final void run() {
                o oVar = o.this;
                IBinder iBinder2 = iBinder;
                synchronized (oVar) {
                    if (iBinder2 == null) {
                        oVar.a(0, "Null service connection");
                        return;
                    }
                    try {
                        oVar.f6994c = new p(iBinder2);
                        oVar.f6992a = 2;
                        oVar.c();
                    } catch (RemoteException e6) {
                        oVar.a(0, e6.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        u.e(this.f6997f).execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.i
            @Override // java.lang.Runnable
            public final void run() {
                o.this.a(2, "Service disconnected");
            }
        });
    }
}
