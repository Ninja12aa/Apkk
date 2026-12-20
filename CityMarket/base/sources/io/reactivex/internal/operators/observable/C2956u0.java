package io.reactivex.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2956u0<T> implements Ic.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.q<T> f30372a;

    public C2956u0(Fc.q<T> qVar) {
        this.f30372a = qVar;
    }

    @Override // Ic.a
    public final void run() {
        this.f30372a.onComplete();
    }
}
