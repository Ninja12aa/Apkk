package io.reactivex.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2962w0<T> implements Ic.f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.q<T> f30415a;

    public C2962w0(Fc.q<T> qVar) {
        this.f30415a = qVar;
    }

    @Override // Ic.f
    public final void accept(T t10) {
        this.f30415a.onNext(t10);
    }
}
