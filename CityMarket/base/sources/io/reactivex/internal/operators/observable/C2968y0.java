package io.reactivex.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2968y0<T, R> implements Ic.n<Fc.k<T>, Fc.o<R>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic.n<? super Fc.k<T>, ? extends Fc.o<R>> f30440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.r f30441b;

    public C2968y0(Ic.n<? super Fc.k<T>, ? extends Fc.o<R>> nVar, Fc.r rVar) {
        this.f30440a = nVar;
        this.f30441b = rVar;
    }

    @Override // Ic.n
    public final Object apply(Object obj) {
        Fc.o<R> oVarApply = this.f30440a.apply((Fc.k) obj);
        io.reactivex.internal.functions.a.b(oVarApply, "The selector returned a null ObservableSource");
        return Fc.k.wrap(oVarApply).observeOn(this.f30441b);
    }
}
