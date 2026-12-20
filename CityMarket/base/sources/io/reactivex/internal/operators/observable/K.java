package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableDistinctUntilChanged.java */
/* JADX INFO: loaded from: classes3.dex */
public final class K<T, K> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, K> f29407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.d<? super K, ? super K> f29408c;

    /* JADX INFO: compiled from: ObservableDistinctUntilChanged.java */
    public static final class a<T, K> extends Lc.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Ic.n<? super T, K> f29409f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Ic.d<? super K, ? super K> f29410g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public K f29411h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f29412i;

        public a(Fc.q<? super T> qVar, Ic.n<? super T, K> nVar, Ic.d<? super K, ? super K> dVar) {
            super(qVar);
            this.f29409f = nVar;
            this.f29410g = dVar;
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
                qVar.onNext((Object) t10);
                return;
            }
            try {
                K kApply = this.f29409f.apply(t10);
                if (this.f29412i) {
                    Ic.d<? super K, ? super K> dVar = this.f29410g;
                    K k10 = this.f29411h;
                    ((io.reactivex.internal.functions.a.C0351a) dVar).getClass();
                    boolean zA = io.reactivex.internal.functions.a.a(k10, kApply);
                    this.f29411h = kApply;
                    if (zA) {
                        return;
                    }
                } else {
                    this.f29412i = true;
                    this.f29411h = kApply;
                }
                qVar.onNext((Object) t10);
            } catch (Throwable th) {
                a(th);
            }
        }

        @Override // Kc.f
        public final T poll() {
            while (true) {
                T tPoll = this.f4588c.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.f29409f.apply(tPoll);
                if (!this.f29412i) {
                    this.f29412i = true;
                    this.f29411h = kApply;
                    return tPoll;
                }
                K k10 = this.f29411h;
                ((io.reactivex.internal.functions.a.C0351a) this.f29410g).getClass();
                if (!io.reactivex.internal.functions.a.a(k10, kApply)) {
                    this.f29411h = kApply;
                    return tPoll;
                }
                this.f29411h = kApply;
            }
        }
    }

    public K(Fc.o<T> oVar, Ic.n<? super T, K> nVar, Ic.d<? super K, ? super K> dVar) {
        super(oVar);
        this.f29407b = nVar;
        this.f29408c = dVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29407b, this.f29408c));
    }
}
