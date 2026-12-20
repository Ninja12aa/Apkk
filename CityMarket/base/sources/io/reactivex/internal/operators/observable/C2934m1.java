package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableScan.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2934m1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.c<T, T, T> f30162b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.m1$a */
    /* JADX INFO: compiled from: ObservableScan.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.c<T, T, T> f30164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f30165c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public T f30166d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f30167e;

        public a(Fc.q<? super T> qVar, Ic.c<T, T, T> cVar) {
            this.f30163a = qVar;
            this.f30164b = cVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30165c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f30167e) {
                return;
            }
            this.f30167e = true;
            this.f30163a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f30167e) {
                Vc.a.b(th);
            } else {
                this.f30167e = true;
                this.f30163a.onError(th);
            }
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Object] */
        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30167e) {
                return;
            }
            T t11 = this.f30166d;
            Fc.q<? super T> qVar = this.f30163a;
            if (t11 == null) {
                this.f30166d = t10;
                qVar.onNext(t10);
                return;
            }
            try {
                T tApply = this.f30164b.apply(t11, t10);
                io.reactivex.internal.functions.a.b(tApply, "The value returned by the accumulator is null");
                this.f30166d = tApply;
                qVar.onNext(tApply);
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f30165c.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30165c, bVar)) {
                this.f30165c = bVar;
                this.f30163a.onSubscribe(this);
            }
        }
    }

    public C2934m1(Fc.o<T> oVar, Ic.c<T, T, T> cVar) {
        super(oVar);
        this.f30162b = cVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f30162b));
    }
}
