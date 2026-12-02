package io.sentry;

import io.sentry.protocol.SentryTransaction;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p1 implements EventProcessor {

    /* renamed from: H, reason: collision with root package name */
    public final String f9992H;

    /* renamed from: L, reason: collision with root package name */
    public final String f9993L;

    public p1() {
        String property = System.getProperty("java.version");
        String property2 = System.getProperty("java.vendor");
        this.f9992H = property;
        this.f9993L = property2;
    }

    @Override // io.sentry.EventProcessor
    public final SentryTransaction b(SentryTransaction sentryTransaction, Hint hint) {
        d(sentryTransaction);
        return sentryTransaction;
    }

    @Override // io.sentry.EventProcessor
    public final SentryEvent c(SentryEvent sentryEvent, Hint hint) {
        d(sentryEvent);
        return sentryEvent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [io.sentry.protocol.o, java.lang.Object] */
    public final void d(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.getContexts().i() == null) {
            sentryBaseEvent.getContexts().v(new Object());
        }
        io.sentry.protocol.o i6 = sentryBaseEvent.getContexts().i();
        if (i6 != null && i6.f10157H == null && i6.f10158L == null) {
            i6.f10157H = this.f9993L;
            i6.f10158L = this.f9992H;
        }
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 2000L;
    }
}
