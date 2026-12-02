package io.sentry;

import io.sentry.Scope;
import io.sentry.featureflags.IFeatureFlagBuffer;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.FeatureFlags;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1158i implements IScope {

    /* renamed from: a, reason: collision with root package name */
    public final IScope f9922a;

    /* renamed from: b, reason: collision with root package name */
    public final IScope f9923b;

    /* renamed from: c, reason: collision with root package name */
    public final IScope f9924c;

    public C1158i(IScope iScope, IScope iScope2, IScope iScope3) {
        this.f9922a = iScope;
        this.f9923b = iScope2;
        this.f9924c = iScope3;
    }

    public final Object a(Object obj, Object obj2, Object obj3) {
        int i6 = AbstractC1156h.f9912a[this.f9922a.getOptions().getDefaultScopeType().ordinal()];
        if (i6 != 2) {
            if (i6 != 3) {
                return obj3;
            }
            return obj;
        }
        return obj2;
    }

    @Override // io.sentry.IScope
    public final void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
        b(null).addBreadcrumb(breadcrumb, hint);
    }

    @Override // io.sentry.IScope
    public final void addFeatureFlag(String str, Boolean bool) {
        b(null).addFeatureFlag(str, bool);
        ISpan span = getSpan();
        if (span != null) {
            span.addFeatureFlag(str, bool);
        }
    }

    @Override // io.sentry.IScope
    public final void assignTraceContext(SentryEvent sentryEvent) {
        this.f9922a.assignTraceContext(sentryEvent);
    }

    public final IScope b(ScopeType scopeType) {
        IScope iScope = this.f9923b;
        IScope iScope2 = this.f9924c;
        IScope iScope3 = this.f9922a;
        if (scopeType != null) {
            int i6 = AbstractC1156h.f9912a[scopeType.ordinal()];
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 == 4) {
                            return this;
                        }
                    } else {
                        return iScope3;
                    }
                } else {
                    return iScope;
                }
            } else {
                return iScope2;
            }
        }
        int i7 = AbstractC1156h.f9912a[iScope3.getOptions().getDefaultScopeType().ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    return iScope2;
                }
                return iScope3;
            }
            return iScope;
        }
        return iScope2;
    }

    @Override // io.sentry.IScope
    public final void bindClient(ISentryClient iSentryClient) {
        b(null).bindClient(iSentryClient);
    }

    @Override // io.sentry.IScope
    public final void clear() {
        b(null).clear();
    }

    @Override // io.sentry.IScope
    public final void clearBreadcrumbs() {
        b(null).clearBreadcrumbs();
    }

    @Override // io.sentry.IScope
    public final void clearSession() {
        b(null).clearSession();
    }

    @Override // io.sentry.IScope
    public final void clearTransaction() {
        b(null).clearTransaction();
    }

    @Override // io.sentry.IScope
    public final Session endSession() {
        return b(null).endSession();
    }

    @Override // io.sentry.IScope
    public final List getAttachments() {
        List attachments = this.f9922a.getAttachments();
        List attachments2 = this.f9923b.getAttachments();
        List attachments3 = this.f9924c.getAttachments();
        boolean isEmpty = attachments.isEmpty();
        boolean isEmpty2 = attachments2.isEmpty();
        boolean isEmpty3 = attachments3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (List) a(attachments, attachments2, attachments3);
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
    public final Queue getBreadcrumbs() {
        Queue breadcrumbs = this.f9922a.getBreadcrumbs();
        Queue breadcrumbs2 = this.f9923b.getBreadcrumbs();
        IScope iScope = this.f9924c;
        Queue breadcrumbs3 = iScope.getBreadcrumbs();
        boolean isEmpty = breadcrumbs.isEmpty();
        boolean isEmpty2 = breadcrumbs2.isEmpty();
        boolean isEmpty3 = breadcrumbs3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Queue) a(breadcrumbs, breadcrumbs2, breadcrumbs3);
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
        Queue<Breadcrumb> createBreadcrumbsList = Scope.createBreadcrumbsList(iScope.getOptions().getMaxBreadcrumbs());
        createBreadcrumbsList.addAll(arrayList);
        return createBreadcrumbsList;
    }

    @Override // io.sentry.IScope
    public final ISentryClient getClient() {
        ISentryClient client = this.f9924c.getClient();
        if (!(client instanceof C1167m0)) {
            return client;
        }
        ISentryClient client2 = this.f9923b.getClient();
        if (!(client2 instanceof C1167m0)) {
            return client2;
        }
        return this.f9922a.getClient();
    }

    @Override // io.sentry.IScope
    public final Contexts getContexts() {
        IScope iScope = this.f9922a;
        return new C1154g(iScope.getContexts(), this.f9923b.getContexts(), this.f9924c.getContexts(), iScope.getOptions().getDefaultScopeType());
    }

    @Override // io.sentry.IScope
    public final List getEventProcessors() {
        return io.sentry.util.a.w(getEventProcessorsWithOrder());
    }

    @Override // io.sentry.IScope
    public final List getEventProcessorsWithOrder() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(this.f9922a.getEventProcessorsWithOrder());
        copyOnWriteArrayList.addAll(this.f9923b.getEventProcessorsWithOrder());
        copyOnWriteArrayList.addAll(this.f9924c.getEventProcessorsWithOrder());
        Collections.sort(copyOnWriteArrayList);
        return copyOnWriteArrayList;
    }

    @Override // io.sentry.IScope
    public final Map getExtras() {
        Map extras = this.f9922a.getExtras();
        Map extras2 = this.f9923b.getExtras();
        Map extras3 = this.f9924c.getExtras();
        boolean isEmpty = extras.isEmpty();
        boolean isEmpty2 = extras2.isEmpty();
        boolean isEmpty3 = extras3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Map) a(extras, extras2, extras3);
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

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c1, code lost:
    
        if (r10.f9894c >= r14.f9894c) goto L71;
     */
    @Override // io.sentry.IScope
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IFeatureFlagBuffer getFeatureFlagBuffer() {
        io.sentry.featureflags.b bVar;
        io.sentry.featureflags.b bVar2;
        io.sentry.featureflags.b bVar3;
        List list;
        List list2;
        List list3;
        int size;
        int size2;
        io.sentry.featureflags.a aVar;
        io.sentry.featureflags.a aVar2;
        io.sentry.featureflags.a aVar3;
        ScopeType scopeType;
        io.sentry.featureflags.a aVar4;
        io.sentry.featureflags.a aVar5;
        int i6;
        int i7;
        io.sentry.featureflags.a aVar6;
        io.sentry.featureflags.a aVar7;
        SentryOptions options = this.f9922a.getOptions();
        IFeatureFlagBuffer featureFlagBuffer = this.f9922a.getFeatureFlagBuffer();
        IFeatureFlagBuffer featureFlagBuffer2 = this.f9923b.getFeatureFlagBuffer();
        IFeatureFlagBuffer featureFlagBuffer3 = this.f9924c.getFeatureFlagBuffer();
        io.sentry.featureflags.c cVar = io.sentry.featureflags.c.f9898H;
        int maxFeatureFlags = options.getMaxFeatureFlags();
        if (maxFeatureFlags > 0) {
            if (featureFlagBuffer instanceof io.sentry.featureflags.b) {
                bVar = (io.sentry.featureflags.b) featureFlagBuffer;
            } else {
                bVar = null;
            }
            if (featureFlagBuffer2 instanceof io.sentry.featureflags.b) {
                bVar2 = (io.sentry.featureflags.b) featureFlagBuffer2;
            } else {
                bVar2 = null;
            }
            if (featureFlagBuffer3 instanceof io.sentry.featureflags.b) {
                bVar3 = (io.sentry.featureflags.b) featureFlagBuffer3;
            } else {
                bVar3 = null;
            }
            if (bVar == null) {
                list = null;
            } else {
                list = bVar.f9895H;
            }
            if (bVar2 == null) {
                list2 = null;
            } else {
                list2 = bVar2.f9895H;
            }
            if (bVar3 == null) {
                list3 = null;
            } else {
                list3 = bVar3.f9895H;
            }
            int i8 = 0;
            if (list == null) {
                size = 0;
            } else {
                size = list.size();
            }
            if (list2 == null) {
                size2 = 0;
            } else {
                size2 = list2.size();
            }
            if (list3 != null) {
                i8 = list3.size();
            }
            if (size != 0 || size2 != 0 || i8 != 0) {
                int i9 = size - 1;
                int i10 = size2 - 1;
                int i11 = i8 - 1;
                if (list != null && i9 >= 0) {
                    aVar = (io.sentry.featureflags.a) list.get(i9);
                } else {
                    aVar = null;
                }
                if (list2 != null && i10 >= 0) {
                    aVar2 = (io.sentry.featureflags.a) list2.get(i10);
                } else {
                    aVar2 = null;
                }
                if (list3 != null && i11 >= 0) {
                    aVar3 = (io.sentry.featureflags.a) list3.get(i11);
                } else {
                    aVar3 = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(maxFeatureFlags);
                while (linkedHashMap.size() < maxFeatureFlags && (aVar != null || aVar2 != null || aVar3 != null)) {
                    if (aVar != null) {
                        scopeType = ScopeType.GLOBAL;
                        aVar4 = aVar;
                    } else {
                        scopeType = null;
                        aVar4 = null;
                    }
                    if (aVar2 != null) {
                        if (aVar4 != null) {
                            i7 = i9;
                            aVar5 = aVar;
                            i6 = i11;
                        } else {
                            aVar5 = aVar;
                            i6 = i11;
                            i7 = i9;
                        }
                        scopeType = ScopeType.ISOLATION;
                        aVar4 = aVar2;
                    } else {
                        aVar5 = aVar;
                        i6 = i11;
                        i7 = i9;
                    }
                    if (aVar3 != null && (aVar4 == null || aVar3.f9894c >= aVar4.f9894c)) {
                        scopeType = ScopeType.CURRENT;
                        aVar4 = aVar3;
                    }
                    if (aVar4 == null) {
                        break;
                    }
                    if (!linkedHashMap.containsKey(aVar4.f9892a)) {
                        linkedHashMap.put(aVar4.f9892a, aVar4);
                    }
                    if (scopeType == ScopeType.CURRENT) {
                        i11 = i6 - 1;
                        if (list3 != null && i11 >= 0) {
                            aVar6 = (io.sentry.featureflags.a) list3.get(i11);
                        } else {
                            aVar6 = null;
                        }
                        aVar3 = aVar6;
                        i9 = i7;
                        aVar = aVar5;
                    } else {
                        if (scopeType == ScopeType.ISOLATION) {
                            i10--;
                            if (list2 != null && i10 >= 0) {
                                aVar7 = (io.sentry.featureflags.a) list2.get(i10);
                            } else {
                                aVar7 = null;
                            }
                            aVar2 = aVar7;
                        } else if (scopeType == ScopeType.GLOBAL) {
                            i9 = i7 - 1;
                            if (list != null && i9 >= 0) {
                                aVar = (io.sentry.featureflags.a) list.get(i9);
                            } else {
                                aVar = null;
                            }
                            i11 = i6;
                        }
                        i9 = i7;
                        aVar = aVar5;
                        i11 = i6;
                    }
                }
                ArrayList arrayList = new ArrayList(linkedHashMap.values());
                Collections.reverse(arrayList);
                return new io.sentry.featureflags.b(maxFeatureFlags, Collections.unmodifiableList(arrayList));
            }
        }
        return cVar;
    }

    @Override // io.sentry.IScope
    public final FeatureFlags getFeatureFlags() {
        return getFeatureFlagBuffer().getFeatureFlags();
    }

    @Override // io.sentry.IScope
    public final List getFingerprint() {
        List fingerprint = this.f9924c.getFingerprint();
        if (!fingerprint.isEmpty()) {
            return fingerprint;
        }
        List fingerprint2 = this.f9923b.getFingerprint();
        if (!fingerprint2.isEmpty()) {
            return fingerprint2;
        }
        return this.f9922a.getFingerprint();
    }

    @Override // io.sentry.IScope
    public final SentryId getLastEventId() {
        return this.f9922a.getLastEventId();
    }

    @Override // io.sentry.IScope
    public final SentryLevel getLevel() {
        SentryLevel level = this.f9924c.getLevel();
        if (level != null) {
            return level;
        }
        SentryLevel level2 = this.f9923b.getLevel();
        if (level2 != null) {
            return level2;
        }
        return this.f9922a.getLevel();
    }

    @Override // io.sentry.IScope
    public final SentryOptions getOptions() {
        return this.f9922a.getOptions();
    }

    @Override // io.sentry.IScope
    public final PropagationContext getPropagationContext() {
        return b(null).getPropagationContext();
    }

    @Override // io.sentry.IScope
    public final SentryId getReplayId() {
        SentryId replayId = this.f9924c.getReplayId();
        SentryId sentryId = SentryId.EMPTY_ID;
        if (!sentryId.equals(replayId)) {
            return replayId;
        }
        SentryId replayId2 = this.f9923b.getReplayId();
        if (!sentryId.equals(replayId2)) {
            return replayId2;
        }
        return this.f9922a.getReplayId();
    }

    @Override // io.sentry.IScope
    public final Request getRequest() {
        Request request = this.f9924c.getRequest();
        if (request != null) {
            return request;
        }
        Request request2 = this.f9923b.getRequest();
        if (request2 != null) {
            return request2;
        }
        return this.f9922a.getRequest();
    }

    @Override // io.sentry.IScope
    public final String getScreen() {
        String screen = this.f9924c.getScreen();
        if (screen != null) {
            return screen;
        }
        String screen2 = this.f9923b.getScreen();
        if (screen2 != null) {
            return screen2;
        }
        return this.f9922a.getScreen();
    }

    @Override // io.sentry.IScope
    public final Session getSession() {
        Session session = this.f9924c.getSession();
        if (session != null) {
            return session;
        }
        Session session2 = this.f9923b.getSession();
        if (session2 != null) {
            return session2;
        }
        return this.f9922a.getSession();
    }

    @Override // io.sentry.IScope
    public final ISpan getSpan() {
        ISpan span = this.f9924c.getSpan();
        if (span != null) {
            return span;
        }
        ISpan span2 = this.f9923b.getSpan();
        if (span2 != null) {
            return span2;
        }
        return this.f9922a.getSpan();
    }

    @Override // io.sentry.IScope
    public final Map getTags() {
        Map tags = this.f9922a.getTags();
        Map tags2 = this.f9923b.getTags();
        Map tags3 = this.f9924c.getTags();
        boolean isEmpty = tags.isEmpty();
        boolean isEmpty2 = tags2.isEmpty();
        boolean isEmpty3 = tags3.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty3) {
            return (Map) a(tags, tags2, tags3);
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
    public final ITransaction getTransaction() {
        ITransaction transaction = this.f9924c.getTransaction();
        if (transaction != null) {
            return transaction;
        }
        ITransaction transaction2 = this.f9923b.getTransaction();
        if (transaction2 != null) {
            return transaction2;
        }
        return this.f9922a.getTransaction();
    }

    @Override // io.sentry.IScope
    public final String getTransactionName() {
        String transactionName = this.f9924c.getTransactionName();
        if (transactionName != null) {
            return transactionName;
        }
        String transactionName2 = this.f9923b.getTransactionName();
        if (transactionName2 != null) {
            return transactionName2;
        }
        return this.f9922a.getTransactionName();
    }

    @Override // io.sentry.IScope
    public final User getUser() {
        User user = this.f9924c.getUser();
        if (user != null) {
            return user;
        }
        User user2 = this.f9923b.getUser();
        if (user2 != null) {
            return user2;
        }
        return this.f9922a.getUser();
    }

    @Override // io.sentry.IScope
    public final void removeAttribute(String str) {
        b(null).removeAttribute(str);
    }

    @Override // io.sentry.IScope
    public final void removeContexts(String str) {
        b(null).removeContexts(str);
    }

    @Override // io.sentry.IScope
    public final void removeExtra(String str) {
        b(null).removeExtra(str);
    }

    @Override // io.sentry.IScope
    public final void removeTag(String str) {
        b(null).removeTag(str);
    }

    @Override // io.sentry.IScope
    public final void replaceOptions(SentryOptions sentryOptions) {
        this.f9922a.replaceOptions(sentryOptions);
    }

    @Override // io.sentry.IScope
    public final void setActiveSpan(ISpan iSpan) {
        this.f9924c.setActiveSpan(iSpan);
    }

    @Override // io.sentry.IScope
    public final void setAttribute(SentryAttribute sentryAttribute) {
        b(null).setAttribute(sentryAttribute);
    }

    @Override // io.sentry.IScope
    public final void setAttributes(SentryAttributes sentryAttributes) {
        b(null).setAttributes(sentryAttributes);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Boolean bool) {
        b(null).setContexts(str, bool);
    }

    @Override // io.sentry.IScope
    public final void setExtra(String str, String str2) {
        b(null).setExtra(str, str2);
    }

    @Override // io.sentry.IScope
    public final void setFingerprint(List list) {
        b(null).setFingerprint(list);
    }

    @Override // io.sentry.IScope
    public final void setLastEventId(SentryId sentryId) {
        this.f9922a.setLastEventId(sentryId);
        this.f9923b.setLastEventId(sentryId);
        this.f9924c.setLastEventId(sentryId);
    }

    @Override // io.sentry.IScope
    public final void setLevel(SentryLevel sentryLevel) {
        b(null).setLevel(sentryLevel);
    }

    @Override // io.sentry.IScope
    public final void setPropagationContext(PropagationContext propagationContext) {
        b(null).setPropagationContext(propagationContext);
    }

    @Override // io.sentry.IScope
    public final void setReplayId(SentryId sentryId) {
        b(null).setReplayId(sentryId);
    }

    @Override // io.sentry.IScope
    public final void setScreen(String str) {
        b(null).setScreen(str);
    }

    @Override // io.sentry.IScope
    public final void setSpanContext(Throwable th, ISpan iSpan, String str) {
        this.f9922a.setSpanContext(th, iSpan, str);
    }

    @Override // io.sentry.IScope
    public final void setTag(String str, String str2) {
        b(null).setTag(str, str2);
    }

    @Override // io.sentry.IScope
    public final void setTransaction(ITransaction iTransaction) {
        b(null).setTransaction(iTransaction);
    }

    @Override // io.sentry.IScope
    public final void setUser(User user) {
        b(null).setUser(user);
    }

    @Override // io.sentry.IScope
    public final Scope.SessionPair startSession() {
        return b(null).startSession();
    }

    @Override // io.sentry.IScope
    public final PropagationContext withPropagationContext(Scope.IWithPropagationContext iWithPropagationContext) {
        return b(null).withPropagationContext(iWithPropagationContext);
    }

    @Override // io.sentry.IScope
    public final Session withSession(Scope.IWithSession iWithSession) {
        return b(null).withSession(iWithSession);
    }

    @Override // io.sentry.IScope
    public final void withTransaction(Scope.IWithTransaction iWithTransaction) {
        b(null).withTransaction(iWithTransaction);
    }

    @Override // io.sentry.IScope
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final IScope m17clone() {
        return new C1158i(this.f9922a, this.f9923b.m17clone(), this.f9924c.m17clone());
    }

    @Override // io.sentry.IScope
    public final void setAttribute(String str, Object obj) {
        b(null).setAttribute(str, obj);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Character ch) {
        b(null).setContexts(str, ch);
    }

    @Override // io.sentry.IScope
    public final void setTransaction(String str) {
        b(null).setTransaction(str);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Number number) {
        b(null).setContexts(str, number);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Object obj) {
        b(null).setContexts(str, obj);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, String str2) {
        b(null).setContexts(str, str2);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Collection collection) {
        b(null).setContexts(str, collection);
    }

    @Override // io.sentry.IScope
    public final void setContexts(String str, Object[] objArr) {
        b(null).setContexts(str, objArr);
    }
}
