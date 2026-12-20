package io.reactivex.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableFromArray.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2903c0<T> extends Fc.k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f29902a;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.c0$a */
    /* JADX INFO: compiled from: ObservableFromArray.java */
    public static final class a<T> extends Lc.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T[] f29904b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f29905c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29906d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f29907e;

        public a(Fc.q<? super T> qVar, T[] tArr) {
            this.f29903a = qVar;
            this.f29904b = tArr;
        }

        @Override // Kc.f
        public final void clear() {
            this.f29905c = this.f29904b.length;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29907e = true;
        }

        @Override // Kc.f
        public final boolean isEmpty() {
            return this.f29905c == this.f29904b.length;
        }

        @Override // Kc.f
        public final T poll() {
            int i10 = this.f29905c;
            T[] tArr = this.f29904b;
            if (i10 == tArr.length) {
                return null;
            }
            this.f29905c = i10 + 1;
            T t10 = tArr[i10];
            io.reactivex.internal.functions.a.b(t10, "The array element is null");
            return t10;
        }

        @Override // Kc.c
        public final int requestFusion(int i10) {
            this.f29906d = true;
            return 1;
        }
    }

    public C2903c0(T[] tArr) {
        this.f29902a = tArr;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        a aVar = new a(qVar, this.f29902a);
        qVar.onSubscribe(aVar);
        if (aVar.f29906d) {
            return;
        }
        T[] tArr = aVar.f29904b;
        int length = tArr.length;
        for (int i10 = 0; i10 < length && !aVar.f29907e; i10++) {
            T t10 = tArr[i10];
            if (t10 == null) {
                aVar.f29903a.onError(new NullPointerException(p183l7.i.h("The ", i10, "th element is null")));
                return;
            }
            aVar.f29903a.onNext(t10);
        }
        if (aVar.f29907e) {
            return;
        }
        aVar.f29903a.onComplete();
    }
}
