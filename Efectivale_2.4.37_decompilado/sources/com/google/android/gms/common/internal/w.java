package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;
import t1.c0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class w extends c {

    /* renamed from: f, reason: collision with root package name */
    private final HashMap f7467f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    private final Context f7468g;

    /* renamed from: h, reason: collision with root package name */
    private volatile Handler f7469h;

    /* renamed from: i, reason: collision with root package name */
    private final v f7470i;

    /* renamed from: j, reason: collision with root package name */
    private final z1.a f7471j;

    /* renamed from: k, reason: collision with root package name */
    private final long f7472k;

    /* renamed from: l, reason: collision with root package name */
    private final long f7473l;

    /* renamed from: m, reason: collision with root package name */
    private volatile Executor f7474m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(Context context, Looper looper, Executor executor) {
        v vVar = new v(this, null);
        this.f7470i = vVar;
        this.f7468g = context.getApplicationContext();
        this.f7469h = new h2.e(looper, vVar);
        this.f7471j = z1.a.b();
        this.f7472k = 5000L;
        this.f7473l = 300000L;
        this.f7474m = executor;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final void c(c0 c0Var, ServiceConnection serviceConnection, String str) {
        t1.e.n(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f7467f) {
            try {
                u uVar = (u) this.f7467f.get(c0Var);
                if (uVar != null) {
                    if (uVar.h(serviceConnection)) {
                        uVar.f(serviceConnection, str);
                        if (uVar.i()) {
                            this.f7469h.sendMessageDelayed(this.f7469h.obtainMessage(0, c0Var), this.f7472k);
                        }
                    } else {
                        throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + c0Var.toString());
                    }
                } else {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + c0Var.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.c
    public final boolean e(c0 c0Var, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean j6;
        t1.e.n(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f7467f) {
            try {
                u uVar = (u) this.f7467f.get(c0Var);
                if (executor == null) {
                    executor = this.f7474m;
                }
                if (uVar == null) {
                    uVar = new u(this, c0Var);
                    uVar.d(serviceConnection, serviceConnection, str);
                    uVar.e(str, executor);
                    this.f7467f.put(c0Var, uVar);
                } else {
                    this.f7469h.removeMessages(0, c0Var);
                    if (!uVar.h(serviceConnection)) {
                        uVar.d(serviceConnection, serviceConnection, str);
                        int a7 = uVar.a();
                        if (a7 != 1) {
                            if (a7 == 2) {
                                uVar.e(str, executor);
                            }
                        } else {
                            serviceConnection.onServiceConnected(uVar.b(), uVar.c());
                        }
                    } else {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + c0Var.toString());
                    }
                }
                j6 = uVar.j();
            } catch (Throwable th) {
                throw th;
            }
        }
        return j6;
    }
}
