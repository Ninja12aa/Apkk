package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableError.java */
/* JADX INFO: loaded from: classes3.dex */
public final class U<T> extends Fc.k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Callable<? extends Throwable> f29646a;

    public U(Callable<? extends Throwable> callable) {
        this.f29646a = callable;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        try {
            Throwable thCall = this.f29646a.call();
            io.reactivex.internal.functions.a.b(thCall, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
            th = thCall;
        } catch (Throwable th) {
            th = th;
            Hc.b.a(th);
        }
        EmptyDisposable.error(th, qVar);
    }
}
