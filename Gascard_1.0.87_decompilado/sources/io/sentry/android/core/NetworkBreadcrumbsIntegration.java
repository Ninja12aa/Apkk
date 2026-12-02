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
public final class NetworkBreadcrumbsIntegration implements Integration, Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final Context f8951H;

    /* renamed from: L, reason: collision with root package name */
    public final Q f8952L;

    /* renamed from: M, reason: collision with root package name */
    public final AutoClosableReentrantLock f8953M = new Object();

    /* renamed from: Q, reason: collision with root package name */
    public volatile C1123k0 f8954Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public NetworkBreadcrumbsIntegration(Context context, Q q6) {
        Context applicationContext = context.getApplicationContext();
        this.f8951H = applicationContext != null ? applicationContext : context;
        this.f8952L = q6;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8953M;
        autoClosableReentrantLock.a();
        try {
            C1123k0 c1123k0 = this.f8954Q;
            this.f8954Q = null;
            autoClosableReentrantLock.close();
            if (c1123k0 != null) {
                AutoClosableReentrantLock autoClosableReentrantLock2 = io.sentry.android.core.internal.util.c.f9249g0;
                autoClosableReentrantLock2.a();
                try {
                    io.sentry.android.core.internal.util.c.h0.remove(c1123k0);
                    autoClosableReentrantLock2.close();
                } catch (Throwable th) {
                    try {
                        autoClosableReentrantLock2.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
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
        SentryAndroidOptions sentryAndroidOptions;
        io.sentry.util.a.s("Scopes are required", iScopes);
        if (sentryOptions instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) sentryOptions;
        } else {
            sentryAndroidOptions = null;
        }
        io.sentry.util.a.s("SentryAndroidOptions is required", sentryAndroidOptions);
        ILogger logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.r(sentryLevel, "NetworkBreadcrumbsIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()));
        if (sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()) {
            this.f8952L.getClass();
            AutoClosableReentrantLock autoClosableReentrantLock = this.f8953M;
            autoClosableReentrantLock.a();
            try {
                this.f8954Q = new C1123k0(iScopes, this.f8952L, sentryOptions.getDateProvider());
                if (io.sentry.android.core.internal.util.c.a(this.f8951H, sentryOptions.getLogger(), this.f8952L, this.f8954Q)) {
                    sentryOptions.getLogger().r(sentryLevel, "NetworkBreadcrumbsIntegration installed.", new Object[0]);
                    io.sentry.util.a.a("NetworkBreadcrumbs");
                } else {
                    sentryOptions.getLogger().r(sentryLevel, "NetworkBreadcrumbsIntegration not installed.", new Object[0]);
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
}
