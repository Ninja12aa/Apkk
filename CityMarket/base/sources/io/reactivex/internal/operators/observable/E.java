package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableDefer.java */
/* JADX INFO: loaded from: classes3.dex */
public final class E<T> extends Fc.k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Callable<? extends Fc.o<? extends T>> f29289a;

    public E(Callable<? extends Fc.o<? extends T>> callable) {
        this.f29289a = callable;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        try {
            Fc.o<? extends T> oVarCall = this.f29289a.call();
            io.reactivex.internal.functions.a.b(oVarCall, "null ObservableSource supplied");
            oVarCall.subscribe(qVar);
        } catch (Throwable th) {
            Hc.b.a(th);
            EmptyDisposable.error(th, qVar);
        }
    }
}
