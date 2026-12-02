package io.sentry.android.core;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class X implements io.sentry.hints.d, io.sentry.hints.h, io.sentry.hints.k, io.sentry.hints.f {

    /* renamed from: Q, reason: collision with root package name */
    public final long f9029Q;

    /* renamed from: X, reason: collision with root package name */
    public final ILogger f9030X;

    /* renamed from: M, reason: collision with root package name */
    public CountDownLatch f9028M = new CountDownLatch(1);

    /* renamed from: H, reason: collision with root package name */
    public boolean f9026H = false;

    /* renamed from: L, reason: collision with root package name */
    public boolean f9027L = false;

    public X(long j, ILogger iLogger) {
        this.f9029Q = j;
        io.sentry.util.a.s("ILogger is required.", iLogger);
        this.f9030X = iLogger;
    }

    @Override // io.sentry.hints.h
    public final boolean a() {
        return this.f9026H;
    }

    @Override // io.sentry.hints.k
    public final void b(boolean z3) {
        this.f9027L = z3;
        this.f9028M.countDown();
    }

    @Override // io.sentry.hints.f
    public final boolean c() {
        try {
            return this.f9028M.await(this.f9029Q, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e5) {
            Thread.currentThread().interrupt();
            this.f9030X.E(SentryLevel.ERROR, "Exception while awaiting on lock.", e5);
            return false;
        }
    }

    @Override // io.sentry.hints.k
    public final boolean d() {
        return this.f9027L;
    }

    @Override // io.sentry.hints.h
    public final void e(boolean z3) {
        this.f9026H = z3;
    }
}
