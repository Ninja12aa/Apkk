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
public final class ScopesAdapter implements IScopes {
    private static final ScopesAdapter INSTANCE = new ScopesAdapter();

    private ScopesAdapter() {
    }

    public static ScopesAdapter getInstance() {
        return INSTANCE;
    }

    @Override // io.sentry.IScopes
    public /* bridge */ /* synthetic */ void addBreadcrumb(String str) {
        super.addBreadcrumb(str);
    }

    @Override // io.sentry.IScopes
    public void addFeatureFlag(String str, Boolean bool) {
        Sentry.addFeatureFlag(str, bool);
    }

    @Override // io.sentry.IScopes
    public void bindClient(ISentryClient iSentryClient) {
        Sentry.bindClient(iSentryClient);
    }

    @Override // io.sentry.IScopes
    public SentryId captureCheckIn(CheckIn checkIn) {
        return Sentry.captureCheckIn(checkIn);
    }

    @Override // io.sentry.IScopes
    public /* bridge */ /* synthetic */ SentryId captureEnvelope(SentryEnvelope sentryEnvelope) {
        return super.captureEnvelope(sentryEnvelope);
    }

    @Override // io.sentry.IScopes
    public /* bridge */ /* synthetic */ SentryId captureEvent(SentryEvent sentryEvent) {
        return super.captureEvent(sentryEvent);
    }

    @Override // io.sentry.IScopes
    public /* bridge */ /* synthetic */ SentryId captureException(Throwable th) {
        return super.captureException(th);
    }

    public SentryId captureFeedback(Feedback feedback) {
        return Sentry.feedback().c(feedback);
    }

    @Override // io.sentry.IScopes
    public SentryId captureMessage(String str, SentryLevel sentryLevel) {
        return Sentry.captureMessage(str, sentryLevel);
    }

    @Override // io.sentry.IScopes
    public SentryId captureProfileChunk(ProfileChunk profileChunk) {
        return Sentry.getCurrentScopes().captureProfileChunk(profileChunk);
    }

    @Override // io.sentry.IScopes
    public SentryId captureReplay(SentryReplayEvent sentryReplayEvent, Hint hint) {
        return Sentry.getCurrentScopes().captureReplay(sentryReplayEvent, hint);
    }

    @Override // io.sentry.IScopes
    public SentryId captureTransaction(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData) {
        return Sentry.getCurrentScopes().captureTransaction(sentryTransaction, traceContext, hint, profilingTraceData);
    }

    @Override // io.sentry.IScopes
    @Deprecated
    public void captureUserFeedback(UserFeedback userFeedback) {
        Sentry.captureUserFeedback(userFeedback);
    }

    @Override // io.sentry.IScopes
    public void clearBreadcrumbs() {
        Sentry.clearBreadcrumbs();
    }

    @Override // io.sentry.IScopes
    public void close(boolean z3) {
        Sentry.close();
    }

