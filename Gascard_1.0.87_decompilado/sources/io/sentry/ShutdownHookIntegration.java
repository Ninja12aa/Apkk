package io.sentry;

import java.io.Closeable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ShutdownHookIntegration implements Integration, Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final Runtime f8725H;

    /* renamed from: L, reason: collision with root package name */
    public Thread f8726L;

    public ShutdownHookIntegration() {
        Runtime runtime = Runtime.getRuntime();
        io.sentry.util.a.s("Runtime is required", runtime);
        this.f8725H = runtime;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f8726L != null) {
            try {
                this.f8725H.removeShutdownHook(this.f8726L);
            } catch (IllegalStateException e5) {
                String message = e5.getMessage();
                if (message == null || (!message.equals("Shutdown in progress") && !message.equals("VM already shutting down"))) {
                    throw e5;
                }
            }
        }
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        io.sentry.util.a.s("Scopes are required", iScopes);
        if (sentryOptions.isEnableShutdownHook()) {
            this.f8726L = new Thread(new U1.y(iScopes, 7, sentryOptions), "sentry-shutdownhook");
            try {
                this.f8725H.addShutdownHook(this.f8726L);
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "ShutdownHookIntegration installed.", new Object[0]);
                io.sentry.util.a.a("ShutdownHook");
                return;
            } catch (IllegalStateException e5) {
                String message = e5.getMessage();
                if (message != null && (message.equals("Shutdown in progress") || message.equals("VM already shutting down"))) {
                    return;
                } else {
                    throw e5;
                }
            }
        }
        sentryOptions.getLogger().r(SentryLevel.INFO, "enableShutdownHook is disabled.", new Object[0]);
    }
}
