package io.sentry;

import io.sentry.logger.ILoggerApi;
import io.sentry.metrics.IMetricsApi;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.transport.RateLimiter;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D implements IHub {

    /* renamed from: a, reason: collision with root package name */
    public final IScopes f8490a;

    public D(IScopes iScopes) {
        this.f8490a = iScopes;
    }

    @Override // io.sentry.IScopes
    public final void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
        this.f8490a.addBreadcrumb(breadcrumb, hint);
    }

    @Override // io.sentry.IScopes
    public final void addFeatureFlag(String str, Boolean bool) {
        this.f8490a.addFeatureFlag(str, bool);
    }

    @Override // io.sentry.IScopes
    public final void bindClient(ISentryClient iSentryClient) {
        this.f8490a.bindClient(iSentryClient);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureCheckIn(CheckIn checkIn) {
        return this.f8490a.captureCheckIn(checkIn);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEnvelope(SentryEnvelope sentryEnvelope, Hint hint) {
        return this.f8490a.captureEnvelope(sentryEnvelope, hint);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEvent(SentryEvent sentryEvent, Hint hint) {
        return this.f8490a.captureEvent(sentryEvent, hint);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureException(Throwable th, Hint hint) {
        return this.f8490a.captureException(th, hint);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureFeedback(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        return this.f8490a.captureFeedback(feedback, hint, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureMessage(String str, SentryLevel sentryLevel) {
        return this.f8490a.captureMessage(str, sentryLevel);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureProfileChunk(ProfileChunk profileChunk) {
        return this.f8490a.captureProfileChunk(profileChunk);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureReplay(SentryReplayEvent sentryReplayEvent, Hint hint) {
        return this.f8490a.captureReplay(sentryReplayEvent, hint);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureTransaction(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData) {
        return this.f8490a.captureTransaction(sentryTransaction, traceContext, hint, profilingTraceData);
    }

    @Override // io.sentry.IScopes
    public final void captureUserFeedback(UserFeedback userFeedback) {
        this.f8490a.captureUserFeedback(userFeedback);
    }

    @Override // io.sentry.IScopes
    public final void clearBreadcrumbs() {
        this.f8490a.clearBreadcrumbs();
    }

    @Override // io.sentry.IScopes
    /* renamed from: clone */
    public final IHub m12clone() {
        return this.f8490a.m12clone();
    }

    @Override // io.sentry.IScopes
    public final void close(boolean z3) {
        this.f8490a.close(z3);
    }

    @Override // io.sentry.IScopes
    public final void configureScope(ScopeType scopeType, ScopeCallback scopeCallback) {
        this.f8490a.configureScope(scopeType, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final TransactionContext continueTrace(String str, List list) {
        return this.f8490a.continueTrace(str, list);
    }

    @Override // io.sentry.IScopes
    public final void endSession() {
        this.f8490a.endSession();
    }

    @Override // io.sentry.IScopes
    public final IFeedbackApi feedback() {
        return this.f8490a.feedback();
    }

    @Override // io.sentry.IScopes
    public final void flush(long j) {
        this.f8490a.flush(j);
    }

    @Override // io.sentry.IScopes
    public final IScopes forkedCurrentScope(String str) {
        return this.f8490a.forkedCurrentScope(str);
    }

    @Override // io.sentry.IScopes
    public final IScopes forkedScopes(String str) {
        return this.f8490a.forkedScopes(str);
    }

    @Override // io.sentry.IScopes
    public final BaggageHeader getBaggage() {
        return this.f8490a.getBaggage();
    }

    @Override // io.sentry.IScopes
    public final IScope getGlobalScope() {
        return Sentry.getGlobalScope();
    }

    @Override // io.sentry.IScopes
    public final IScope getIsolationScope() {
        return this.f8490a.getIsolationScope();
    }

    @Override // io.sentry.IScopes
    public final SentryId getLastEventId() {
        return this.f8490a.getLastEventId();
    }

    @Override // io.sentry.IScopes
    public final SentryOptions getOptions() {
        return this.f8490a.getOptions();
    }

    @Override // io.sentry.IScopes
    public final IScopes getParentScopes() {
        return this.f8490a.getParentScopes();
    }

    @Override // io.sentry.IScopes
    public final RateLimiter getRateLimiter() {
        return this.f8490a.getRateLimiter();
    }

    @Override // io.sentry.IScopes
    public final IScope getScope() {
        return this.f8490a.getScope();
    }

    @Override // io.sentry.IScopes
    public final ISpan getSpan() {
        return this.f8490a.getSpan();
    }

    @Override // io.sentry.IScopes
    public final SentryTraceHeader getTraceparent() {
        return this.f8490a.getTraceparent();
    }

    @Override // io.sentry.IScopes
    public final ITransaction getTransaction() {
        return this.f8490a.getTransaction();
    }

    @Override // io.sentry.IScopes
    public final boolean isAncestorOf(IScopes iScopes) {
        return this.f8490a.isAncestorOf(iScopes);
    }

    @Override // io.sentry.IScopes
    public final Boolean isCrashedLastRun() {
        return this.f8490a.isCrashedLastRun();
    }

    @Override // io.sentry.IScopes
    public final boolean isEnabled() {
        return this.f8490a.isEnabled();
    }

    @Override // io.sentry.IScopes
    public final boolean isHealthy() {
        return this.f8490a.isHealthy();
    }

    @Override // io.sentry.IScopes
    public final ILoggerApi logger() {
        return this.f8490a.logger();
    }

    @Override // io.sentry.IScopes
    public final IMetricsApi metrics() {
        return this.f8490a.metrics();
    }

    @Override // io.sentry.IScopes
    public final void popScope() {
        this.f8490a.popScope();
    }

    @Override // io.sentry.IScopes
    public final ISentryLifecycleToken pushIsolationScope() {
        return this.f8490a.pushIsolationScope();
    }

    @Override // io.sentry.IScopes
    public final ISentryLifecycleToken pushScope() {
        return this.f8490a.pushScope();
    }

    @Override // io.sentry.IScopes
    public final void removeAttribute(String str) {
        this.f8490a.removeAttribute(str);
    }

    @Override // io.sentry.IScopes
    public final void removeExtra(String str) {
        this.f8490a.removeExtra(str);
    }

    @Override // io.sentry.IScopes
    public final void removeTag(String str) {
        this.f8490a.removeTag(str);
    }

    @Override // io.sentry.IScopes
    public final void reportFullyDisplayed() {
        this.f8490a.reportFullyDisplayed();
    }

    @Override // io.sentry.IScopes
    public final void setActiveSpan(ISpan iSpan) {
        this.f8490a.setActiveSpan(iSpan);
    }

    @Override // io.sentry.IScopes
    public final void setAttribute(String str, Object obj) {
        this.f8490a.setAttribute(str, obj);
    }

    @Override // io.sentry.IScopes
    public final void setAttributes(SentryAttributes sentryAttributes) {
        this.f8490a.setAttributes(sentryAttributes);
    }

    @Override // io.sentry.IScopes
    public final void setExtra(String str, String str2) {
        this.f8490a.setExtra(str, str2);
    }

    @Override // io.sentry.IScopes
    public final void setFingerprint(List list) {
        this.f8490a.setFingerprint(list);
    }

    @Override // io.sentry.IScopes
    public final void setLevel(SentryLevel sentryLevel) {
        this.f8490a.setLevel(sentryLevel);
    }

    @Override // io.sentry.IScopes
    public final void setSpanContext(Throwable th, ISpan iSpan, String str) {
        this.f8490a.setSpanContext(th, iSpan, str);
    }

    @Override // io.sentry.IScopes
    public final void setTag(String str, String str2) {
        this.f8490a.setTag(str, str2);
    }

    @Override // io.sentry.IScopes
    public final void setTransaction(String str) {
        this.f8490a.setTransaction(str);
    }

    @Override // io.sentry.IScopes
    public final void setUser(User user) {
        this.f8490a.setUser(user);
    }

    @Override // io.sentry.IScopes
    public final void startProfiler() {
        this.f8490a.startProfiler();
    }

    @Override // io.sentry.IScopes
    public final void startSession() {
        this.f8490a.startSession();
    }

    @Override // io.sentry.IScopes
    public final ITransaction startTransaction(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return this.f8490a.startTransaction(transactionContext, transactionOptions);
    }

    @Override // io.sentry.IScopes
    public final void stopProfiler() {
        this.f8490a.stopProfiler();
    }

    @Override // io.sentry.IScopes
    public final void withIsolationScope(ScopeCallback scopeCallback) {
        this.f8490a.withIsolationScope(scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final void withScope(ScopeCallback scopeCallback) {
        this.f8490a.withScope(scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final void addBreadcrumb(Breadcrumb breadcrumb) {
        this.f8490a.addBreadcrumb(breadcrumb);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEvent(SentryEvent sentryEvent, Hint hint, ScopeCallback scopeCallback) {
        return this.f8490a.captureEvent(sentryEvent, hint, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureException(Throwable th, Hint hint, ScopeCallback scopeCallback) {
        return this.f8490a.captureException(th, hint, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureMessage(String str, SentryLevel sentryLevel, ScopeCallback scopeCallback) {
        return this.f8490a.captureMessage(str, sentryLevel, scopeCallback);
    }

    /* renamed from: clone, reason: collision with other method in class */
    public final Object m9clone() {
        return this.f8490a.m12clone();
    }

    @Override // io.sentry.IScopes
    public final void setAttribute(SentryAttribute sentryAttribute) {
        this.f8490a.setAttribute(sentryAttribute);
    }
}
