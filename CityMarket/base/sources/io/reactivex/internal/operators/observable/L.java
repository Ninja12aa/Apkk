package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableDoAfterNext.java */
/* JADX INFO: loaded from: classes3.dex */
public final class L<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.f<? super T> f29430b;

    /* JADX INFO: compiled from: ObservableDoAfterNext.java */
    public static final class a<T> extends Lc.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Ic.f<? super T> f29431f;

        public a(Fc.q<? super T> qVar, Ic.f<? super T> fVar) {
            super(qVar);
            this.f29431f = fVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onNext(T t10) {
            this.f4586a.onNext((Object) t10);
            if (this.f4590e == 0) {
                try {
                    this.f29431f.accept(t10);
                } catch (Throwable th) {
                    a(th);
                }
            }
        }

        @Override // Kc.f
        public final T poll() {
            T tPoll = this.f4588c.poll();
            if (tPoll != null) {
                this.f29431f.accept(tPoll);
            }
            return tPoll;
        }
    }

    public L(Fc.o<T> oVar, Ic.f<? super T> fVar) {
        super(oVar);
        this.f29430b = fVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29430b));
    }
}
