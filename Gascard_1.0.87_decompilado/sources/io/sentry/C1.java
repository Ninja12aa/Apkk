package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C1 extends io.sentry.hints.c implements io.sentry.hints.i, io.sentry.hints.l {

    /* renamed from: Q, reason: collision with root package name */
    public final AtomicReference f8487Q;

    public C1(long j, ILogger iLogger) {
        super(j, iLogger);
        this.f8487Q = new AtomicReference();
    }

    @Override // io.sentry.hints.c
    public final boolean e(SentryId sentryId) {
        SentryId sentryId2 = (SentryId) this.f8487Q.get();
        if (sentryId2 != null && sentryId2.equals(sentryId)) {
            return true;
        }
        return false;
    }

    @Override // io.sentry.hints.c
    public final void f(SentryId sentryId) {
        this.f8487Q.set(sentryId);
    }
}
