package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableJust.java */
/* JADX INFO: loaded from: classes3.dex */
public final class G0<T> extends Fc.k<T> implements Kc.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f29360a;

    public G0(T t10) {
        this.f29360a = t10;
    }

    @Override // java.util.concurrent.Callable
    public final T call() {
        return this.f29360a;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        C2931l1.a aVar = new C2931l1.a(qVar, this.f29360a);
        qVar.onSubscribe(aVar);
        aVar.run();
    }
}
