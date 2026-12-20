package io.reactivex.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableIgnoreElementsCompletable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2936n0<T> extends Fc.a implements Kc.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f30177a;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.n0$a */
    /* JADX INFO: compiled from: ObservableIgnoreElementsCompletable.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.b f30178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Gc.b f30179b;

        public a(Fc.b bVar) {
            this.f30178a = bVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30179b.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30178a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30178a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            this.f30179b = bVar;
            this.f30178a.onSubscribe(this);
        }
    }

    public C2936n0(Fc.o<T> oVar) {
        this.f30177a = oVar;
    }

    @Override // Kc.a
    public final Fc.k<T> b() {
        return new C2933m0(this.f30177a);
    }

    @Override // Fc.a
    public final void d(Fc.b bVar) {
        this.f30177a.subscribe(new a(bVar));
    }
}
