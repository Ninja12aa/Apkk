package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSkipUntil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2963w1<T, U> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<U> f30416b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.w1$a */
    /* JADX INFO: compiled from: ObservableSkipUntil.java */
    public final class a implements Fc.q<U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Jc.a f30417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b<T> f30418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.reactivex.observers.d<T> f30419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Gc.b f30420d;

        public a(C2963w1 c2963w1, Jc.a aVar, b<T> bVar, io.reactivex.observers.d<T> dVar) {
            this.f30417a = aVar;
            this.f30418b = bVar;
            this.f30419c = dVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30418b.f30424d = true;
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30417a.dispose();
            this.f30419c.onError(th);
        }

        @Override // Fc.q
        public final void onNext(U u10) {
            this.f30420d.dispose();
            this.f30418b.f30424d = true;
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30420d, bVar)) {
                this.f30420d = bVar;
                this.f30417a.a(1, bVar);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.w1$b */
    /* JADX INFO: compiled from: ObservableSkipUntil.java */
    public static final class b<T> implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Jc.a f30422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f30423c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f30424d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f30425e;

        public b(Fc.q<? super T> qVar, Jc.a aVar) {
            this.f30421a = qVar;
            this.f30422b = aVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30422b.dispose();
            this.f30421a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30422b.dispose();
            this.f30421a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30425e) {
                this.f30421a.onNext(t10);
            } else if (this.f30424d) {
                this.f30425e = true;
                this.f30421a.onNext(t10);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30423c, bVar)) {
                this.f30423c = bVar;
                this.f30422b.a(0, bVar);
            }
        }
    }

    public C2963w1(Fc.o<T> oVar, Fc.o<U> oVar2) {
        super(oVar);
        this.f30416b = oVar2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        io.reactivex.observers.d dVar = new io.reactivex.observers.d(qVar);
        Jc.a aVar = new Jc.a(2);
        dVar.onSubscribe(aVar);
        b bVar = new b(dVar, aVar);
        this.f30416b.subscribe(new a(this, aVar, bVar, dVar));
        this.f29856a.subscribe(bVar);
    }
}
