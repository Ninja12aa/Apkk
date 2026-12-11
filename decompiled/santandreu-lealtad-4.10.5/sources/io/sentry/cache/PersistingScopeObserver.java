package io.sentry.cache;

import io.sentry.Breadcrumb;
import io.sentry.IScope;
import io.sentry.ISerializer;
import io.sentry.ScopeObserverAdapter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SpanContext;
import io.sentry.cache.tape.ObjectQueue;
import io.sentry.cache.tape.QueueFile;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.util.LazyEvaluator;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public final class PersistingScopeObserver extends ScopeObserverAdapter {
    public static final String BREADCRUMBS_FILENAME = "breadcrumbs.json";
    public static final String CONTEXTS_FILENAME = "contexts.json";
    public static final String EXTRAS_FILENAME = "extras.json";
    public static final String FINGERPRINT_FILENAME = "fingerprint.json";
    public static final String LEVEL_FILENAME = "level.json";
    public static final String REPLAY_FILENAME = "replay.json";
    public static final String REQUEST_FILENAME = "request.json";
    public static final String SCOPE_CACHE = ".scope-cache";
    public static final String TAGS_FILENAME = "tags.json";
    public static final String TRACE_FILENAME = "trace.json";
    public static final String TRANSACTION_FILENAME = "transaction.json";
    public static final String USER_FILENAME = "user.json";
    private SentryOptions options;
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private static final Object DELETE_MARKER = new Object();
    private static final Object CLEAR_MARKER = new Object();
    private final LazyEvaluator<ObjectQueue<Breadcrumb>> breadcrumbsQueue = new LazyEvaluator<>(new LazyEvaluator.Evaluator() { // from class: io.sentry.cache.PersistingScopeObserver$$ExternalSyntheticLambda1
        @Override // io.sentry.util.LazyEvaluator.Evaluator
        public final Object evaluate() {
            return PersistingScopeObserver.this.m1842lambda$new$0$iosentrycachePersistingScopeObserver();
        }
    });
    private final Map<String, Object> pendingWrites = new ConcurrentHashMap();
    private final Queue<Object> pendingBreadcrumbs = new ConcurrentLinkedQueue();
    private final AtomicBoolean hasPendingFlush = new AtomicBoolean(false);

    /* renamed from: lambda$new$0$io-sentry-cache-PersistingScopeObserver, reason: not valid java name */
    /* synthetic */ ObjectQueue m1842lambda$new$0$iosentrycachePersistingScopeObserver() {
        QueueFile build;
        File ensureCacheDir = CacheUtils.ensureCacheDir(this.options, SCOPE_CACHE);
        if (ensureCacheDir == null) {
            this.options.getLogger().log(SentryLevel.INFO, "Cache dir is not set, cannot store in scope cache", new Object[0]);
            return ObjectQueue.createEmpty();
        }
        File file = new File(ensureCacheDir, BREADCRUMBS_FILENAME);
        try {
            try {
                build = new QueueFile.Builder(file).size(this.options.getMaxBreadcrumbs()).synchronousWrites(false).build();
            } catch (IOException e) {
                this.options.getLogger().log(SentryLevel.ERROR, "Failed to create breadcrumbs queue", e);
                return ObjectQueue.createEmpty();
            }
        } catch (IOException unused) {
            file.delete();
            build = new QueueFile.Builder(file).size(this.options.getMaxBreadcrumbs()).synchronousWrites(false).build();
        }
        return ObjectQueue.create(build, new ObjectQueue.Converter<Breadcrumb>() { // from class: io.sentry.cache.PersistingScopeObserver.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // io.sentry.cache.tape.ObjectQueue.Converter
            public Breadcrumb from(byte[] bArr) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr), PersistingScopeObserver.UTF_8));
                    try {
                        Breadcrumb breadcrumb = (Breadcrumb) PersistingScopeObserver.this.options.getSerializer().deserialize(bufferedReader, Breadcrumb.class);
                        bufferedReader.close();
                        return breadcrumb;
                    } finally {
                    }
                } catch (Throwable th) {
                    PersistingScopeObserver.this.options.getLogger().log(SentryLevel.ERROR, th, "Error reading entity from scope cache", new Object[0]);
                    return null;
                }
            }

            @Override // io.sentry.cache.tape.ObjectQueue.Converter
            public void toStream(Breadcrumb breadcrumb, OutputStream outputStream) throws IOException {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, PersistingScopeObserver.UTF_8));
                try {
                    PersistingScopeObserver.this.options.getSerializer().serialize((ISerializer) breadcrumb, (Writer) bufferedWriter);
                    bufferedWriter.close();
                } catch (Throwable th) {
                    try {
                        bufferedWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        });
    }

    public PersistingScopeObserver(SentryOptions sentryOptions) {
        this.options = sentryOptions;
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setUser(User user) {
        enqueue(USER_FILENAME, user);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void addBreadcrumb(Breadcrumb breadcrumb) {
        if (this.options.isEnableScopePersistence()) {
            this.pendingBreadcrumbs.offer(breadcrumb);
            requestFlush();
        }
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setBreadcrumbs(Collection<Breadcrumb> collection) {
        if (collection.isEmpty() && this.options.isEnableScopePersistence()) {
            this.pendingBreadcrumbs.offer(CLEAR_MARKER);
            requestFlush();
        }
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setTags(Map<String, String> map) {
        enqueue("tags.json", map);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setExtras(Map<String, Object> map) {
        enqueue(EXTRAS_FILENAME, map);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setRequest(Request request) {
        enqueue(REQUEST_FILENAME, request);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setFingerprint(Collection<String> collection) {
        enqueue(FINGERPRINT_FILENAME, collection);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setLevel(SentryLevel sentryLevel) {
        enqueue(LEVEL_FILENAME, sentryLevel);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setTransaction(String str) {
        enqueue(TRANSACTION_FILENAME, str);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setTrace(SpanContext spanContext, IScope iScope) {
        if (spanContext == null) {
            spanContext = iScope.getPropagationContext().toSpanContext();
        }
        enqueue(TRACE_FILENAME, spanContext);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setContexts(Contexts contexts) {
        enqueue(CONTEXTS_FILENAME, contexts);
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    public void setReplayId(SentryId sentryId) {
        enqueue(REPLAY_FILENAME, sentryId);
    }

    private void enqueue(String str, Object obj) {
        if (this.options.isEnableScopePersistence()) {
            Map<String, Object> map = this.pendingWrites;
            if (obj == null) {
                obj = DELETE_MARKER;
            }
            map.put(str, obj);
            requestFlush();
        }
    }

    private void requestFlush() {
        if (this.hasPendingFlush.compareAndSet(false, true)) {
            try {
                if (this.options.getExecutorService().submit(new Runnable() { // from class: io.sentry.cache.PersistingScopeObserver$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        PersistingScopeObserver.this.flush();
                    }
                }).isCancelled()) {
                    this.hasPendingFlush.set(false);
                }
            } catch (Throwable th) {
                this.hasPendingFlush.set(false);
                this.options.getLogger().log(SentryLevel.ERROR, "Scope persistence flush could not be submitted", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flush() {
        try {
            runSafely(new Runnable() { // from class: io.sentry.cache.PersistingScopeObserver$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    PersistingScopeObserver.this.writePending();
                }
            });
            this.hasPendingFlush.set(false);
            if (this.pendingWrites.isEmpty() && this.pendingBreadcrumbs.isEmpty()) {
                return;
            }
            requestFlush();
        } catch (Throwable th) {
            this.hasPendingFlush.set(false);
            if (!this.pendingWrites.isEmpty() || !this.pendingBreadcrumbs.isEmpty()) {
                requestFlush();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writePending() {
        for (String str : this.pendingWrites.keySet()) {
            Object remove = this.pendingWrites.remove(str);
            if (remove != null) {
                if (remove == DELETE_MARKER) {
                    delete(str);
                } else {
                    store(remove, str);
                }
            }
        }
        ObjectQueue<Breadcrumb> value = this.breadcrumbsQueue.getValue();
        boolean z = false;
        while (true) {
            Object poll = this.pendingBreadcrumbs.poll();
            if (poll == null) {
                break;
            }
            try {
                if (poll == CLEAR_MARKER) {
                    value.clear();
                } else {
                    value.add((Breadcrumb) poll);
                }
                z = true;
            } catch (IOException e) {
                this.options.getLogger().log(SentryLevel.ERROR, "Failed to apply breadcrumb change to file queue", e);
            }
        }
        if (z) {
            try {
                value.sync();
            } catch (IOException e2) {
                this.options.getLogger().log(SentryLevel.ERROR, "Failed to sync breadcrumbs file queue", e2);
            }
        }
    }

    private void runSafely(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, "Serialization task failed", th);
        }
    }

    private <T> void store(T t, String str) {
        store(this.options, t, str);
    }

    private void delete(String str) {
        CacheUtils.delete(this.options, SCOPE_CACHE, str);
    }

    public static <T> void store(SentryOptions sentryOptions, T t, String str) {
        CacheUtils.store(sentryOptions, t, SCOPE_CACHE, str);
    }

    public <T> T read(SentryOptions sentryOptions, String str, Class<T> cls) {
        if (str.equals(BREADCRUMBS_FILENAME)) {
            try {
                return cls.cast(this.breadcrumbsQueue.getValue().asList());
            } catch (IOException unused) {
                sentryOptions.getLogger().log(SentryLevel.ERROR, "Unable to read serialized breadcrumbs from QueueFile", new Object[0]);
                return null;
            }
        }
        return (T) CacheUtils.read(sentryOptions, SCOPE_CACHE, str, cls, null);
    }

    public void resetCache() {
        try {
            ObjectQueue<Breadcrumb> value = this.breadcrumbsQueue.getValue();
            value.clear();
            value.sync();
        } catch (IOException e) {
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to clear breadcrumbs from file queue", e);
        }
        delete(USER_FILENAME);
        delete(LEVEL_FILENAME);
        delete(REQUEST_FILENAME);
        delete(FINGERPRINT_FILENAME);
        delete(CONTEXTS_FILENAME);
        delete(EXTRAS_FILENAME);
        delete("tags.json");
        delete(TRACE_FILENAME);
        delete(TRANSACTION_FILENAME);
    }
}
