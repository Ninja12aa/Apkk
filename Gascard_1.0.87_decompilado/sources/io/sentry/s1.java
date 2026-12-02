package io.sentry;

import f5.C0984g;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.thread.IThreadChecker;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s1 implements ITransaction {

    /* renamed from: b, reason: collision with root package name */
    public final u1 f10316b;

    /* renamed from: d, reason: collision with root package name */
    public final H0 f10318d;

    /* renamed from: e, reason: collision with root package name */
    public String f10319e;

    /* renamed from: g, reason: collision with root package name */
    public volatile Future f10321g;

    /* renamed from: h, reason: collision with root package name */
    public volatile Future f10322h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f10323i;
    public final AutoClosableReentrantLock j;

    /* renamed from: k, reason: collision with root package name */
    public final AutoClosableReentrantLock f10324k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f10325l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f10326m;

    /* renamed from: n, reason: collision with root package name */
    public io.sentry.protocol.x f10327n;

    /* renamed from: o, reason: collision with root package name */
    public final Instrumenter f10328o;

    /* renamed from: p, reason: collision with root package name */
    public final Contexts f10329p;

    /* renamed from: q, reason: collision with root package name */
    public final CompositePerformanceCollector f10330q;

    /* renamed from: r, reason: collision with root package name */
    public final TransactionOptions f10331r;

    /* renamed from: a, reason: collision with root package name */
    public final SentryId f10315a = new SentryId();

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f10317c = new CopyOnWriteArrayList();

    /* renamed from: f, reason: collision with root package name */
    public r1 f10320f = r1.f10248c;

    /* JADX WARN: Type inference failed for: r1v0, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public s1(TransactionContext transactionContext, H0 h0, TransactionOptions transactionOptions, CompositePerformanceCollector compositePerformanceCollector) {
        this.f10323i = false;
        ?? obj = new Object();
        this.j = obj;
        this.f10324k = new Object();
        this.f10325l = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f10326m = atomicBoolean;
        Contexts contexts = new Contexts();
        this.f10329p = contexts;
        io.sentry.util.a.s("context is required", transactionContext);
        u1 u1Var = new u1(transactionContext, this, h0, transactionOptions);
        this.f10316b = u1Var;
        this.f10319e = transactionContext.f8752i0;
        this.f10328o = transactionContext.f10472e0;
        this.f10318d = h0;
        Boolean bool = Boolean.TRUE;
        compositePerformanceCollector = bool.equals(D()) ? compositePerformanceCollector : null;
        this.f10330q = compositePerformanceCollector;
        this.f10327n = transactionContext.f8753j0;
        this.f10331r = transactionOptions;
        E(u1Var);
        SentryId B6 = B();
        if (!B6.equals(SentryId.EMPTY_ID) && bool.equals(D())) {
            contexts.l("profile", new B0(B6));
        }
        if (compositePerformanceCollector != null) {
            compositePerformanceCollector.b(this);
        }
        if (transactionOptions.f8757g == null && transactionOptions.f8758h == null) {
            return;
        }
        boolean z3 = true;
        this.f10323i = true;
        Long l4 = transactionOptions.f8758h;
        if (l4 != null) {
            obj.a();
            try {
                if (this.f10323i) {
                    y();
                    atomicBoolean.set(true);
                    try {
                        this.f10322h = h0.getOptions().getTimerExecutorService().b(new q1(this, 1), l4.longValue());
                    } catch (Throwable th) {
                        this.f10318d.getOptions().getLogger().E(SentryLevel.WARNING, "Failed to schedule finish timer", th);
                        y1 a6 = a();
                        if (a6 == null) {
                            a6 = y1.DEADLINE_EXCEEDED;
                        }
                        if (this.f10331r.f8757g == null) {
                            z3 = false;
                        }
                        k(a6, z3, null);
                        this.f10326m.set(false);
                    }
                }
                obj.close();
            } catch (Throwable th2) {
                try {
                    obj.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        m();
    }

    public static boolean C(IContinuousProfiler iContinuousProfiler, u1 u1Var, P0 p02) {
        Object obj = u1Var.j.get("profiler_id");
        if (obj instanceof String) {
            try {
                SentryId sentryId = new SentryId((String) obj);
                P0 p03 = u1Var.f10381b;
                P0 p04 = u1Var.f10380a;
                if (p03 != null) {
                    p02 = p03;
                }
                if (iContinuousProfiler.d(sentryId, p04, p02) == io.sentry.profiling.c.NOT_RECORDED) {
                    return true;
                }
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(y1 y1Var, P0 p02, boolean z3, Hint hint) {
        ProfilingTraceData profilingTraceData;
        H0 h0;
        IContinuousProfiler continuousProfiler;
        Boolean bool;
        P0 p03 = this.f10316b.f10381b;
        if (p02 == null) {
            p02 = p03;
        }
        if (p02 == null) {
            p02 = this.f10318d.getOptions().getDateProvider().a();
        }
        Iterator it = this.f10317c.iterator();
        while (it.hasNext()) {
            ((u1) it.next()).f10387h.getClass();
        }
        this.f10320f = new r1(true, y1Var);
        if (!this.f10316b.f10385f) {
            if (this.f10331r.f8756f) {
                ListIterator listIterator = this.f10317c.listIterator();
                while (listIterator.hasNext()) {
                    u1 u1Var = (u1) listIterator.next();
                    if (!u1Var.f10385f && u1Var.f10381b == null) {
                        return;
                    }
                }
            }
            AtomicReference atomicReference = new AtomicReference();
            u1 u1Var2 = this.f10316b;
            u1Var2.f10388i = new H.Z(this, u1Var2.f10388i, atomicReference, 7);
            u1Var2.t(this.f10320f.f10250b, p02);
            Boolean bool2 = Boolean.TRUE;
            if (bool2.equals(D())) {
                TracesSamplingDecision tracesSamplingDecision = this.f10316b.f10382c.f10464Q;
                if (tracesSamplingDecision == null) {
                    bool = null;
                } else {
                    bool = tracesSamplingDecision.f8749d;
                }
                if (bool2.equals(bool)) {
                    profilingTraceData = this.f10318d.getOptions().getTransactionProfiler().a(this, (List) atomicReference.get(), this.f10318d.getOptions());
                    if (this.f10318d.getOptions().isContinuousProfilingEnabled()) {
                        ProfileLifecycle profileLifecycle = this.f10318d.getOptions().getProfileLifecycle();
                        ProfileLifecycle profileLifecycle2 = ProfileLifecycle.TRACE;
                        if (profileLifecycle == profileLifecycle2 && this.f10316b.f10382c.h0.equals(SentryId.EMPTY_ID)) {
                            this.f10318d.getOptions().getContinuousProfiler().a(profileLifecycle2);
                        }
                    }
                    if (atomicReference.get() != null) {
                        ((List) atomicReference.get()).clear();
                    }
                    h0 = this.f10318d;
                    if (h0.isEnabled()) {
                        h0.getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
                    } else {
                        try {
                            IScope b6 = h0.f8564f.b(null);
                            b6.withTransaction(new A.h(this, 19, b6));
                        } catch (Throwable th) {
                            h0.getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th);
                        }
                    }
                    u1 u1Var3 = this.f10316b;
                    H0 h02 = this.f10318d;
                    continuousProfiler = h02.getOptions().getContinuousProfiler();
                    if (!(continuousProfiler instanceof C1142b0)) {
                        if (C(continuousProfiler, u1Var3, p02)) {
                            u1Var3.g("profiler_id", null);
                            this.f10329p.n("profile");
                            h02.getOptions().getLogger().r(SentryLevel.DEBUG, "No profile was recorded for transaction, dropping its profiler id.", new Object[0]);
                        }
                        Iterator it2 = this.f10317c.iterator();
                        while (it2.hasNext()) {
                            u1 u1Var4 = (u1) it2.next();
                            if (C(continuousProfiler, u1Var4, p02)) {
                                u1Var4.g("profiler_id", null);
                            }
                        }
                    }
                    SentryTransaction sentryTransaction = new SentryTransaction(this);
                    if (this.f10323i) {
                        AutoClosableReentrantLock autoClosableReentrantLock = this.j;
                        autoClosableReentrantLock.a();
                        try {
                            if (this.f10323i) {
                                z();
                                y();
                                this.f10323i = false;
                            }
                            autoClosableReentrantLock.close();
                        } catch (Throwable th2) {
                            try {
                                autoClosableReentrantLock.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                    if (!z3 && this.f10317c.isEmpty() && this.f10331r.f8757g != null) {
                        this.f10318d.getOptions().getLogger().r(SentryLevel.DEBUG, "Dropping idle transaction %s because it has no child spans", this.f10319e);
                        return;
                    } else {
                        sentryTransaction.f10046X.putAll(this.f10316b.f10389k);
                        this.f10318d.captureTransaction(sentryTransaction, d(), hint, profilingTraceData);
                    }
                }
            }
            profilingTraceData = null;
            if (this.f10318d.getOptions().isContinuousProfilingEnabled()) {
            }
            if (atomicReference.get() != null) {
            }
            h0 = this.f10318d;
            if (h0.isEnabled()) {
            }
            u1 u1Var32 = this.f10316b;
            H0 h022 = this.f10318d;
            continuousProfiler = h022.getOptions().getContinuousProfiler();
            if (!(continuousProfiler instanceof C1142b0)) {
            }
            SentryTransaction sentryTransaction2 = new SentryTransaction(this);
            if (this.f10323i) {
            }
            if (!z3) {
            }
            sentryTransaction2.f10046X.putAll(this.f10316b.f10389k);
            this.f10318d.captureTransaction(sentryTransaction2, d(), hint, profilingTraceData);
        }
    }

    public final SentryId B() {
        u1 u1Var = this.f10316b;
        if (!u1Var.f10382c.h0.equals(SentryId.EMPTY_ID)) {
            return u1Var.f10382c.h0;
        }
        return this.f10318d.getOptions().getContinuousProfiler().e();
    }

    public final Boolean D() {
        TracesSamplingDecision tracesSamplingDecision = this.f10316b.f10382c.f10464Q;
        if (tracesSamplingDecision == null) {
            return null;
        }
        return tracesSamplingDecision.f8746a;
    }

    public final void E(u1 u1Var) {
        Boolean bool;
        IThreadChecker threadChecker = this.f10318d.getOptions().getThreadChecker();
        SentryId B6 = B();
        if (!B6.equals(SentryId.EMPTY_ID)) {
            Boolean bool2 = Boolean.TRUE;
            TracesSamplingDecision tracesSamplingDecision = u1Var.f10382c.f10464Q;
            if (tracesSamplingDecision == null) {
                bool = null;
            } else {
                bool = tracesSamplingDecision.f8746a;
            }
            if (bool2.equals(bool)) {
                u1Var.g("profiler_id", B6.toString());
            }
        }
        u1Var.g("thread.id", String.valueOf(threadChecker.b()));
        u1Var.g("thread.name", threadChecker.a());
    }

    public final void F(C1141b c1141b) {
        u1 u1Var = this.f10316b;
        H0 h0 = this.f10318d;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f10324k;
        autoClosableReentrantLock.a();
        try {
            if (c1141b.f9789f) {
                AtomicReference atomicReference = new AtomicReference();
                if (!h0.isEnabled()) {
                    h0.getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
                } else {
                    try {
                        atomicReference.set(h0.f8564f.b(null).getReplayId());
                    } catch (Throwable th) {
                        h0.getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th);
                    }
                }
                c1141b.e(u1Var.f10382c.f10461H, (SentryId) atomicReference.get(), h0.getOptions(), u1Var.f10382c.f10464Q, this.f10319e, this.f10327n);
                c1141b.f9789f = false;
            }
            autoClosableReentrantLock.close();
        } finally {
        }
    }

    @Override // io.sentry.ISpan
    public final y1 a() {
        return this.f10316b.f10382c.f10467Z;
    }

    @Override // io.sentry.ISpan
    public final void addFeatureFlag(String str, Boolean bool) {
        this.f10316b.addFeatureFlag(str, bool);
    }

    @Override // io.sentry.ITransaction
    public final ISpan b() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.f10317c);
        ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
        while (listIterator.hasPrevious()) {
            u1 u1Var = (u1) listIterator.previous();
            if (!u1Var.f10385f) {
                return u1Var;
            }
        }
        return null;
    }

    @Override // io.sentry.ISpan
    public final ISpan c(String str, String str2, P0 p02, Instrumenter instrumenter, C0984g c0984g) {
        boolean z3 = this.f10316b.f10385f;
        C1175q0 c1175q0 = C1175q0.f10242a;
        if (z3 || !this.f10328o.equals(instrumenter)) {
            return c1175q0;
        }
        int size = this.f10317c.size();
        H0 h0 = this.f10318d;
        if (size < h0.getOptions().getMaxSpans()) {
            return this.f10316b.c(str, str2, p02, instrumenter, c0984g);
        }
        h0.getOptions().getLogger().r(SentryLevel.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str, str2);
        return c1175q0;
    }

    @Override // io.sentry.ISpan
    public final TraceContext d() {
        C1141b c1141b;
        if (this.f10318d.getOptions().isTraceSampling() && (c1141b = this.f10316b.f10382c.f10473f0) != null) {
            F(c1141b);
            return c1141b.f();
        }
        return null;
    }

    @Override // io.sentry.ISpan
    public final void e(String str) {
        u1 u1Var = this.f10316b;
        if (u1Var.f10385f) {
            this.f10318d.getOptions().getLogger().r(SentryLevel.DEBUG, "The transaction is already finished. Description %s cannot be set", str);
        } else {
            u1Var.f10382c.f10466Y = str;
        }
    }

    @Override // io.sentry.ISpan
    public final SentryTraceHeader f() {
        return this.f10316b.f();
    }

    @Override // io.sentry.ISpan
    public final void g(String str, Object obj) {
        u1 u1Var = this.f10316b;
        if (u1Var.f10385f) {
            this.f10318d.getOptions().getLogger().r(SentryLevel.DEBUG, "The transaction is already finished. Data %s cannot be set", str);
        } else {
            u1Var.g(str, obj);
        }
    }

    @Override // io.sentry.ITransaction
    public final String getName() {
        return this.f10319e;
    }

    @Override // io.sentry.ISpan
    public final ISpan h(String str, P0 p02, Instrumenter instrumenter) {
        return c("activity.load", str, p02, instrumenter, new C0984g(1));
    }

    @Override // io.sentry.ISpan
    public final boolean i() {
        return this.f10316b.f10385f;
    }

    @Override // io.sentry.ISpan
    public final boolean isNoOp() {
        return false;
    }

    @Override // io.sentry.ITransaction
    public final SentryId j() {
        return this.f10315a;
    }

    @Override // io.sentry.ITransaction
    public final void k(y1 y1Var, boolean z3, Hint hint) {
        if (this.f10316b.f10385f) {
            return;
        }
        P0 a6 = this.f10318d.getOptions().getDateProvider().a();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.f10317c);
        ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
        while (listIterator.hasPrevious()) {
            u1 u1Var = (u1) listIterator.previous();
            u1Var.f10388i = null;
            u1Var.t(y1Var, a6);
        }
        A(y1Var, a6, z3, hint);
    }

    @Override // io.sentry.ISpan
    public final String l() {
        return this.f10316b.f10382c.f10466Y;
    }

    @Override // io.sentry.ITransaction
    public final void m() {
        Long l4;
        AutoClosableReentrantLock autoClosableReentrantLock = this.j;
        autoClosableReentrantLock.a();
        try {
            if (this.f10323i && (l4 = this.f10331r.f8757g) != null) {
                z();
                this.f10325l.set(true);
                try {
                    this.f10321g = this.f10318d.getOptions().getTimerExecutorService().b(new q1(this, 0), l4.longValue());
                } catch (Throwable th) {
                    this.f10318d.getOptions().getLogger().E(SentryLevel.WARNING, "Failed to schedule finish timer", th);
                    y1 a6 = a();
                    if (a6 == null) {
                        a6 = y1.OK;
                    }
                    t(a6, null);
                    this.f10325l.set(false);
                }
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.ISpan
    public final void n(String str, Long l4, X x6) {
        this.f10316b.n(str, l4, x6);
    }

    @Override // io.sentry.ISpan
    public final w1 o() {
        return this.f10316b.f10382c;
    }

    @Override // io.sentry.ISpan
    public final void p(y1 y1Var) {
        t(y1Var, null);
    }

    @Override // io.sentry.ITransaction
    public final void q(String str, io.sentry.protocol.x xVar) {
        if (this.f10316b.f10385f) {
            this.f10318d.getOptions().getLogger().r(SentryLevel.DEBUG, "The transaction is already finished. Name %s cannot be set", str);
        } else {
            this.f10319e = str;
            this.f10327n = xVar;
        }
    }

    @Override // io.sentry.ISpan
    public final P0 r() {
        return this.f10316b.f10381b;
    }

    @Override // io.sentry.ISpan
    public final void s(String str, Number number) {
        this.f10316b.s(str, number);
    }

    @Override // io.sentry.ISpan
    public final void t(y1 y1Var, P0 p02) {
        A(y1Var, p02, true, null);
    }

    @Override // io.sentry.ISpan
    public final void u() {
        t(a(), null);
    }

    @Override // io.sentry.ISpan
    public final BaggageHeader v() {
        C1141b c1141b;
        if (this.f10318d.getOptions().isTraceSampling() && (c1141b = this.f10316b.f10382c.f10473f0) != null) {
            F(c1141b);
            return BaggageHeader.a(c1141b);
        }
        return null;
    }

    @Override // io.sentry.ISpan
    public final void w() {
        H0 h0 = this.f10318d;
        if (!h0.isEnabled()) {
            h0.getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            h0.f8564f.b(null).setTransaction(this);
        } catch (Throwable th) {
            h0.getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th);
        }
    }

    @Override // io.sentry.ISpan
    public final P0 x() {
        return this.f10316b.f10380a;
    }

    public final void y() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.j;
        autoClosableReentrantLock.a();
        try {
            if (this.f10322h != null) {
                this.f10322h.cancel(false);
                this.f10326m.set(false);
                this.f10322h = null;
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

    public final void z() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.j;
        autoClosableReentrantLock.a();
        try {
            if (this.f10321g != null) {
                this.f10321g.cancel(false);
                this.f10325l.set(false);
                this.f10321g = null;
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
