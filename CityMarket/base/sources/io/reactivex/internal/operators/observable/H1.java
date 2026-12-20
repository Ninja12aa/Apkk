package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableTakeWhile.java */
/* JADX INFO: loaded from: classes3.dex */
public final class H1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.o<? super T> f29373b;

    /* JADX INFO: compiled from: ObservableTakeWhile.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.o<? super T> f29375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29377d;

        public a(Fc.q<? super T> qVar, Ic.o<? super T> oVar) {
            this.f29374a = qVar;
            this.f29375b = oVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29376c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29377d) {
                return;
            }
            this.f29377d = true;
            this.f29374a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29377d) {
                Vc.a.b(th);
            } else {
                this.f29377d = true;
                this.f29374a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29377d) {
                return;
            }
            try {
                boolean zTest = this.f29375b.test(t10);
                Fc.q<? super T> qVar = this.f29374a;
                if (zTest) {
                    qVar.onNext(t10);
                    return;
                }
                this.f29377d = true;
                this.f29376c.dispose();
                qVar.onComplete();
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f29376c.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29376c, bVar)) {
                this.f29376c = bVar;
                this.f29374a.onSubscribe(this);
            }
        }
    }

    public H1(Fc.o<T> oVar, Ic.o<? super T> oVar2) {
        super(oVar);
        this.f29373b = oVar2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29373b));
    }
}
