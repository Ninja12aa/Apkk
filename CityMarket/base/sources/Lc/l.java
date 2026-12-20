package Lc;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ForEachWhileObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Gc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic.o<? super T> f4609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.f<? super Throwable> f4610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.a f4611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4612d;

    public l(Ic.o<? super T> oVar, Ic.f<? super Throwable> fVar, Ic.a aVar) {
        this.f4609a = oVar;
        this.f4610b = fVar;
        this.f4611c = aVar;
    }

    @Override // Gc.b
    public final void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // Fc.q
    public final void onComplete() {
        if (this.f4612d) {
            return;
        }
        this.f4612d = true;
        try {
            this.f4611c.run();
        } catch (Throwable th) {
            Hc.b.a(th);
            Vc.a.b(th);
        }
    }

    @Override // Fc.q
    public final void onError(Throwable th) {
        if (this.f4612d) {
            Vc.a.b(th);
            return;
        }
        this.f4612d = true;
        try {
            this.f4610b.accept(th);
        } catch (Throwable th2) {
            Hc.b.a(th2);
            Vc.a.b(new Hc.a(th, th2));
        }
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        if (this.f4612d) {
            return;
        }
        try {
            if (this.f4609a.test(t10)) {
                return;
            }
            DisposableHelper.dispose(this);
            onComplete();
        } catch (Throwable th) {
            Hc.b.a(th);
            DisposableHelper.dispose(this);
            onError(th);
        }
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }
}
