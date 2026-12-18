package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class m implements OnSuccessListener, OnFailureListener, OnCanceledListener, zzq {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f8971a;

    /* renamed from: b, reason: collision with root package name */
    private final Continuation f8972b;

    /* renamed from: c, reason: collision with root package name */
    private final a0 f8973c;

    public m(Executor executor, Continuation continuation, a0 a0Var) {
        this.f8971a = executor;
        this.f8972b = continuation;
        this.f8973c = a0Var;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void a(c cVar) {
        this.f8971a.execute(new l(this, cVar));
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void b() {
        this.f8973c.s();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void c(Exception exc) {
        this.f8973c.q(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        this.f8973c.r(obj);
    }
}
