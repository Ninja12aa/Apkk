package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableReduceWithSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2898a1<T, R> extends Fc.s<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Callable<R> f29870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.c<R, ? super T, R> f29871c;

    public C2898a1(Fc.o<T> oVar, Callable<R> callable, Ic.c<R, ? super T, R> cVar) {
        this.f29869a = oVar;
        this.f29870b = callable;
        this.f29871c = cVar;
    }

    @Override // Fc.s
    public final void c(Fc.t<? super R> tVar) {
        try {
            R rCall = this.f29870b.call();
            io.reactivex.internal.functions.a.b(rCall, "The seedSupplier returned a null value");
            this.f29869a.subscribe(new Z0.a(tVar, this.f29871c, rCall));
        } catch (Throwable th) {
            Hc.b.a(th);
            EmptyDisposable.error(th, tVar);
        }
    }
}
