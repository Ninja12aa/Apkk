package io.sentry.android.core;

import io.sentry.SentryLevel;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1129q implements io.sentry.util.f {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9394H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ SentryAndroidOptions f9395L;

    public /* synthetic */ C1129q(SentryAndroidOptions sentryAndroidOptions, int i6) {
        this.f9394H = i6;
        this.f9395L = sentryAndroidOptions;
    }

    @Override // io.sentry.util.f
    public Object f() {
        int i6 = this.f9394H;
        SentryAndroidOptions sentryAndroidOptions = this.f9395L;
        switch (i6) {
            case 0:
                return sentryAndroidOptions.getExecutorService();
            case 1:
                return sentryAndroidOptions.getExecutorService();
            case 2:
                List list = io.sentry.android.core.cache.b.f9097f0;
                String outboxPath = sentryAndroidOptions.getOutboxPath();
                boolean z3 = false;
                if (outboxPath == null) {
                    sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Outbox path is null, the startup crash marker file does not exist", new Object[0]);
                } else {
                    File file = new File(outboxPath, "startup_crash");
                    try {
                        boolean exists = file.exists();
                        if (exists && !file.delete()) {
                            sentryAndroidOptions.getLogger().r(SentryLevel.ERROR, "Failed to delete the startup crash marker file. %s.", file.getAbsolutePath());
                        }
                        z3 = exists;
                    } catch (Throwable th) {
                        sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Error reading/deleting the startup crash marker file on the disk", th);
                    }
                }
                return Boolean.valueOf(z3);
            case 3:
            default:
                return Boolean.valueOf(io.sentry.util.g.k("androidx.core.view.ScrollingView", sentryAndroidOptions));
            case 4:
                return sentryAndroidOptions.getExecutorService();
        }
    }

    public /* synthetic */ C1129q(io.sentry.util.g gVar, SentryAndroidOptions sentryAndroidOptions) {
        this.f9394H = 5;
        this.f9395L = sentryAndroidOptions;
    }
}
