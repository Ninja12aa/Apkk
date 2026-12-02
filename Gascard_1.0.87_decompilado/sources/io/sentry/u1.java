package io.sentry;

import B.C0036y;
import f5.C0984g;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.SentryId;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u1 implements ISpan {

    /* renamed from: a, reason: collision with root package name */
    public final P0 f10380a;

    /* renamed from: b, reason: collision with root package name */
    public P0 f10381b;

    /* renamed from: c, reason: collision with root package name */
    public final w1 f10382c;

    /* renamed from: d, reason: collision with root package name */
    public final s1 f10383d;

    /* renamed from: e, reason: collision with root package name */
    public final IScopes f10384e;

    /* renamed from: h, reason: collision with root package name */
    public final C0984g f10387h;

    /* renamed from: i, reason: collision with root package name */
    public x1 f10388i;

    /* renamed from: f, reason: collision with root package name */
    public boolean f10385f = false;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f10386g = new AtomicBoolean(false);
    public final ConcurrentHashMap j = new ConcurrentHashMap();

    /* renamed from: k, reason: collision with root package name */
    public final ConcurrentHashMap f10389k = new ConcurrentHashMap();

    public u1(s1 s1Var, H0 h0, w1 w1Var, C0984g c0984g, C0036y c0036y) {
        new Contexts();
        this.f10382c = w1Var;
        w1Var.f10469b0 = (String) c0984g.f7544d;
        io.sentry.util.a.s("transaction is required", s1Var);
        this.f10383d = s1Var;
        io.sentry.util.a.s("Scopes are required", h0);
        this.f10384e = h0;
        this.f10387h = c0984g;
        this.f10388i = c0036y;
        P0 p02 = (P0) c0984g.f7542b;
        if (p02 != null) {
            this.f10380a = p02;
        } else {
            this.f10380a = h0.getOptions().getDateProvider().a();
        }
    }

    @Override // io.sentry.ISpan
    public final y1 a() {
        return this.f10382c.f10467Z;
    }

    @Override // io.sentry.ISpan
    public final void addFeatureFlag(String str, Boolean bool) {
        this.f10382c.f10474g0.F(str, bool);
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, io.sentry.SpanId] */
    @Override // io.sentry.ISpan
    public final ISpan c(String str, String str2, P0 p02, Instrumenter instrumenter, C0984g c0984g) {
        boolean z3 = this.f10385f;
        C1175q0 c1175q0 = C1175q0.f10242a;
        if (!z3) {
            SpanId spanId = this.f10382c.f10462L;
            s1 s1Var = this.f10383d;
            u1 u1Var = s1Var.f10316b;
            w1 w1Var = u1Var.f10382c;
            w1 w1Var2 = new w1(w1Var.f10461H, new Object(), spanId, str, null, w1Var.f10464Q, null, "manual");
            w1Var2.f10466Y = str2;
            w1Var2.f10472e0 = instrumenter;
            c0984g.f7542b = p02;
            CopyOnWriteArrayList copyOnWriteArrayList = s1Var.f10317c;
            H0 h0 = s1Var.f10318d;
            if (!u1Var.f10385f && s1Var.f10328o.equals(instrumenter)) {
                if (!io.sentry.util.o.a((String) c0984g.f7544d, h0.getOptions().getIgnoredSpanOrigins())) {
                    String str3 = w1Var2.f10465X;
                    String str4 = w1Var2.f10466Y;
                    if (copyOnWriteArrayList.size() < h0.getOptions().getMaxSpans()) {
                        io.sentry.util.a.s("parentSpanId is required", w1Var2.f10463M);
                        io.sentry.util.a.s("operation is required", str3);
                        s1Var.z();
                        u1 u1Var2 = new u1(s1Var, s1Var.f10318d, w1Var2, c0984g, new C0036y(28, s1Var));
                        s1Var.E(u1Var2);
                        copyOnWriteArrayList.add(u1Var2);
                        CompositePerformanceCollector compositePerformanceCollector = s1Var.f10330q;
                        if (compositePerformanceCollector != null) {
                            compositePerformanceCollector.a(u1Var2);
                        }
                        return u1Var2;
                    }
                    h0.getOptions().getLogger().r(SentryLevel.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str3, str4);
                    return c1175q0;
                }
            }
        }
        return c1175q0;
    }

    @Override // io.sentry.ISpan
    public final void e(String str) {
        this.f10382c.f10466Y = str;
    }

    @Override // io.sentry.ISpan
    public final SentryTraceHeader f() {
        Boolean bool;
        w1 w1Var = this.f10382c;
        SentryId sentryId = w1Var.f10461H;
        SpanId spanId = w1Var.f10462L;
        TracesSamplingDecision tracesSamplingDecision = w1Var.f10464Q;
        if (tracesSamplingDecision == null) {
            bool = null;
        } else {
            bool = tracesSamplingDecision.f8746a;
        }
        return new SentryTraceHeader(sentryId, spanId, bool);
    }

    @Override // io.sentry.ISpan
    public final void g(String str, Object obj) {
        ConcurrentHashMap concurrentHashMap = this.j;
        if (obj == null) {
            concurrentHashMap.remove(str);
        } else {
            concurrentHashMap.put(str, obj);
        }
    }

    @Override // io.sentry.ISpan
    public final ISpan h(String str, P0 p02, Instrumenter instrumenter) {
        return c("activity.load", str, p02, instrumenter, new C0984g(1));
    }

    @Override // io.sentry.ISpan
    public final boolean i() {
        return this.f10385f;
    }

    @Override // io.sentry.ISpan
    public final boolean isNoOp() {
        return false;
    }

    @Override // io.sentry.ISpan
    public final String l() {
        return this.f10382c.f10466Y;
    }

    @Override // io.sentry.ISpan
    public final void n(String str, Long l4, X x6) {
        if (this.f10385f) {
            this.f10384e.getOptions().getLogger().r(SentryLevel.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f10389k.put(str, new io.sentry.protocol.j(x6.apiName(), l4));
        s1 s1Var = this.f10383d;
        u1 u1Var = s1Var.f10316b;
        if (u1Var != this && !u1Var.f10389k.containsKey(str)) {
            s1Var.n(str, l4, x6);
        }
    }

    @Override // io.sentry.ISpan
    public final w1 o() {
        return this.f10382c;
    }

    @Override // io.sentry.ISpan
    public final void p(y1 y1Var) {
        t(y1Var, this.f10384e.getOptions().getDateProvider().a());
    }

    @Override // io.sentry.ISpan
    public final P0 r() {
        return this.f10381b;
    }

    @Override // io.sentry.ISpan
    public final void s(String str, Number number) {
        if (this.f10385f) {
            this.f10384e.getOptions().getLogger().r(SentryLevel.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f10389k.put(str, new io.sentry.protocol.j(null, number));
        s1 s1Var = this.f10383d;
        u1 u1Var = s1Var.f10316b;
        if (u1Var != this && !u1Var.f10389k.containsKey(str)) {
            s1Var.s(str, number);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.sentry.ISpan
    public final void t(y1 y1Var, P0 p02) {
        P0 p03;
        P0 p04;
        if (!this.f10385f && this.f10386g.compareAndSet(false, true)) {
            w1 w1Var = this.f10382c;
            w1Var.f10467Z = y1Var;
            SpanId spanId = w1Var.f10462L;
            if (p02 == null) {
                p02 = this.f10384e.getOptions().getDateProvider().a();
            }
            this.f10381b = p02;
            C0984g c0984g = this.f10387h;
            c0984g.getClass();
            if (c0984g.f7541a) {
                s1 s1Var = this.f10383d;
                u1 u1Var = s1Var.f10316b;
                CopyOnWriteArrayList<u1> copyOnWriteArrayList = s1Var.f10317c;
                if (!u1Var.f10382c.f10462L.equals(spanId)) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        u1 u1Var2 = (u1) it.next();
                        SpanId spanId2 = u1Var2.f10382c.f10463M;
                        if (spanId2 != null && spanId2.equals(spanId)) {
                            arrayList.add(u1Var2);
                        }
                    }
                    copyOnWriteArrayList = arrayList;
                }
                P0 p05 = null;
                P0 p06 = null;
                for (u1 u1Var3 : copyOnWriteArrayList) {
                    if (p05 == null || u1Var3.f10380a.b(p05) < 0) {
                        p05 = u1Var3.f10380a;
                    }
                    if (p06 == null || ((p04 = u1Var3.f10381b) != null && p04.c(p06))) {
                        p06 = u1Var3.f10381b;
                    }
                }
                if (c0984g.f7541a && p06 != null && (((p03 = this.f10381b) == null || p03.c(p06)) && this.f10381b != null)) {
                    this.f10381b = p06;
                }
            }
            x1 x1Var = this.f10388i;
            if (x1Var != null) {
                x1Var.g(this);
            }
            this.f10385f = true;
        }
    }

    @Override // io.sentry.ISpan
    public final void u() {
        p(this.f10382c.f10467Z);
    }

    @Override // io.sentry.ISpan
    public final BaggageHeader v() {
        return this.f10383d.v();
    }

    @Override // io.sentry.ISpan
    public final P0 x() {
        return this.f10380a;
    }

    public u1(TransactionContext transactionContext, s1 s1Var, H0 h0, TransactionOptions transactionOptions) {
        new Contexts();
        io.sentry.util.a.s("context is required", transactionContext);
        this.f10382c = transactionContext;
        transactionContext.f10469b0 = (String) transactionOptions.f7544d;
        this.f10383d = s1Var;
        this.f10384e = h0;
        this.f10388i = null;
        P0 p02 = (P0) transactionOptions.f7542b;
        if (p02 != null) {
            this.f10380a = p02;
        } else {
            this.f10380a = h0.getOptions().getDateProvider().a();
        }
        this.f10387h = transactionOptions;
    }
}
