package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import u3.C1283b;

/* loaded from: classes.dex */
public final class N implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f10127a;

    /* renamed from: b, reason: collision with root package name */
    public int f10128b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10129c;

    /* renamed from: d, reason: collision with root package name */
    public IBinder f10130d;

    /* renamed from: e, reason: collision with root package name */
    public final M f10131e;

    /* renamed from: f, reason: collision with root package name */
    public ComponentName f10132f;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ P f10133t;

    public N(P p9, M m) {
        Objects.requireNonNull(p9);
        this.f10133t = p9;
        this.f10131e = m;
        this.f10127a = new HashMap();
        this.f10128b = 2;
    }

    public final C1283b a(String str, Executor executor) {
        try {
            Intent a2 = F.a(this.f10133t.f10136e, this.f10131e);
            this.f10128b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(B3.h.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                P p9 = this.f10133t;
                A3.b bVar = p9.f10138g;
                Context context = p9.f10136e;
                M m = this.f10131e;
                try {
                    boolean c3 = bVar.c(context, str, a2, this, 4225, executor);
                    this.f10129c = c3;
                    if (c3) {
                        p9.f10137f.sendMessageDelayed(p9.f10137f.obtainMessage(1, m), p9.f10140i);
                        C1283b c1283b = C1283b.f16530e;
                        StrictMode.setVmPolicy(vmPolicy);
                        return c1283b;
                    }
                    this.f10128b = 2;
                    try {
                        p9.f10138g.b(p9.f10136e, this);
                    } catch (IllegalArgumentException unused) {
                    }
                    C1283b c1283b2 = new C1283b(16);
                    StrictMode.setVmPolicy(vmPolicy);
                    return c1283b2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    StrictMode.setVmPolicy(vmPolicy);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (E e9) {
            return e9.f10109a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        P p9 = this.f10133t;
        synchronized (p9.f10135d) {
            try {
                p9.f10137f.removeMessages(1, this.f10131e);
                this.f10130d = iBinder;
                this.f10132f = componentName;
                Iterator it = this.f10127a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f10128b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        P p9 = this.f10133t;
        synchronized (p9.f10135d) {
            try {
                p9.f10137f.removeMessages(1, this.f10131e);
                this.f10130d = null;
                this.f10132f = componentName;
                Iterator it = this.f10127a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f10128b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
