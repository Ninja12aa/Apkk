package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservablePublishSelector.java */
/* JADX INFO: loaded from: classes3.dex */
public final class V0<T, R> extends AbstractC2896a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super Fc.k<T>, ? extends Fc.o<R>> f29677b;

    /* JADX INFO: compiled from: ObservablePublishSelector.java */
    public static final class a<T, R> implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Xc.a<T> f29678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29679b;

        public a(Xc.a<T> aVar, AtomicReference<Gc.b> atomicReference) {
            this.f29678a = aVar;
            this.f29679b = atomicReference;
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29678a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29678a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29678a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f29679b, bVar);
        }
    }

    /* JADX INFO: compiled from: ObservablePublishSelector.java */
    public static final class b<T, R> extends AtomicReference<Gc.b> implements Fc.q<R>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f29680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Gc.b f29681b;

        public b(Fc.q<? super R> qVar) {
            this.f29680a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29681b.dispose();
            DisposableHelper.dispose(this);
        }

        @Override // Fc.q
        public final void onComplete() {
            DisposableHelper.dispose(this);
            this.f29680a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            DisposableHelper.dispose(this);
            this.f29680a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(R r10) {
            this.f29680a.onNext(r10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29681b, bVar)) {
                this.f29681b = bVar;
                this.f29680a.onSubscribe(this);
            }
        }
    }

    public V0(Fc.o<T> oVar, Ic.n<? super Fc.k<T>, ? extends Fc.o<R>> nVar) {
        super(oVar);
        this.f29677b = nVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        Xc.a aVar = new Xc.a();
        try {
            Fc.o<R> oVarApply = this.f29677b.apply(aVar);
            io.reactivex.internal.functions.a.b(oVarApply, "The selector returned a null ObservableSource");
            Fc.o<R> oVar = oVarApply;
            b bVar = new b(qVar);
            oVar.subscribe(bVar);
            this.f29856a.subscribe(new a(aVar, bVar));
        } catch (Throwable th) {
            Hc.b.a(th);
            EmptyDisposable.error(th, qVar);
        }
    }
}
