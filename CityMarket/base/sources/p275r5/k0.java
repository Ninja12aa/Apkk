package p275r5;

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
import p227o5.C3125b;
import p355w5.a;
import p370x5.i;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements ServiceConnection, n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f35605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IBinder f35608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j0 f35609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ComponentName f35610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m0 f35611g;

    public k0(m0 m0Var, j0 j0Var) {
        Objects.requireNonNull(m0Var);
        this.f35611g = m0Var;
        this.f35609e = j0Var;
        this.f35605a = new HashMap();
        this.f35606b = 2;
    }

    public final C3125b a(String str, Executor executor) {
        C3125b c3125b;
        try {
            Intent intentA = Y.a(this.f35611g.f35617e, this.f35609e);
            this.f35606b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(i.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                m0 m0Var = this.f35611g;
                a aVar = m0Var.f35619g;
                Context context = m0Var.f35617e;
                j0 j0Var = this.f35609e;
                boolean zD = aVar.d(context, str, intentA, this, 4225, executor);
                this.f35607c = zD;
                if (zD) {
                    m0Var.f35618f.sendMessageDelayed(m0Var.f35618f.obtainMessage(1, j0Var), m0Var.f35621i);
                    c3125b = C3125b.f33886f;
                } else {
                    this.f35606b = 2;
                    try {
                        m0Var.f35619g.c(m0Var.f35617e, this);
                    } catch (IllegalArgumentException unused) {
                    }
                    c3125b = new C3125b(16);
                }
                return c3125b;
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (W e10) {
            return e10.f35507a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m0 m0Var = this.f35611g;
        synchronized (m0Var.f35616d) {
            try {
                m0Var.f35618f.removeMessages(1, this.f35609e);
                this.f35608d = iBinder;
                this.f35610f = componentName;
                Iterator it = this.f35605a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f35606b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        m0 m0Var = this.f35611g;
        synchronized (m0Var.f35616d) {
            try {
                m0Var.f35618f.removeMessages(1, this.f35609e);
                this.f35608d = null;
                this.f35610f = componentName;
                Iterator it = this.f35605a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f35606b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
