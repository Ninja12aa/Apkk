package io.reactivex.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2971z0<T, S> implements Ic.c<S, Fc.d<T>, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic.b<S, Fc.d<T>> f30450a;

    public C2971z0(Ic.b<S, Fc.d<T>> bVar) {
        this.f30450a = bVar;
    }

    @Override // Ic.c
    public final Object apply(Object obj, Object obj2) {
        this.f30450a.a(obj, (Fc.d) obj2);
        return obj;
    }
}
