package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableFilter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class V<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.o<? super T> f29675b;

    /* JADX INFO: compiled from: ObservableFilter.java */
    public static final class a<T> extends Lc.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Ic.o<? super T> f29676f;

        public a(Fc.q<? super T> qVar, Ic.o<? super T> oVar) {
            super(qVar);
            this.f29676f = oVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onNext(T t10) {
            int i10 = this.f4590e;
            Fc.q<? super R> qVar = this.f4586a;
            if (i10 != 0) {
                qVar.onNext(null);
                return;
            }
            try {
                if (this.f29676f.test(t10)) {
                    qVar.onNext((Object) t10);
                }
            } catch (Throwable th) {
                a(th);
            }
        }

        @Override // Kc.f
        public final T poll() {
            T tPoll;
            do {
                tPoll = this.f4588c.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.f29676f.test(tPoll));
            return tPoll;
        }
    }

    public V(Fc.o<T> oVar, Ic.o<? super T> oVar2) {
        super(oVar);
        this.f29675b = oVar2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29675b));
    }
}
