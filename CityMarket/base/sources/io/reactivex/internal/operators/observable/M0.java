package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableMaterialize.java */
/* JADX INFO: loaded from: classes3.dex */
public final class M0<T> extends AbstractC2896a<T, Fc.j<T>> {

    /* JADX INFO: compiled from: ObservableMaterialize.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Fc.j<T>> f29468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Gc.b f29469b;

        public a(Fc.q<? super Fc.j<T>> qVar) {
            this.f29468a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29469b.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            Fc.j<Object> jVar = Fc.j.f2292b;
            Fc.q<? super Fc.j<T>> qVar = this.f29468a;
            qVar.onNext(jVar);
            qVar.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Fc.j jVarA = Fc.j.a(th);
            Fc.q<? super Fc.j<T>> qVar = this.f29468a;
            qVar.onNext(jVarA);
            qVar.onComplete();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29468a.onNext(Fc.j.b(t10));
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29469b, bVar)) {
                this.f29469b = bVar;
                this.f29468a.onSubscribe(this);
            }
        }
    }

    public M0(Fc.o<T> oVar) {
        super(oVar);
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Fc.j<T>> qVar) {
        this.f29856a.subscribe(new a(qVar));
    }
}
