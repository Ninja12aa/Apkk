package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class w implements OnSuccessListener, OnFailureListener, OnCanceledListener, zzq {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f8995a;

    /* renamed from: b, reason: collision with root package name */
    private final SuccessContinuation f8996b;

    /* renamed from: c, reason: collision with root package name */
    private final a0 f8997c;

    public w(Executor executor, SuccessContinuation successContinuation, a0 a0Var) {
        this.f8995a = executor;
        this.f8996b = successContinuation;
        this.f8997c = a0Var;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void a(c cVar) {
        this.f8995a.execute(new v(this, cVar));
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void b() {
        this.f8997c.s();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void c(Exception exc) {
        this.f8997c.q(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        this.f8997c.r(obj);
    }
}
