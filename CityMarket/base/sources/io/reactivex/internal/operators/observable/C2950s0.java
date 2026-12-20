package io.reactivex.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2950s0<T, R, U> implements Ic.n<T, Fc.o<R>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic.c<? super T, ? super U, ? extends R> f30311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Fc.o<? extends U>> f30312b;

    public C2950s0(Ic.c<? super T, ? super U, ? extends R> cVar, Ic.n<? super T, ? extends Fc.o<? extends U>> nVar) {
        this.f30311a = cVar;
        this.f30312b = nVar;
    }

    @Override // Ic.n
    public final Object apply(Object obj) {
        Fc.o<? extends U> oVarApply = this.f30312b.apply(obj);
        io.reactivex.internal.functions.a.b(oVarApply, "The mapper returned a null ObservableSource");
        return new K0(oVarApply, new C2947r0(this.f30311a, obj));
    }
}
