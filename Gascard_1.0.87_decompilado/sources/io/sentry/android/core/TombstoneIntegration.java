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
public class TombstoneIntegration implements Integration, Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final Context f9004H;

    /* renamed from: L, reason: collision with root package name */
    public final io.sentry.transport.d f9005L;

    /* renamed from: M, reason: collision with root package name */
    public SentryAndroidOptions f9006M;

    public TombstoneIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f9004H = applicationContext != null ? applicationContext : context;
        this.f9005L = io.sentry.transport.d.f10359H;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f9006M;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "TombstoneIntegration removed.", new Object[0]);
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
        this.f9006M = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "TombstoneIntegration enabled: %s", Boolean.valueOf(this.f9006M.isTombstoneEnabled()));
        if (this.f9006M.isTombstoneEnabled()) {
            if (this.f9006M.getCacheDirPath() == null) {
                this.f9006M.getLogger().r(SentryLevel.INFO, "Cache dir is not set, unable to process Tombstones", new Object[0]);
                return;
            }
            try {
                ISentryExecutorService executorService = sentryOptions.getExecutorService();
                Context context = this.f9004H;
                SentryAndroidOptions sentryAndroidOptions2 = this.f9006M;
                executorService.submit(new O(context, iScopes, sentryAndroidOptions2, this.f9005L, new K0(context, sentryAndroidOptions2)));
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.DEBUG, "Failed to start tombstone processor.", th);
            }
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "TombstoneIntegration installed.", new Object[0]);
            io.sentry.util.a.a("Tombstone");
        }
    }
}
