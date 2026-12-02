package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {
    public abstract c a(Executor executor, OnCanceledListener onCanceledListener);

    public abstract c b(OnCompleteListener onCompleteListener);

    public abstract c c(Executor executor, OnCompleteListener onCompleteListener);

    public abstract c d(Executor executor, OnFailureListener onFailureListener);

    public abstract c e(Executor executor, OnSuccessListener onSuccessListener);

    public abstract c f(Continuation continuation);

    public abstract c g(Executor executor, Continuation continuation);

    public abstract c h(Executor executor, Continuation continuation);

    public abstract Exception i();

    public abstract Object j();

    public abstract Object k(Class cls);

    public abstract boolean l();

    public abstract boolean m();

    public abstract boolean n();

    public abstract c o(SuccessContinuation successContinuation);

    public abstract c p(Executor executor, SuccessContinuation successContinuation);
}
