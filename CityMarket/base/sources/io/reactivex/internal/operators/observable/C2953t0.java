package io.reactivex.internal.operators.observable;

import io.reactivex.internal.functions.Functions;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2953t0<T, U> implements Ic.n<T, Fc.o<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Fc.o<U>> f30338a;

    public C2953t0(Ic.n<? super T, ? extends Fc.o<U>> nVar) {
        this.f30338a = nVar;
    }

    @Override // Ic.n
    public final Object apply(Object obj) {
        Fc.o<U> oVarApply = this.f30338a.apply(obj);
        io.reactivex.internal.functions.a.b(oVarApply, "The itemDelay returned a null ObservableSource");
        B1 b10 = new B1(oVarApply, 1L);
        Functions.n nVar = Functions.f29184a;
        return b10.map(new Functions.o(obj)).defaultIfEmpty(obj);
    }
}
