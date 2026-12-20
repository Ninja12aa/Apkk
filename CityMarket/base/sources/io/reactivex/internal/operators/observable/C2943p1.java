package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSequenceEqualSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2943p1<T> extends Fc.s<Boolean> implements Kc.a<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<? extends T> f30256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<? extends T> f30257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.d<? super T, ? super T> f30258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30259d;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.p1$a */
    /* JADX INFO: compiled from: ObservableSequenceEqualSingle.java */
    public static final class a<T> extends AtomicInteger implements Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.t<? super Boolean> f30260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.d<? super T, ? super T> f30261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Jc.a f30262c = new Jc.a(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Fc.o<? extends T> f30263d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Fc.o<? extends T> f30264e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final b<T>[] f30265f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f30266g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public T f30267h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public T f30268i;

        public a(Fc.t<? super Boolean> tVar, int i10, Fc.o<? extends T> oVar, Fc.o<? extends T> oVar2, Ic.d<? super T, ? super T> dVar) {
            this.f30260a = tVar;
            this.f30263d = oVar;
            this.f30264e = oVar2;
            this.f30261b = dVar;
            this.f30265f = new b[]{new b<>(this, 0, i10), new b<>(this, 1, i10)};
        }

        public final void a() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T>[] bVarArr = this.f30265f;
            b<T> bVar = bVarArr[0];
            Qc.c<T> cVar = bVar.f30270b;
            b<T> bVar2 = bVarArr[1];
            Qc.c<T> cVar2 = bVar2.f30270b;
            int iAddAndGet = 1;
            while (!this.f30266g) {
                boolean z10 = bVar.f30272d;
                if (z10 && (th2 = bVar.f30273e) != null) {
                    this.f30266g = true;
                    cVar.clear();
                    cVar2.clear();
                    this.f30260a.onError(th2);
                    return;
                }
                boolean z11 = bVar2.f30272d;
                if (z11 && (th = bVar2.f30273e) != null) {
                    this.f30266g = true;
                    cVar.clear();
                    cVar2.clear();
                    this.f30260a.onError(th);
                    return;
                }
                if (this.f30267h == null) {
                    this.f30267h = cVar.poll();
                }
                boolean z12 = this.f30267h == null;
                if (this.f30268i == null) {
                    this.f30268i = cVar2.poll();
                }
                T t10 = this.f30268i;
                boolean z13 = t10 == null;
                if (z10 && z11 && z12 && z13) {
                    this.f30260a.onSuccess(Boolean.TRUE);
                    return;
                }
                if (z10 && z11 && z12 != z13) {
                    this.f30266g = true;
                    cVar.clear();
                    cVar2.clear();
                    this.f30260a.onSuccess(Boolean.FALSE);
                    return;
                }
                if (!z12 && !z13) {
                    try {
                        Ic.d<? super T, ? super T> dVar = this.f30261b;
                        T t11 = this.f30267h;
                        ((io.reactivex.internal.functions.a.C0351a) dVar).getClass();
                        if (!io.reactivex.internal.functions.a.a(t11, t10)) {
                            this.f30266g = true;
                            cVar.clear();
                            cVar2.clear();
                            this.f30260a.onSuccess(Boolean.FALSE);
                            return;
                        }
                        this.f30267h = null;
                        this.f30268i = null;
                    } catch (Throwable th3) {
                        Hc.b.a(th3);
                        this.f30266g = true;
                        cVar.clear();
                        cVar2.clear();
                        this.f30260a.onError(th3);
                        return;
                    }
                }
                if (z12 || z13) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.clear();
            cVar2.clear();
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f30266g) {
                return;
            }
            this.f30266g = true;
            this.f30262c.dispose();
            if (getAndIncrement() == 0) {
                b<T>[] bVarArr = this.f30265f;
                bVarArr[0].f30270b.clear();
                bVarArr[1].f30270b.clear();
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.p1$b */
    /* JADX INFO: compiled from: ObservableSequenceEqualSingle.java */
    public static final class b<T> implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<T> f30269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Qc.c<T> f30270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30271c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f30272d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Throwable f30273e;

        public b(a<T> aVar, int i10, int i11) {
            this.f30269a = aVar;
            this.f30271c = i10;
            this.f30270b = new Qc.c<>(i11);
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30272d = true;
            this.f30269a.a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30273e = th;
            this.f30272d = true;
            this.f30269a.a();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f30270b.offer(t10);
            this.f30269a.a();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            this.f30269a.f30262c.a(this.f30271c, bVar);
        }
    }

    public C2943p1(Fc.o<? extends T> oVar, Fc.o<? extends T> oVar2, Ic.d<? super T, ? super T> dVar, int i10) {
        this.f30256a = oVar;
        this.f30257b = oVar2;
        this.f30258c = dVar;
        this.f30259d = i10;
    }

    @Override // Kc.a
    public final Fc.k<Boolean> b() {
        return new C2940o1(this.f30256a, this.f30257b, this.f30258c, this.f30259d);
    }

    @Override // Fc.s
    public final void c(Fc.t<? super Boolean> tVar) {
        a aVar = new a(tVar, this.f30259d, this.f30256a, this.f30257b, this.f30258c);
        tVar.onSubscribe(aVar);
        b<T>[] bVarArr = aVar.f30265f;
        aVar.f30263d.subscribe(bVarArr[0]);
        aVar.f30264e.subscribe(bVarArr[1]);
    }
}
