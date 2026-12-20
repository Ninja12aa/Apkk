package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSkip.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2954t1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f30339b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.t1$a */
    /* JADX INFO: compiled from: ObservableSkip.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f30341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f30342c;

        public a(Fc.q<? super T> qVar, long j10) {
            this.f30340a = qVar;
            this.f30341b = j10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30342c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30340a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30340a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            long j10 = this.f30341b;
            if (j10 != 0) {
                this.f30341b = j10 - 1;
            } else {
                this.f30340a.onNext(t10);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30342c, bVar)) {
                this.f30342c = bVar;
                this.f30340a.onSubscribe(this);
            }
        }
    }

    public C2954t1(Fc.o<T> oVar, long j10) {
        super(oVar);
        this.f30339b = j10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f30339b));
    }
}
