package io.sentry;

import O2.S6;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.featureflags.IFeatureFlagBuffer;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.FeatureFlags;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.util.AutoClosableReentrantLock;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Scope implements IScope {
    private WeakReference<ISpan> activeSpan;
    private List<Attachment> attachments;
    private Map<String, SentryAttribute> attributes;
    private volatile Queue<Breadcrumb> breadcrumbs;
    private ISentryClient client;
    private Contexts contexts;
    private List<io.sentry.internal.eventprocessor.a> eventProcessors;
    private Map<String, Object> extra;
    private final IFeatureFlagBuffer featureFlags;
    private List<String> fingerprint;
    private volatile SentryId lastEventId;
    private SentryLevel level;
    private volatile SentryOptions options;
    private PropagationContext propagationContext;
    private final AutoClosableReentrantLock propagationContextLock;
    private SentryId replayId;
    private Request request;
    private String screen;
    private volatile Session session;
    private final AutoClosableReentrantLock sessionLock;
    private Map<String, String> tags;
    private final Map<Throwable, io.sentry.util.i> throwableToSpan;
    private ITransaction transaction;
    private final AutoClosableReentrantLock transactionLock;
    private String transactionName;
    private User user;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface IWithPropagationContext {
        void accept(PropagationContext propagationContext);
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface IWithSession {
        void accept(Session session);
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public interface IWithTransaction {
        void accept(ITransaction iTransaction);
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class SessionPair {
        private final Session current;
        private final Session previous;

        public SessionPair(Session session, Session session2) {
            this.current = session;
            this.previous = session2;
        }

        public Session getCurrent() {
            return this.current;
        }

        public Session getPrevious() {
            return this.previous;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public Scope(SentryOptions sentryOptions) {
        IFeatureFlagBuffer iFeatureFlagBuffer;
        this.activeSpan = new WeakReference<>(null);
        this.fingerprint = new ArrayList();
        this.tags = new ConcurrentHashMap();
        this.attributes = new ConcurrentHashMap();
        this.extra = new ConcurrentHashMap();
        this.eventProcessors = new CopyOnWriteArrayList();
        this.sessionLock = new Object();
        this.transactionLock = new Object();
        this.propagationContextLock = new Object();
        this.contexts = new Contexts();
        this.attachments = new CopyOnWriteArrayList();
        SentryId sentryId = SentryId.EMPTY_ID;
        this.replayId = sentryId;
        this.client = C1167m0.f9970a;
        this.throwableToSpan = Collections.synchronizedMap(new WeakHashMap());
        io.sentry.util.a.s("SentryOptions is required.", sentryOptions);
        this.options = sentryOptions;
        this.breadcrumbs = createBreadcrumbsList(this.options.getMaxBreadcrumbs());
        int maxFeatureFlags = sentryOptions.getMaxFeatureFlags();
        if (maxFeatureFlags > 0) {
            iFeatureFlagBuffer = new io.sentry.featureflags.b(maxFeatureFlags, Collections.EMPTY_LIST);
        } else {
            iFeatureFlagBuffer = io.sentry.featureflags.c.f9898H;
        }
        this.featureFlags = iFeatureFlagBuffer;
        this.propagationContext = new PropagationContext();
        this.lastEventId = sentryId;
    }

    public static Queue<Breadcrumb> createBreadcrumbsList(int i6) {
        if (i6 > 0) {
            return new z1(new C1150e(i6));
        }
        return new C1183v();
    }

    private Breadcrumb executeBeforeBreadcrumb(SentryOptions.BeforeBreadcrumbCallback beforeBreadcrumbCallback, Breadcrumb breadcrumb, Hint hint) {
        try {
            io.sentry.util.l a6 = io.sentry.util.m.a();
            try {
                breadcrumb = beforeBreadcrumbCallback.execute(breadcrumb, hint);
                if (a6 != null) {
                    a6.close();
                    return breadcrumb;
                }
                return breadcrumb;
            } finally {
            }
        } catch (Throwable th) {
            this.options.getLogger().E(SentryLevel.ERROR, "The BeforeBreadcrumbCallback callback threw an exception. Exception details will be added to the breadcrumb.", th);
            if (th.getMessage() != null) {
                breadcrumb.setData("sentry:message", th.getMessage());
            }
            return breadcrumb;
        }
    }

    public void addAttachment(Attachment attachment) {
        this.attachments.add(attachment);
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().f(attachment);
        }
    }

    @Override // io.sentry.IScope
    public void addBreadcrumb(Breadcrumb breadcrumb, Hint hint) {
        if (breadcrumb == null || (this.breadcrumbs instanceof C1183v) || io.sentry.util.m.b()) {
            return;
        }
        SentryOptions.BeforeBreadcrumbCallback beforeBreadcrumb = this.options.getBeforeBreadcrumb();
        if (beforeBreadcrumb != null) {
            if (hint == null) {
                hint = new Hint();
            }
            breadcrumb = executeBeforeBreadcrumb(beforeBreadcrumb, breadcrumb, hint);
        }
        if (breadcrumb != null) {
            this.breadcrumbs.add(breadcrumb);
            for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
                iScopeObserver.addBreadcrumb(breadcrumb);
                iScopeObserver.b(this.breadcrumbs);
            }
            return;
        }
        this.options.getLogger().r(SentryLevel.INFO, "Breadcrumb was dropped by beforeBreadcrumb", new Object[0]);
    }

    public void addEventProcessor(EventProcessor eventProcessor) {
        this.eventProcessors.add(new io.sentry.internal.eventprocessor.a(eventProcessor, eventProcessor.getOrder()));
    }

    @Override // io.sentry.IScope
    public void addFeatureFlag(String str, Boolean bool) {
        this.featureFlags.F(str, bool);
    }

    @Override // io.sentry.IScope
    public void assignTraceContext(SentryEvent sentryEvent) {
        ISpan iSpan;
        if (this.options.isTracingEnabled() && sentryEvent.getThrowable() != null) {
            Map<Throwable, io.sentry.util.i> map = this.throwableToSpan;
            Throwable throwable = sentryEvent.getThrowable();
            io.sentry.util.a.s("throwable cannot be null", throwable);
            while (throwable.getCause() != null && throwable.getCause() != throwable) {
                throwable = throwable.getCause();
            }
            io.sentry.util.i iVar = map.get(throwable);
            if (iVar != null) {
                WeakReference weakReference = iVar.f10403a;
                if (sentryEvent.getContexts().j() == null && (iSpan = (ISpan) weakReference.get()) != null) {
                    sentryEvent.getContexts().x(iSpan.o());
                }
                String str = (String) iVar.f10404b;
                if (sentryEvent.getTransaction() == null && str != null) {
                    sentryEvent.setTransaction(str);
                }
            }
        }
    }

    @Override // io.sentry.IScope
    public void bindClient(ISentryClient iSentryClient) {
        this.client = iSentryClient;
    }

    @Override // io.sentry.IScope
    public void clear() {
        this.level = null;
        this.user = null;
        this.request = null;
        this.screen = null;
        this.fingerprint.clear();
        clearBreadcrumbs();
        this.tags.clear();
        this.attributes.clear();
        this.extra.clear();
        this.contexts.a();
        this.eventProcessors.clear();
        clearTransaction();
        clearAttachments();
        clearFeatureFlags();
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().h(this.contexts);
        }
    }

    public void clearAttachments() {
        this.attachments.clear();
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    @Override // io.sentry.IScope
    public void clearBreadcrumbs() {
        this.breadcrumbs.clear();
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().b(this.breadcrumbs);
        }
    }

    public void clearFeatureFlags() {
        this.featureFlags.clear();
    }

    @Override // io.sentry.IScope
    public void clearSession() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.sessionLock;
        autoClosableReentrantLock.a();
        try {
            this.session = null;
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

    @Override // io.sentry.IScope
    public void clearTransaction() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.transactionLock;
        autoClosableReentrantLock.a();
        try {
            this.transaction = null;
            autoClosableReentrantLock.close();
            this.transactionName = null;
            for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
                iScopeObserver.setTransaction(null);
                iScopeObserver.g(null, this);
            }
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.IScope
    public Session endSession() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.sessionLock;
        autoClosableReentrantLock.a();
        try {
            Session session = null;
            if (this.session != null) {
                Session session2 = this.session;
                session2.getClass();
                session2.b(new Date());
                this.options.getContinuousProfiler().c();
                Session clone = this.session.clone();
                this.session = null;
                session = clone;
            }
            autoClosableReentrantLock.close();
            return session;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.IScope
    public List<Attachment> getAttachments() {
        return new CopyOnWriteArrayList(this.attachments);
    }

    public Map<String, SentryAttribute> getAttributes() {
        return io.sentry.util.a.p(this.attributes);
    }

    @Override // io.sentry.IScope
    public Queue<Breadcrumb> getBreadcrumbs() {
        return this.breadcrumbs;
    }

    @Override // io.sentry.IScope
    public ISentryClient getClient() {
        return this.client;
    }

    @Override // io.sentry.IScope
    public Contexts getContexts() {
        return this.contexts;
    }

    @Override // io.sentry.IScope
    public List<EventProcessor> getEventProcessors() {
        return io.sentry.util.a.w(this.eventProcessors);
    }

    @Override // io.sentry.IScope
    public List<io.sentry.internal.eventprocessor.a> getEventProcessorsWithOrder() {
        return this.eventProcessors;
    }

    @Override // io.sentry.IScope
    public Map<String, Object> getExtras() {
        return this.extra;
    }

    @Override // io.sentry.IScope
    public IFeatureFlagBuffer getFeatureFlagBuffer() {
        return this.featureFlags;
    }

    @Override // io.sentry.IScope
    public FeatureFlags getFeatureFlags() {
        return this.featureFlags.getFeatureFlags();
    }

    @Override // io.sentry.IScope
    public List<String> getFingerprint() {
        return this.fingerprint;
    }

    @Override // io.sentry.IScope
    public SentryId getLastEventId() {
        return this.lastEventId;
    }

    @Override // io.sentry.IScope
    public SentryLevel getLevel() {
        return this.level;
    }

    @Override // io.sentry.IScope
    public SentryOptions getOptions() {
        return this.options;
    }

    @Override // io.sentry.IScope
    public PropagationContext getPropagationContext() {
        return this.propagationContext;
    }

    @Override // io.sentry.IScope
    public SentryId getReplayId() {
        return this.replayId;
    }

    @Override // io.sentry.IScope
    public Request getRequest() {
        return this.request;
    }

    @Override // io.sentry.IScope
    public String getScreen() {
        return this.screen;
    }

    @Override // io.sentry.IScope
    public Session getSession() {
        return this.session;
    }

    @Override // io.sentry.IScope
    public ISpan getSpan() {
        ISpan b6;
        ISpan iSpan = this.activeSpan.get();
        if (iSpan != null) {
            return iSpan;
        }
        ITransaction iTransaction = this.transaction;
        if (iTransaction != null && (b6 = iTransaction.b()) != null) {
            return b6;
        }
        return iTransaction;
    }

    @Override // io.sentry.IScope
    public Map<String, String> getTags() {
        return io.sentry.util.a.p(this.tags);
    }

    @Override // io.sentry.IScope
    public ITransaction getTransaction() {
        return this.transaction;
    }

    @Override // io.sentry.IScope
    public String getTransactionName() {
        ITransaction iTransaction = this.transaction;
        if (iTransaction != null) {
            return iTransaction.getName();
        }
        return this.transactionName;
    }

    @Override // io.sentry.IScope
    public User getUser() {
        return this.user;
    }

    @Override // io.sentry.IScope
    public void removeAttribute(String str) {
        if (str == null) {
            return;
        }
        this.attributes.remove(str);
    }

    @Override // io.sentry.IScope
    public void removeContexts(String str) {
        if (str == null) {
            return;
        }
        this.contexts.n(str);
    }

    @Override // io.sentry.IScope
    public void removeExtra(String str) {
        if (str != null) {
            this.extra.remove(str);
            for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
                iScopeObserver.removeExtra(str);
                iScopeObserver.e(this.extra);
            }
        }
    }

    @Override // io.sentry.IScope
    public void removeTag(String str) {
        if (str != null) {
            this.tags.remove(str);
            for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
                iScopeObserver.removeTag(str);
                iScopeObserver.a(this.tags);
            }
        }
    }

    @Override // io.sentry.IScope
    public void replaceOptions(SentryOptions sentryOptions) {
        this.options = sentryOptions;
        Queue<Breadcrumb> queue = this.breadcrumbs;
        this.breadcrumbs = createBreadcrumbsList(sentryOptions.getMaxBreadcrumbs());
        Iterator<Breadcrumb> it = queue.iterator();
        while (it.hasNext()) {
            addBreadcrumb(it.next());
        }
    }

    @Override // io.sentry.IScope
    public void setActiveSpan(ISpan iSpan) {
        this.activeSpan = new WeakReference<>(iSpan);
    }

    @Override // io.sentry.IScope
    public void setAttribute(String str, Object obj) {
        if (str == null) {
            return;
        }
        if (obj == null) {
            removeAttribute(str);
        } else {
            this.attributes.put(str, new SentryAttribute(str, obj));
        }
    }

    @Override // io.sentry.IScope
    public void setAttributes(SentryAttributes sentryAttributes) {
        if (sentryAttributes == null) {
        } else {
            throw null;
        }
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Object obj) {
        if (str == null) {
            return;
        }
        this.contexts.l(str, obj);
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().h(this.contexts);
        }
    }

    @Override // io.sentry.IScope
    public void setExtra(String str, String str2) {
        if (str != null) {
            if (str2 == null) {
                removeExtra(str);
                return;
            }
            this.extra.put(str, str2);
            for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
                iScopeObserver.setExtra(str, str2);
                iScopeObserver.e(this.extra);
            }
        }
    }

    @Override // io.sentry.IScope
    public void setFingerprint(List<String> list) {
        if (list != null) {
            this.fingerprint = new ArrayList(list);
            Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
            while (it.hasNext()) {
                it.next().setFingerprint(list);
            }
        }
    }

    @Override // io.sentry.IScope
    public void setLastEventId(SentryId sentryId) {
        this.lastEventId = sentryId;
    }

    @Override // io.sentry.IScope
    public void setLevel(SentryLevel sentryLevel) {
        this.level = sentryLevel;
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().setLevel(sentryLevel);
        }
    }

    @Override // io.sentry.IScope
    public void setPropagationContext(PropagationContext propagationContext) {
        this.propagationContext = propagationContext;
        w1 w1Var = new w1(propagationContext.f8645a, propagationContext.f8646b, "default", null);
        w1Var.f10469b0 = "auto";
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().g(w1Var, this);
        }
    }

    @Override // io.sentry.IScope
    public void setReplayId(SentryId sentryId) {
        this.replayId = sentryId;
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().setReplayId(sentryId);
        }
    }

    public void setRequest(Request request) {
        this.request = request;
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().d(request);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [io.sentry.protocol.a, java.lang.Object] */
    @Override // io.sentry.IScope
    public void setScreen(String str) {
        this.screen = str;
        Contexts contexts = getContexts();
        io.sentry.protocol.a e5 = contexts.e();
        io.sentry.protocol.a aVar = e5;
        if (e5 == null) {
            ?? obj = new Object();
            contexts.o(obj);
            aVar = obj;
        }
        if (str == null) {
            aVar.f10057b0 = null;
        } else {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(str);
            aVar.f10057b0 = arrayList;
        }
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().h(contexts);
        }
    }

    @Override // io.sentry.IScope
    public void setSpanContext(Throwable th, ISpan iSpan, String str) {
        io.sentry.util.a.s("throwable is required", th);
        io.sentry.util.a.s("span is required", iSpan);
        io.sentry.util.a.s("transactionName is required", str);
        while (th.getCause() != null && th.getCause() != th) {
            th = th.getCause();
        }
        if (!this.throwableToSpan.containsKey(th)) {
            this.throwableToSpan.put(th, new io.sentry.util.i(new WeakReference(iSpan), str));
        }
    }

    @Override // io.sentry.IScope
    public void setTag(String str, String str2) {
        if (str != null) {
            if (str2 == null) {
                removeTag(str);
                return;
            }
            this.tags.put(str, str2);
            for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
                iScopeObserver.setTag(str, str2);
                iScopeObserver.a(this.tags);
            }
        }
    }

    @Override // io.sentry.IScope
    public void setTransaction(String str) {
        if (str != null) {
            ITransaction iTransaction = this.transaction;
            if (iTransaction != null) {
                iTransaction.q(str, io.sentry.protocol.x.CUSTOM);
            }
            this.transactionName = str;
            Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
            while (it.hasNext()) {
                it.next().setTransaction(str);
            }
            return;
        }
        this.options.getLogger().r(SentryLevel.WARNING, "Transaction cannot be null", new Object[0]);
    }

    @Override // io.sentry.IScope
    public void setUser(User user) {
        this.user = user;
        Iterator<IScopeObserver> it = this.options.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().setUser(user);
        }
    }

    @Override // io.sentry.IScope
    public SessionPair startSession() {
        String str;
        AutoClosableReentrantLock autoClosableReentrantLock = this.sessionLock;
        autoClosableReentrantLock.a();
        try {
            if (this.session != null) {
                Session session = this.session;
                session.getClass();
                session.b(new Date());
                this.options.getContinuousProfiler().c();
            }
            Session session2 = this.session;
            SessionPair sessionPair = null;
            Session session3 = null;
            if (this.options.getRelease() != null) {
                String distinctId = this.options.getDistinctId();
                User user = this.user;
                String environment = this.options.getEnvironment();
                String release = this.options.getRelease();
                Session.State state = Session.State.Ok;
                Date date = new Date();
                Date date2 = new Date();
                String a6 = S6.a();
                Boolean bool = Boolean.TRUE;
                if (user != null) {
                    str = user.getIpAddress();
                } else {
                    str = null;
                }
                this.session = new Session(state, date, date2, 0, distinctId, a6, bool, null, null, str, null, environment, release, null);
                if (session2 != null) {
                    session3 = session2.clone();
                }
                sessionPair = new SessionPair(this.session.clone(), session3);
            } else {
                this.options.getLogger().r(SentryLevel.WARNING, "Release is not set on SentryOptions. Session could not be started", new Object[0]);
            }
            autoClosableReentrantLock.close();
            return sessionPair;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // io.sentry.IScope
    public PropagationContext withPropagationContext(IWithPropagationContext iWithPropagationContext) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.propagationContextLock;
        autoClosableReentrantLock.a();
        try {
            iWithPropagationContext.accept(this.propagationContext);
            PropagationContext propagationContext = new PropagationContext(this.propagationContext);
            autoClosableReentrantLock.close();
            return propagationContext;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.IScope
    public Session withSession(IWithSession iWithSession) {
        Session session;
        AutoClosableReentrantLock autoClosableReentrantLock = this.sessionLock;
        autoClosableReentrantLock.a();
        try {
            iWithSession.accept(this.session);
            if (this.session != null) {
                session = this.session.clone();
            } else {
                session = null;
            }
            autoClosableReentrantLock.close();
            return session;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.IScope
    public void withTransaction(IWithTransaction iWithTransaction) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.transactionLock;
        autoClosableReentrantLock.a();
        try {
            iWithTransaction.accept(this.transaction);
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

    @Override // io.sentry.IScope
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public IScope m11clone() {
        return new Scope(this);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Boolean bool) {
        if (str == null) {
            return;
        }
        if (bool == null) {
            setContexts(str, (Object) null);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("value", bool);
        setContexts(str, hashMap);
    }

    @Override // io.sentry.IScope
    public void setAttribute(SentryAttribute sentryAttribute) {
        if (sentryAttribute == null) {
            return;
        }
        this.attributes.put(sentryAttribute.f8663a, sentryAttribute);
    }

    @Override // io.sentry.IScope
    public void setTransaction(ITransaction iTransaction) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.transactionLock;
        autoClosableReentrantLock.a();
        try {
            this.transaction = iTransaction;
            for (IScopeObserver iScopeObserver : this.options.getScopeObservers()) {
                if (iTransaction != null) {
                    iScopeObserver.setTransaction(iTransaction.getName());
                    iScopeObserver.g(iTransaction.o(), this);
                } else {
                    iScopeObserver.setTransaction(null);
                    iScopeObserver.g(null, this);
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

    @Override // io.sentry.IScope
    public void setContexts(String str, String str2) {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            setContexts(str, (Object) null);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("value", str2);
        setContexts(str, hashMap);
    }

    public void addBreadcrumb(Breadcrumb breadcrumb) {
        addBreadcrumb(breadcrumb, null);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Number number) {
        if (str == null) {
            return;
        }
        if (number == null) {
            setContexts(str, (Object) null);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("value", number);
        setContexts(str, hashMap);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Collection<?> collection) {
        if (str == null) {
            return;
        }
        if (collection == null) {
            setContexts(str, (Object) null);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("value", collection);
        setContexts(str, hashMap);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Object[] objArr) {
        if (str == null) {
            return;
        }
        if (objArr == null) {
            setContexts(str, (Object) null);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("value", objArr);
        setContexts(str, hashMap);
    }

    @Override // io.sentry.IScope
    public void setContexts(String str, Character ch) {
        if (str == null) {
            return;
        }
        if (ch == null) {
            setContexts(str, (Object) null);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("value", ch);
        setContexts(str, hashMap);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object, io.sentry.protocol.Request] */
    private Scope(Scope scope) {
        Request request = null;
        this.activeSpan = new WeakReference<>(null);
        this.fingerprint = new ArrayList();
        this.tags = new ConcurrentHashMap();
        this.attributes = new ConcurrentHashMap();
        this.extra = new ConcurrentHashMap();
        this.eventProcessors = new CopyOnWriteArrayList();
        this.sessionLock = new Object();
        this.transactionLock = new Object();
        this.propagationContextLock = new Object();
        this.contexts = new Contexts();
        this.attachments = new CopyOnWriteArrayList();
        this.replayId = SentryId.EMPTY_ID;
        this.client = C1167m0.f9970a;
        this.throwableToSpan = Collections.synchronizedMap(new WeakHashMap());
        this.transaction = scope.transaction;
        this.transactionName = scope.transactionName;
        this.activeSpan = scope.activeSpan;
        this.session = scope.session;
        this.options = scope.options;
        this.level = scope.level;
        this.client = scope.client;
        this.lastEventId = scope.getLastEventId();
        User user = scope.user;
        this.user = user != null ? new User(user) : null;
        this.screen = scope.screen;
        this.replayId = scope.replayId;
        Request request2 = scope.request;
        if (request2 != null) {
            ?? obj = new Object();
            obj.f10023H = request2.f10023H;
            obj.f10027X = request2.f10027X;
            obj.f10024L = request2.f10024L;
            obj.f10025M = request2.f10025M;
            obj.f10028Y = io.sentry.util.a.p(request2.f10028Y);
            obj.f10029Z = io.sentry.util.a.p(request2.f10029Z);
            obj.f10031b0 = io.sentry.util.a.p(request2.f10031b0);
            obj.f10034e0 = io.sentry.util.a.p(request2.f10034e0);
            obj.f10026Q = request2.f10026Q;
            obj.f10032c0 = request2.f10032c0;
            obj.f10030a0 = request2.f10030a0;
            obj.f10033d0 = request2.f10033d0;
            request = obj;
        }
        this.request = request;
        this.fingerprint = new ArrayList(scope.fingerprint);
        this.eventProcessors = new CopyOnWriteArrayList(scope.eventProcessors);
        Breadcrumb[] breadcrumbArr = (Breadcrumb[]) scope.breadcrumbs.toArray(new Breadcrumb[0]);
        Queue<Breadcrumb> createBreadcrumbsList = createBreadcrumbsList(scope.options.getMaxBreadcrumbs());
        for (Breadcrumb breadcrumb : breadcrumbArr) {
            createBreadcrumbsList.add(new Breadcrumb(breadcrumb));
        }
        this.breadcrumbs = createBreadcrumbsList;
        Map<String, String> map = scope.tags;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.tags = concurrentHashMap;
        Map<String, SentryAttribute> map2 = scope.attributes;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        for (Map.Entry<String, SentryAttribute> entry2 : map2.entrySet()) {
            if (entry2 != null) {
                concurrentHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        this.attributes = concurrentHashMap2;
        Map<String, Object> map3 = scope.extra;
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        for (Map.Entry<String, Object> entry3 : map3.entrySet()) {
            if (entry3 != null) {
                concurrentHashMap3.put(entry3.getKey(), entry3.getValue());
            }
        }
        this.extra = concurrentHashMap3;
        this.contexts = new Contexts(scope.contexts);
        this.attachments = new CopyOnWriteArrayList(scope.attachments);
        this.featureFlags = scope.featureFlags.m15clone();
        this.propagationContext = new PropagationContext(scope.propagationContext);
    }
}
