package Lc;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: LambdaObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class p<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Gc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic.f<? super T> f4621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.f<? super Throwable> f4622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.a f4623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ic.f<? super Gc.b> f4624d;

    public p(Ic.f<? super T> fVar, Ic.f<? super Throwable> fVar2, Ic.a aVar, Ic.f<? super Gc.b> fVar3) {
        this.f4621a = fVar;
        this.f4622b = fVar2;
        this.f4623c = aVar;
        this.f4624d = fVar3;
    }

    @Override // Gc.b
    public final void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // Fc.q
    public final void onComplete() {
        Gc.b bVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper) {
            return;
        }
        lazySet(disposableHelper);
        try {
            this.f4623c.run();
        } catch (Throwable th) {
            Hc.b.a(th);
            Vc.a.b(th);
        }
    }

    @Override // Fc.q
    public final void onError(Throwable th) {
        Gc.b bVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper) {
            return;
        }
        lazySet(disposableHelper);
        try {
            this.f4622b.accept(th);
        } catch (Throwable th2) {
            Hc.b.a(th2);
            Vc.a.b(new Hc.a(th, th2));
        }
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        if (get() == DisposableHelper.DISPOSED) {
            return;
        }
        try {
            this.f4621a.accept(t10);
        } catch (Throwable th) {
            Hc.b.a(th);
            get().dispose();
            onError(th);
        }
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            try {
                this.f4624d.accept(this);
            } catch (Throwable th) {
                Hc.b.a(th);
                bVar.dispose();
                onError(th);
            }
        }
    }
}
