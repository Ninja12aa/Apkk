package io.sentry.android.core;

import android.content.Context;
import android.content.IntentFilter;
import android.os.HandlerThread;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SystemEventsBreadcrumbsIntegration implements Integration, Closeable, G {

    /* renamed from: H, reason: collision with root package name */
    public final Context f8988H;

    /* renamed from: L, reason: collision with root package name */
    public volatile I0 f8989L;

    /* renamed from: M, reason: collision with root package name */
    public SentryAndroidOptions f8990M;

    /* renamed from: Q, reason: collision with root package name */
    public IScopes f8991Q;

    /* renamed from: X, reason: collision with root package name */
    public final String[] f8992X;

    /* renamed from: Y, reason: collision with root package name */
    public volatile boolean f8993Y = false;

    /* renamed from: Z, reason: collision with root package name */
    public volatile boolean f8994Z = false;

    /* renamed from: a0, reason: collision with root package name */
    public volatile IntentFilter f8995a0 = null;

    /* renamed from: b0, reason: collision with root package name */
    public volatile HandlerThread f8996b0 = null;

    /* renamed from: c0, reason: collision with root package name */
    public final AtomicBoolean f8997c0 = new AtomicBoolean(false);

    /* renamed from: d0, reason: collision with root package name */
    public final AutoClosableReentrantLock f8998d0 = new Object();

    /* renamed from: e0, reason: collision with root package name */
    public H0 f8999e0;

    /* JADX WARN: Type inference failed for: r2v2, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public SystemEventsBreadcrumbsIntegration(Context context) {
        String[] strArr = {"android.intent.action.ACTION_SHUTDOWN", "android.intent.action.AIRPLANE_MODE", "android.intent.action.BATTERY_CHANGED", "android.intent.action.CAMERA_BUTTON", "android.intent.action.CONFIGURATION_CHANGED", "android.intent.action.DATE_CHANGED", "android.intent.action.DEVICE_STORAGE_LOW", "android.intent.action.DEVICE_STORAGE_OK", "android.intent.action.DOCK_EVENT", "android.intent.action.DREAMING_STARTED", "android.intent.action.DREAMING_STOPPED", "android.intent.action.INPUT_METHOD_CHANGED", "android.intent.action.LOCALE_CHANGED", "android.intent.action.SCREEN_OFF", "android.intent.action.SCREEN_ON", "android.intent.action.TIMEZONE_CHANGED", "android.intent.action.TIME_SET", "android.os.action.DEVICE_IDLE_MODE_CHANGED", "android.os.action.POWER_SAVE_MODE_CHANGED"};
        Context applicationContext = context.getApplicationContext();
        this.f8988H = applicationContext == null ? context : applicationContext;
        this.f8992X = strArr;
    }

    public final void a(IScopes iScopes, SentryAndroidOptions sentryAndroidOptions) {
        if (sentryAndroidOptions.isEnableSystemEventBreadcrumbs() && !this.f8993Y && !this.f8994Z && this.f8989L == null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(new v0((Object) this, iScopes, sentryAndroidOptions, 4));
            } catch (Throwable unused) {
                sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "Failed to start SystemEventsBreadcrumbsIntegration on executor thread.", new Object[0]);
            }
        }
    }

    @Override // io.sentry.android.core.G
    public final void b() {
        if (this.f8991Q != null && this.f8990M != null) {
            this.f8994Z = false;
            a(this.f8991Q, this.f8990M);
        }
    }

    public final void c(SentryAndroidOptions sentryAndroidOptions) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8998d0;
        autoClosableReentrantLock.a();
        try {
            this.f8994Z = true;
            I0 i02 = this.f8989L;
            this.f8989L = null;
            autoClosableReentrantLock.close();
            if (i02 != null) {
                try {
                    this.f8988H.unregisterReceiver(i02);
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().C(SentryLevel.ERROR, th, "Failed to unregister SystemEventsBroadcastReceiver", new Object[0]);
                }
            }
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8998d0;
        autoClosableReentrantLock.a();
        try {
            this.f8993Y = true;
            this.f8995a0 = null;
            if (this.f8996b0 != null) {
                this.f8996b0.quit();
            }
            this.f8996b0 = null;
            autoClosableReentrantLock.close();
            J.f8932X.o(this);
            SentryAndroidOptions sentryAndroidOptions = this.f8990M;
            if (sentryAndroidOptions != null) {
                try {
                    sentryAndroidOptions.getExecutorService().submit(new androidx.lifecycle.G(17, this));
                } catch (RejectedExecutionException unused) {
                    c(this.f8990M);
                }
            }
            SentryAndroidOptions sentryAndroidOptions2 = this.f8990M;
            if (sentryAndroidOptions2 != null) {
                sentryAndroidOptions2.getLogger().r(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration removed.", new Object[0]);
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
        SentryAndroidOptions sentryAndroidOptions = this.f8990M;
        if (sentryAndroidOptions == null) {
            return;
        }
        try {
            sentryAndroidOptions.getExecutorService().submit(new androidx.lifecycle.G(17, this));
        } catch (RejectedExecutionException unused) {
            c(this.f8990M);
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
        this.f8990M = sentryAndroidOptions;
        this.f8991Q = iScopes;
        sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f8990M.isEnableSystemEventBreadcrumbs()));
        if (this.f8990M.isEnableSystemEventBreadcrumbs()) {
            J.f8932X.a(this);
            if (P.h()) {
                a(this.f8991Q, this.f8990M);
            }
        }
    }
}
