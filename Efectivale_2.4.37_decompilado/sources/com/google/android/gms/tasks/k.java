package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class k implements zzq {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f8966a;

    /* renamed from: b, reason: collision with root package name */
    private final Continuation f8967b;

    /* renamed from: c, reason: collision with root package name */
    private final a0 f8968c;

    public k(Executor executor, Continuation continuation, a0 a0Var) {
        this.f8966a = executor;
        this.f8967b = continuation;
        this.f8968c = a0Var;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void a(c cVar) {
        this.f8966a.execute(new j(this, cVar));
    }
}
