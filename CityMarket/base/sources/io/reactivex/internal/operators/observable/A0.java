package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class A0<T, S> implements Ic.c<S, Fc.d<T>, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic.f<Fc.d<T>> f29217a;

    public A0(Ic.f<Fc.d<T>> fVar) {
        this.f29217a = fVar;
    }

    @Override // Ic.c
    public final Object apply(Object obj, Object obj2) {
        this.f29217a.accept((Fc.d) obj2);
        return obj;
    }
}
