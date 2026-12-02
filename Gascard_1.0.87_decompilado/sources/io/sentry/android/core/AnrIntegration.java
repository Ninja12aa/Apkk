package io.sentry.android.core;

import android.content.Context;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class AnrIntegration implements Integration, Closeable {

    /* renamed from: X, reason: collision with root package name */
    public static C1102a f8846X;

    /* renamed from: Y, reason: collision with root package name */
    public static final AutoClosableReentrantLock f8847Y = new Object();

    /* renamed from: H, reason: collision with root package name */
    public final Context f8848H;

    /* renamed from: L, reason: collision with root package name */
    public boolean f8849L = false;

    /* renamed from: M, reason: collision with root package name */
    public final AutoClosableReentrantLock f8850M = new Object();

    /* renamed from: Q, reason: collision with root package name */
    public SentryOptions f8851Q;

    /* JADX WARN: Type inference failed for: r0v1, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public AnrIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f8848H = applicationContext != null ? applicationContext : context;
    }

    public final void a(IScopes iScopes, SentryAndroidOptions sentryAndroidOptions) {
        AutoClosableReentrantLock autoClosableReentrantLock = f8847Y;
        autoClosableReentrantLock.a();
        try {
            if (f8846X == null) {
                ILogger logger = sentryAndroidOptions.getLogger();
                SentryLevel sentryLevel = SentryLevel.DEBUG;
                logger.r(sentryLevel, "ANR timeout in milliseconds: %d", Long.valueOf(sentryAndroidOptions.getAnrTimeoutIntervalMillis()));
                C1102a c1102a = new C1102a(sentryAndroidOptions.getAnrTimeoutIntervalMillis(), sentryAndroidOptions.isAnrReportInDebug(), new C1110e(this, iScopes, sentryAndroidOptions), sentryAndroidOptions.getLogger(), this.f8848H);
                f8846X = c1102a;
                c1102a.start();
                sentryAndroidOptions.getLogger().r(sentryLevel, "AnrIntegration installed.", new Object[0]);
            }
            autoClosableReentrantLock.close();
        } finally {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8850M;
        autoClosableReentrantLock.a();
        try {
            this.f8849L = true;
            autoClosableReentrantLock.close();
            AutoClosableReentrantLock autoClosableReentrantLock2 = f8847Y;
            autoClosableReentrantLock2.a();
            try {
                C1102a c1102a = f8846X;
                if (c1102a != null) {
                    c1102a.interrupt();
                    f8846X = null;
                    SentryOptions sentryOptions = this.f8851Q;
                    if (sentryOptions != null) {
                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "AnrIntegration removed.", new Object[0]);
                    }
                }
                autoClosableReentrantLock2.close();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        this.f8851Q = sentryOptions;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) sentryOptions;
        sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isAnrEnabled()));
        if (sentryAndroidOptions.isAnrEnabled()) {
            io.sentry.util.a.a("Anr");
            try {
                sentryAndroidOptions.getExecutorService().submit(new v0((Object) this, iScopes, sentryAndroidOptions, 3));
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().E(SentryLevel.DEBUG, "Failed to start AnrIntegration on executor thread.", th);
            }
        }
    }
}
