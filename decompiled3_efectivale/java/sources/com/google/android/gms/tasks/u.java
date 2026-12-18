package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class u implements zzq {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f8990a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f8991b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private OnSuccessListener f8992c;

    public u(Executor executor, OnSuccessListener onSuccessListener) {
        this.f8990a = executor;
        this.f8992c = onSuccessListener;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void a(c cVar) {
        if (cVar.n()) {
            synchronized (this.f8991b) {
                try {
                    if (this.f8992c == null) {
                        return;
                    }
                    this.f8990a.execute(new t(this, cVar));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
