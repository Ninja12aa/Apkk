package io.reactivex.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2959v0<T> implements Ic.f<Throwable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.q<T> f30395a;

    public C2959v0(Fc.q<T> qVar) {
        this.f30395a = qVar;
    }

    @Override // Ic.f
    public final void accept(Throwable th) {
        this.f30395a.onError(th);
    }
}
