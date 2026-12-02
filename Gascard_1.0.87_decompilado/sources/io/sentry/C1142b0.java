package io.sentry;

import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1142b0 implements IContinuousProfiler {

    /* renamed from: H, reason: collision with root package name */
    public static final C1142b0 f9792H = new Object();

    @Override // io.sentry.IContinuousProfiler
    public final io.sentry.profiling.c d(SentryId sentryId, P0 p02, P0 p03) {
        return io.sentry.profiling.c.UNKNOWN;
    }

    @Override // io.sentry.IContinuousProfiler
    public final SentryId e() {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IContinuousProfiler
    public final void c() {
    }

    @Override // io.sentry.IContinuousProfiler
    public final void a(ProfileLifecycle profileLifecycle) {
    }

    @Override // io.sentry.IContinuousProfiler
    public final void close(boolean z3) {
    }

    @Override // io.sentry.IContinuousProfiler
    public final void b(ProfileLifecycle profileLifecycle, TracesSampler tracesSampler) {
    }
}
