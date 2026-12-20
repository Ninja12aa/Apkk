package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: ObservableNever.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Q0 extends Fc.k<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q0 f29548a = new Q0();

    private Q0() {
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Object> qVar) {
        qVar.onSubscribe(EmptyDisposable.NEVER);
    }
}
