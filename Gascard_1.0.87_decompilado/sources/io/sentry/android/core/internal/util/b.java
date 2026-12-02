package io.sentry.android.core.internal.util;

import L0.C0115b;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import io.sentry.E;
import io.sentry.IConnectionStatusProvider;
import io.sentry.SentryLevel;
import io.sentry.time.MonotonicTicker;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f9246a;

    public b(c cVar) {
        this.f9246a = cVar;
    }

    public final void a() {
        this.f9246a.f9262d0.set(false);
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9246a.f9257Y;
        autoClosableReentrantLock.a();
        try {
            this.f9246a.f9259a0 = null;
            this.f9246a.f9260b0 = null;
            c cVar = this.f9246a;
            MonotonicTicker monotonicTicker = cVar.f9255Q;
            TimeUnit timeUnit = TimeUnit.MINUTES;
            cVar.f9261c0 = C0115b.a(monotonicTicker);
            this.f9246a.f9253L.getLogger().r(SentryLevel.DEBUG, "Cache cleared - network lost/unavailable", new Object[0]);
            Iterator it = this.f9246a.f9256X.iterator();
            while (it.hasNext()) {
                ((E) it.next()).onConnectionStatusChanged(IConnectionStatusProvider.ConnectionStatus.DISCONNECTED);
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        this.f9246a.f9260b0 = network;
        if (!this.f9246a.f9262d0.getAndSet(true)) {
            AutoClosableReentrantLock autoClosableReentrantLock = c.f9249g0;
            autoClosableReentrantLock.a();
            try {
                Iterator it = c.h0.iterator();
                while (it.hasNext()) {
                    ((ConnectivityManager.NetworkCallback) it.next()).onAvailable(network);
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0098 A[Catch: all -> 0x00a2, LOOP:0: B:16:0x0092->B:18:0x0098, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x00a2, blocks: (B:15:0x008c, B:16:0x0092, B:18:0x0098), top: B:14:0x008c }] */
    @Override // android.net.ConnectivityManager.NetworkCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        boolean z3;
        IConnectionStatusProvider.ConnectionStatus q6;
        AutoClosableReentrantLock autoClosableReentrantLock;
        AutoClosableReentrantLock autoClosableReentrantLock2;
        Iterator it;
        if (!network.equals(this.f9246a.f9260b0)) {
            return;
        }
        NetworkCapabilities networkCapabilities2 = this.f9246a.f9259a0;
        boolean z4 = true;
        if (networkCapabilities2 == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (networkCapabilities != null) {
            z4 = false;
        }
        try {
            try {
                if (z3 == z4) {
                    if (networkCapabilities2 != null || networkCapabilities != null) {
                        int[] iArr = c.f9251j0;
                        int length = iArr.length;
                        int i6 = 0;
                        while (true) {
                            if (i6 < length) {
                                int i7 = iArr[i6];
                                if (i7 != 0 && networkCapabilities2.hasCapability(i7) != networkCapabilities.hasCapability(i7)) {
                                    break;
                                } else {
                                    i6++;
                                }
                            } else {
                                for (int i8 : c.f9250i0) {
                                    if (networkCapabilities2.hasTransport(i8) == networkCapabilities.hasTransport(i8)) {
                                    }
                                }
                            }
                        }
                    }
                    autoClosableReentrantLock2 = c.f9249g0;
                    autoClosableReentrantLock2.a();
                    it = c.h0.iterator();
                    while (it.hasNext()) {
                        ((ConnectivityManager.NetworkCallback) it.next()).onCapabilitiesChanged(network, networkCapabilities);
                    }
                    autoClosableReentrantLock2.close();
                    return;
                }
                it = c.h0.iterator();
                while (it.hasNext()) {
                }
                autoClosableReentrantLock2.close();
                return;
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
            Iterator it2 = this.f9246a.f9256X.iterator();
            while (it2.hasNext()) {
                ((E) it2.next()).onConnectionStatusChanged(q6);
            }
            autoClosableReentrantLock.close();
            autoClosableReentrantLock2 = c.f9249g0;
            autoClosableReentrantLock2.a();
        } catch (Throwable th3) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
        this.f9246a.N(networkCapabilities);
        q6 = this.f9246a.q();
        autoClosableReentrantLock = this.f9246a.f9257Y;
        autoClosableReentrantLock.a();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        if (!network.equals(this.f9246a.f9260b0)) {
            return;
        }
        a();
        AutoClosableReentrantLock autoClosableReentrantLock = c.f9249g0;
        autoClosableReentrantLock.a();
        try {
            Iterator it = c.h0.iterator();
            while (it.hasNext()) {
                ((ConnectivityManager.NetworkCallback) it.next()).onLost(network);
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        a();
        AutoClosableReentrantLock autoClosableReentrantLock = c.f9249g0;
        autoClosableReentrantLock.a();
        try {
            Iterator it = c.h0.iterator();
            while (it.hasNext()) {
                ((ConnectivityManager.NetworkCallback) it.next()).onUnavailable();
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
