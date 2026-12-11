package F2;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: g, reason: collision with root package name */
    public static final Object f1519g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public static O f1520h;

    /* renamed from: i, reason: collision with root package name */
    public static HandlerThread f1521i;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f1522a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Context f1523b;

    /* renamed from: c, reason: collision with root package name */
    public volatile R2.f f1524c;

    /* renamed from: d, reason: collision with root package name */
    public final K2.a f1525d;

    /* renamed from: e, reason: collision with root package name */
    public final long f1526e;

    /* renamed from: f, reason: collision with root package name */
    public final long f1527f;

    public O(Context context, Looper looper) {
        N n4 = new N(this);
        this.f1523b = context.getApplicationContext();
        R2.f fVar = new R2.f(looper, n4);
        Looper.getMainLooper();
        this.f1524c = fVar;
        this.f1525d = K2.a.b();
        this.f1526e = 5000L;
        this.f1527f = 300000L;
    }

    public static O a(Context context) {
        synchronized (f1519g) {
            try {
                if (f1520h == null) {
                    f1520h = new O(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f1520h;
    }

    public final C2.b b(L l6, H h6, String str, Executor executor) {
        C2.b bVar;
        HashMap hashMap = this.f1522a;
        synchronized (hashMap) {
            try {
                M m6 = (M) hashMap.get(l6);
                if (executor == null) {
                    executor = null;
                }
                if (m6 == null) {
                    m6 = new M(this, l6);
                    m6.f1511a.put(h6, h6);
                    bVar = m6.a(executor, str);
                    hashMap.put(l6, m6);
                } else {
                    this.f1524c.removeMessages(0, l6);
                    if (m6.f1511a.containsKey(h6)) {
                        String l7 = l6.toString();
                        StringBuilder sb = new StringBuilder(l7.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(l7);
                        throw new IllegalStateException(sb.toString());
                    }
                    m6.f1511a.put(h6, h6);
                    int i5 = m6.f1512b;
                    if (i5 == 1) {
                        h6.onServiceConnected(m6.f1516f, m6.f1514d);
                    } else if (i5 == 2) {
                        bVar = m6.a(executor, str);
                    }
                    bVar = null;
                }
                if (m6.f1513c) {
                    return C2.b.f805X;
                }
                if (bVar == null) {
                    bVar = new C2.b(-1, null, null);
                }
                return bVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(String str, ServiceConnection serviceConnection, boolean z2) {
        L l6 = new L(str, z2);
        C.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.f1522a;
        synchronized (hashMap) {
            try {
                M m6 = (M) hashMap.get(l6);
                if (m6 == null) {
                    String l7 = l6.toString();
                    StringBuilder sb = new StringBuilder(l7.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(l7);
                    throw new IllegalStateException(sb.toString());
                }
                if (!m6.f1511a.containsKey(serviceConnection)) {
                    String l8 = l6.toString();
                    StringBuilder sb2 = new StringBuilder(l8.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(l8);
                    throw new IllegalStateException(sb2.toString());
                }
                m6.f1511a.remove(serviceConnection);
                if (m6.f1511a.isEmpty()) {
                    this.f1524c.sendMessageDelayed(this.f1524c.obtainMessage(0, l6), this.f1526e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
