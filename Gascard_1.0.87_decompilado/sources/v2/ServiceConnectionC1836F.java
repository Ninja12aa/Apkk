package v2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v2.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC1836F implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f13717a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public int f13718b = 2;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13719c;

    /* renamed from: d, reason: collision with root package name */
    public IBinder f13720d;

    /* renamed from: e, reason: collision with root package name */
    public final C1835E f13721e;

    /* renamed from: f, reason: collision with root package name */
    public ComponentName f13722f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1838H f13723g;

    public ServiceConnectionC1836F(C1838H c1838h, C1835E c1835e) {
        this.f13723g = c1838h;
        this.f13721e = c1835e;
    }

    public final s2.b a(String str, Executor executor) {
        try {
            Intent a6 = x.a(this.f13723g.f13729b, this.f13721e);
            this.f13718b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(C2.f.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                C1838H c1838h = this.f13723g;
                B2.a aVar = c1838h.f13731d;
                Context context = c1838h.f13729b;
                C1835E c1835e = this.f13721e;
                try {
                    boolean c6 = aVar.c(context, str, a6, this, 4225, executor);
                    this.f13719c = c6;
                    if (c6) {
                        c1838h.f13730c.sendMessageDelayed(c1838h.f13730c.obtainMessage(1, c1835e), c1838h.f13733f);
                        s2.b bVar = s2.b.f12763Y;
                        StrictMode.setVmPolicy(vmPolicy);
                        return bVar;
                    }
                    this.f13718b = 2;
                    try {
                        c1838h.f13731d.b(c1838h.f13729b, this);
                    } catch (IllegalArgumentException unused) {
                    }
                    s2.b bVar2 = new s2.b(16, null, null);
                    StrictMode.setVmPolicy(vmPolicy);
                    return bVar2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    StrictMode.setVmPolicy(vmPolicy);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (w e5) {
            return e5.f13832H;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C1838H c1838h = this.f13723g;
        synchronized (c1838h.f13728a) {
            try {
                c1838h.f13730c.removeMessages(1, this.f13721e);
                this.f13720d = iBinder;
                this.f13722f = componentName;
                Iterator it = this.f13717a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f13718b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C1838H c1838h = this.f13723g;
        synchronized (c1838h.f13728a) {
            try {
                c1838h.f13730c.removeMessages(1, this.f13721e);
                this.f13720d = null;
                this.f13722f = componentName;
                Iterator it = this.f13717a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f13718b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