    @Override // io.sentry.IScopes
    public void configureScope(ScopeType scopeType, ScopeCallback scopeCallback) {
        Sentry.configureScope(scopeType, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public TransactionContext continueTrace(String str, List<String> list) {
        return Sentry.continueTrace(str, list);
    }

    @Override // io.sentry.IScopes
    public void endSession() {
        Sentry.endSession();
    }

    @Override // io.sentry.IScopes
    public IFeedbackApi feedback() {
        return Sentry.getCurrentScopes().feedback();
    }

    @Override // io.sentry.IScopes
    public void flush(long j) {
        Sentry.flush(j);
    }

    @Override // io.sentry.IScopes
    public IScopes forkedCurrentScope(String str) {
        return Sentry.forkedCurrentScope(str);
    }

    public IScopes forkedRootScopes(String str) {
        return Sentry.forkedRootScopes(str);
    }

    @Override // io.sentry.IScopes
    public IScopes forkedScopes(String str) {
        return Sentry.forkedScopes(str);
    }

    @Override // io.sentry.IScopes
    public BaggageHeader getBaggage() {
        return Sentry.getBaggage();
    }

    @Override // io.sentry.IScopes
    public IScope getGlobalScope() {
        return Sentry.getGlobalScope();
    }

    @Override // io.sentry.IScopes
    public IScope getIsolationScope() {
        return Sentry.getCurrentScopes().getIsolationScope();
    }

    @Override // io.sentry.IScopes
    public SentryId getLastEventId() {
        return Sentry.getLastEventId();
    }

    @Override // io.sentry.IScopes
    public SentryOptions getOptions() {
        return Sentry.getCurrentScopes().getOptions();
    }

    @Override // io.sentry.IScopes
    public IScopes getParentScopes() {
        return Sentry.getCurrentScopes().getParentScopes();
    }

    @Override // io.sentry.IScopes
    public RateLimiter getRateLimiter() {
        return Sentry.getCurrentScopes().getRateLimiter();
    }

    @Override // io.sentry.IScopes
    public IScope getScope() {
        return Sentry.getCurrentScopes().getScope();
    }

    @Override // io.sentry.IScopes
    public ISpan getSpan() {
        return Sentry.getCurrentScopes().getSpan();
    }

    @Override // io.sentry.IScopes
    public SentryTraceHeader getTraceparent() {
        return Sentry.getTraceparent();
    }

    @Override // io.sentry.IScopes
    public ITransaction getTransaction() {
        return Sentry.getCurrentScopes().getTransaction();
    }

    @Override // io.sentry.IScopes
    public boolean isAncestorOf(IScopes iScopes) {
        return Sentry.getCurrentScopes().isAncestorOf(iScopes);
    }

    @Override // io.sentry.IScopes
    public Boolean isCrashedLastRun() {
        return Sentry.isCrashedLastRun();
    }

    @Override // io.sentry.IScopes
    public boolean isEnabled() {
        return Sentry.isEnabled();
    }

    @Override // io.sentry.IScopes
    public boolean isHealthy() {
        return Sentry.isHealthy();
    }

    @Override // io.sentry.IScopes
    public /* bridge */ /* synthetic */ boolean isNoOp() {
        return false;
    }

    @Override // io.sentry.IScopes
    public ILoggerApi logger() {
        return Sentry.getCurrentScopes().logger();
    }

    public ISentryLifecycleToken makeCurrent() {
        return C1163k0.f9961H;
    }

    @Override // io.sentry.IScopes
    public IMetricsApi metrics() {
        return Sentry.getCurrentScopes().metrics();
    }

    @Override // io.sentry.IScopes
    @Deprecated
    public void popScope() {
        Sentry.popScope();
    }

    @Override // io.sentry.IScopes
    public ISentryLifecycleToken pushIsolationScope() {
        return Sentry.pushIsolationScope();
    }

    @Override // io.sentry.IScopes
    public ISentryLifecycleToken pushScope() {
        return Sentry.pushScope();
    }

    @Override // io.sentry.IScopes
    public void removeAttribute(String str) {
        Sentry.removeAttribute(str);
    }

    @Override // io.sentry.IScopes
    public void removeExtra(String str) {
        Sentry.removeExtra(str);
    }

    @Override // io.sentry.IScopes
    public void removeTag(String str) {
        Sentry.removeTag(str);
    }

    @Override // io.sentry.IScopes
    public void reportFullyDisplayed() {
        Sentry.reportFullyDisplayed();
    }

    @Override // io.sentry.IScopes
    public void setActiveSpan(ISpan iSpan) {
        Sentry.getCurrentScopes().setActiveSpan(iSpan);
    }

    @Override // io.sentry.IScopes
    public void setAttribute(String str, Object obj) {
        Sentry.setAttribute(str, obj);
    }

    @Override // io.sentry.IScopes
    public void setAttributes(SentryAttributes sentryAttributes) {
        Sentry.setAttributes(sentryAttributes);
    }

    @Override // io.sentry.IScopes
    public void setExtra(String str, String str2) {
        Sentry.setExtra(str, str2);
    }

    @Override // io.sentry.IScopes
    public void setFingerprint(List<String> list) {
        Sentry.setFingerprint(list);
    }

    @Override // io.sentry.IScopes
    public void setLevel(SentryLevel sentryLevel) {
        Sentry.setLevel(sentryLevel);
    }

    @Override // io.sentry.IScopes
    public void setSpanContext(Throwable th, ISpan iSpan, String str) {
        Sentry.getCurrentScopes().setSpanContext(th, iSpan, str);
    }

    @Override // io.sentry.IScopes
    public void setTag(String str, String str2) {
        Sentry.setTag(str, str2);
    }

    @Override // io.sentry.IScopes
    public void setTransaction(String str) {
        Sentry.setTransaction(str);
    }

    @Override // io.sentry.IScopes
    public void setUser(User user) {
        Sentry.setUser(user);
    }

    @Override // io.sentry.IScopes
    public void startProfiler() {
        Sentry.startProfiler();
    }

    @Override // io.sentry.IScopes
    public void startSession() {
        Sentry.startSession();
    }

    @Override // io.sentry.IScopes
    public /* bridge */ /* synthetic */ ITransaction startTransaction(TransactionContext transactionContext) {
        return super.startTransaction(transactionContext);
    }

    @Override // io.sentry.IScopes
    public void stopProfiler() {
        Sentry.stopProfiler();
    }

    @Override // io.sentry.IScopes
    public void withIsolationScope(ScopeCallback scopeCallback) {
        Sentry.withIsolationScope(scopeCallback);
    }

    @Override // io.sentry.IScopes
    public void withScope(ScopeCallback scopeCallback) {
        Sentry.withScope(scopeCallback);
    }

    @Override // io.sentry.IScopes
    public /* bridge */ /* synthetic */ void addBreadcrumb(String str, String str2) {
        super.addBreadcrumb(str, str2);
    }

    @Override // io.sentry.IScopes
    public SentryId captureEnvelope(SentryEnvelope sentryEnvelope, Hint hint) {
        return Sentry.getCurrentScopes().captureEnvelope(sentryEnvelope, hint);
    }

    @Override // io.sentry.IScopes
    public /* bridge */ /* synthetic */ SentryId captureEvent(SentryEvent sentryEvent, ScopeCallback scopeCallback) {
        return super.captureEvent(sentryEvent, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public /* bridge */ /* synthetic */ SentryId captureException(Throwable th, ScopeCallback scopeCallback) {
        return super.captureException(th, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public SentryId captureFeedback(Feedback feedback, Hint hint) {
        return Sentry.feedback().e(feedback, hint);
    }

    @Override // io.sentry.IScopes
    public SentryId captureMessage(String str, SentryLevel sentryLevel, ScopeCallback scopeCallback) {
        return Sentry.captureMessage(str, sentryLevel, scopeCallback);
    }

    @Override // io.sentry.IScopes
    @Deprecated
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public IHub m12clone() {
        return Sentry.getCurrentScopes().m10clone();
    }

    public void close() {
        Sentry.close();
    }

    @Override // io.sentry.IScopes
    public void configureScope(ScopeCallback scopeCallback) {
        configureScope(null, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public void setAttribute(SentryAttribute sentryAttribute) {
        Sentry.setAttribute(sentryAttribute);
    }

    @Override // io.sentry.IScopes
    public /* bridge */ /* synthetic */ ITransaction startTransaction(String str, String str2) {
        return super.startTransaction(str, str2);
    }

    @Override // io.sentry.IScopes
    public void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
        Sentry.addBreadcrumb(breadcrumb, hint);
    }

    @Override // io.sentry.IScopes
    public SentryId captureEvent(SentryEvent sentryEvent, Hint hint) {
        return Sentry.captureEvent(sentryEvent, hint);
    }

    @Override // io.sentry.IScopes
    public SentryId captureException(Throwable th, Hint hint) {
        return Sentry.captureException(th, hint);
    }

    @Override // io.sentry.IScopes
    public SentryId captureFeedback(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        return Sentry.feedback().d(feedback, hint, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public SentryId captureMessage(String str) {
        return captureMessage(str, SentryLevel.INFO);
    }

    @Override // io.sentry.IScopes
    public SentryId captureTransaction(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint) {
        return captureTransaction(sentryTransaction, traceContext, hint, null);
    }

    @Override // io.sentry.IScopes
    public /* bridge */ /* synthetic */ ITransaction startTransaction(String str, String str2, TransactionOptions transactionOptions) {
        return super.startTransaction(str, str2, transactionOptions);
    }

    @Override // io.sentry.IScopes
    public void addBreadcrumb(Breadcrumb breadcrumb) {
        addBreadcrumb(breadcrumb, new Hint());
    }

    @Override // io.sentry.IScopes
    public SentryId captureEvent(SentryEvent sentryEvent, Hint hint, ScopeCallback scopeCallback) {
        return Sentry.captureEvent(sentryEvent, hint, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public SentryId captureException(Throwable th, Hint hint, ScopeCallback scopeCallback) {
        return Sentry.captureException(th, hint, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public SentryId captureMessage(String str, ScopeCallback scopeCallback) {
        return captureMessage(str, SentryLevel.INFO, scopeCallback);
    }

    public SentryId captureTransaction(SentryTransaction sentryTransaction, Hint hint) {
        return captureTransaction(sentryTransaction, null, hint);
    }

    @Override // io.sentry.IScopes
    public ITransaction startTransaction(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        return Sentry.startTransaction(transactionContext, transactionOptions);
    }

    public SentryId captureTransaction(SentryTransaction sentryTransaction, TraceContext traceContext) {
        return captureTransaction(sentryTransaction, traceContext, null);
    }
}
