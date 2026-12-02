package io.sentry;

import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface IContinuousProfiler {
    void a(ProfileLifecycle profileLifecycle);

    void b(ProfileLifecycle profileLifecycle, TracesSampler tracesSampler);

    void c();

    void close(boolean z3);

    io.sentry.profiling.c d(SentryId sentryId, P0 p02, P0 p03);

    SentryId e();
}
