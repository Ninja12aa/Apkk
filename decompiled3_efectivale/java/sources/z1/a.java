package z1;

import a2.m;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.util.Log;
import c2.c;
import com.google.android.gms.common.internal.zzt;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import t1.e;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    private static final Object f15541b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static volatile a f15542c;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f15543a = new ConcurrentHashMap();

    private a() {
    }

    public static a b() {
        if (f15542c == null) {
            synchronized (f15541b) {
                try {
                    if (f15542c == null) {
                        f15542c = new a();
                    }
                } finally {
                }
            }
        }
        a aVar = f15542c;
        e.m(aVar);
        return aVar;
    }

    private static void e(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    private final boolean f(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i6, boolean z6, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((c.a(context).c(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (g(serviceConnection)) {
            ServiceConnection serviceConnection2 = (ServiceConnection) this.f15543a.putIfAbsent(serviceConnection, serviceConnection);
            if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
                Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
            }
            try {
                boolean h6 = h(context, intent, serviceConnection, i6, executor);
                if (!h6) {
                    return false;
                }
                return h6;
            } finally {
                this.f15543a.remove(serviceConnection, serviceConnection);
            }
        }
        return h(context, intent, serviceConnection, i6, executor);
    }

    private static boolean g(ServiceConnection serviceConnection) {
        if (!(serviceConnection instanceof zzt)) {
            return true;
        }
        return false;
    }

    private static final boolean h(Context context, Intent intent, ServiceConnection serviceConnection, int i6, Executor executor) {
        if (executor == null) {
            executor = null;
        }
        if (m.j() && executor != null) {
            return context.bindService(intent, i6, executor, serviceConnection);
        }
        return context.bindService(intent, serviceConnection, i6);
    }

    public boolean a(Context context, Intent intent, ServiceConnection serviceConnection, int i6) {
        return f(context, context.getClass().getName(), intent, serviceConnection, i6, true, null);
    }

    public void c(Context context, ServiceConnection serviceConnection) {
        if (g(serviceConnection) && this.f15543a.containsKey(serviceConnection)) {
            try {
                e(context, (ServiceConnection) this.f15543a.get(serviceConnection));
                return;
            } finally {
                this.f15543a.remove(serviceConnection);
            }
        }
        e(context, serviceConnection);
    }

    public final boolean d(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i6, Executor executor) {
        return f(context, str, intent, serviceConnection, 4225, true, executor);
    }
}
