package io.sentry;

import io.sentry.logger.ILoggerApi;
import io.sentry.metrics.IMetricsApi;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.transport.RateLimiter;
import io.sentry.util.LazyEvaluator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1161j0 implements IScopes {

    /* renamed from: b, reason: collision with root package name */
    public static final C1161j0 f9956b = new C1161j0();

    /* renamed from: a, reason: collision with root package name */
    public final LazyEvaluator f9957a = new LazyEvaluator(new f3.p(14));

    @Override // io.sentry.IScopes
    public final SentryId captureCheckIn(CheckIn checkIn) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEnvelope(SentryEnvelope sentryEnvelope, Hint hint) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEvent(SentryEvent sentryEvent, Hint hint) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureException(Throwable th, Hint hint) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureFeedback(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureMessage(String str, SentryLevel sentryLevel) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureProfileChunk(ProfileChunk profileChunk) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureReplay(SentryReplayEvent sentryReplayEvent, Hint hint) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureTransaction(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScopes
    /* renamed from: clone */
    public final IHub m12clone() {
        return C1151e0.f9878b;
    }

    @Override // io.sentry.IScopes
    public final TransactionContext continueTrace(String str, List list) {
        return null;
    }

    @Override // io.sentry.IScopes
    public final IFeedbackApi feedback() {
        return C1148d0.f9866a;
    }

    @Override // io.sentry.IScopes
    public final IScopes forkedCurrentScope(String str) {
        return f9956b;
    }

    @Override // io.sentry.IScopes
    public final IScopes forkedScopes(String str) {
        return f9956b;
    }

    @Override // io.sentry.IScopes
    public final BaggageHeader getBaggage() {
        return null;
    }

    @Override // io.sentry.IScopes
    public final IScope getGlobalScope() {
        return C1159i0.f9925b;
    }

    @Override // io.sentry.IScopes
    public final IScope getIsolationScope() {
        return C1159i0.f9925b;
    }

    @Override // io.sentry.IScopes
    public final SentryId getLastEventId() {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScopes
    public final SentryOptions getOptions() {
        return (SentryOptions) this.f9957a.a();
    }

    @Override // io.sentry.IScopes
    public final IScopes getParentScopes() {
        return null;
    }

    @Override // io.sentry.IScopes
    public final RateLimiter getRateLimiter() {
        return null;
    }

    @Override // io.sentry.IScopes
    public final IScope getScope() {
        return C1159i0.f9925b;
    }

    @Override // io.sentry.IScopes
    public final ISpan getSpan() {
        return null;
    }

    @Override // io.sentry.IScopes
    public final SentryTraceHeader getTraceparent() {
        return null;
    }

    @Override // io.sentry.IScopes
    public final ITransaction getTransaction() {
        return null;
    }

    @Override // io.sentry.IScopes
    public final boolean isAncestorOf(IScopes iScopes) {
        return false;
    }

    @Override // io.sentry.IScopes
    public final Boolean isCrashedLastRun() {
        return null;
    }

    @Override // io.sentry.IScopes
    public final boolean isEnabled() {
        return false;
    }

    @Override // io.sentry.IScopes
    public final boolean isHealthy() {
        return true;
    }

    @Override // io.sentry.IScopes
    public final boolean isNoOp() {
        return true;
    }

    @Override // io.sentry.IScopes
    public final ILoggerApi logger() {
        return io.sentry.logger.c.f9965H;
    }

    @Override // io.sentry.IScopes
    public final IMetricsApi metrics() {
        return io.sentry.metrics.c.f9973H;
    }

    @Override // io.sentry.IScopes
    public final ISentryLifecycleToken pushIsolationScope() {
        return C1163k0.f9961H;
    }

    @Override // io.sentry.IScopes
    public final ISentryLifecycleToken pushScope() {
        return C1163k0.f9961H;
    }

    @Override // io.sentry.IScopes
    public final ITransaction startTransaction(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return C1178s0.f10314a;
    }

    @Override // io.sentry.IScopes
    public final void withIsolationScope(ScopeCallback scopeCallback) {
        scopeCallback.run(C1159i0.f9925b);
    }

    @Override // io.sentry.IScopes
    public final void withScope(ScopeCallback scopeCallback) {
        scopeCallback.run(C1159i0.f9925b);
    }

    @Override // io.sentry.IScopes
    public final void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEvent(SentryEvent sentryEvent, Hint hint, ScopeCallback scopeCallback) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureException(Throwable th, Hint hint, ScopeCallback scopeCallback) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureMessage(String str, SentryLevel sentryLevel, ScopeCallback scopeCallback) {
        return SentryId.EMPTY_ID;
    }

    /* renamed from: clone, reason: collision with other method in class */
    public final Object m19clone() {
        return C1151e0.f9878b;
    }

    @Override // io.sentry.IScopes
    public final void setAttribute(String str, Object obj) {
    }

    @Override // io.sentry.IScopes
    public final void clearBreadcrumbs() {
    }

    @Override // io.sentry.IScopes
    public final void endSession() {
    }

    @Override // io.sentry.IScopes
    public final void popScope() {
    }

    @Override // io.sentry.IScopes
    public final void reportFullyDisplayed() {
    }

    @Override // io.sentry.IScopes
    public final void startProfiler() {
    }

    @Override // io.sentry.IScopes
    public final void startSession() {
    }

    @Override // io.sentry.IScopes
    public final void stopProfiler() {
    }

    @Override // io.sentry.IScopes
    public final void addBreadcrumb(Breadcrumb breadcrumb) {
    }

    @Override // io.sentry.IScopes
    public final void bindClient(ISentryClient iSentryClient) {
    }

    @Override // io.sentry.IScopes
    public final void captureUserFeedback(UserFeedback userFeedback) {
    }

    @Override // io.sentry.IScopes
    public final void close(boolean z3) {
    }

    @Override // io.sentry.IScopes
    public final void flush(long j) {
    }

    @Override // io.sentry.IScopes
    public final void removeAttribute(String str) {
    }

    @Override // io.sentry.IScopes
    public final void removeExtra(String str) {
    }

    @Override // io.sentry.IScopes
    public final void removeTag(String str) {
    }

    @Override // io.sentry.IScopes
    public final void setActiveSpan(ISpan iSpan) {
    }

    @Override // io.sentry.IScopes
    public final void setAttribute(SentryAttribute sentryAttribute) {
    }

    @Override // io.sentry.IScopes
    public final void setAttributes(SentryAttributes sentryAttributes) {
    }

    @Override // io.sentry.IScopes
    public final void setFingerprint(List list) {
    }

    @Override // io.sentry.IScopes
    public final void setLevel(SentryLevel sentryLevel) {
    }

    @Override // io.sentry.IScopes
    public final void setTransaction(String str) {
    }

    @Override // io.sentry.IScopes
    public final void setUser(User user) {
    }

    @Override // io.sentry.IScopes
    public final void addFeatureFlag(String str, Boolean bool) {
    }

    @Override // io.sentry.IScopes
    public final void configureScope(ScopeType scopeType, ScopeCallback scopeCallback) {
    }

    @Override // io.sentry.IScopes
    public final void setExtra(String str, String str2) {
    }

    @Override // io.sentry.IScopes
    public final void setTag(String str, String str2) {
    }

    @Override // io.sentry.IScopes
    public final void setSpanContext(Throwable th, ISpan iSpan, String str) {
    }
}
