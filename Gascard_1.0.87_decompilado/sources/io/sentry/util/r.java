package io.sentry.util;

import io.sentry.BaggageHeader;
import io.sentry.C1141b;
import io.sentry.C1153f0;
import io.sentry.H0;
import io.sentry.IScope;
import io.sentry.ISpan;
import io.sentry.PropagationContext;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryTraceHeader;
import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class r {
    public static C1141b a(C1141b c1141b, Boolean bool, Double d6, Double d7) {
        if (c1141b == null) {
            c1141b = new C1141b(C1153f0.f9885H);
        }
        if (c1141b.f9787d == null) {
            Double d8 = c1141b.f9786c;
            if (d8 != null) {
                d6 = d8;
            }
            Double c6 = a.c(bool, d7, d6);
            if (c1141b.f9789f) {
                c1141b.f9787d = c6;
            }
        }
        if (c1141b.f9789f && c1141b.f9790g) {
            c1141b.f9789f = false;
        }
        return c1141b;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q b(H0 h0, ISpan iSpan) {
        PropagationContext withPropagationContext;
        SentryOptions options = h0.getOptions();
        if (iSpan != null && !iSpan.isNoOp()) {
            SentryTraceHeader f2 = iSpan.f();
            BaggageHeader v6 = iSpan.v();
            if (options.isPropagateTraceparent()) {
                SentryId sentryId = iSpan.o().f10461H;
                f2.isSampled();
            }
            return new q(f2, 0, v6);
        }
        if (!h0.isEnabled()) {
            h0.getOptions().getLogger().r(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
        } else {
            try {
                IScope b6 = h0.f8564f.b(null);
                withPropagationContext = b6.withPropagationContext(new A.h(b6, 26, options));
            } catch (Throwable th) {
                h0.getOptions().getLogger().E(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th);
            }
            if (withPropagationContext != null) {
                return null;
            }
            BaggageHeader a6 = BaggageHeader.a(withPropagationContext.f8649e);
            SentryTraceHeader sentryTraceHeader = new SentryTraceHeader(withPropagationContext.f8645a, withPropagationContext.f8646b, withPropagationContext.f8648d);
            options.isPropagateTraceparent();
            return new q(sentryTraceHeader, 0, a6);
        }
        withPropagationContext = null;
        if (withPropagationContext != null) {
        }
    }
}
