package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableDoOnLifecycle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class O<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.f<? super Gc.b> f29497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.a f29498c;

    public O(Fc.k<T> kVar, Ic.f<? super Gc.b> fVar, Ic.a aVar) {
        super(kVar);
        this.f29497b = fVar;
        this.f29498c = aVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new Lc.k(qVar, this.f29497b, this.f29498c));
    }
}
