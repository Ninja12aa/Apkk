package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C extends io.sentry.hints.c implements io.sentry.hints.b, io.sentry.hints.a {

    /* renamed from: Q, reason: collision with root package name */
    public final long f8868Q;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f8869X;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f8870Y;

    public C(long j, ILogger iLogger, long j6, boolean z3, boolean z4) {
        super(j, iLogger);
        this.f8868Q = j6;
        this.f8869X = z3;
        this.f8870Y = z4;
    }

    @Override // io.sentry.hints.a
    public final Long a() {
        return Long.valueOf(this.f8868Q);
    }

    @Override // io.sentry.hints.a
    public final boolean b() {
        return false;
    }

    @Override // io.sentry.hints.a
    public final String d() {
        if (this.f8870Y) {
            return "anr_background";
        }
        return "anr_foreground";
    }

    @Override // io.sentry.hints.c
    public final boolean e(SentryId sentryId) {
        return true;
    }

    @Override // io.sentry.hints.b
    public final boolean shouldEnrich() {
        return this.f8869X;
    }

    @Override // io.sentry.hints.c
    public final void f(SentryId sentryId) {
    }
}
