package io.sentry.android.core;

import android.os.Handler;
import androidx.lifecycle.ProcessLifecycleOwner;
import io.sentry.C1153f0;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J implements Closeable {

    /* renamed from: X, reason: collision with root package name */
    public static final J f8932X = new J();

    /* renamed from: L, reason: collision with root package name */
    public volatile I f8934L;

    /* renamed from: H, reason: collision with root package name */
    public final AutoClosableReentrantLock f8933H = new Object();

    /* renamed from: M, reason: collision with root package name */
    public final Q f8935M = new Q();

    /* renamed from: Q, reason: collision with root package name */
    public volatile Boolean f8936Q = null;

    public final void a(G g6) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8933H;
        autoClosableReentrantLock.a();
        try {
            c(C1153f0.f9885H);
            if (this.f8934L != null) {
                this.f8934L.f8925H.add(g6);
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

    public final void b(ILogger iLogger) {
        I i6 = this.f8934L;
        if (i6 != null) {
            try {
                ProcessLifecycleOwner.f6008b0.f6014Y.a(i6);
            } catch (Throwable th) {
                this.f8934L = null;
                iLogger.E(SentryLevel.ERROR, "AppState failed to get Lifecycle and could not install lifecycle observer.", th);
            }
        }
    }

    public final void c(ILogger iLogger) {
        if (this.f8934L == null) {
            try {
                ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f6008b0;
                this.f8934L = new I(this);
                if (io.sentry.android.core.internal.util.e.f9264a.c()) {
                    b(iLogger);
                    return;
                }
                Q q6 = this.f8935M;
                ((Handler) q6.f8967a).post(new U1.y(this, 9, iLogger));
            } catch (ClassNotFoundException unused) {
                iLogger.r(SentryLevel.WARNING, "androidx.lifecycle is not available, some features might not be properly working,e.g. Session Tracking, Network and System Events breadcrumbs, etc.", new Object[0]);
            } catch (Throwable th) {
                iLogger.E(SentryLevel.ERROR, "AppState could not register lifecycle observer", th);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        q();
    }

    public final void o(G g6) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8933H;
        autoClosableReentrantLock.a();
        try {
            if (this.f8934L != null) {
                this.f8934L.f8925H.remove(g6);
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

    public final void q() {
        if (this.f8934L != null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f8933H;
            autoClosableReentrantLock.a();
            try {
                I i6 = this.f8934L;
                this.f8934L.f8925H.clear();
                this.f8934L = null;
                autoClosableReentrantLock.close();
                if (io.sentry.android.core.internal.util.e.f9264a.c()) {
                    if (i6 != null) {
                        ProcessLifecycleOwner.f6008b0.f6014Y.b(i6);
                    }
                } else {
                    Q q6 = this.f8935M;
                    ((Handler) q6.f8967a).post(new androidx.lifecycle.G(this, i6));
                }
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
}
