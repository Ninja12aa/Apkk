package io.sentry.android.core.internal.util;

import android.net.ConnectivityManager;
import io.sentry.E;
import io.sentry.IConnectionStatusProvider;
import io.sentry.android.core.J;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9244H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ c f9245L;

    public /* synthetic */ a(c cVar, int i6) {
        this.f9244H = i6;
        this.f9245L = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AutoClosableReentrantLock autoClosableReentrantLock;
        switch (this.f9244H) {
            case 0:
                this.f9245L.c();
                return;
            case 1:
                c cVar = this.f9245L;
                cVar.L(true);
                autoClosableReentrantLock = c.f9249g0;
                autoClosableReentrantLock.a();
                try {
                    c.h0.clear();
                    autoClosableReentrantLock.close();
                    AutoClosableReentrantLock autoClosableReentrantLock2 = c.f9247e0;
                    autoClosableReentrantLock2.a();
                    try {
                        c.f9248f0 = null;
                        autoClosableReentrantLock2.close();
                        J.f8932X.o(cVar);
                        return;
                    } catch (Throwable th) {
                        try {
                            autoClosableReentrantLock2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } finally {
                    try {
                        autoClosableReentrantLock.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
            case 2:
                this.f9245L.L(false);
                return;
            default:
                c cVar2 = this.f9245L;
                cVar2.N(null);
                IConnectionStatusProvider.ConnectionStatus q6 = cVar2.q();
                if (q6 == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                    cVar2.f9262d0.set(false);
                    autoClosableReentrantLock = c.f9249g0;
                    autoClosableReentrantLock.a();
                    try {
                        Iterator it = c.h0.iterator();
                        while (it.hasNext()) {
                            ((ConnectivityManager.NetworkCallback) it.next()).onLost(null);
                        }
                        autoClosableReentrantLock.close();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                AutoClosableReentrantLock autoClosableReentrantLock3 = cVar2.f9257Y;
                autoClosableReentrantLock3.a();
                try {
                    Iterator it2 = cVar2.f9256X.iterator();
                    while (it2.hasNext()) {
                        ((E) it2.next()).onConnectionStatusChanged(q6);
                    }
                    autoClosableReentrantLock3.close();
                    cVar2.c();
                    return;
                } catch (Throwable th5) {
                    try {
                        autoClosableReentrantLock3.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
        }
    }
}
