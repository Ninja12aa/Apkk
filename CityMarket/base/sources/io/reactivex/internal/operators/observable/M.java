package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableDoFinally.java */
/* JADX INFO: loaded from: classes3.dex */
public final class M<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.a f29462b;

    /* JADX INFO: compiled from: ObservableDoFinally.java */
    public static final class a<T> extends Lc.b<T> implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.a f29464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Kc.b<T> f29466d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f29467e;

        public a(Fc.q<? super T> qVar, Ic.a aVar) {
            this.f29463a = qVar;
            this.f29464b = aVar;
        }

        public final void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f29464b.run();
                } catch (Throwable th) {
                    Hc.b.a(th);
                    Vc.a.b(th);
                }
            }
        }

        @Override // Kc.f
        public final void clear() {
            this.f29466d.clear();
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29465c.dispose();
            a();
        }

        @Override // Kc.f
        public final boolean isEmpty() {
            return this.f29466d.isEmpty();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29463a.onComplete();
            a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29463a.onError(th);
            a();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29463a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29465c, bVar)) {
                this.f29465c = bVar;
                if (bVar instanceof Kc.b) {
                    this.f29466d = (Kc.b) bVar;
                }
                this.f29463a.onSubscribe(this);
            }
        }

        @Override // Kc.f
        public final T poll() {
            T tPoll = this.f29466d.poll();
            if (tPoll == null && this.f29467e) {
                a();
            }
            return tPoll;
        }

        @Override // Kc.c
        public final int requestFusion(int i10) {
            Kc.b<T> bVar = this.f29466d;
            if (bVar == null || (i10 & 4) != 0) {
                return 0;
            }
            int iRequestFusion = bVar.requestFusion(i10);
            if (iRequestFusion != 0) {
                this.f29467e = iRequestFusion == 1;
            }
            return iRequestFusion;
        }
    }

    public M(Fc.o<T> oVar, Ic.a aVar) {
        super(oVar);
        this.f29462b = aVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29462b));
    }
}
