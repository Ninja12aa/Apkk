package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableMap.java */
/* JADX INFO: loaded from: classes3.dex */
public final class K0<T, U> extends AbstractC2896a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends U> f29413b;

    /* JADX INFO: compiled from: ObservableMap.java */
    public static final class a<T, U> extends Lc.a<T, U> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Ic.n<? super T, ? extends U> f29414f;

        public a(Fc.q<? super U> qVar, Ic.n<? super T, ? extends U> nVar) {
            super(qVar);
            this.f29414f = nVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f4589d) {
                return;
            }
            int i10 = this.f4590e;
            Fc.q<? super R> qVar = this.f4586a;
            if (i10 != 0) {
                qVar.onNext(null);
                return;
            }
            try {
                U uApply = this.f29414f.apply(t10);
                io.reactivex.internal.functions.a.b(uApply, "The mapper function returned a null value.");
                qVar.onNext((Object) uApply);
            } catch (Throwable th) {
                a(th);
            }
        }

        @Override // Kc.f
        public final U poll() {
            T tPoll = this.f4588c.poll();
            if (tPoll == null) {
                return null;
            }
            U uApply = this.f29414f.apply(tPoll);
            io.reactivex.internal.functions.a.b(uApply, "The mapper function returned a null value.");
            return uApply;
        }
    }

    public K0(Fc.o<T> oVar, Ic.n<? super T, ? extends U> nVar) {
        super(oVar);
        this.f29413b = nVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super U> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29413b));
    }
}
