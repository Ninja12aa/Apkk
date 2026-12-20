package io.reactivex.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSerialized.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2946q1<T> extends AbstractC2896a<T, T> {
    public C2946q1(Fc.k<T> kVar) {
        super(kVar);
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new io.reactivex.observers.d(qVar));
    }
}
