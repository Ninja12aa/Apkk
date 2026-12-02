package io.sentry;

import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1177s implements io.sentry.hints.d, io.sentry.hints.h, io.sentry.hints.k, io.sentry.hints.f {

    /* renamed from: H, reason: collision with root package name */
    public boolean f10307H = false;

    /* renamed from: L, reason: collision with root package name */
    public boolean f10308L = false;

    /* renamed from: M, reason: collision with root package name */
    public final CountDownLatch f10309M = new CountDownLatch(1);

    /* renamed from: Q, reason: collision with root package name */
    public final long f10310Q;

    /* renamed from: X, reason: collision with root package name */
    public final ILogger f10311X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f10312Y;

    /* renamed from: Z, reason: collision with root package name */
    public final Queue f10313Z;

    public C1177s(long j, ILogger iLogger, String str, z1 z1Var) {
        this.f10310Q = j;
        this.f10312Y = str;
        this.f10313Z = z1Var;
        this.f10311X = iLogger;
    }

    @Override // io.sentry.hints.h
    public final boolean a() {
        return this.f10307H;
    }

    @Override // io.sentry.hints.k
    public final void b(boolean z3) {
        this.f10308L = z3;
        this.f10309M.countDown();
    }

    @Override // io.sentry.hints.f
    public final boolean c() {
        try {
            return this.f10309M.await(this.f10310Q, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e5) {
            Thread.currentThread().interrupt();
            this.f10311X.E(SentryLevel.ERROR, "Exception while awaiting on lock.", e5);
            return false;
        }
    }

    @Override // io.sentry.hints.k
    public final boolean d() {
        return this.f10308L;
    }

    @Override // io.sentry.hints.h
    public final void e(boolean z3) {
        this.f10307H = z3;
    }
}
