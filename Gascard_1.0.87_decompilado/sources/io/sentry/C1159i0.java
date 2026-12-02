package io.sentry;

import io.sentry.Scope;
import io.sentry.featureflags.IFeatureFlagBuffer;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.FeatureFlags;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.util.LazyEvaluator;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1159i0 implements IScope {

    /* renamed from: b, reason: collision with root package name */
    public static final C1159i0 f9925b = new C1159i0();

    /* renamed from: a, reason: collision with root package name */
    public final LazyEvaluator f9926a = new LazyEvaluator(new f3.p(13));

    @Override // io.sentry.IScope
    /* renamed from: clone */
    public final IScope m17clone() {
        return f9925b;
    }

    @Override // io.sentry.IScope
    public final Session endSession() {
        return null;
    }

    @Override // io.sentry.IScope
    public final List getAttachments() {
        return new ArrayList();
    }

    @Override // io.sentry.IScope
    public final Queue getBreadcrumbs() {
        return new ArrayDeque();
    }

    @Override // io.sentry.IScope
    public final ISentryClient getClient() {
        return C1167m0.f9970a;
    }

    @Override // io.sentry.IScope
    public final Contexts getContexts() {
        return new Contexts();
    }

    @Override // io.sentry.IScope
    public final List getEventProcessors() {
        return new ArrayList();
    }

    @Override // io.sentry.IScope
    public final List getEventProcessorsWithOrder() {
        return new ArrayList();
    }

    @Override // io.sentry.IScope
    public final Map getExtras() {
        return new HashMap();
    }

    @Override // io.sentry.IScope
    public final IFeatureFlagBuffer getFeatureFlagBuffer() {
        return io.sentry.featureflags.c.f9898H;
    }

    @Override // io.sentry.IScope
    public final FeatureFlags getFeatureFlags() {
        return null;
    }

    @Override // io.sentry.IScope
    public final List getFingerprint() {
        return new ArrayList();
    }

    @Override // io.sentry.IScope
    public final SentryId getLastEventId() {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScope
    public final SentryLevel getLevel() {
        return null;
    }

    @Override // io.sentry.IScope
    public final SentryOptions getOptions() {
        return (SentryOptions) this.f9926a.a();
    }

    @Override // io.sentry.IScope
    public final PropagationContext getPropagationContext() {
        return new PropagationContext();
    }

    @Override // io.sentry.IScope
    public final SentryId getReplayId() {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IScope
    public final Request getRequest() {
        return null;
    }

    @Override // io.sentry.IScope
    public final String getScreen() {
        return null;
    }

    @Override // io.sentry.IScope
    public final Session getSession() {
        return null;
    }

    @Override // io.sentry.IScope
    public final ISpan getSpan() {
        return null;
    }

    @Override // io.sentry.IScope
    public final Map getTags() {
        return new HashMap();
    }

    @Override // io.sentry.IScope
    public final ITransaction getTransaction() {
        return null;
    }

    @Override // io.sentry.IScope
    public final String getTransactionName() {
        return null;
    }

    @Override // io.sentry.IScope
    public final User getUser() {
        return null;
    }

    @Override // io.sentry.IScope
    public final Scope.SessionPair startSession() {
        return null;
    }

    @Override // io.sentry.IScope
    public final PropagationContext withPropagationContext(Scope.IWithPropagationContext iWithPropagationContext) {
        return new PropagationContext();
    }

    @Override // io.sentry.IScope
    public final Session withSession(Scope.IWithSession iWithSession) {
        return null;
    }

    /* renamed from: clone, reason: collision with other method in class */
    public final Object m18clone() {
        return f9925b;
    }

    @Override // io.sentry.IScope
    public final void setAttribute(String str, Object obj) {
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Character ch) {
    }

    @Override // io.sentry.IScope
    public final void setTransaction(String str) {
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Number number) {
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Object obj) {
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, String str2) {
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Collection collection) {
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Object[] objArr) {
    }

    @Override // io.sentry.IScope
    public final void clear() {
    }

    @Override // io.sentry.IScope
    public final void clearBreadcrumbs() {
    }

    @Override // io.sentry.IScope
    public final void clearSession() {
    }

    @Override // io.sentry.IScope
    public final void clearTransaction() {
    }

    @Override // io.sentry.IScope
    public final void assignTraceContext(SentryEvent sentryEvent) {
    }

    @Override // io.sentry.IScope
    public final void bindClient(ISentryClient iSentryClient) {
    }

    @Override // io.sentry.IScope
    public final void removeAttribute(String str) {
    }

    @Override // io.sentry.IScope
    public final void removeContexts(String str) {
    }

    @Override // io.sentry.IScope
    public final void removeExtra(String str) {
    }

    @Override // io.sentry.IScope
    public final void removeTag(String str) {
    }

    @Override // io.sentry.IScope
    public final void replaceOptions(SentryOptions sentryOptions) {
    }

    @Override // io.sentry.IScope
    public final void setActiveSpan(ISpan iSpan) {
    }

    @Override // io.sentry.IScope
    public final void setAttribute(SentryAttribute sentryAttribute) {
    }

    @Override // io.sentry.IScope
    public final void setAttributes(SentryAttributes sentryAttributes) {
    }

    @Override // io.sentry.IScope
    public final void setFingerprint(List list) {
    }

    @Override // io.sentry.IScope
    public final void setLastEventId(SentryId sentryId) {
    }

    @Override // io.sentry.IScope
    public final void setLevel(SentryLevel sentryLevel) {
    }

    @Override // io.sentry.IScope
    public final void setPropagationContext(PropagationContext propagationContext) {
    }

    @Override // io.sentry.IScope
    public final void setReplayId(SentryId sentryId) {
    }

    @Override // io.sentry.IScope
    public final void setScreen(String str) {
    }

    @Override // io.sentry.IScope
    public final void setTransaction(ITransaction iTransaction) {
    }

    @Override // io.sentry.IScope
    public final void setUser(User user) {
    }

    @Override // io.sentry.IScope
    public final void withTransaction(Scope.IWithTransaction iWithTransaction) {
    }

    @Override // io.sentry.IScope
    public final void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
    }

    @Override // io.sentry.IScope
    public final void addFeatureFlag(String str, Boolean bool) {
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Boolean bool) {
    }

    @Override // io.sentry.IScope
    public final void setExtra(String str, String str2) {
    }

    @Override // io.sentry.IScope
    public final void setTag(String str, String str2) {
    }

    @Override // io.sentry.IScope
    public final void setSpanContext(Throwable th, ISpan iSpan, String str) {
    }
}
