package io.sentry;

import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1167m0 implements ISentryClient {

    /* renamed from: a, reason: collision with root package name */
    public static final C1167m0 f9970a = new Object();

    @Override // io.sentry.ISentryClient
    public final SentryId b(Feedback feedback, Hint hint, IScope iScope) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId c(CheckIn checkIn, IScope iScope) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId captureEnvelope(SentryEnvelope sentryEnvelope, Hint hint) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId captureProfileChunk(ProfileChunk profileChunk) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId d(SentryReplayEvent sentryReplayEvent, IScope iScope, Hint hint) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId e(SentryTransaction sentryTransaction, TraceContext traceContext, IScope iScope, Hint hint, ProfilingTraceData profilingTraceData) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final RateLimiter getRateLimiter() {
        return null;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId h(SentryEvent sentryEvent, IScope iScope, Hint hint) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.ISentryClient
    public final boolean isEnabled() {
        return false;
    }

    @Override // io.sentry.ISentryClient
    public final void captureUserFeedback(UserFeedback userFeedback) {
    }

    @Override // io.sentry.ISentryClient
    public final void close(boolean z3) {
    }

    @Override // io.sentry.ISentryClient
    public final void flush(long j) {
    }

    @Override // io.sentry.ISentryClient
    public final void a(Session session, Hint hint) {
    }
}
