package io.sentry.android.core.anr;

import U1.y;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import io.sentry.C1153f0;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.G;
import io.sentry.android.core.J;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.n;
import java.io.Closeable;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class AnrProfilingIntegration implements Integration, Closeable, G, Runnable {

    /* renamed from: a0, reason: collision with root package name */
    public volatile d f9057a0;

    /* renamed from: c0, reason: collision with root package name */
    public volatile SentryAndroidOptions f9059c0;

    /* renamed from: g0, reason: collision with root package name */
    public volatile Handler f9063g0;
    public volatile Thread h0;

    /* renamed from: H, reason: collision with root package name */
    public final AtomicBoolean f9050H = new AtomicBoolean(true);

    /* renamed from: L, reason: collision with root package name */
    public final androidx.lifecycle.G f9051L = new androidx.lifecycle.G(18, this);

    /* renamed from: M, reason: collision with root package name */
    public final AutoClosableReentrantLock f9052M = new Object();

    /* renamed from: Q, reason: collision with root package name */
    public final AutoClosableReentrantLock f9053Q = new Object();

    /* renamed from: X, reason: collision with root package name */
    public volatile long f9054X = SystemClock.uptimeMillis();

    /* renamed from: Y, reason: collision with root package name */
    public final AtomicInteger f9055Y = new AtomicInteger();

    /* renamed from: Z, reason: collision with root package name */
    public volatile a f9056Z = a.IDLE;

    /* renamed from: b0, reason: collision with root package name */
    public volatile ILogger f9058b0 = C1153f0.f9885H;

    /* renamed from: d0, reason: collision with root package name */
    public volatile Thread f9060d0 = null;

    /* renamed from: e0, reason: collision with root package name */
    public volatile boolean f9061e0 = false;

    /* renamed from: f0, reason: collision with root package name */
    public volatile boolean f9062f0 = false;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public enum a {
        IDLE,
        SUSPICIOUS,
        ANR_DETECTED
    }

    public final void a(Thread thread) {
        Double d6;
        long uptimeMillis = SystemClock.uptimeMillis() - this.f9054X;
        if (uptimeMillis < 1000) {
            this.f9056Z = a.IDLE;
            this.f9061e0 = false;
        }
        if (this.f9056Z == a.IDLE && uptimeMillis > 1000) {
            ILogger iLogger = this.f9058b0;
            SentryLevel sentryLevel = SentryLevel.DEBUG;
            if (iLogger.x(sentryLevel)) {
                this.f9058b0.r(sentryLevel, "ANR: main thread is suspicious", new Object[0]);
            }
            this.f9056Z = a.SUSPICIOUS;
            SentryAndroidOptions sentryAndroidOptions = this.f9059c0;
            if (sentryAndroidOptions != null) {
                d6 = sentryAndroidOptions.getAnrProfilingSampleRate();
            } else {
                d6 = null;
            }
            if (d6 != null && n.a().c() < d6.doubleValue()) {
                this.f9061e0 = true;
            }
            if (this.f9061e0) {
                this.f9055Y.set(0);
                c().f9077H.clear();
            }
        }
        if (this.f9061e0 && (this.f9056Z == a.SUSPICIOUS || this.f9056Z == a.ANR_DETECTED)) {
            if (this.f9055Y.get() < 151) {
                long uptimeMillis2 = SystemClock.uptimeMillis();
                f fVar = new f(System.currentTimeMillis(), thread.getStackTrace());
                long uptimeMillis3 = SystemClock.uptimeMillis() - uptimeMillis2;
                ILogger iLogger2 = this.f9058b0;
                SentryLevel sentryLevel2 = SentryLevel.DEBUG;
                if (iLogger2.x(sentryLevel2)) {
                    this.f9058b0.r(sentryLevel2, "AnrWatchdog: capturing main thread stacktrace took " + uptimeMillis3 + "ms", new Object[0]);
                }
                if (this.f9050H.get()) {
                    this.f9055Y.incrementAndGet();
                    c().f9077H.P(fVar);
                }
            } else {
                ILogger iLogger3 = this.f9058b0;
                SentryLevel sentryLevel3 = SentryLevel.DEBUG;
                if (iLogger3.x(sentryLevel3)) {
                    this.f9058b0.r(sentryLevel3, "ANR: reached maximum number of collected stack traces, skipping further collection", new Object[0]);
                }
            }
        }
        if (this.f9056Z == a.SUSPICIOUS && uptimeMillis > 4000) {
            ILogger iLogger4 = this.f9058b0;
            SentryLevel sentryLevel4 = SentryLevel.DEBUG;
            if (iLogger4.x(sentryLevel4)) {
                this.f9058b0.r(sentryLevel4, "ANR: main thread ANR threshold reached", new Object[0]);
            }
            this.f9056Z = a.ANR_DETECTED;
        }
    }

    @Override // io.sentry.android.core.G
    public final void b() {
        if (!this.f9050H.get()) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9052M;
        autoClosableReentrantLock.a();
        try {
            if (this.f9062f0) {
                autoClosableReentrantLock.close();
                return;
            }
            this.f9062f0 = true;
            this.f9051L.run();
            Thread thread = this.f9060d0;
            if (thread != null && thread.isAlive()) {
                synchronized (this) {
                    notifyAll();
                }
            }
            if (thread == null || !thread.isAlive()) {
                Thread thread2 = new Thread(this, "AnrProfilingIntegration");
                thread2.setDaemon(true);
                thread2.start();
                this.f9060d0 = thread2;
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

    public final d c() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9053Q;
        autoClosableReentrantLock.a();
        try {
            if (this.f9057a0 == null) {
                SentryAndroidOptions sentryAndroidOptions = this.f9059c0;
                io.sentry.util.a.s("Options can't be null", sentryAndroidOptions);
                String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
                if (cacheDirPath != null) {
                    File file = new File(cacheDirPath);
                    e.b(file);
                    this.f9057a0 = new d(sentryAndroidOptions, new File(file, "anr_profile"));
                } else {
                    throw new IllegalStateException("cacheDirPath is required for ANR profiling");
                }
            }
            d dVar = this.f9057a0;
            autoClosableReentrantLock.close();
            return dVar;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f9050H.set(false);
        J.f8932X.o(this);
        Handler handler = this.f9063g0;
        if (handler != null) {
            handler.removeCallbacks(this.f9051L);
        }
        Thread thread = this.f9060d0;
        if (thread != null) {
            synchronized (this) {
                notifyAll();
            }
            thread.interrupt();
        }
        SentryAndroidOptions sentryAndroidOptions = this.f9059c0;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9053Q;
        autoClosableReentrantLock.a();
        try {
            d dVar = this.f9057a0;
            this.f9057a0 = null;
            autoClosableReentrantLock.close();
            if (sentryAndroidOptions != null) {
                try {
                    sentryAndroidOptions.getExecutorService().submit(new y(this, 13, dVar));
                } catch (Throwable unused) {
                    this.f9058b0.r(SentryLevel.WARNING, "Failed to submit AnrProfileManager close", new Object[0]);
                }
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

    @Override // io.sentry.android.core.G
    public final void o() {
        if (!this.f9050H.get()) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9052M;
        autoClosableReentrantLock.a();
        try {
            this.f9062f0 = false;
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

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions;
        if (sentryOptions instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) sentryOptions;
        } else {
            sentryAndroidOptions = null;
        }
        io.sentry.util.a.s("SentryAndroidOptions is required", sentryAndroidOptions);
        this.f9059c0 = sentryAndroidOptions;
        this.f9058b0 = sentryOptions.getLogger();
        if (this.f9059c0.isAnrProfilingEnabled()) {
            if (this.f9059c0.getCacheDirPath() == null) {
                this.f9058b0.r(SentryLevel.WARNING, "ANR Profiling is enabled but cacheDirPath is not set", new Object[0]);
                return;
            }
            Looper mainLooper = Looper.getMainLooper();
            this.h0 = mainLooper.getThread();
            this.f9063g0 = new Handler(mainLooper);
            io.sentry.util.a.a("AnrProfiling");
            J.f8932X.a(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = this.f9063g0;
        Thread thread = this.h0;
        if (handler != null && thread != null) {
            while (this.f9050H.get() && !Thread.currentThread().isInterrupted()) {
                try {
                    try {
                        if (!this.f9062f0) {
                            synchronized (this) {
                                while (!this.f9062f0 && this.f9050H.get()) {
                                    try {
                                        wait();
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                            this.f9051L.run();
                        } else {
                            a(thread);
                            handler.removeCallbacks(this.f9051L);
                            handler.post(this.f9051L);
                            Thread.sleep(66L);
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                } catch (Throwable th2) {
                    this.f9058b0.E(SentryLevel.WARNING, "Failed to execute AnrStacktraceIntegration", th2);
                    return;
                }
            }
        }
    }
}
