package io.reactivex.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2947r0<U, R, T> implements Ic.n<U, R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic.c<? super T, ? super U, ? extends R> f30296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f30297b;

    public C2947r0(Ic.c<? super T, ? super U, ? extends R> cVar, T t10) {
        this.f30296a = cVar;
        this.f30297b = t10;
    }

    @Override // Ic.n
    public final R apply(U u10) {
        return this.f30296a.apply(this.f30297b, u10);
    }
}
