package F2;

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

/* loaded from: classes.dex */
public final class M implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f1511a;

    /* renamed from: b, reason: collision with root package name */
    public int f1512b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1513c;

    /* renamed from: d, reason: collision with root package name */
    public IBinder f1514d;

    /* renamed from: e, reason: collision with root package name */
    public final L f1515e;

    /* renamed from: f, reason: collision with root package name */
    public ComponentName f1516f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ O f1517g;

    public M(O o6, L l6) {
        Objects.requireNonNull(o6);
        this.f1517g = o6;
        this.f1515e = l6;
        this.f1511a = new HashMap();
        this.f1512b = 2;
    }

    public final C2.b a(Executor executor, String str) {
        try {
            Intent a3 = E.a(this.f1517g.f1523b, this.f1515e);
            this.f1512b = 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(L2.g.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                O o6 = this.f1517g;
                K2.a aVar = o6.f1525d;
                Context context = o6.f1523b;
                L l6 = this.f1515e;
                try {
                    boolean d4 = aVar.d(context, str, a3, this, 4225, executor);
                    this.f1513c = d4;
                    if (d4) {
                        o6.f1524c.sendMessageDelayed(o6.f1524c.obtainMessage(1, l6), o6.f1527f);
                        C2.b bVar = C2.b.f805X;
                        StrictMode.setVmPolicy(vmPolicy);
                        return bVar;
                    }
                    this.f1512b = 2;
                    try {
                        o6.f1525d.c(o6.f1523b, this);
                    } catch (IllegalArgumentException unused) {
                    }
                    C2.b bVar2 = new C2.b(16, null, null);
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
        } catch (D e6) {
            return e6.f1494S;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        O o6 = this.f1517g;
        synchronized (o6.f1522a) {
            try {
                o6.f1524c.removeMessages(1, this.f1515e);
                this.f1514d = iBinder;
                this.f1516f = componentName;
                Iterator it = this.f1511a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f1512b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        O o6 = this.f1517g;
        synchronized (o6.f1522a) {
            try {
                o6.f1524c.removeMessages(1, this.f1515e);
                this.f1514d = null;
                this.f1516f = componentName;
                Iterator it = this.f1511a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f1512b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
