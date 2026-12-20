package io.reactivex.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableFromUnsafeSource.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2918h0<T> extends Fc.k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f30017a;

    public C2918h0(Fc.o<T> oVar) {
        this.f30017a = oVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f30017a.subscribe(qVar);
    }
}
