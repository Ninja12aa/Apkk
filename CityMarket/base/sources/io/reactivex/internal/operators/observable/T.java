package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: ObservableEmpty.java */
/* JADX INFO: loaded from: classes3.dex */
public final class T extends Fc.k<Object> implements Kc.d<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f29624a = new T();

    private T() {
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return null;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Object> qVar) {
        EmptyDisposable.complete(qVar);
    }
}
