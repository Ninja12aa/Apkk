package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class o implements zzq {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f8975a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f8976b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private OnCanceledListener f8977c;

    public o(Executor executor, OnCanceledListener onCanceledListener) {
        this.f8975a = executor;
        this.f8977c = onCanceledListener;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void a(c cVar) {
        if (cVar.l()) {
            synchronized (this.f8976b) {
                try {
                    if (this.f8977c == null) {
                        return;
                    }
                    this.f8975a.execute(new n(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
