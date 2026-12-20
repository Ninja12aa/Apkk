package io.reactivex.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2945q0<T, U> implements Ic.n<T, Fc.o<U>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Iterable<? extends U>> f30288a;

    public C2945q0(Ic.n<? super T, ? extends Iterable<? extends U>> nVar) {
        this.f30288a = nVar;
    }

    @Override // Ic.n
    public final Object apply(Object obj) {
        Iterable<? extends U> iterableApply = this.f30288a.apply(obj);
        io.reactivex.internal.functions.a.b(iterableApply, "The mapper returned a null Iterable");
        return new C2912f0(iterableApply);
    }
}
