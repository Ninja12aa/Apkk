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
public interface IScopes {
    void addBreadcrumb(Breadcrumb breadcrumb);

    void addBreadcrumb(Breadcrumb breadcrumb, Hint hint);

    default void addBreadcrumb(String str) {
        addBreadcrumb(new Breadcrumb(str));
    }

    void addFeatureFlag(String str, Boolean bool);

    void bindClient(ISentryClient iSentryClient);

    SentryId captureCheckIn(CheckIn checkIn);

    default SentryId captureEnvelope(SentryEnvelope sentryEnvelope) {
        return captureEnvelope(sentryEnvelope, new Hint());
    }

    SentryId captureEnvelope(SentryEnvelope sentryEnvelope, Hint hint);

    default SentryId captureEvent(SentryEvent sentryEvent) {
        return captureEvent(sentryEvent, new Hint());
    }

    SentryId captureEvent(SentryEvent sentryEvent, Hint hint);

    SentryId captureEvent(SentryEvent sentryEvent, Hint hint, ScopeCallback scopeCallback);

    default SentryId captureException(Throwable th) {
        return captureException(th, new Hint());
    }

    SentryId captureException(Throwable th, Hint hint);

    SentryId captureException(Throwable th, Hint hint, ScopeCallback scopeCallback);

    default SentryId captureFeedback(Feedback feedback, Hint hint) {
        return captureFeedback(feedback, hint, null);
    }

    SentryId captureFeedback(Feedback feedback, Hint hint, ScopeCallback scopeCallback);

    default SentryId captureMessage(String str) {
        return captureMessage(str, SentryLevel.INFO);
    }

    SentryId captureMessage(String str, SentryLevel sentryLevel);

    SentryId captureMessage(String str, SentryLevel sentryLevel, ScopeCallback scopeCallback);

    SentryId captureProfileChunk(ProfileChunk profileChunk);

    SentryId captureReplay(SentryReplayEvent sentryReplayEvent, Hint hint);

    default SentryId captureTransaction(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint) {
        return captureTransaction(sentryTransaction, traceContext, hint, null);
    }

    SentryId captureTransaction(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData);

    void captureUserFeedback(UserFeedback userFeedback);

    void clearBreadcrumbs();

    /* renamed from: clone */
    IHub m10clone();

    void close(boolean z3);

    default void configureScope(ScopeCallback scopeCallback) {
        configureScope(null, scopeCallback);
    }

    void configureScope(ScopeType scopeType, ScopeCallback scopeCallback);

    TransactionContext continueTrace(String str, List list);

    void endSession();

    IFeedbackApi feedback();

    void flush(long j);

    IScopes forkedCurrentScope(String str);

    IScopes forkedScopes(String str);

    BaggageHeader getBaggage();

    IScope getGlobalScope();

    IScope getIsolationScope();

    SentryId getLastEventId();

    SentryOptions getOptions();

    IScopes getParentScopes();

    RateLimiter getRateLimiter();

    IScope getScope();

    ISpan getSpan();

    SentryTraceHeader getTraceparent();

    ITransaction getTransaction();

    boolean isAncestorOf(IScopes iScopes);

    Boolean isCrashedLastRun();

    boolean isEnabled();

    boolean isHealthy();

    default boolean isNoOp() {
        return false;
    }

    ILoggerApi logger();

    IMetricsApi metrics();

    void popScope();

    ISentryLifecycleToken pushIsolationScope();

    ISentryLifecycleToken pushScope();

    void removeAttribute(String str);

    void removeExtra(String str);

    void removeTag(String str);

    void reportFullyDisplayed();

    void setActiveSpan(ISpan iSpan);

    void setAttribute(SentryAttribute sentryAttribute);

    void setAttribute(String str, Object obj);

    void setAttributes(SentryAttributes sentryAttributes);

    void setExtra(String str, String str2);

    void setFingerprint(List list);

    void setLevel(SentryLevel sentryLevel);

    void setSpanContext(Throwable th, ISpan iSpan, String str);

    void setTag(String str, String str2);

    void setTransaction(String str);

    void setUser(User user);

    void startProfiler();

    void startSession();

    default ITransaction startTransaction(TransactionContext transactionContext) {
        return startTransaction(transactionContext, new TransactionOptions());
    }

    ITransaction startTransaction(TransactionContext transactionContext, TransactionOptions transactionOptions);

    void stopProfiler();

    void withIsolationScope(ScopeCallback scopeCallback);

    void withScope(ScopeCallback scopeCallback);

    default void addBreadcrumb(String str, String str2) {
        Breadcrumb breadcrumb = new Breadcrumb(str);
        breadcrumb.setCategory(str2);
        addBreadcrumb(breadcrumb);
    }

    default SentryId captureEvent(SentryEvent sentryEvent, ScopeCallback scopeCallback) {
        return captureEvent(sentryEvent, new Hint(), scopeCallback);
    }

    default SentryId captureException(Throwable th, ScopeCallback scopeCallback) {
        return captureException(th, new Hint(), scopeCallback);
    }

    default SentryId captureMessage(String str, ScopeCallback scopeCallback) {
        return captureMessage(str, SentryLevel.INFO, scopeCallback);
    }

    default ITransaction startTransaction(String str, String str2) {
        return startTransaction(str, str2, new TransactionOptions());
    }

    default ITransaction startTransaction(String str, String str2, TransactionOptions transactionOptions) {
        return startTransaction(new TransactionContext(str, str2), transactionOptions);
    }
}
