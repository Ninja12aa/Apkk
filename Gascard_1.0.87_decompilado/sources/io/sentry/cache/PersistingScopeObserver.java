package io.sentry.cache;

import io.sentry.Breadcrumb;
import io.sentry.F0;
import io.sentry.PropagationContext;
import io.sentry.Scope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.Z;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import io.sentry.util.LazyEvaluator;
import io.sentry.w1;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class PersistingScopeObserver extends F0 {

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f9802f = Charset.forName("UTF-8");

    /* renamed from: g, reason: collision with root package name */
    public static final Object f9803g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public static final Object f9804h = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f9805a;

    /* renamed from: b, reason: collision with root package name */
    public final LazyEvaluator f9806b = new LazyEvaluator(new Z(11, this));

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f9807c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue f9808d = new ConcurrentLinkedQueue();

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f9809e = new AtomicBoolean(false);

    public PersistingScopeObserver(SentryAndroidOptions sentryAndroidOptions) {
        this.f9805a = sentryAndroidOptions;
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void a(Map map) {
        j("tags.json", map);
    }

    @Override // io.sentry.IScopeObserver
    public final void addBreadcrumb(Breadcrumb breadcrumb) {
        if (!this.f9805a.isEnableScopePersistence()) {
            return;
        }
        this.f9808d.offer(breadcrumb);
        l();
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void b(Collection collection) {
        if (collection.isEmpty() && this.f9805a.isEnableScopePersistence()) {
            this.f9808d.offer(f9804h);
            l();
        }
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void d(Request request) {
        j("request.json", request);
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void e(Map map) {
        j("extras.json", map);
    }

    @Override // io.sentry.IScopeObserver
    public final void g(w1 w1Var, Scope scope) {
        if (w1Var == null) {
            PropagationContext propagationContext = scope.getPropagationContext();
            w1 w1Var2 = new w1(propagationContext.f8645a, propagationContext.f8646b, "default", null);
            w1Var2.f10469b0 = "auto";
            w1Var = w1Var2;
        }
        j("trace.json", w1Var);
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void h(Contexts contexts) {
        j("contexts.json", contexts);
    }

    public final void i(String str) {
        b.a(this.f9805a, ".scope-cache", str);
    }

    public final void j(String str, Object obj) {
        if (!this.f9805a.isEnableScopePersistence()) {
            return;
        }
        if (obj == null) {
            obj = f9803g;
        }
        this.f9807c.put(str, obj);
        l();
    }

    public final Object k(SentryOptions sentryOptions, String str, Class cls) {
        if (str.equals("breadcrumbs.json")) {
            try {
                return cls.cast(((io.sentry.cache.tape.e) this.f9806b.a()).Q());
            } catch (IOException unused) {
                sentryOptions.getLogger().r(SentryLevel.ERROR, "Unable to read serialized breadcrumbs from QueueFile", new Object[0]);
                return null;
            }
        }
        return b.c(sentryOptions, ".scope-cache", str, cls);
    }

    public final void l() {
        SentryAndroidOptions sentryAndroidOptions = this.f9805a;
        AtomicBoolean atomicBoolean = this.f9809e;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                if (sentryAndroidOptions.getExecutorService().submit(new e(this, 0)).isCancelled()) {
                    atomicBoolean.set(false);
                }
            } catch (Throwable th) {
                atomicBoolean.set(false);
                sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Scope persistence flush could not be submitted", th);
            }
        }
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void setFingerprint(List list) {
        j("fingerprint.json", list);
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void setLevel(SentryLevel sentryLevel) {
        j("level.json", sentryLevel);
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void setReplayId(SentryId sentryId) {
        j("replay.json", sentryId);
    }

    @Override // io.sentry.F0, io.sentry.IScopeObserver
    public final void setTransaction(String str) {
        j("transaction.json", str);
    }

    @Override // io.sentry.IScopeObserver
    public final void setUser(User user) {
        j("user.json", user);
    }
}
