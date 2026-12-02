package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class AppLifecycleIntegration implements Integration, Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final AutoClosableReentrantLock f8860H = new Object();

    /* renamed from: L, reason: collision with root package name */
    public volatile C1113f0 f8861L;

    /* renamed from: M, reason: collision with root package name */
    public SentryAndroidOptions f8862M;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8860H;
        autoClosableReentrantLock.a();
        try {
            C1113f0 c1113f0 = this.f8861L;
            this.f8861L = null;
            autoClosableReentrantLock.close();
            if (c1113f0 != null) {
                J.f8932X.o(c1113f0);
                SentryAndroidOptions sentryAndroidOptions = this.f8862M;
                if (sentryAndroidOptions != null) {
                    sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "AppLifecycleIntegration removed.", new Object[0]);
                }
            }
            J.f8932X.q();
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
        io.sentry.util.a.s("Scopes are required", iScopes);
        if (sentryOptions instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) sentryOptions;
        } else {
            sentryAndroidOptions = null;
        }
        io.sentry.util.a.s("SentryAndroidOptions is required", sentryAndroidOptions);
        this.f8862M = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.r(sentryLevel, "enableSessionTracking enabled: %s", Boolean.valueOf(this.f8862M.isEnableAutoSessionTracking()));
        this.f8862M.getLogger().r(sentryLevel, "enableAppLifecycleBreadcrumbs enabled: %s", Boolean.valueOf(this.f8862M.isEnableAppLifecycleBreadcrumbs()));
        if (!this.f8862M.isEnableAutoSessionTracking() && !this.f8862M.isEnableAppLifecycleBreadcrumbs()) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8860H;
        autoClosableReentrantLock.a();
        try {
            if (this.f8861L != null) {
                autoClosableReentrantLock.close();
                return;
            }
            this.f8861L = new C1113f0(iScopes, this.f8862M.getSessionTrackingIntervalMillis(), this.f8862M.isEnableAutoSessionTracking(), this.f8862M.isEnableAppLifecycleBreadcrumbs());
            J.f8932X.a(this.f8861L);
            autoClosableReentrantLock.close();
            sentryOptions.getLogger().r(sentryLevel, "AppLifecycleIntegration installed.", new Object[0]);
            io.sentry.util.a.a("AppLifecycle");
        } finally {
        }
    }
}
