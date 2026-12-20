package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableCount.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2970z<T> extends AbstractC2896a<T, Long> {

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.z$a */
    /* JADX INFO: compiled from: ObservableCount.java */
    public static final class a implements Fc.q<Object>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Long> f30447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Gc.b f30448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f30449c;

        public a(Fc.q<? super Long> qVar) {
            this.f30447a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30448b.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            Long lValueOf = Long.valueOf(this.f30449c);
            Fc.q<? super Long> qVar = this.f30447a;
            qVar.onNext(lValueOf);
            qVar.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30447a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(Object obj) {
            this.f30449c++;
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30448b, bVar)) {
                this.f30448b = bVar;
                this.f30447a.onSubscribe(this);
            }
        }
    }

    public C2970z(Fc.o<T> oVar) {
        super(oVar);
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Long> qVar) {
        this.f29856a.subscribe(new a(qVar));
    }
}
