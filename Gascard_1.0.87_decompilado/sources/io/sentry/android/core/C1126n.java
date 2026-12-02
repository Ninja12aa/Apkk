package io.sentry.android.core;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1126n extends l3.q implements G {
    @Override // l3.q, io.sentry.logger.a
    public final void close(boolean z3) {
        J.f8932X.o(this);
        super.close(z3);
    }

    @Override // io.sentry.android.core.G
    public final void o() {
        SentryOptions sentryOptions = (SentryOptions) this.f11524H;
        try {
            sentryOptions.getExecutorService().submit(new RunnableC1125m(this, 0));
        } catch (Throwable th) {
            sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Failed to submit log flush in onBackground()", new Object[0]);
        }
    }

    @Override // io.sentry.android.core.G
    public final void b() {
    }
}
