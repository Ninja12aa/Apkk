package io.reactivex.internal.operators.observable;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableFromFuture.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2909e0<T> extends Fc.k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Future<? extends T> f29932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f29934c;

    public C2909e0(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        this.f29932a = future;
        this.f29933b = j10;
        this.f29934c = timeUnit;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        Lc.j jVar = new Lc.j(qVar);
        qVar.onSubscribe(jVar);
        if (jVar.get() == 4) {
            return;
        }
        try {
            TimeUnit timeUnit = this.f29934c;
            Future<? extends T> future = this.f29932a;
            T t10 = timeUnit != null ? future.get(this.f29933b, timeUnit) : future.get();
            io.reactivex.internal.functions.a.b(t10, "Future returned null");
            jVar.a(t10);
        } catch (Throwable th) {
            Hc.b.a(th);
            if (jVar.get() == 4) {
                return;
            }
            qVar.onError(th);
        }
    }
}
