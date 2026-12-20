package Lc;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CallbackCompletableObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends AtomicReference<Gc.b> implements Fc.b, Gc.b, Ic.f<Throwable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic.f<? super Throwable> f4601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.a f4602b;

    public i(Ic.a aVar) {
        this.f4601a = this;
        this.f4602b = aVar;
    }

    public i(Ic.f<? super Throwable> fVar, Ic.a aVar) {
        this.f4601a = fVar;
        this.f4602b = aVar;
    }

    @Override // Ic.f
    public final void accept(Throwable th) {
        Vc.a.b(new Hc.d(th));
    }

    @Override // Gc.b
    public final void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // Fc.b, Fc.h
    public final void onComplete() {
        try {
            this.f4602b.run();
        } catch (Throwable th) {
            Hc.b.a(th);
            Vc.a.b(th);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // Fc.b, Fc.h
    public final void onError(Throwable th) {
        try {
            this.f4601a.accept(th);
        } catch (Throwable th2) {
            Hc.b.a(th2);
            Vc.a.b(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // Fc.b, Fc.h
    public final void onSubscribe(Gc.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }
}
