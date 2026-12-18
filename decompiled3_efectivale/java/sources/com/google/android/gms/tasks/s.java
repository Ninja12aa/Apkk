package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class s implements zzq {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f8985a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f8986b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private OnFailureListener f8987c;

    public s(Executor executor, OnFailureListener onFailureListener) {
        this.f8985a = executor;
        this.f8987c = onFailureListener;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void a(c cVar) {
        if (!cVar.n() && !cVar.l()) {
            synchronized (this.f8986b) {
                try {
                    if (this.f8987c == null) {
                        return;
                    }
                    this.f8985a.execute(new r(this, cVar));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
