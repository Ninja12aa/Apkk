package io.sentry.android.core;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class AppComponentsBreadcrumbsIntegration implements Integration, Closeable, ComponentCallbacks2 {

    /* renamed from: X, reason: collision with root package name */
    public static final Hint f8855X = new Hint();

    /* renamed from: H, reason: collision with root package name */
    public final Context f8856H;

    /* renamed from: L, reason: collision with root package name */
    public IScopes f8857L;

    /* renamed from: M, reason: collision with root package name */
    public SentryAndroidOptions f8858M;

    /* renamed from: Q, reason: collision with root package name */
    public final io.sentry.android.core.internal.util.g f8859Q = new io.sentry.android.core.internal.util.g(60000, 0);

    public AppComponentsBreadcrumbsIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f8856H = applicationContext != null ? applicationContext : context;
    }

    public final void a(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.f8858M;
        if (sentryAndroidOptions != null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(runnable);
            } catch (Throwable th) {
                this.f8858M.getLogger().C(SentryLevel.ERROR, th, "Failed to submit app components breadcrumb task", new Object[0]);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.f8856H.unregisterComponentCallbacks(this);
        } catch (Throwable th) {
            SentryAndroidOptions sentryAndroidOptions = this.f8858M;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().C(SentryLevel.DEBUG, th, "It was not possible to unregisterComponentCallbacks", new Object[0]);
            }
        }
        SentryAndroidOptions sentryAndroidOptions2 = this.f8858M;
        if (sentryAndroidOptions2 != null) {
            sentryAndroidOptions2.getLogger().r(SentryLevel.DEBUG, "AppComponentsBreadcrumbsIntegration removed.", new Object[0]);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        a(new G1.a(this, System.currentTimeMillis(), configuration));
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(final int i6) {
        if (i6 < 40 || this.f8859Q.a()) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        a(new Runnable() { // from class: io.sentry.android.core.F
            @Override // java.lang.Runnable
            public final void run() {
                AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration = AppComponentsBreadcrumbsIntegration.this;
                if (appComponentsBreadcrumbsIntegration.f8857L != null) {
                    Breadcrumb breadcrumb = new Breadcrumb(currentTimeMillis);
                    breadcrumb.setType("system");
                    breadcrumb.setCategory("device.event");
                    breadcrumb.setMessage("Low memory");
                    breadcrumb.setData("action", "LOW_MEMORY");
                    breadcrumb.setData("level", Integer.valueOf(i6));
                    breadcrumb.setLevel(SentryLevel.WARNING);
                    appComponentsBreadcrumbsIntegration.f8857L.addBreadcrumb(breadcrumb, AppComponentsBreadcrumbsIntegration.f8855X);
                }
            }
        });
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions;
        io.sentry.util.a.s("Scopes are required", iScopes);
        this.f8857L = iScopes;
        if (sentryOptions instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) sentryOptions;
        } else {
            sentryAndroidOptions = null;
        }
        io.sentry.util.a.s("SentryAndroidOptions is required", sentryAndroidOptions);
        this.f8858M = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.r(sentryLevel, "AppComponentsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f8858M.isEnableAppComponentBreadcrumbs()));
        if (this.f8858M.isEnableAppComponentBreadcrumbs()) {
            try {
                this.f8856H.registerComponentCallbacks(this);
                sentryOptions.getLogger().r(sentryLevel, "AppComponentsBreadcrumbsIntegration installed.", new Object[0]);
                io.sentry.util.a.a("AppComponentsBreadcrumbs");
            } catch (Throwable th) {
                this.f8858M.setEnableAppComponentBreadcrumbs(false);
                sentryOptions.getLogger().C(SentryLevel.INFO, th, "ComponentCallbacks2 is not available.", new Object[0]);
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
