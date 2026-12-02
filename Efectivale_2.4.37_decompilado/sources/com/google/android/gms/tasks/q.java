package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class q implements zzq {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f8980a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f8981b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private OnCompleteListener f8982c;

    public q(Executor executor, OnCompleteListener onCompleteListener) {
        this.f8980a = executor;
        this.f8982c = onCompleteListener;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void a(c cVar) {
        synchronized (this.f8981b) {
            try {
                if (this.f8982c == null) {
                    return;
                }
                this.f8980a.execute(new p(this, cVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
