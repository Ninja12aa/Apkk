package io.sentry;

import B.AbstractC0025m0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.AutoClosableReentrantLock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1168n implements CompositePerformanceCollector {

    /* renamed from: f, reason: collision with root package name */
    public final boolean f9980f;

    /* renamed from: g, reason: collision with root package name */
    public final SentryAndroidOptions f9981g;

    /* renamed from: a, reason: collision with root package name */
    public final AutoClosableReentrantLock f9975a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public volatile Timer f9976b = null;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f9977c = new ConcurrentHashMap();

    /* renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f9982h = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f9978d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f9979e = new ArrayList();

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public C1168n(SentryAndroidOptions sentryAndroidOptions) {
        boolean z3 = false;
        this.f9981g = sentryAndroidOptions;
        for (IPerformanceCollector iPerformanceCollector : sentryAndroidOptions.getPerformanceCollectors()) {
            if (iPerformanceCollector instanceof G) {
                this.f9978d.add((G) iPerformanceCollector);
            }
            if (iPerformanceCollector instanceof F) {
                this.f9979e.add((F) iPerformanceCollector);
            }
        }
        if (this.f9978d.isEmpty() && this.f9979e.isEmpty()) {
            z3 = true;
        }
        this.f9980f = z3;
    }

    @Override // io.sentry.CompositePerformanceCollector
    public final void a(u1 u1Var) {
        Iterator it = this.f9979e.iterator();
        while (it.hasNext()) {
            ((io.sentry.android.core.G0) ((F) it.next())).f(u1Var);
        }
    }

    @Override // io.sentry.CompositePerformanceCollector
    public final void b(s1 s1Var) {
        if (this.f9980f) {
            this.f9981g.getLogger().r(SentryLevel.INFO, "No collector found. Performance stats will not be captured during transactions.", new Object[0]);
            return;
        }
        Iterator it = this.f9979e.iterator();
        while (it.hasNext()) {
            ((io.sentry.android.core.G0) ((F) it.next())).f(s1Var);
        }
        String sentryId = s1Var.f10315a.toString();
        ConcurrentHashMap concurrentHashMap = this.f9977c;
        if (!concurrentHashMap.containsKey(sentryId)) {
            concurrentHashMap.put(sentryId, new C1166m(this, s1Var));
        }
        c(sentryId);
    }

    @Override // io.sentry.CompositePerformanceCollector
    public final void c(String str) {
        if (this.f9980f) {
            this.f9981g.getLogger().r(SentryLevel.INFO, "No collector found. Performance stats will not be captured during transactions.", new Object[0]);
            return;
        }
        if (!this.f9977c.containsKey(str)) {
            this.f9977c.put(str, new C1166m(this, null));
        }
        if (!this.f9982h.getAndSet(true)) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f9975a;
            autoClosableReentrantLock.a();
            try {
                if (this.f9976b == null) {
                    this.f9976b = new Timer(true);
                }
                this.f9976b.schedule(new C1162k(0, this), 0L);
                this.f9976b.schedule(new C1164l(this, new ArrayList()), 100L, 100L);
                autoClosableReentrantLock.close();
            } finally {
            }
        }
    }

    @Override // io.sentry.CompositePerformanceCollector
    public final void close() {
        this.f9981g.getLogger().r(SentryLevel.DEBUG, "stop collecting all performance info for transactions", new Object[0]);
        this.f9977c.clear();
        Iterator it = this.f9979e.iterator();
        while (it.hasNext()) {
            ((io.sentry.android.core.G0) ((F) it.next())).d();
        }
        if (this.f9982h.getAndSet(false)) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f9975a;
            autoClosableReentrantLock.a();
            try {
                if (this.f9976b != null) {
                    this.f9976b.cancel();
                    this.f9976b = null;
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

    @Override // io.sentry.CompositePerformanceCollector
    public final void d(u1 u1Var) {
        Iterator it = this.f9979e.iterator();
        while (it.hasNext()) {
            ((io.sentry.android.core.G0) ((F) it.next())).e(u1Var);
        }
    }

    @Override // io.sentry.CompositePerformanceCollector
    public final List e(ITransaction iTransaction) {
        this.f9981g.getLogger().r(SentryLevel.DEBUG, "stop collecting performance info for transactions %s (%s)", iTransaction.getName(), iTransaction.o().f10461H.toString());
        Iterator it = this.f9979e.iterator();
        while (it.hasNext()) {
            ((io.sentry.android.core.G0) ((F) it.next())).e(iTransaction);
        }
        return f(iTransaction.j().toString());
    }

    @Override // io.sentry.CompositePerformanceCollector
    public final List f(String str) {
        ConcurrentHashMap concurrentHashMap = this.f9977c;
        C1166m c1166m = (C1166m) concurrentHashMap.remove(str);
        this.f9981g.getLogger().r(SentryLevel.DEBUG, AbstractC0025m0.C("stop collecting performance info for ", str), new Object[0]);
        if (concurrentHashMap.isEmpty()) {
            close();
        }
        if (c1166m != null) {
            return c1166m.f9967a;
        }
        return null;
    }
}
