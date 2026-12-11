package io.sentry;

import io.sentry.Scope;
import io.sentry.featureflags.FeatureFlagBuffer;
import io.sentry.featureflags.IFeatureFlagBuffer;
import io.sentry.internal.eventprocessor.EventProcessorAndOrder;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.FeatureFlags;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.util.EventProcessorUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes4.dex */
public final class CombinedScopeView implements IScope {
    private final IScope globalScope;
    private final IScope isolationScope;
    private final IScope scope;

    public CombinedScopeView(IScope iScope, IScope iScope2, IScope iScope3) {
        this.globalScope = iScope;
        this.isolationScope = iScope2;
        this.scope = iScope3;
    }

    @Override // io.sentry.IScope
    public SentryLevel getLevel() {
        SentryLevel level = this.scope.getLevel();
        if (level != null) {
            return level;
        }
        SentryLevel level2 = this.isolationScope.getLevel();
        return level2 != null ? level2 : this.globalScope.getLevel();
    }

    @Override // io.sentry.IScope
    public void setLevel(SentryLevel sentryLevel) {
        getDefaultWriteScope().setLevel(sentryLevel);
    }

    @Override // io.sentry.IScope
    public String getTransactionName() {
        String transactionName = this.scope.getTransactionName();
        if (transactionName != null) {
            return transactionName;
        }
        String transactionName2 = this.isolationScope.getTransactionName();
        return transactionName2 != null ? transactionName2 : this.globalScope.getTransactionName();
    }

    @Override // io.sentry.IScope
    public void setTransaction(String str) {
        getDefaultWriteScope().setTransaction(str);
    }

    @Override // io.sentry.IScope
    public ISpan getSpan() {
        ISpan span = this.scope.getSpan();
        if (span != null) {
            return span;
        }
        ISpan span2 = this.isolationScope.getSpan();
        return span2 != null ? span2 : this.globalScope.getSpan();
    }

    @Override // io.sentry.IScope
    public void setActiveSpan(ISpan iSpan) {
        this.scope.setActiveSpan(iSpan);
    }

    @Override // io.sentry.IScope
    public void setTransaction(ITransaction iTransaction) {
        getDefaultWriteScope().setTransaction(iTransaction);
    }

    @Override // io.sentry.IScope
    public User getUser() {
        User user = this.scope.getUser();
        if (user != null) {
            return user;
        }
        User user2 = this.isolationScope.getUser();
        return user2 != null ? user2 : this.globalScope.getUser();
    }

    @Override // io.sentry.IScope
    public void setUser(User user) {
        getDefaultWriteScope().setUser(user);
    }

    @Override // io.sentry.IScope
    public String getScreen() {
        String screen = this.scope.getScreen();
        if (screen != null) {
            return screen;
        }
        String screen2 = this.isolationScope.getScreen();
        return screen2 != null ? screen2 : this.globalScope.getScreen();
    }

    @Override // io.sentry.IScope
    public void setScreen(String str) {
        getDefaultWriteScope().setScreen(str);
    }

    @Override // io.sentry.IScope
    public Request getRequest() {
        Request request = this.scope.getRequest();
        if (request != null) {
            return request;
        }
        Request request2 = this.isolationScope.getRequest();
        return request2 != null ? request2 : this.globalScope.getRequest();
    }

    @Override // io.sentry.IScope
    public void setRequest(Request request) {
        getDefaultWriteScope().setRequest(request);
    }

    @Override // io.sentry.IScope
    public List<String> getFingerprint() {
        List<String> fingerprint = this.scope.getFingerprint();
        if (!fingerprint.isEmpty()) {
            return fingerprint;
        }
        List<String> fingerprint2 = this.isolationScope.getFingerprint();
        return !fingerprint2.isEmpty() ? fingerprint2 : this.globalScope.getFingerprint();
    }

    @Override // io.sentry.IScope
    public void setFingerprint(List<String> list) {
        getDefaultWriteScope().setFingerprint(list);
    }

