package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class NdkIntegration implements Integration, Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final Class f8949H;

    /* renamed from: L, reason: collision with root package name */
    public SentryAndroidOptions f8950L;

    public NdkIntegration(Class cls) {
        this.f8949H = cls;
    }

    public static void a(SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.setEnableNdk(false);
        sentryAndroidOptions.setEnableScopeSync(false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f8950L;
        if (sentryAndroidOptions != null && sentryAndroidOptions.isEnableNdk()) {
            Class cls = this.f8949H;
            try {
                if (cls != null) {
                    try {
                        try {
                            cls.getMethod("close", null).invoke(null, null);
                            this.f8950L.getLogger().r(SentryLevel.DEBUG, "NdkIntegration removed.", new Object[0]);
                            a(this.f8950L);
                        } catch (NoSuchMethodException e5) {
                            this.f8950L.getLogger().E(SentryLevel.ERROR, "Failed to invoke the SentryNdk.close method.", e5);
                            a(this.f8950L);
                        }
                    } catch (Throwable th) {
                        this.f8950L.getLogger().E(SentryLevel.ERROR, "Failed to close SentryNdk.", th);
                        a(this.f8950L);
                    }
                }
            } catch (Throwable th2) {
                a(this.f8950L);
                throw th2;
            }
        }
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions;
        Class cls;
        io.sentry.util.a.s("Scopes are required", iScopes);
        if (sentryOptions instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) sentryOptions;
        } else {
            sentryAndroidOptions = null;
        }
        io.sentry.util.a.s("SentryAndroidOptions is required", sentryAndroidOptions);
        this.f8950L = sentryAndroidOptions;
        boolean isEnableNdk = sentryAndroidOptions.isEnableNdk();
        ILogger logger = this.f8950L.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.r(sentryLevel, "NdkIntegration enabled: %s", Boolean.valueOf(isEnableNdk));
        if (isEnableNdk && (cls = this.f8949H) != null) {
            if (this.f8950L.getCacheDirPath() == null) {
                this.f8950L.getLogger().r(SentryLevel.ERROR, "No cache dir path is defined in options.", new Object[0]);
                a(this.f8950L);
                return;
            }
            try {
                cls.getMethod("init", SentryAndroidOptions.class).invoke(null, this.f8950L);
                this.f8950L.getLogger().r(sentryLevel, "NdkIntegration installed.", new Object[0]);
                io.sentry.util.a.a("Ndk");
                return;
            } catch (NoSuchMethodException e5) {
                a(this.f8950L);
                this.f8950L.getLogger().E(SentryLevel.ERROR, "Failed to invoke the SentryNdk.init method.", e5);
                return;
            } catch (Throwable th) {
                a(this.f8950L);
                this.f8950L.getLogger().E(SentryLevel.ERROR, "Failed to initialize SentryNdk.", th);
                return;
            }
        }
        a(this.f8950L);
    }
}
