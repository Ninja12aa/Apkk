package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableFromCallable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CallableC2906d0<T> extends Fc.k<T> implements Callable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Callable<? extends T> f29918a;

    public CallableC2906d0(Callable<? extends T> callable) {
        this.f29918a = callable;
    }

    @Override // java.util.concurrent.Callable
    public final T call() throws Exception {
        T tCall = this.f29918a.call();
        io.reactivex.internal.functions.a.b(tCall, "The callable returned a null value");
        return tCall;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        Lc.j jVar = new Lc.j(qVar);
        qVar.onSubscribe(jVar);
        if (jVar.get() == 4) {
            return;
        }
        try {
            T tCall = this.f29918a.call();
            io.reactivex.internal.functions.a.b(tCall, "Callable returned null");
            jVar.a(tCall);
        } catch (Throwable th) {
            Hc.b.a(th);
            if (jVar.get() == 4) {
                Vc.a.b(th);
            } else {
                qVar.onError(th);
            }
        }
    }
}
