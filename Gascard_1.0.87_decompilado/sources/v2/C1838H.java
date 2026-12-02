package v2;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v2.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1838H {

    /* renamed from: g, reason: collision with root package name */
    public static final Object f13725g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public static C1838H f13726h;

    /* renamed from: i, reason: collision with root package name */
    public static HandlerThread f13727i;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f13728a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Context f13729b;

    /* renamed from: c, reason: collision with root package name */
    public volatile I2.e f13730c;

    /* renamed from: d, reason: collision with root package name */
    public final B2.a f13731d;

    /* renamed from: e, reason: collision with root package name */
    public final long f13732e;

    /* renamed from: f, reason: collision with root package name */
    public final long f13733f;

    /* JADX WARN: Type inference failed for: r2v2, types: [I2.e, android.os.Handler] */
    public C1838H(Context context, Looper looper) {
        C1837G c1837g = new C1837G(this);
        this.f13729b = context.getApplicationContext();
        ?? handler = new Handler(looper, c1837g);
        Looper.getMainLooper();
        this.f13730c = handler;
        this.f13731d = B2.a.a();
        this.f13732e = 5000L;
        this.f13733f = 300000L;
    }

    public static C1838H a(Context context) {
        synchronized (f13725g) {
            try {
                if (f13726h == null) {
                    f13726h = new C1838H(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f13726h;
    }

    public final s2.b b(C1835E c1835e, ServiceConnection serviceConnection, String str) {
        s2.b bVar;
        HashMap hashMap = this.f13728a;
        synchronized (hashMap) {
            try {
                ServiceConnectionC1836F serviceConnectionC1836F = (ServiceConnectionC1836F) hashMap.get(c1835e);
                if (serviceConnectionC1836F == null) {
                    serviceConnectionC1836F = new ServiceConnectionC1836F(this, c1835e);
                    serviceConnectionC1836F.f13717a.put(serviceConnection, serviceConnection);
                    bVar = serviceConnectionC1836F.a(str, null);
                    hashMap.put(c1835e, serviceConnectionC1836F);
                } else {
                    this.f13730c.removeMessages(0, c1835e);
                    if (!serviceConnectionC1836F.f13717a.containsKey(serviceConnection)) {
                        serviceConnectionC1836F.f13717a.put(serviceConnection, serviceConnection);
                        int i6 = serviceConnectionC1836F.f13718b;
                        if (i6 != 1) {
                            if (i6 == 2) {
                                bVar = serviceConnectionC1836F.a(str, null);
                            }
                        } else {
                            serviceConnection.onServiceConnected(serviceConnectionC1836F.f13722f, serviceConnectionC1836F.f13720d);
                        }
                        bVar = null;
                    } else {
                        String c1835e2 = c1835e.toString();
                        StringBuilder sb = new StringBuilder(c1835e2.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(c1835e2);
                        throw new IllegalStateException(sb.toString());
                    }
                }
                if (serviceConnectionC1836F.f13719c) {
                    return s2.b.f12763Y;
                }
                if (bVar == null) {
                    bVar = new s2.b(-1, null, null);
                }
                return bVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(C1835E c1835e, ServiceConnection serviceConnection) {
        v.h("ServiceConnection must not be null", serviceConnection);
        HashMap hashMap = this.f13728a;
        synchronized (hashMap) {
            try {
                ServiceConnectionC1836F serviceConnectionC1836F = (ServiceConnectionC1836F) hashMap.get(c1835e);
                if (serviceConnectionC1836F != null) {
                    if (serviceConnectionC1836F.f13717a.containsKey(serviceConnection)) {
                        serviceConnectionC1836F.f13717a.remove(serviceConnection);
                        if (serviceConnectionC1836F.f13717a.isEmpty()) {
                            this.f13730c.sendMessageDelayed(this.f13730c.obtainMessage(0, c1835e), this.f13732e);
                        }
                    } else {
                        String c1835e2 = c1835e.toString();
                        StringBuilder sb = new StringBuilder(c1835e2.length() + 76);
                        sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                        sb.append(c1835e2);
                        throw new IllegalStateException(sb.toString());
                    }
                } else {
                    String c1835e3 = c1835e.toString();
                    StringBuilder sb2 = new StringBuilder(c1835e3.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(c1835e3);
                    throw new IllegalStateException(sb2.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
