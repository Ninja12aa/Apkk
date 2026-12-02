package io.sentry;

import io.sentry.Breadcrumb;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SentryId;
import io.sentry.util.thread.IThreadChecker;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class w1 implements T {

    /* renamed from: H, reason: collision with root package name */
    public final SentryId f10461H;

    /* renamed from: L, reason: collision with root package name */
    public final SpanId f10462L;

    /* renamed from: M, reason: collision with root package name */
    public final SpanId f10463M;

    /* renamed from: Q, reason: collision with root package name */
    public transient TracesSamplingDecision f10464Q;

    /* renamed from: X, reason: collision with root package name */
    public String f10465X;

    /* renamed from: Y, reason: collision with root package name */
    public String f10466Y;

    /* renamed from: Z, reason: collision with root package name */
    public y1 f10467Z;

    /* renamed from: a0, reason: collision with root package name */
    public ConcurrentHashMap f10468a0;

    /* renamed from: b0, reason: collision with root package name */
    public String f10469b0;

    /* renamed from: c0, reason: collision with root package name */
    public Map f10470c0;

    /* renamed from: d0, reason: collision with root package name */
    public ConcurrentHashMap f10471d0;

    /* renamed from: e0, reason: collision with root package name */
    public Instrumenter f10472e0;

    /* renamed from: f0, reason: collision with root package name */
    public C1141b f10473f0;

    /* renamed from: g0, reason: collision with root package name */
    public final V0.a f10474g0;
    public final SentryId h0;

    public w1(SentryId sentryId, SpanId spanId, String str, SpanId spanId2) {
        this(sentryId, spanId, spanId2, str, null, null, null, "manual");
    }

    public final void a(TracesSamplingDecision tracesSamplingDecision) {
        String obj;
        this.f10464Q = tracesSamplingDecision;
        C1141b c1141b = this.f10473f0;
        if (c1141b != null && tracesSamplingDecision != null) {
            Boolean bool = tracesSamplingDecision.f8746a;
            Charset charset = io.sentry.util.p.f10414a;
            if (bool == null) {
                obj = null;
            } else {
                obj = bool.toString();
            }
            c1141b.d("sentry-sampled", obj);
            Double d6 = tracesSamplingDecision.f8748c;
            if (d6 != null && c1141b.f9789f) {
                c1141b.f9787d = d6;
            }
            Double d7 = tracesSamplingDecision.f8747b;
            if (d7 != null) {
                c1141b.f9786c = d7;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1)) {
            return false;
        }
        w1 w1Var = (w1) obj;
        if (this.f10461H.equals(w1Var.f10461H) && this.f10462L.equals(w1Var.f10462L) && io.sentry.util.a.h(this.f10463M, w1Var.f10463M) && this.f10465X.equals(w1Var.f10465X) && io.sentry.util.a.h(this.f10466Y, w1Var.f10466Y) && this.f10467Z == w1Var.f10467Z) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10461H, this.f10462L, this.f10463M, this.f10465X, this.f10466Y, this.f10467Z});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("trace_id");
        this.f10461H.serialize(objectWriter, iLogger);
        objectWriter.H("span_id");
        this.f10462L.serialize(objectWriter, iLogger);
        SpanId spanId = this.f10463M;
        if (spanId != null) {
            objectWriter.H("parent_span_id");
            spanId.serialize(objectWriter, iLogger);
        }
        objectWriter.H("op").q(this.f10465X);
        if (this.f10466Y != null) {
            objectWriter.H("description").q(this.f10466Y);
        }
        if (this.f10467Z != null) {
            objectWriter.H("status").v(iLogger, this.f10467Z);
        }
        if (this.f10469b0 != null) {
            objectWriter.H(Breadcrumb.JsonKeys.ORIGIN).v(iLogger, this.f10469b0);
        }
        if (!this.f10468a0.isEmpty()) {
            objectWriter.H(SentryBaseEvent.JsonKeys.TAGS).v(iLogger, this.f10468a0);
        }
        if (!this.f10470c0.isEmpty()) {
            objectWriter.H("data").v(iLogger, this.f10470c0);
        }
        ConcurrentHashMap concurrentHashMap = this.f10471d0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                objectWriter.H(k6).v(iLogger, this.f10471d0.get(k6));
            }
        }
        objectWriter.f();
    }

    public w1(SentryId sentryId, SpanId spanId, SpanId spanId2, String str, String str2, TracesSamplingDecision tracesSamplingDecision, y1 y1Var, String str3) {
        this.f10468a0 = new ConcurrentHashMap();
        this.f10469b0 = "manual";
        this.f10470c0 = new ConcurrentHashMap();
        this.f10472e0 = Instrumenter.SENTRY;
        this.f10474g0 = new V0.a(29);
        this.h0 = SentryId.EMPTY_ID;
        io.sentry.util.a.s("traceId is required", sentryId);
        this.f10461H = sentryId;
        io.sentry.util.a.s("spanId is required", spanId);
        this.f10462L = spanId;
        io.sentry.util.a.s("operation is required", str);
        this.f10465X = str;
        this.f10463M = spanId2;
        this.f10466Y = str2;
        this.f10467Z = y1Var;
        this.f10469b0 = str3;
        a(tracesSamplingDecision);
        IThreadChecker threadChecker = ScopesAdapter.getInstance().getOptions().getThreadChecker();
        this.f10470c0.put("thread.id", String.valueOf(threadChecker.b()));
        this.f10470c0.put("thread.name", threadChecker.a());
    }

    public w1(w1 w1Var) {
        this.f10468a0 = new ConcurrentHashMap();
        this.f10469b0 = "manual";
        this.f10470c0 = new ConcurrentHashMap();
        this.f10472e0 = Instrumenter.SENTRY;
        this.f10474g0 = new V0.a(29);
        this.h0 = SentryId.EMPTY_ID;
        this.f10461H = w1Var.f10461H;
        this.f10462L = w1Var.f10462L;
        this.f10463M = w1Var.f10463M;
        a(w1Var.f10464Q);
        this.f10465X = w1Var.f10465X;
        this.f10466Y = w1Var.f10466Y;
        this.f10467Z = w1Var.f10467Z;
        ConcurrentHashMap p6 = io.sentry.util.a.p(w1Var.f10468a0);
        if (p6 != null) {
            this.f10468a0 = p6;
        }
        ConcurrentHashMap p7 = io.sentry.util.a.p(w1Var.f10471d0);
        if (p7 != null) {
            this.f10471d0 = p7;
        }
        this.f10473f0 = w1Var.f10473f0;
        ConcurrentHashMap p8 = io.sentry.util.a.p(w1Var.f10470c0);
        if (p8 != null) {
            this.f10470c0 = p8;
        }
    }
}
