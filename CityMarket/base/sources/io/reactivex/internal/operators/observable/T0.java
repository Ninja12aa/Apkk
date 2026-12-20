package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableOnErrorReturn.java */
/* JADX INFO: loaded from: classes3.dex */
public final class T0<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super Throwable, ? extends T> f29625b;

    /* JADX INFO: compiled from: ObservableOnErrorReturn.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super Throwable, ? extends T> f29627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29628c;

        public a(Fc.q<? super T> qVar, Ic.n<? super Throwable, ? extends T> nVar) {
            this.f29626a = qVar;
            this.f29627b = nVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29628c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29626a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Fc.q<? super T> qVar = this.f29626a;
            try {
                T tApply = this.f29627b.apply(th);
                if (tApply != null) {
                    qVar.onNext(tApply);
                    qVar.onComplete();
                } else {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th);
                    qVar.onError(nullPointerException);
                }
            } catch (Throwable th2) {
                Hc.b.a(th2);
                qVar.onError(new Hc.a(th, th2));
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29626a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29628c, bVar)) {
                this.f29628c = bVar;
                this.f29626a.onSubscribe(this);
            }
        }
    }

    public T0(Fc.o<T> oVar, Ic.n<? super Throwable, ? extends T> nVar) {
        super(oVar);
        this.f29625b = nVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29625b));
    }
}
