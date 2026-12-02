package io.sentry.hints;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.protocol.SentryId;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class c implements f {

    /* renamed from: H, reason: collision with root package name */
    public final CountDownLatch f9917H = new CountDownLatch(1);

    /* renamed from: L, reason: collision with root package name */
    public final long f9918L;

    /* renamed from: M, reason: collision with root package name */
    public final ILogger f9919M;

    public c(long j, ILogger iLogger) {
        this.f9918L = j;
        this.f9919M = iLogger;
    }

    @Override // io.sentry.hints.f
    public final boolean c() {
        try {
            return this.f9917H.await(this.f9918L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e5) {
            Thread.currentThread().interrupt();
            this.f9919M.E(SentryLevel.ERROR, "Exception while awaiting for flush in BlockingFlushHint", e5);
            return false;
        }
    }

    public abstract boolean e(SentryId sentryId);

    public abstract void f(SentryId sentryId);
}
