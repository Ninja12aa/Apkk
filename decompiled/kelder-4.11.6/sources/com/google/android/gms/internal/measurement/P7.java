package com.google.android.gms.internal.measurement;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class P7 implements Runnable, Closeable {

    /* renamed from: S, reason: collision with root package name */
    public W7 f7077S;

    /* renamed from: T, reason: collision with root package name */
    public final boolean f7078T = AbstractC0926p5.e(Thread.currentThread());

    /* renamed from: U, reason: collision with root package name */
    public boolean f7079U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f7080V;

    /* renamed from: W, reason: collision with root package name */
    public final boolean f7081W;

    public P7(W7 w7, boolean z2) {
        this.f7081W = false;
        this.f7077S = w7;
        this.f7081W = z2;
    }

    public final void a(r3.r rVar) {
        if (this.f7079U) {
            throw new IllegalStateException("Span was already closed. Did you attach it to a future after calling Tracer.endSpan()?");
        }
        if (this.f7080V) {
            throw new IllegalStateException("Signal is already attached to future");
        }
        this.f7080V = true;
        rVar.addListener(this, r3.C.f11609S);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        W7 w7 = this.f7077S;
        try {
            this.f7077S = null;
            boolean z2 = this.f7080V;
            if (!z2) {
                if (this.f7079U) {
                    throw new IllegalStateException("Span was already closed!");
                }
                this.f7079U = true;
                if (this.f7078T && !z2) {
                    AbstractC0926p5.e(Thread.currentThread());
                }
            }
            if (w7 != null) {
                ((C7) w7).close();
            }
            if (this.f7081W) {
                I7.b(I7.c(), O7.f7060Y);
            }
        } catch (Throwable th) {
            if (w7 != null) {
                try {
                    ((C7) w7).close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        if (this.f7079U || !(z2 = this.f7080V)) {
            AbstractC0926p5.g().post(A6.f6741U);
            return;
        }
        this.f7079U = true;
        if (!this.f7078T || z2) {
            return;
        }
        AbstractC0926p5.e(Thread.currentThread());
    }
}
