package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements f {

    /* renamed from: H, reason: collision with root package name */
    public static final h f10366H = new Object();

    @Override // io.sentry.transport.f
    public final RateLimiter getRateLimiter() {
        return null;
    }

    @Override // io.sentry.transport.f
    public final void close(boolean z3) {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // io.sentry.transport.f
    public final void flush(long j) {
    }

    @Override // io.sentry.transport.f
    public final void A(SentryEnvelope sentryEnvelope, Hint hint) {
    }
}
