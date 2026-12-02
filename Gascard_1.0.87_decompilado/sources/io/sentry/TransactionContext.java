package io.sentry;

import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class TransactionContext extends w1 {

    /* renamed from: l0, reason: collision with root package name */
    public static final io.sentry.protocol.x f8751l0 = io.sentry.protocol.x.CUSTOM;

    /* renamed from: i0, reason: collision with root package name */
    public String f8752i0;

    /* renamed from: j0, reason: collision with root package name */
    public io.sentry.protocol.x f8753j0;

    /* renamed from: k0, reason: collision with root package name */
    public final TracesSamplingDecision f8754k0;

    public TransactionContext(String str, String str2) {
        this(str, io.sentry.protocol.x.CUSTOM, str2, null);
    }

    public static TransactionContext b(PropagationContext propagationContext) {
        double doubleValue;
        TracesSamplingDecision tracesSamplingDecision;
        Boolean bool = propagationContext.f8648d;
        C1141b c1141b = propagationContext.f8649e;
        Double d6 = c1141b.f9786c;
        if (bool == null) {
            tracesSamplingDecision = null;
        } else {
            Double d7 = c1141b.f9787d;
            if (d7 == null) {
                doubleValue = 0.0d;
            } else {
                doubleValue = d7.doubleValue();
            }
            tracesSamplingDecision = new TracesSamplingDecision(bool, d6, Double.valueOf(doubleValue));
        }
        return new TransactionContext(propagationContext.f8645a, propagationContext.f8646b, propagationContext.f8647c, tracesSamplingDecision, c1141b);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, io.sentry.SpanId] */
    public TransactionContext(String str, io.sentry.protocol.x xVar, String str2, TracesSamplingDecision tracesSamplingDecision) {
        super(new SentryId(), new Object(), str2, null);
        io.sentry.util.a.s("name is required", str);
        this.f8752i0 = str;
        this.f8753j0 = xVar;
        a(tracesSamplingDecision);
        this.f10473f0 = io.sentry.util.r.a(null, tracesSamplingDecision == null ? null : tracesSamplingDecision.f8746a, tracesSamplingDecision == null ? null : tracesSamplingDecision.f8747b, tracesSamplingDecision == null ? null : tracesSamplingDecision.f8748c);
    }

    public TransactionContext(SentryId sentryId, SpanId spanId, SpanId spanId2, TracesSamplingDecision tracesSamplingDecision, C1141b c1141b) {
        super(sentryId, spanId, "default", spanId2);
        this.f8752i0 = "<unlabeled transaction>";
        this.f8754k0 = tracesSamplingDecision;
        this.f8753j0 = f8751l0;
        this.f10473f0 = io.sentry.util.r.a(c1141b, tracesSamplingDecision == null ? null : tracesSamplingDecision.f8746a, tracesSamplingDecision == null ? null : tracesSamplingDecision.f8747b, tracesSamplingDecision != null ? tracesSamplingDecision.f8748c : null);
    }
}
