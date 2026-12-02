package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class PropagationContext {

    /* renamed from: a, reason: collision with root package name */
    public final SentryId f8645a;

    /* renamed from: b, reason: collision with root package name */
    public final SpanId f8646b;

    /* renamed from: c, reason: collision with root package name */
    public final SpanId f8647c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f8648d;

    /* renamed from: e, reason: collision with root package name */
    public final C1141b f8649e;

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, io.sentry.SpanId] */
    public PropagationContext() {
        this(new SentryId(), new Object(), null, null, null);
    }

    public static PropagationContext a(ILogger iLogger, String str, List list, SentryOptions sentryOptions) {
        C1141b a6;
        if (str == null) {
            return new PropagationContext();
        }
        try {
            SentryTraceHeader sentryTraceHeader = new SentryTraceHeader(str);
            if (list != null) {
                G2.j jVar = C1141b.f9783i;
                a6 = C1141b.a(iLogger, io.sentry.util.p.b(list), false);
            } else {
                a6 = C1141b.a(iLogger, null, false);
            }
            return b(sentryTraceHeader, a6, sentryOptions);
        } catch (io.sentry.exception.b e5) {
            iLogger.C(SentryLevel.DEBUG, e5, "Failed to parse Sentry trace header: %s", e5.getMessage());
            return new PropagationContext();
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, io.sentry.SpanId] */
    public static PropagationContext b(SentryTraceHeader sentryTraceHeader, C1141b c1141b, SentryOptions sentryOptions) {
        String str;
        if (sentryOptions != null) {
            String effectiveOrgId = sentryOptions.getEffectiveOrgId();
            String b6 = c1141b.b("sentry-org_id");
            if (b6 != null && !b6.trim().isEmpty()) {
                str = b6.trim();
            } else {
                str = null;
            }
            if ((effectiveOrgId != null && str != null && !effectiveOrgId.equals(str)) || (sentryOptions.isStrictTraceContinuation() && ((effectiveOrgId != null || str != null) && (effectiveOrgId == null || !effectiveOrgId.equals(str))))) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Not continuing trace due to strict org ID validation failure.", new Object[0]);
                return new PropagationContext();
            }
        }
        return new PropagationContext(sentryTraceHeader.getTraceId(), new Object(), sentryTraceHeader.getSpanId(), c1141b, sentryTraceHeader.isSampled());
    }

    public PropagationContext(SentryId sentryId, SpanId spanId, SpanId spanId2, C1141b c1141b, Boolean bool) {
        this.f8645a = sentryId;
        this.f8646b = spanId;
        this.f8647c = spanId2;
        this.f8649e = io.sentry.util.r.a(c1141b, bool, null, null);
        this.f8648d = bool;
    }

    public PropagationContext(PropagationContext propagationContext) {
        this(propagationContext.f8645a, propagationContext.f8646b, propagationContext.f8647c, propagationContext.f8649e, propagationContext.f8648d);
    }
}
