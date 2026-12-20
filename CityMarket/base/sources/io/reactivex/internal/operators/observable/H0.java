package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableLastMaybe.java */
/* JADX INFO: loaded from: classes3.dex */
public final class H0<T> extends Fc.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29369a;

    /* JADX INFO: compiled from: ObservableLastMaybe.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.h<? super T> f29370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Gc.b f29371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f29372c;

        public a(Fc.h<? super T> hVar) {
            this.f29370a = hVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29371b.dispose();
            this.f29371b = DisposableHelper.DISPOSED;
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29371b = DisposableHelper.DISPOSED;
            T t10 = this.f29372c;
            Fc.h<? super T> hVar = this.f29370a;
            if (t10 == null) {
                hVar.onComplete();
            } else {
                this.f29372c = null;
                hVar.onSuccess(t10);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29371b = DisposableHelper.DISPOSED;
            this.f29372c = null;
            this.f29370a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29372c = t10;
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29371b, bVar)) {
                this.f29371b = bVar;
                this.f29370a.onSubscribe(this);
            }
        }
    }

    public H0(Fc.o<T> oVar) {
        this.f29369a = oVar;
    }

    @Override // Fc.g
    public final void c(Fc.h<? super T> hVar) {
        this.f29369a.subscribe(new a(hVar));
    }
}
