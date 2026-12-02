package io.sentry.exception;

import io.sentry.protocol.k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends RuntimeException {

    /* renamed from: H, reason: collision with root package name */
    public final k f9880H;

    /* renamed from: L, reason: collision with root package name */
    public final Throwable f9881L;

    /* renamed from: M, reason: collision with root package name */
    public final Thread f9882M;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f9883Q;

    public a(k kVar, Throwable th, Thread thread, boolean z3) {
        this.f9880H = kVar;
        io.sentry.util.a.s("Throwable is required.", th);
        this.f9881L = th;
        this.f9882M = thread;
        this.f9883Q = z3;
    }
}
