package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractC2403b;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Mf implements Runnable, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vf f17575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f17576b = C1969yd.a(Thread.currentThread());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17579e;

    public Mf(Vf vf, boolean z10) {
        this.f17579e = false;
        this.f17575a = vf;
        this.f17579e = z10;
    }

    public final void a(AbstractC2403b abstractC2403b) {
        if (this.f17577c) {
            throw new IllegalStateException("Span was already closed. Did you attach it to a future after calling Tracer.endSpan()?");
        }
        if (this.f17578d) {
            throw new IllegalStateException("Signal is already attached to future");
        }
        this.f17578d = true;
        abstractC2403b.c(this, com.google.common.util.concurrent.C.a());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        Vf vf = this.f17575a;
        try {
            this.f17575a = null;
            boolean z10 = this.f17578d;
            if (!z10) {
                if (this.f17577c) {
                    throw new IllegalStateException("Span was already closed!");
                }
                this.f17577c = true;
                if (this.f17576b && !z10) {
                    C1969yd.a(Thread.currentThread());
                }
            }
            if (vf != null) {
                vf.close();
            }
            if (this.f17579e) {
                Cf.a(Cf.b(), Kf.f17535g);
            }
        } catch (Throwable th) {
            if (vf != null) {
                try {
                    vf.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        if (this.f17577c || !(z10 = this.f17578d)) {
            C1969yd.b().post(new Runnable() { // from class: com.google.android.gms.internal.measurement.Lf
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    throw new IllegalStateException("Span was closed by an invalid call to SpanEndSignal.run()");
                }
            });
            return;
        }
        this.f17577c = true;
        if (!this.f17576b || z10) {
            return;
        }
        C1969yd.a(Thread.currentThread());
    }
}
