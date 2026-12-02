package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J0 extends io.sentry.hints.c implements io.sentry.hints.b, io.sentry.hints.g {

    /* renamed from: Q, reason: collision with root package name */
    public final long f8937Q;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f8938X;

    public J0(long j, ILogger iLogger, long j6, boolean z3) {
        super(j, iLogger);
        this.f8937Q = j6;
        this.f8938X = z3;
    }

    @Override // io.sentry.hints.c
    public final boolean e(SentryId sentryId) {
        return true;
    }

    @Override // io.sentry.hints.b
    public final boolean shouldEnrich() {
        return this.f8938X;
    }

    @Override // io.sentry.hints.c
    public final void f(SentryId sentryId) {
    }
}
