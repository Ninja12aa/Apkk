package io.sentry.logger;

import io.sentry.N0;
import io.sentry.SentryOptions;
import l3.q;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements ILoggerApi, a, ILoggerBatchProcessorFactory {

    /* renamed from: H, reason: collision with root package name */
    public static final c f9965H = new Object();

    /* renamed from: L, reason: collision with root package name */
    public static final c f9966L = new Object();

    @Override // io.sentry.logger.ILoggerBatchProcessorFactory
    public a a(SentryOptions sentryOptions, N0 n02) {
        return new q(sentryOptions, n02);
    }

    @Override // io.sentry.logger.a
    public void close(boolean z3) {
    }

    @Override // io.sentry.logger.a
    public void flush(long j) {
    }
}
