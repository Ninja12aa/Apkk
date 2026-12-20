package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableRange.java */
/* JADX INFO: loaded from: classes3.dex */
public final class W0 extends Fc.k<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29753b;

    /* JADX INFO: compiled from: ObservableRange.java */
    public static final class a extends Lc.b<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Integer> f29754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f29756c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29757d;

        public a(Fc.q<? super Integer> qVar, long j10, long j11) {
            this.f29754a = qVar;
            this.f29756c = j10;
            this.f29755b = j11;
        }

        @Override // Kc.f
        public final void clear() {
            this.f29756c = this.f29755b;
            lazySet(1);
        }

        @Override // Gc.b
        public final void dispose() {
            set(1);
        }

        @Override // Kc.f
        public final boolean isEmpty() {
            return this.f29756c == this.f29755b;
        }

        @Override // Kc.f
        public final Object poll() {
            long j10 = this.f29756c;
            if (j10 != this.f29755b) {
                this.f29756c = 1 + j10;
                return Integer.valueOf((int) j10);
            }
            lazySet(1);
            return null;
        }

        @Override // Kc.c
        public final int requestFusion(int i10) {
            this.f29757d = true;
            return 1;
        }
    }

    public W0(int i10, int i11) {
        this.f29752a = i10;
        this.f29753b = ((long) i10) + ((long) i11);
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Integer> qVar) {
        Fc.q<? super Integer> qVar2;
        a aVar = new a(qVar, this.f29752a, this.f29753b);
        qVar.onSubscribe(aVar);
        if (aVar.f29757d) {
            return;
        }
        long j10 = aVar.f29756c;
        while (true) {
            long j11 = aVar.f29755b;
            qVar2 = aVar.f29754a;
            if (j10 == j11 || aVar.get() != 0) {
                break;
            }
            qVar2.onNext(Integer.valueOf((int) j10));
            j10++;
        }
        if (aVar.get() == 0) {
            aVar.lazySet(1);
            qVar2.onComplete();
        }
    }
}
