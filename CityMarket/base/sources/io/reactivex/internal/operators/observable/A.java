package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableCountSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class A<T> extends Fc.s<Long> implements Kc.a<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29213a;

    /* JADX INFO: compiled from: ObservableCountSingle.java */
    public static final class a implements Fc.q<Object>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.t<? super Long> f29214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Gc.b f29215b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f29216c;

        public a(Fc.t<? super Long> tVar) {
            this.f29214a = tVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29215b.dispose();
            this.f29215b = DisposableHelper.DISPOSED;
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29215b = DisposableHelper.DISPOSED;
            this.f29214a.onSuccess(Long.valueOf(this.f29216c));
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29215b = DisposableHelper.DISPOSED;
            this.f29214a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(Object obj) {
            this.f29216c++;
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29215b, bVar)) {
                this.f29215b = bVar;
                this.f29214a.onSubscribe(this);
            }
        }
    }

    public A(Fc.o<T> oVar) {
        this.f29213a = oVar;
    }

    @Override // Kc.a
    public final Fc.k<Long> b() {
        return new C2970z(this.f29213a);
    }

    @Override // Fc.s
    public final void c(Fc.t<? super Long> tVar) {
        this.f29213a.subscribe(new a(tVar));
    }
}
