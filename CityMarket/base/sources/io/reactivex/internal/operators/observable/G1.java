package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableTakeUntilPredicate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class G1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.o<? super T> f29361b;

    /* JADX INFO: compiled from: ObservableTakeUntilPredicate.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.o<? super T> f29363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29364c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29365d;

        public a(Fc.q<? super T> qVar, Ic.o<? super T> oVar) {
            this.f29362a = qVar;
            this.f29363b = oVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29364c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29365d) {
                return;
            }
            this.f29365d = true;
            this.f29362a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29365d) {
                Vc.a.b(th);
            } else {
                this.f29365d = true;
                this.f29362a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29365d) {
                return;
            }
            Fc.q<? super T> qVar = this.f29362a;
            qVar.onNext(t10);
            try {
                if (this.f29363b.test(t10)) {
                    this.f29365d = true;
                    this.f29364c.dispose();
                    qVar.onComplete();
                }
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f29364c.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29364c, bVar)) {
                this.f29364c = bVar;
                this.f29362a.onSubscribe(this);
            }
        }
    }

    public G1(Fc.o<T> oVar, Ic.o<? super T> oVar2) {
        super(oVar);
        this.f29361b = oVar2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29361b));
    }
}