    @Override // io.sentry.IScope
    public Queue<Breadcrumb> getBreadcrumbs() {
        Queue<Breadcrumb> breadcrumbs = this.globalScope.getBreadcrumbs();
        Queue<Breadcrumb> breadcrumbs2 = this.isolationScope.getBreadcrumbs();
        Queue<Breadcrumb> breadcrumbs3 = this.scope.getBreadcrumbs();
        boolean isEmpty = breadcrumbs.isEmpty();
        boolean isEmpty2 = breadcrumbs2.isEmpty();
        boolean isEmpty3 = breadcrumbs3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Queue) getDefaultScopeValue(breadcrumbs, breadcrumbs2, breadcrumbs3);
        }
        if (isEmpty2 && isEmpty3) {
            return breadcrumbs;
        }
        if (isEmpty && isEmpty3) {
            return breadcrumbs2;
        }
        if (isEmpty && isEmpty2) {
            return breadcrumbs3;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(breadcrumbs);
        arrayList.addAll(breadcrumbs2);
        arrayList.addAll(breadcrumbs3);
        Collections.sort(arrayList);
        Queue<Breadcrumb> createBreadcrumbsList = Scope.createBreadcrumbsList(this.scope.getOptions().getMaxBreadcrumbs());
        createBreadcrumbsList.addAll(arrayList);
        return createBreadcrumbsList;
    }

    @Override // io.sentry.IScope
    public void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
        getDefaultWriteScope().addBreadcrumb(breadcrumb, hint);
    }

    @Override // io.sentry.IScope
    public void addBreadcrumb(Breadcrumb breadcrumb) {
        getDefaultWriteScope().addBreadcrumb(breadcrumb);
    }

    @Override // io.sentry.IScope
    public void clearBreadcrumbs() {
        getDefaultWriteScope().clearBreadcrumbs();
    }

    @Override // io.sentry.IScope
    public void clearTransaction() {
        getDefaultWriteScope().clearTransaction();
    }

    @Override // io.sentry.IScope
    public ITransaction getTransaction() {
        ITransaction transaction = this.scope.getTransaction();
        if (transaction != null) {
            return transaction;
        }
        ITransaction transaction2 = this.isolationScope.getTransaction();
        return transaction2 != null ? transaction2 : this.globalScope.getTransaction();
    }

    @Override // io.sentry.IScope
    public void clear() {
        getDefaultWriteScope().clear();
    }

    @Override // io.sentry.IScope
    public Map<String, String> getTags() {
        Map<String, String> tags = this.globalScope.getTags();
        Map<String, String> tags2 = this.isolationScope.getTags();
        Map<String, String> tags3 = this.scope.getTags();
        boolean isEmpty = tags.isEmpty();
        boolean isEmpty2 = tags2.isEmpty();
        boolean isEmpty3 = tags3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Map) getDefaultScopeValue(tags, tags2, tags3);
        }
        if (isEmpty2 && isEmpty3) {
            return tags;
        }
        if (isEmpty && isEmpty3) {
            return tags2;
        }
        if (isEmpty && isEmpty2) {
            return tags3;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(tags);
        concurrentHashMap.putAll(tags2);
        concurrentHashMap.putAll(tags3);
        return concurrentHashMap;
    }

    @Override // io.sentry.IScope
    public void setTag(String str, String str2) {
        getDefaultWriteScope().setTag(str, str2);
    }

    @Override // io.sentry.IScope
    public void removeTag(String str) {
        getDefaultWriteScope().removeTag(str);
    }

    @Override // io.sentry.IScope
    public Map<String, SentryAttribute> getAttributes() {
        Map<String, SentryAttribute> attributes = this.globalScope.getAttributes();
        Map<String, SentryAttribute> attributes2 = this.isolationScope.getAttributes();
        Map<String, SentryAttribute> attributes3 = this.scope.getAttributes();
        boolean isEmpty = attributes.isEmpty();
        boolean isEmpty2 = attributes2.isEmpty();
        boolean isEmpty3 = attributes3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Map) getDefaultScopeValue(attributes, attributes2, attributes3);
        }
        if (isEmpty2 && isEmpty3) {
            return attributes;
        }
        if (isEmpty && isEmpty3) {
            return attributes2;
        }
        if (isEmpty && isEmpty2) {
            return attributes3;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(attributes);
        concurrentHashMap.putAll(attributes2);
        concurrentHashMap.putAll(attributes3);
        return concurrentHashMap;
    }

    @Override // io.sentry.IScope
    public void setAttribute(String str, Object obj) {
        getDefaultWriteScope().setAttribute(str, obj);
    }

    @Override // io.sentry.IScope
    public void setAttribute(SentryAttribute sentryAttribute) {
        getDefaultWriteScope().setAttribute(sentryAttribute);
    }

    @Override // io.sentry.IScope
    public void setAttributes(SentryAttributes sentryAttributes) {
        getDefaultWriteScope().setAttributes(sentryAttributes);
    }

    @Override // io.sentry.IScope
    public void removeAttribute(String str) {
        getDefaultWriteScope().removeAttribute(str);
    }

    @Override // io.sentry.IScope
    public Map<String, Object> getExtras() {
        Map<String, Object> extras = this.globalScope.getExtras();
        Map<String, Object> extras2 = this.isolationScope.getExtras();
        Map<String, Object> extras3 = this.scope.getExtras();
        boolean isEmpty = extras.isEmpty();
        boolean isEmpty2 = extras2.isEmpty();
        boolean isEmpty3 = extras3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Map) getDefaultScopeValue(extras, extras2, extras3);
        }
        if (isEmpty2 && isEmpty3) {
            return extras;
        }
        if (isEmpty && isEmpty3) {
            return extras2;
        }
        if (isEmpty && isEmpty2) {
            return extras3;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(extras);
        concurrentHashMap.putAll(extras2);
        concurrentHashMap.putAll(extras3);
        return concurrentHashMap;
    }

    @Override // io.sentry.IScope
    public void setExtra(String str, String str2) {
        getDefaultWriteScope().setExtra(str, str2);
    }

    @Override // io.sentry.IScope
    public void removeExtra(String str) {
        getDefaultWriteScope().removeExtra(str);
    }

    @Override // io.sentry.IScope
    public Contexts getContexts() {
        return new CombinedContextsView(this.globalScope.getContexts(), this.isolationScope.getContexts(), this.scope.getContexts(), getOptions().getDefaultScopeType());
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Object obj) {
        getDefaultWriteScope().setContexts(str, obj);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Boolean bool) {
        getDefaultWriteScope().setContexts(str, bool);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, String str2) {
        getDefaultWriteScope().setContexts(str, str2);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Number number) {
        getDefaultWriteScope().setContexts(str, number);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Collection<?> collection) {
        getDefaultWriteScope().setContexts(str, collection);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Object[] objArr) {
        getDefaultWriteScope().setContexts(str, objArr);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Character ch) {
        getDefaultWriteScope().setContexts(str, ch);
    }

    @Override // io.sentry.IScope
    public void removeContexts(String str) {
        getDefaultWriteScope().removeContexts(str);
    }

    private IScope getDefaultWriteScope() {
        return getSpecificScope(null);
    }

    /* renamed from: io.sentry.CombinedScopeView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$sentry$ScopeType;

        static {
            int[] iArr = new int[ScopeType.values().length];
            $SwitchMap$io$sentry$ScopeType = iArr;
            try {
                iArr[ScopeType.CURRENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$sentry$ScopeType[ScopeType.ISOLATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$sentry$ScopeType[ScopeType.GLOBAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$sentry$ScopeType[ScopeType.COMBINED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private <T> T getDefaultScopeValue(T t, T t2, T t3) {
        int i = AnonymousClass1.$SwitchMap$io$sentry$ScopeType[getOptions().getDefaultScopeType().ordinal()];
        return i != 2 ? i != 3 ? t3 : t : t2;
    }

    IScope getSpecificScope(ScopeType scopeType) {
        if (scopeType != null) {
            int i = AnonymousClass1.$SwitchMap$io$sentry$ScopeType[scopeType.ordinal()];
            if (i == 1) {
                return this.scope;
            }
            if (i == 2) {
                return this.isolationScope;
            }
            if (i == 3) {
                return this.globalScope;
            }
            if (i == 4) {
                return this;
            }
        }
        int i2 = AnonymousClass1.$SwitchMap$io$sentry$ScopeType[getOptions().getDefaultScopeType().ordinal()];
        if (i2 == 1) {
            return this.scope;
        }
        if (i2 == 2) {
            return this.isolationScope;
        }
        if (i2 == 3) {
            return this.globalScope;
        }
        return this.scope;
    }

    @Override // io.sentry.IScope
    public List<Attachment> getAttachments() {
        List<Attachment> attachments = this.globalScope.getAttachments();
        List<Attachment> attachments2 = this.isolationScope.getAttachments();
        List<Attachment> attachments3 = this.scope.getAttachments();
        boolean isEmpty = attachments.isEmpty();
        boolean isEmpty2 = attachments2.isEmpty();
        boolean isEmpty3 = attachments3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (List) getDefaultScopeValue(attachments, attachments2, attachments3);
        }
        if (isEmpty2 && isEmpty3) {
            return attachments;
        }
        if (isEmpty && isEmpty3) {
            return attachments2;
        }
        if (isEmpty && isEmpty2) {
            return attachments3;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(attachments);
        copyOnWriteArrayList.addAll(attachments2);
        copyOnWriteArrayList.addAll(attachments3);
        return copyOnWriteArrayList;
    }

    @Override // io.sentry.IScope
    public void addAttachment(Attachment attachment) {
        getDefaultWriteScope().addAttachment(attachment);
    }

    @Override // io.sentry.IScope
    public void clearAttachments() {
        getDefaultWriteScope().clearAttachments();
    }

    @Override // io.sentry.IScope
    public List<EventProcessorAndOrder> getEventProcessorsWithOrder() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(this.globalScope.getEventProcessorsWithOrder());
        copyOnWriteArrayList.addAll(this.isolationScope.getEventProcessorsWithOrder());
        copyOnWriteArrayList.addAll(this.scope.getEventProcessorsWithOrder());
        Collections.sort(copyOnWriteArrayList);
        return copyOnWriteArrayList;
    }

    @Override // io.sentry.IScope
    public List<EventProcessor> getEventProcessors() {
        return EventProcessorUtils.unwrap(getEventProcessorsWithOrder());
    }

    @Override // io.sentry.IScope
    public void addEventProcessor(EventProcessor eventProcessor) {
        getDefaultWriteScope().addEventProcessor(eventProcessor);
    }

    @Override // io.sentry.IScope
    public Session withSession(Scope.IWithSession iWithSession) {
        return getDefaultWriteScope().withSession(iWithSession);
    }

    @Override // io.sentry.IScope
    public Scope.SessionPair startSession() {
        return getDefaultWriteScope().startSession();
    }

    @Override // io.sentry.IScope
    public Session endSession() {
        return getDefaultWriteScope().endSession();
    }

    @Override // io.sentry.IScope
    public void withTransaction(Scope.IWithTransaction iWithTransaction) {
        getDefaultWriteScope().withTransaction(iWithTransaction);
    }

    @Override // io.sentry.IScope
    public SentryOptions getOptions() {
        return this.globalScope.getOptions();
    }

    @Override // io.sentry.IScope
    public Session getSession() {
        Session session = this.scope.getSession();
        if (session != null) {
            return session;
        }
        Session session2 = this.isolationScope.getSession();
        return session2 != null ? session2 : this.globalScope.getSession();
    }

    @Override // io.sentry.IScope
    public void clearSession() {
        getDefaultWriteScope().clearSession();
    }

    @Override // io.sentry.IScope
    public void setPropagationContext(PropagationContext propagationContext) {
        getDefaultWriteScope().setPropagationContext(propagationContext);
    }

    @Override // io.sentry.IScope
    public PropagationContext getPropagationContext() {
        return getDefaultWriteScope().getPropagationContext();
    }

    @Override // io.sentry.IScope
    public PropagationContext withPropagationContext(Scope.IWithPropagationContext iWithPropagationContext) {
        return getDefaultWriteScope().withPropagationContext(iWithPropagationContext);
    }

    @Override // io.sentry.IScope
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public IScope m1715clone() {
        return new CombinedScopeView(this.globalScope, this.isolationScope.m1728clone(), this.scope.m1728clone());
    }

    @Override // io.sentry.IScope
    public void setLastEventId(SentryId sentryId) {
        this.globalScope.setLastEventId(sentryId);
        this.isolationScope.setLastEventId(sentryId);
        this.scope.setLastEventId(sentryId);
    }

    @Override // io.sentry.IScope
    public SentryId getLastEventId() {
        return this.globalScope.getLastEventId();
    }

    @Override // io.sentry.IScope
    public void bindClient(ISentryClient iSentryClient) {
        getDefaultWriteScope().bindClient(iSentryClient);
    }

    @Override // io.sentry.IScope
    public ISentryClient getClient() {
        ISentryClient client = this.scope.getClient();
        if (!(client instanceof NoOpSentryClient)) {
            return client;
        }
        ISentryClient client2 = this.isolationScope.getClient();
        return !(client2 instanceof NoOpSentryClient) ? client2 : this.globalScope.getClient();
    }

    @Override // io.sentry.IScope
    public void assignTraceContext(SentryEvent sentryEvent) {
        this.globalScope.assignTraceContext(sentryEvent);
    }

    @Override // io.sentry.IScope
    public void setSpanContext(Throwable th, ISpan iSpan, String str) {
        this.globalScope.setSpanContext(th, iSpan, str);
    }

    @Override // io.sentry.IScope
    public void replaceOptions(SentryOptions sentryOptions) {
        this.globalScope.replaceOptions(sentryOptions);
    }

    @Override // io.sentry.IScope
    public SentryId getReplayId() {
        SentryId replayId = this.scope.getReplayId();
        if (!SentryId.EMPTY_ID.equals(replayId)) {
            return replayId;
        }
        SentryId replayId2 = this.isolationScope.getReplayId();
        return !SentryId.EMPTY_ID.equals(replayId2) ? replayId2 : this.globalScope.getReplayId();
    }

    @Override // io.sentry.IScope
    public void setReplayId(SentryId sentryId) {
        getDefaultWriteScope().setReplayId(sentryId);
    }

    @Override // io.sentry.IScope
    public void addFeatureFlag(String str, Boolean bool) {
        getDefaultWriteScope().addFeatureFlag(str, bool);
        ISpan span = getSpan();
        if (span != null) {
            span.addFeatureFlag(str, bool);
        }
    }

    @Override // io.sentry.IScope
    public void clearFeatureFlags() {
        getDefaultWriteScope().clearFeatureFlags();
    }

    @Override // io.sentry.IScope
    public FeatureFlags getFeatureFlags() {
        return getFeatureFlagBuffer().getFeatureFlags();
    }

    @Override // io.sentry.IScope
    public IFeatureFlagBuffer getFeatureFlagBuffer() {
        return FeatureFlagBuffer.merged(getOptions(), this.globalScope.getFeatureFlagBuffer(), this.isolationScope.getFeatureFlagBuffer(), this.scope.getFeatureFlagBuffer());
    }
}
