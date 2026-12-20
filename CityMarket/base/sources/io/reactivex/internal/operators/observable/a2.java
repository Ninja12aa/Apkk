package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObserverResourceWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a2<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Gc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.q<? super T> f29872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<Gc.b> f29873b = new AtomicReference<>();

    public a2(Fc.q<? super T> qVar) {
        this.f29872a = qVar;
    }

    @Override // Gc.b
    public final void dispose() {
        DisposableHelper.dispose(this.f29873b);
        DisposableHelper.dispose(this);
    }

    @Override // Fc.q
    public final void onComplete() {
        dispose();
        this.f29872a.onComplete();
    }

    @Override // Fc.q
    public final void onError(Throwable th) {
        dispose();
        this.f29872a.onError(th);
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        this.f29872a.onNext(t10);
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        if (DisposableHelper.setOnce(this.f29873b, bVar)) {
            this.f29872a.onSubscribe(this);
        }
    }
}
