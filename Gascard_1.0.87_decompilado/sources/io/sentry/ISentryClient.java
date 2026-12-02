package io.sentry;

import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface ISentryClient {
    void a(Session session, Hint hint);

    SentryId b(Feedback feedback, Hint hint, IScope iScope);

    SentryId c(CheckIn checkIn, IScope iScope);

    SentryId captureEnvelope(SentryEnvelope sentryEnvelope, Hint hint);

    SentryId captureProfileChunk(ProfileChunk profileChunk);

    void captureUserFeedback(UserFeedback userFeedback);

    void close(boolean z3);

    SentryId d(SentryReplayEvent sentryReplayEvent, IScope iScope, Hint hint);

    SentryId e(SentryTransaction sentryTransaction, TraceContext traceContext, IScope iScope, Hint hint, ProfilingTraceData profilingTraceData);

    default SentryId f(SentryEvent sentryEvent, IScope iScope) {
        return h(sentryEvent, iScope, null);
    }

    void flush(long j);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, io.sentry.protocol.Message] */
    default SentryId g(String str, SentryLevel sentryLevel, IScope iScope) {
        SentryEvent sentryEvent = new SentryEvent();
        ?? obj = new Object();
        obj.f10019H = str;
        sentryEvent.setMessage(obj);
        sentryEvent.setLevel(sentryLevel);
        return f(sentryEvent, iScope);
    }

    RateLimiter getRateLimiter();

    SentryId h(SentryEvent sentryEvent, IScope iScope, Hint hint);

    boolean isEnabled();

    default boolean isHealthy() {
        return true;
    }
}
