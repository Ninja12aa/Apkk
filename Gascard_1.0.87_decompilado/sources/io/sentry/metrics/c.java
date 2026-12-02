package io.sentry.metrics;

import io.sentry.N0;
import io.sentry.SentryOptions;
import u.f0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements IMetricsApi, a, IMetricsBatchProcessorFactory {

    /* renamed from: H, reason: collision with root package name */
    public static final c f9973H = new Object();

    /* renamed from: L, reason: collision with root package name */
    public static final c f9974L = new Object();

    @Override // io.sentry.metrics.IMetricsBatchProcessorFactory
    /* renamed from: a */
    public a mo13a(SentryOptions sentryOptions, N0 n02) {
        return new f0(sentryOptions, n02);
    }

    @Override // io.sentry.metrics.a
    public void close(boolean z3) {
    }

    @Override // io.sentry.metrics.a
    public void flush(long j) {
    }
}
