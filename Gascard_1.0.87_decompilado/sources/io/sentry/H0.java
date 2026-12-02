package io.sentry;

import io.sentry.Scope;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.C1112f;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.clientreport.DiscardReason;
import io.sentry.clientreport.IClientReportRecorder;
import io.sentry.logger.ILoggerApi;
import io.sentry.metrics.IMetricsApi;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.transport.RateLimiter;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H0 implements IScopes {

    /* renamed from: a, reason: collision with root package name */
    public final IScope f8559a;

    /* renamed from: b, reason: collision with root package name */
    public final IScope f8560b;

    /* renamed from: c, reason: collision with root package name */
    public final IScope f8561c;

    /* renamed from: d, reason: collision with root package name */
    public final H0 f8562d;

    /* renamed from: e, reason: collision with root package name */
    public final CompositePerformanceCollector f8563e;

    /* renamed from: f, reason: collision with root package name */
    public final C1158i f8564f;

    /* renamed from: g, reason: collision with root package name */
    public final io.sentry.logger.b f8565g;

    /* renamed from: h, reason: collision with root package name */
    public final io.sentry.metrics.b f8566h;

    /* renamed from: i, reason: collision with root package name */
    public final C1189y f8567i;

    /* JADX WARN: Type inference failed for: r2v4, types: [io.sentry.logger.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, io.sentry.metrics.b] */
    public H0(IScope iScope, IScope iScope2, IScope iScope3, H0 h0) {
        this.f8564f = new C1158i(iScope3, iScope2, iScope);
        this.f8559a = iScope;
        this.f8560b = iScope2;
        this.f8561c = iScope3;
        this.f8562d = h0;
        SentryOptions options = getOptions();
        io.sentry.util.a.s("SentryOptions is required.", options);
        if (options.getDsn() != null && !options.getDsn().isEmpty()) {
            this.f8563e = options.getCompositePerformanceCollector();
            this.f8565g = new Object();
            this.f8566h = new Object();
            this.f8567i = new C1189y(this);
            return;
        }
        throw new IllegalArgumentException("Scopes requires a DSN to be instantiated. Considering using the NoOpScopes if no DSN is available.");
    }

    public final IScope a(IScope iScope, ScopeCallback scopeCallback) {
        if (scopeCallback != null) {
            try {
                IScope m17clone = iScope.m17clone();
                scopeCallback.run(m17clone);
                return m17clone;
            } catch (Throwable th) {
                getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'ScopeCallback' callback.", th);
            }
        }
        return iScope;
    }

    @Override // io.sentry.IScopes
    public final void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'addBreadcrumb' call is a no-op.", new Object[0]);
        } else if (breadcrumb == null) {
            getOptions().getLogger().r(SentryLevel.WARNING, "addBreadcrumb called with null parameter.", new Object[0]);
        } else {
            this.f8564f.addBreadcrumb(breadcrumb, hint);
        }
    }

    @Override // io.sentry.IScopes
    public final void addFeatureFlag(String str, Boolean bool) {
        this.f8564f.addFeatureFlag(str, bool);
    }

    public final SentryId b(SentryEvent sentryEvent, Hint hint, ScopeCallback scopeCallback) {
        C1158i c1158i = this.f8564f;
        SentryId sentryId = SentryId.EMPTY_ID;
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'captureEvent' call is a no-op.", new Object[0]);
            if (hint != null) {
                hint.set("sentry:captureFailed", Boolean.TRUE);
                return sentryId;
            }
        } else if (sentryEvent == null) {
            getOptions().getLogger().r(SentryLevel.WARNING, "captureEvent called with null parameter.", new Object[0]);
            if (hint != null) {
                hint.set("sentry:captureFailed", Boolean.TRUE);
            }
        } else {
            try {
                c1158i.assignTraceContext(sentryEvent);
                sentryId = c1158i.getClient().h(sentryEvent, a(c1158i, scopeCallback), hint);
                c1158i.setLastEventId(sentryId);
                return sentryId;
            } catch (Throwable th) {
                getOptions().getLogger().E(SentryLevel.ERROR, "Error while capturing event with id: " + sentryEvent.getEventId(), th);
                if (hint != null) {
                    hint.set("sentry:captureFailed", Boolean.TRUE);
                }
                return sentryId;
            }
        }
        return sentryId;
    }

    @Override // io.sentry.IScopes
    public final void bindClient(ISentryClient iSentryClient) {
        C1158i c1158i = this.f8564f;
        if (iSentryClient != null) {
            getOptions().getLogger().r(SentryLevel.DEBUG, "New client bound to scope.", new Object[0]);
            c1158i.bindClient(iSentryClient);
        } else {
            getOptions().getLogger().r(SentryLevel.DEBUG, "NoOp client bound to scope.", new Object[0]);
            c1158i.bindClient(C1167m0.f9970a);
        }
    }

    public final SentryId c(Throwable th, Hint hint, ScopeCallback scopeCallback) {
        SentryId sentryId = SentryId.EMPTY_ID;
        boolean isEnabled = isEnabled();
        C1158i c1158i = this.f8564f;
        if (!isEnabled) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'captureException' call is a no-op.", new Object[0]);
        } else if (th == null) {
            getOptions().getLogger().r(SentryLevel.WARNING, "captureException called with null parameter.", new Object[0]);
        } else {
            try {
                SentryEvent sentryEvent = new SentryEvent(th);
                c1158i.assignTraceContext(sentryEvent);
                sentryId = c1158i.getClient().h(sentryEvent, a(c1158i, scopeCallback), hint);
            } catch (Throwable th2) {
                getOptions().getLogger().E(SentryLevel.ERROR, "Error while capturing exception: " + th.getMessage(), th2);
            }
        }
        c1158i.setLastEventId(sentryId);
        return sentryId;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureCheckIn(CheckIn checkIn) {
        SentryId sentryId = SentryId.EMPTY_ID;
        boolean isEnabled = isEnabled();
        IScope iScope = this.f8564f;
        if (!isEnabled) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'captureCheckIn' call is a no-op.", new Object[0]);
        } else {
            try {
                sentryId = iScope.getClient().c(checkIn, iScope);
            } catch (Throwable th) {
                getOptions().getLogger().E(SentryLevel.ERROR, "Error while capturing check-in for slug", th);
            }
        }
        iScope.setLastEventId(sentryId);
        return sentryId;
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEnvelope(SentryEnvelope sentryEnvelope, Hint hint) {
        io.sentry.util.a.s("SentryEnvelope is required.", sentryEnvelope);
        SentryId sentryId = SentryId.EMPTY_ID;
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'captureEnvelope' call is a no-op.", new Object[0]);
            return sentryId;
        }
        try {
            SentryId captureEnvelope = this.f8564f.getClient().captureEnvelope(sentryEnvelope, hint);
            if (captureEnvelope != null) {
                return captureEnvelope;
            }
            return sentryId;
        } catch (Throwable th) {
            getOptions().getLogger().E(SentryLevel.ERROR, "Error while capturing envelope.", th);
            return sentryId;
        }
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEvent(SentryEvent sentryEvent, Hint hint) {
        return b(sentryEvent, hint, null);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureException(Throwable th, Hint hint) {
        return c(th, hint, null);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureFeedback(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        C1158i c1158i = this.f8564f;
        SentryId sentryId = SentryId.EMPTY_ID;
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'captureFeedback' call is a no-op.", new Object[0]);
            return sentryId;
        }
        if (feedback.f10008H.isEmpty()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "captureFeedback called with empty message.", new Object[0]);
            return sentryId;
        }
        try {
            return c1158i.getClient().b(feedback, hint, a(c1158i, scopeCallback));
        } catch (Throwable th) {
            getOptions().getLogger().E(SentryLevel.ERROR, "Error while capturing feedback: " + feedback.f10008H, th);
            return sentryId;
        }
    }

    @Override // io.sentry.IScopes
    public final SentryId captureMessage(String str, SentryLevel sentryLevel) {
        return d(str, sentryLevel, null);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureProfileChunk(ProfileChunk profileChunk) {
        io.sentry.util.a.s("profilingContinuousData is required", profileChunk);
        SentryId sentryId = SentryId.EMPTY_ID;
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
            return sentryId;
        }
        try {
            return this.f8564f.getClient().captureProfileChunk(profileChunk);
        } catch (Throwable th) {
            getOptions().getLogger().E(SentryLevel.ERROR, "Error while capturing profile chunk with id: " + profileChunk.f8606M, th);
            return sentryId;
        }
    }

    @Override // io.sentry.IScopes
    public final SentryId captureReplay(SentryReplayEvent sentryReplayEvent, Hint hint) {
        IScope iScope = this.f8564f;
        SentryId sentryId = SentryId.EMPTY_ID;
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'captureReplay' call is a no-op.", new Object[0]);
            return sentryId;
        }
        try {
            return iScope.getClient().d(sentryReplayEvent, iScope, hint);
        } catch (Throwable th) {
            getOptions().getLogger().E(SentryLevel.ERROR, "Error while capturing replay", th);
            return sentryId;
        }
    }

    @Override // io.sentry.IScopes
    public final SentryId captureTransaction(SentryTransaction sentryTransaction, TraceContext traceContext, Hint hint, ProfilingTraceData profilingTraceData) {
        TracesSamplingDecision tracesSamplingDecision;
        SentryTransaction sentryTransaction2;
        IScope iScope = this.f8564f;
        io.sentry.util.a.s("transaction is required", sentryTransaction);
        ArrayList arrayList = sentryTransaction.f10045Q;
        SentryId sentryId = SentryId.EMPTY_ID;
        boolean z3 = false;
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
            return sentryId;
        }
        if (sentryTransaction.f10044M != null) {
            Boolean bool = Boolean.TRUE;
            w1 j = sentryTransaction.getContexts().j();
            if (j == null) {
                tracesSamplingDecision = null;
            } else {
                tracesSamplingDecision = j.f10464Q;
            }
            if (tracesSamplingDecision != null) {
                z3 = tracesSamplingDecision.f8746a.booleanValue();
            }
            if (!bool.equals(Boolean.valueOf(z3))) {
                getOptions().getLogger().r(SentryLevel.DEBUG, "Transaction %s was dropped due to sampling decision.", sentryTransaction.getEventId());
                if (getOptions().getBackpressureMonitor().a() > 0) {
                    IClientReportRecorder clientReportRecorder = getOptions().getClientReportRecorder();
                    DiscardReason discardReason = DiscardReason.BACKPRESSURE;
                    clientReportRecorder.b(discardReason, DataCategory.Transaction);
                    getOptions().getClientReportRecorder().d(discardReason, DataCategory.Span, arrayList.size() + 1);
                    return sentryId;
                }
                IClientReportRecorder clientReportRecorder2 = getOptions().getClientReportRecorder();
                DiscardReason discardReason2 = DiscardReason.SAMPLE_RATE;
                clientReportRecorder2.b(discardReason2, DataCategory.Transaction);
                getOptions().getClientReportRecorder().d(discardReason2, DataCategory.Span, arrayList.size() + 1);
                return sentryId;
            }
            try {
                sentryTransaction2 = sentryTransaction;
                try {
                    return iScope.getClient().e(sentryTransaction2, traceContext, iScope, hint, profilingTraceData);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    getOptions().getLogger().E(SentryLevel.ERROR, "Error while capturing transaction with id: " + sentryTransaction2.getEventId(), th2);
                    return sentryId;
                }
            } catch (Throwable th3) {
                th = th3;
                sentryTransaction2 = sentryTransaction;
            }
        } else {
            getOptions().getLogger().r(SentryLevel.WARNING, "Transaction: %s is not finished and this 'captureTransaction' call is a no-op.", sentryTransaction.getEventId());
            return sentryId;
        }
    }

    @Override // io.sentry.IScopes
    public final void captureUserFeedback(UserFeedback userFeedback) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'captureUserFeedback' call is a no-op.", new Object[0]);
            return;
        }
        try {
            this.f8564f.getClient().captureUserFeedback(userFeedback);
        } catch (Throwable th) {
            getOptions().getLogger().E(SentryLevel.ERROR, "Error while capturing captureUserFeedback: " + userFeedback.toString(), th);
        }
    }

    @Override // io.sentry.IScopes
    public final void clearBreadcrumbs() {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'clearBreadcrumbs' call is a no-op.", new Object[0]);
        } else {
            this.f8564f.clearBreadcrumbs();
        }
    }

    @Override // io.sentry.IScopes
    public final void close(boolean z3) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'close' call is a no-op.", new Object[0]);
            return;
        }
        try {
            for (Integration integration : getOptions().getIntegrations()) {
                if (integration instanceof Closeable) {
                    try {
                        ((Closeable) integration).close();
                    } catch (Throwable th) {
                        getOptions().getLogger().r(SentryLevel.WARNING, "Failed to close the integration {}.", integration, th);
                    }
                }
            }
            for (EventProcessor eventProcessor : getOptions().getEventProcessors()) {
                if (eventProcessor instanceof Closeable) {
                    try {
                        ((Closeable) eventProcessor).close();
                    } catch (Throwable th2) {
                        getOptions().getLogger().r(SentryLevel.WARNING, "Failed to close the event processor {}.", eventProcessor, th2);
                    }
                }
            }
            boolean isEnabled = isEnabled();
            C1158i c1158i = this.f8564f;
            if (!isEnabled) {
                getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            } else {
                try {
                    c1158i.b(null).clear();
                } catch (Throwable th3) {
                    getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th3);
                }
            }
            ScopeType scopeType = ScopeType.ISOLATION;
            if (!isEnabled()) {
                getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            } else {
                try {
                    c1158i.b(scopeType).clear();
                } catch (Throwable th4) {
                    getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th4);
                }
            }
            getOptions().getBackpressureMonitor().close();
            getOptions().getTransactionProfiler().close();
            getOptions().getContinuousProfiler().close(true);
            getOptions().getCompositePerformanceCollector().close();
            getOptions().getConnectionStatusProvider().close();
            if (!z3) {
                getOptions().getTimerExecutorService().a(getOptions().getShutdownTimeoutMillis());
            }
            ISentryExecutorService executorService = getOptions().getExecutorService();
            if (z3) {
                try {
                    executorService.submit(new U1.y(this, 6, executorService));
                } catch (RejectedExecutionException e5) {
                    getOptions().getLogger().E(SentryLevel.WARNING, "Failed to submit executor service shutdown task during restart. Shutting down synchronously.", e5);
                    executorService.a(getOptions().getShutdownTimeoutMillis());
                }
            } else {
                executorService.a(getOptions().getShutdownTimeoutMillis());
            }
            ScopeType scopeType2 = ScopeType.CURRENT;
            if (!isEnabled()) {
                getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            } else {
                try {
                    c1158i.b(scopeType2).getClient().close(z3);
                } catch (Throwable th5) {
                    getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th5);
                }
            }
            ScopeType scopeType3 = ScopeType.ISOLATION;
            if (!isEnabled()) {
                getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            } else {
                try {
                    c1158i.b(scopeType3).getClient().close(z3);
                } catch (Throwable th6) {
                    getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th6);
                }
            }
            ScopeType scopeType4 = ScopeType.GLOBAL;
            if (!isEnabled()) {
                getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
                return;
            }
            try {
                c1158i.b(scopeType4).getClient().close(z3);
            } catch (Throwable th7) {
                getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th7);
            }
        } catch (Throwable th8) {
            getOptions().getLogger().E(SentryLevel.ERROR, "Error while closing the Scopes.", th8);
        }
    }

    @Override // io.sentry.IScopes
    public final void configureScope(ScopeType scopeType, ScopeCallback scopeCallback) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            scopeCallback.run(this.f8564f.b(scopeType));
        } catch (Throwable th) {
            getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th);
        }
    }

    @Override // io.sentry.IScopes
    public final TransactionContext continueTrace(String str, List list) {
        PropagationContext a6 = PropagationContext.a(getOptions().getLogger(), str, list, getOptions());
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
        } else {
            try {
                IScope b6 = this.f8564f.b(null);
                b6.withPropagationContext(new G0(b6, a6, 0));
            } catch (Throwable th) {
                getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th);
            }
        }
        if (!getOptions().isTracingEnabled()) {
            return null;
        }
        return TransactionContext.b(a6);
    }

    public final SentryId d(String str, SentryLevel sentryLevel, ScopeCallback scopeCallback) {
        SentryId sentryId = SentryId.EMPTY_ID;
        boolean isEnabled = isEnabled();
        C1158i c1158i = this.f8564f;
        if (!isEnabled) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'captureMessage' call is a no-op.", new Object[0]);
        } else if (str == null) {
            getOptions().getLogger().r(SentryLevel.WARNING, "captureMessage called with null parameter.", new Object[0]);
        } else {
            try {
                sentryId = c1158i.getClient().g(str, sentryLevel, a(c1158i, scopeCallback));
            } catch (Throwable th) {
                getOptions().getLogger().E(SentryLevel.ERROR, "Error while capturing message: ".concat(str), th);
            }
        }
        c1158i.setLastEventId(sentryId);
        return sentryId;
    }

    @Override // io.sentry.IScopes
    public final void endSession() {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'endSession' call is a no-op.", new Object[0]);
            return;
        }
        C1158i c1158i = this.f8564f;
        Session endSession = c1158i.endSession();
        if (endSession != null) {
            c1158i.getClient().a(endSession, io.sentry.util.a.f(new n1.h(11)));
        }
    }

    @Override // io.sentry.IScopes
    public final IFeedbackApi feedback() {
        return this.f8567i;
    }

    @Override // io.sentry.IScopes
    public final void flush(long j) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'flush' call is a no-op.", new Object[0]);
            return;
        }
        try {
            this.f8564f.getClient().flush(j);
        } catch (Throwable th) {
            getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'client.flush'.", th);
        }
    }

    @Override // io.sentry.IScopes
    public final IScopes forkedCurrentScope(String str) {
        return new H0(this.f8559a.m17clone(), this.f8560b, this.f8561c, this);
    }

    @Override // io.sentry.IScopes
    public final IScopes forkedScopes(String str) {
        return new H0(this.f8559a.m17clone(), this.f8560b.m17clone(), this.f8561c, this);
    }

    @Override // io.sentry.IScopes
    public final BaggageHeader getBaggage() {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'getBaggage' call is a no-op.", new Object[0]);
            return null;
        }
        io.sentry.util.q b6 = io.sentry.util.r.b(this, getSpan());
        if (b6 == null) {
            return null;
        }
        return (BaggageHeader) b6.f10418M;
    }

    @Override // io.sentry.IScopes
    public final IScope getGlobalScope() {
        return this.f8561c;
    }

    @Override // io.sentry.IScopes
    public final IScope getIsolationScope() {
        return this.f8560b;
    }

    @Override // io.sentry.IScopes
    public final SentryId getLastEventId() {
        return this.f8564f.f9922a.getLastEventId();
    }

    @Override // io.sentry.IScopes
    public final SentryOptions getOptions() {
        return this.f8564f.f9922a.getOptions();
    }

    @Override // io.sentry.IScopes
    public final IScopes getParentScopes() {
        return this.f8562d;
    }

    @Override // io.sentry.IScopes
    public final RateLimiter getRateLimiter() {
        return this.f8564f.getClient().getRateLimiter();
    }

    @Override // io.sentry.IScopes
    public final IScope getScope() {
        return this.f8559a;
    }

    @Override // io.sentry.IScopes
    public final ISpan getSpan() {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'getSpan' call is a no-op.", new Object[0]);
            return null;
        }
        return this.f8564f.getSpan();
    }

    @Override // io.sentry.IScopes
    public final SentryTraceHeader getTraceparent() {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'getTraceparent' call is a no-op.", new Object[0]);
            return null;
        }
        io.sentry.util.q b6 = io.sentry.util.r.b(this, getSpan());
        if (b6 == null) {
            return null;
        }
        return (SentryTraceHeader) b6.f10417L;
    }

    @Override // io.sentry.IScopes
    public final ITransaction getTransaction() {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'getTransaction' call is a no-op.", new Object[0]);
            return null;
        }
        return this.f8564f.getTransaction();
    }

    @Override // io.sentry.IScopes
    public final boolean isAncestorOf(IScopes iScopes) {
        if (iScopes == null) {
            return false;
        }
        if (this == iScopes) {
            return true;
        }
        if (iScopes.getParentScopes() == null) {
            return false;
        }
        return isAncestorOf(iScopes.getParentScopes());
    }

    @Override // io.sentry.IScopes
    public final Boolean isCrashedLastRun() {
        O0 o02 = O0.f8599d;
        String cacheDirPath = getOptions().getCacheDirPath();
        boolean isEnableAutoSessionTracking = getOptions().isEnableAutoSessionTracking();
        AutoClosableReentrantLock autoClosableReentrantLock = o02.f8602c;
        autoClosableReentrantLock.a();
        try {
            if (o02.f8600a) {
                Boolean bool = o02.f8601b;
                autoClosableReentrantLock.close();
                return bool;
            }
            if (cacheDirPath == null) {
                autoClosableReentrantLock.close();
                return null;
            }
            boolean z3 = true;
            o02.f8600a = true;
            File file = new File(cacheDirPath, "last_crash");
            File file2 = new File(cacheDirPath, ".sentry-native/last_crash");
            if (file.exists()) {
                file.delete();
            } else {
                if (file2.exists()) {
                    if (!isEnableAutoSessionTracking) {
                        file2.delete();
                    }
                    o02.f8601b = Boolean.valueOf(z3);
                    autoClosableReentrantLock.close();
                    return o02.f8601b;
                }
                z3 = false;
                o02.f8601b = Boolean.valueOf(z3);
                autoClosableReentrantLock.close();
                return o02.f8601b;
            }
            o02.f8601b = Boolean.valueOf(z3);
            autoClosableReentrantLock.close();
            return o02.f8601b;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.IScopes
    public final boolean isEnabled() {
        return this.f8564f.getClient().isEnabled();
    }

    @Override // io.sentry.IScopes
    public final boolean isHealthy() {
        return this.f8564f.getClient().isHealthy();
    }

    @Override // io.sentry.IScopes
    public final ILoggerApi logger() {
        return this.f8565g;
    }

    @Override // io.sentry.IScopes
    public final IMetricsApi metrics() {
        return this.f8566h;
    }

    @Override // io.sentry.IScopes
    public final void popScope() {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'popScope' call is a no-op.", new Object[0]);
            return;
        }
        H0 h0 = this.f8562d;
        if (h0 != null) {
            Sentry.setCurrentScopes(h0);
        }
    }

    @Override // io.sentry.IScopes
    public final ISentryLifecycleToken pushIsolationScope() {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'pushIsolationScope' call is a no-op.", new Object[0]);
            return C1163k0.f9961H;
        }
        return Sentry.setCurrentScopes((H0) forkedScopes("pushIsolationScope"));
    }

    @Override // io.sentry.IScopes
    public final ISentryLifecycleToken pushScope() {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'pushScope' call is a no-op.", new Object[0]);
            return C1163k0.f9961H;
        }
        return Sentry.setCurrentScopes((H0) forkedCurrentScope("pushScope"));
    }

    @Override // io.sentry.IScopes
    public final void removeAttribute(String str) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'removeAttribute' call is a no-op.", new Object[0]);
        } else {
            this.f8564f.removeAttribute(str);
        }
    }

    @Override // io.sentry.IScopes
    public final void removeExtra(String str) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'removeExtra' call is a no-op.", new Object[0]);
        } else if (str == null) {
            getOptions().getLogger().r(SentryLevel.WARNING, "removeExtra called with null parameter.", new Object[0]);
        } else {
            this.f8564f.removeExtra(str);
        }
    }

    @Override // io.sentry.IScopes
    public final void removeTag(String str) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'removeTag' call is a no-op.", new Object[0]);
        } else if (str == null) {
            getOptions().getLogger().r(SentryLevel.WARNING, "removeTag called with null parameter.", new Object[0]);
        } else {
            this.f8564f.removeTag(str);
        }
    }

    @Override // io.sentry.IScopes
    public final void reportFullyDisplayed() {
        if (getOptions().isEnableTimeToFullDisplayTracing()) {
            CopyOnWriteArrayList copyOnWriteArrayList = getOptions().getFullyDisplayedReporter().f8554a;
            Iterator it = copyOnWriteArrayList.iterator();
            copyOnWriteArrayList.clear();
            while (it.hasNext()) {
                C1112f c1112f = (C1112f) it.next();
                ActivityLifecycleIntegration activityLifecycleIntegration = c1112f.f9112a;
                ISpan iSpan = c1112f.f9113b;
                ISpan iSpan2 = c1112f.f9114c;
                int i6 = ActivityLifecycleIntegration.f8825p0;
                Future future = activityLifecycleIntegration.f8840i0;
                if (future != null) {
                    future.cancel(false);
                    activityLifecycleIntegration.f8840i0 = null;
                }
                AutoClosableReentrantLock autoClosableReentrantLock = activityLifecycleIntegration.f8845n0;
                autoClosableReentrantLock.a();
                try {
                    if (!iSpan.i()) {
                        activityLifecycleIntegration.f8844m0 = true;
                    } else {
                        SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.f8829Q;
                        if (sentryAndroidOptions != null) {
                            P0 a6 = sentryAndroidOptions.getDateProvider().a();
                            iSpan2.n("time_to_full_display", Long.valueOf(TimeUnit.NANOSECONDS.toMillis(a6.b(iSpan2.x()))), W.MILLISECOND);
                            ActivityLifecycleIntegration.o(iSpan2, a6, null);
                        } else if (!iSpan2.i()) {
                            iSpan2.u();
                        }
                    }
                    autoClosableReentrantLock.close();
                } catch (Throwable th) {
                    try {
                        autoClosableReentrantLock.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
    }

    @Override // io.sentry.IScopes
    public final void setActiveSpan(ISpan iSpan) {
        this.f8564f.setActiveSpan(iSpan);
    }

    @Override // io.sentry.IScopes
    public final void setAttribute(String str, Object obj) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'setAttribute' call is a no-op.", new Object[0]);
        } else {
            this.f8564f.setAttribute(str, obj);
        }
    }

    @Override // io.sentry.IScopes
    public final void setAttributes(SentryAttributes sentryAttributes) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'setAttributes' call is a no-op.", new Object[0]);
        } else {
            this.f8564f.setAttributes(sentryAttributes);
        }
    }

    @Override // io.sentry.IScopes
    public final void setExtra(String str, String str2) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'setExtra' call is a no-op.", new Object[0]);
        } else if (str != null && str2 != null) {
            this.f8564f.setExtra(str, str2);
        } else {
            getOptions().getLogger().r(SentryLevel.WARNING, "setExtra called with null parameter.", new Object[0]);
        }
    }

    @Override // io.sentry.IScopes
    public final void setFingerprint(List list) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'setFingerprint' call is a no-op.", new Object[0]);
        } else if (list == null) {
            getOptions().getLogger().r(SentryLevel.WARNING, "setFingerprint called with null parameter.", new Object[0]);
        } else {
            this.f8564f.setFingerprint(list);
        }
    }

    @Override // io.sentry.IScopes
    public final void setLevel(SentryLevel sentryLevel) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'setLevel' call is a no-op.", new Object[0]);
        } else {
            this.f8564f.setLevel(sentryLevel);
        }
    }

    @Override // io.sentry.IScopes
    public final void setSpanContext(Throwable th, ISpan iSpan, String str) {
        this.f8564f.setSpanContext(th, iSpan, str);
    }

    @Override // io.sentry.IScopes
    public final void setTag(String str, String str2) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'setTag' call is a no-op.", new Object[0]);
        } else if (str != null && str2 != null) {
            this.f8564f.setTag(str, str2);
        } else {
            getOptions().getLogger().r(SentryLevel.WARNING, "setTag called with null parameter.", new Object[0]);
        }
    }

    @Override // io.sentry.IScopes
    public final void setTransaction(String str) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'setTransaction' call is a no-op.", new Object[0]);
        } else if (str != null) {
            this.f8564f.setTransaction(str);
        } else {
            getOptions().getLogger().r(SentryLevel.WARNING, "Transaction cannot be null", new Object[0]);
        }
    }

    @Override // io.sentry.IScopes
    public final void setUser(User user) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'setUser' call is a no-op.", new Object[0]);
        } else {
            this.f8564f.setUser(user);
        }
    }

    @Override // io.sentry.IScopes
    public final void startProfiler() {
        if (getOptions().isContinuousProfilingEnabled()) {
            ProfileLifecycle profileLifecycle = getOptions().getProfileLifecycle();
            ProfileLifecycle profileLifecycle2 = ProfileLifecycle.MANUAL;
            if (profileLifecycle != profileLifecycle2) {
                getOptions().getLogger().r(SentryLevel.WARNING, "Profiling lifecycle is %s. Profiling cannot be started manually.", getOptions().getProfileLifecycle().name());
                return;
            } else {
                getOptions().getContinuousProfiler().b(profileLifecycle2, getOptions().getInternalTracesSampler());
                return;
            }
        }
        if (getOptions().isProfilingEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Continuous Profiling is not enabled. Set profilesSampleRate and profilesSampler to null to enable it.", new Object[0]);
        }
    }

    @Override // io.sentry.IScopes
    public final void startSession() {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'startSession' call is a no-op.", new Object[0]);
            return;
        }
        C1158i c1158i = this.f8564f;
        Scope.SessionPair startSession = c1158i.startSession();
        if (startSession != null) {
            if (startSession.getPrevious() != null) {
                c1158i.getClient().a(startSession.getPrevious(), io.sentry.util.a.f(new n1.h(11)));
            }
            c1158i.getClient().a(startSession.getCurrent(), io.sentry.util.a.f(new io.sentry.hints.j(0)));
            return;
        }
        getOptions().getLogger().r(SentryLevel.WARNING, "Session could not be started.", new Object[0]);
    }

    @Override // io.sentry.IScopes
    public final ITransaction startTransaction(TransactionContext transactionContext, TransactionOptions transactionOptions) {
        double doubleValue;
        Double valueOf;
        io.sentry.util.a.s("transactionContext is required", transactionContext);
        transactionContext.f10469b0 = (String) transactionOptions.f7544d;
        boolean isEnabled = isEnabled();
        ITransaction iTransaction = C1178s0.f10314a;
        if (!isEnabled) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
        } else if (io.sentry.util.o.a(transactionContext.f10469b0, getOptions().getIgnoredSpanOrigins())) {
            getOptions().getLogger().r(SentryLevel.DEBUG, "Returning no-op for span origin %s as the SDK has been configured to ignore it", transactionContext.f10469b0);
        } else if (!getOptions().getInstrumenter().equals(transactionContext.f10472e0)) {
            getOptions().getLogger().r(SentryLevel.DEBUG, "Returning no-op for instrumenter %s as the SDK has been configured to use instrumenter %s", transactionContext.f10472e0, getOptions().getInstrumenter());
        } else if (!getOptions().isTracingEnabled()) {
            getOptions().getLogger().r(SentryLevel.INFO, "Tracing is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
        } else {
            C1141b c1141b = transactionContext.f10473f0;
            if (c1141b == null || (valueOf = c1141b.f9787d) == null) {
                Double d6 = this.f8564f.getPropagationContext().f8649e.f9787d;
                if (d6 == null) {
                    doubleValue = 0.0d;
                } else {
                    doubleValue = d6.doubleValue();
                }
                valueOf = Double.valueOf(doubleValue);
            }
            TracesSamplingDecision a6 = getOptions().getInternalTracesSampler().a(new SamplingContext(transactionContext, valueOf));
            Boolean bool = a6.f8746a;
            transactionContext.a(a6);
            ISpanFactory spanFactory = getOptions().getSpanFactory();
            if (bool.booleanValue() && getOptions().isContinuousProfilingEnabled()) {
                ProfileLifecycle profileLifecycle = getOptions().getProfileLifecycle();
                ProfileLifecycle profileLifecycle2 = ProfileLifecycle.TRACE;
                if (profileLifecycle == profileLifecycle2 && transactionContext.h0.equals(SentryId.EMPTY_ID)) {
                    getOptions().getContinuousProfiler().b(profileLifecycle2, getOptions().getInternalTracesSampler());
                }
            }
            iTransaction = spanFactory.a(transactionContext, this, transactionOptions, this.f8563e);
            if (bool.booleanValue() && a6.f8749d.booleanValue()) {
                ITransactionProfiler transactionProfiler = getOptions().getTransactionProfiler();
                if (!transactionProfiler.d()) {
                    transactionProfiler.start();
                    transactionProfiler.f(iTransaction);
                } else if (transactionOptions.f8755e) {
                    transactionProfiler.f(iTransaction);
                }
            }
        }
        if (E0.ON == ((E0) transactionOptions.f7543c)) {
            iTransaction.w();
        }
        return iTransaction;
    }

    @Override // io.sentry.IScopes
    public final void stopProfiler() {
        if (getOptions().isContinuousProfilingEnabled()) {
            ProfileLifecycle profileLifecycle = getOptions().getProfileLifecycle();
            ProfileLifecycle profileLifecycle2 = ProfileLifecycle.MANUAL;
            if (profileLifecycle != profileLifecycle2) {
                getOptions().getLogger().r(SentryLevel.WARNING, "Profiling lifecycle is %s. Profiling cannot be stopped manually.", getOptions().getProfileLifecycle().name());
                return;
            } else {
                getOptions().getLogger().r(SentryLevel.DEBUG, "Stopped continuous Profiling.", new Object[0]);
                getOptions().getContinuousProfiler().a(profileLifecycle2);
                return;
            }
        }
        getOptions().getLogger().r(SentryLevel.WARNING, "Continuous Profiling is not enabled. Set profilesSampleRate and profilesSampler to null to enable it.", new Object[0]);
    }

    @Override // io.sentry.IScopes
    public final void withIsolationScope(ScopeCallback scopeCallback) {
        if (!isEnabled()) {
            try {
                scopeCallback.run(C1159i0.f9925b);
                return;
            } catch (Throwable th) {
                getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'withIsolationScope' callback.", th);
                return;
            }
        }
        IScopes forkedScopes = forkedScopes("withIsolationScope");
        try {
            ISentryLifecycleToken currentScopes = Sentry.setCurrentScopes((H0) forkedScopes);
            try {
                scopeCallback.run(((H0) forkedScopes).f8560b);
                if (currentScopes != null) {
                    currentScopes.close();
                }
            } finally {
            }
        } catch (Throwable th2) {
            getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'withIsolationScope' callback.", th2);
        }
    }

    @Override // io.sentry.IScopes
    public final void withScope(ScopeCallback scopeCallback) {
        if (!isEnabled()) {
            try {
                scopeCallback.run(C1159i0.f9925b);
                return;
            } catch (Throwable th) {
                getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'withScope' callback.", th);
                return;
            }
        }
        IScopes forkedCurrentScope = forkedCurrentScope("withScope");
        try {
            ISentryLifecycleToken currentScopes = Sentry.setCurrentScopes((H0) forkedCurrentScope);
            try {
                scopeCallback.run(((H0) forkedCurrentScope).f8559a);
                if (currentScopes != null) {
                    currentScopes.close();
                }
            } finally {
            }
        } catch (Throwable th2) {
            getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'withScope' callback.", th2);
        }
    }

    @Override // io.sentry.IScopes
    public final SentryId captureEvent(SentryEvent sentryEvent, Hint hint, ScopeCallback scopeCallback) {
        return b(sentryEvent, hint, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureException(Throwable th, Hint hint, ScopeCallback scopeCallback) {
        return c(th, hint, scopeCallback);
    }

    @Override // io.sentry.IScopes
    public final SentryId captureMessage(String str, SentryLevel sentryLevel, ScopeCallback scopeCallback) {
        return d(str, sentryLevel, scopeCallback);
    }

    @Override // io.sentry.IScopes
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final IHub m10clone() {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Disabled Scopes cloned.", new Object[0]);
        }
        return new D(forkedScopes("scopes clone"));
    }

    @Override // io.sentry.IScopes
    public final void setAttribute(SentryAttribute sentryAttribute) {
        if (!isEnabled()) {
            getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'setAttribute' call is a no-op.", new Object[0]);
        } else {
            this.f8564f.setAttribute(sentryAttribute);
        }
    }

    @Override // io.sentry.IScopes
    public final void addBreadcrumb(Breadcrumb breadcrumb) {
        addBreadcrumb(breadcrumb, new Hint());
    }
}
