package io.sentry.android.core;

import android.content.Context;
import io.sentry.IScopes;
import io.sentry.ISentryExecutorService;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class AnrV2Integration implements Integration, Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final Context f8852H;

    /* renamed from: L, reason: collision with root package name */
    public final io.sentry.transport.d f8853L;

    /* renamed from: M, reason: collision with root package name */
    public SentryAndroidOptions f8854M;

    public AnrV2Integration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f8852H = applicationContext != null ? applicationContext : context;
        this.f8853L = io.sentry.transport.d.f10359H;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f8854M;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "AnrV2Integration removed.", new Object[0]);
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
        this.f8854M = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(this.f8854M.isAnrEnabled()));
        if (this.f8854M.getCacheDirPath() == null) {
            this.f8854M.getLogger().r(SentryLevel.INFO, "Cache dir is not set, unable to process ANRs", new Object[0]);
            return;
        }
        if (this.f8854M.isAnrEnabled()) {
            try {
                ISentryExecutorService executorService = sentryOptions.getExecutorService();
                Context context = this.f8852H;
                SentryAndroidOptions sentryAndroidOptions2 = this.f8854M;
                executorService.submit(new O(context, iScopes, sentryAndroidOptions2, this.f8853L, new D(sentryAndroidOptions2)));
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.DEBUG, "Failed to start ANR processor.", th);
            }
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "AnrV2Integration installed.", new Object[0]);
            io.sentry.util.a.a("AnrV2");
        }
    }
}
