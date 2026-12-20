package Lc;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: DisposableLambdaObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k<T> implements Fc.q<T>, Gc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.q<? super T> f4605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.f<? super Gc.b> f4606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.a f4607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Gc.b f4608d;

    public k(Fc.q<? super T> qVar, Ic.f<? super Gc.b> fVar, Ic.a aVar) {
        this.f4605a = qVar;
        this.f4606b = fVar;
        this.f4607c = aVar;
    }

    @Override // Gc.b
    public final void dispose() {
        try {
            this.f4607c.run();
        } catch (Throwable th) {
            Hc.b.a(th);
            Vc.a.b(th);
        }
        this.f4608d.dispose();
    }

    @Override // Fc.q
    public final void onComplete() {
        if (this.f4608d != DisposableHelper.DISPOSED) {
            this.f4605a.onComplete();
        }
    }

    @Override // Fc.q
    public final void onError(Throwable th) {
        if (this.f4608d != DisposableHelper.DISPOSED) {
            this.f4605a.onError(th);
        } else {
            Vc.a.b(th);
        }
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        this.f4605a.onNext(t10);
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        Fc.q<? super T> qVar = this.f4605a;
        try {
            this.f4606b.accept(bVar);
            if (DisposableHelper.validate(this.f4608d, bVar)) {
                this.f4608d = bVar;
                qVar.onSubscribe(this);
            }
        } catch (Throwable th) {
            Hc.b.a(th);
            bVar.dispose();
            this.f4608d = DisposableHelper.DISPOSED;
            EmptyDisposable.error(th, qVar);
        }
    }
}
