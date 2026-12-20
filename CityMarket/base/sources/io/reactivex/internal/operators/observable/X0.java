package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableRangeLong.java */
/* JADX INFO: loaded from: classes3.dex */
public final class X0 extends Fc.k<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29776b;

    /* JADX INFO: compiled from: ObservableRangeLong.java */
    public static final class a extends Lc.b<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Long> f29777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f29779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29780d;

        public a(Fc.q<? super Long> qVar, long j10, long j11) {
            this.f29777a = qVar;
            this.f29779c = j10;
            this.f29778b = j11;
        }

        @Override // Kc.f
        public final void clear() {
            this.f29779c = this.f29778b;
            lazySet(1);
        }

        @Override // Gc.b
        public final void dispose() {
            set(1);
        }

        @Override // Kc.f
        public final boolean isEmpty() {
            return this.f29779c == this.f29778b;
        }

        @Override // Kc.f
        public final Object poll() {
            long j10 = this.f29779c;
            if (j10 != this.f29778b) {
                this.f29779c = 1 + j10;
                return Long.valueOf(j10);
            }
            lazySet(1);
            return null;
        }

        @Override // Kc.c
        public final int requestFusion(int i10) {
            this.f29780d = true;
            return 1;
        }
    }

    public X0(long j10, long j11) {
        this.f29775a = j10;
        this.f29776b = j11;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Long> qVar) {
        Fc.q<? super Long> qVar2;
        long j10 = this.f29775a;
        a aVar = new a(qVar, j10, j10 + this.f29776b);
        qVar.onSubscribe(aVar);
        if (aVar.f29780d) {
            return;
        }
        long j11 = aVar.f29779c;
        while (true) {
            long j12 = aVar.f29778b;
            qVar2 = aVar.f29777a;
            if (j11 == j12 || aVar.get() != 0) {
                break;
            }
            qVar2.onNext(Long.valueOf(j11));
            j11++;
        }
        if (aVar.get() == 0) {
            aVar.lazySet(1);
            qVar2.onComplete();
        }
    }
}
