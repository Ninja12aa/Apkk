package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSequenceEqual.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2940o1<T> extends Fc.k<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<? extends T> f30197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<? extends T> f30198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.d<? super T, ? super T> f30199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30200d;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.o1$a */
    /* JADX INFO: compiled from: ObservableSequenceEqual.java */
    public static final class a<T> extends AtomicInteger implements Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Boolean> f30201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.d<? super T, ? super T> f30202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Jc.a f30203c = new Jc.a(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Fc.o<? extends T> f30204d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Fc.o<? extends T> f30205e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final b<T>[] f30206f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f30207g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public T f30208h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public T f30209i;

        public a(Fc.q<? super Boolean> qVar, int i10, Fc.o<? extends T> oVar, Fc.o<? extends T> oVar2, Ic.d<? super T, ? super T> dVar) {
            this.f30201a = qVar;
            this.f30204d = oVar;
            this.f30205e = oVar2;
            this.f30202b = dVar;
            this.f30206f = new b[]{new b<>(this, 0, i10), new b<>(this, 1, i10)};
        }

        public final void a() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T>[] bVarArr = this.f30206f;
            b<T> bVar = bVarArr[0];
            Qc.c<T> cVar = bVar.f30211b;
            b<T> bVar2 = bVarArr[1];
            Qc.c<T> cVar2 = bVar2.f30211b;
            int iAddAndGet = 1;
            while (!this.f30207g) {
                boolean z10 = bVar.f30213d;
                if (z10 && (th2 = bVar.f30214e) != null) {
                    this.f30207g = true;
                    cVar.clear();
                    cVar2.clear();
                    this.f30201a.onError(th2);
                    return;
                }
                boolean z11 = bVar2.f30213d;
                if (z11 && (th = bVar2.f30214e) != null) {
                    this.f30207g = true;
                    cVar.clear();
                    cVar2.clear();
                    this.f30201a.onError(th);
                    return;
                }
                if (this.f30208h == null) {
                    this.f30208h = cVar.poll();
                }
                boolean z12 = this.f30208h == null;
                if (this.f30209i == null) {
                    this.f30209i = cVar2.poll();
                }
                T t10 = this.f30209i;
                boolean z13 = t10 == null;
                if (z10 && z11 && z12 && z13) {
                    this.f30201a.onNext(Boolean.TRUE);
                    this.f30201a.onComplete();
                    return;
                }
                if (z10 && z11 && z12 != z13) {
                    this.f30207g = true;
                    cVar.clear();
                    cVar2.clear();
                    this.f30201a.onNext(Boolean.FALSE);
                    this.f30201a.onComplete();
                    return;
                }
                if (!z12 && !z13) {
                    try {
                        Ic.d<? super T, ? super T> dVar = this.f30202b;
                        T t11 = this.f30208h;
                        ((io.reactivex.internal.functions.a.C0351a) dVar).getClass();
                        if (!io.reactivex.internal.functions.a.a(t11, t10)) {
                            this.f30207g = true;
                            cVar.clear();
                            cVar2.clear();
                            this.f30201a.onNext(Boolean.FALSE);
                            this.f30201a.onComplete();
                            return;
                        }
                        this.f30208h = null;
                        this.f30209i = null;
                    } catch (Throwable th3) {
                        Hc.b.a(th3);
                        this.f30207g = true;
                        cVar.clear();
                        cVar2.clear();
                        this.f30201a.onError(th3);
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
            if (this.f30207g) {
                return;
            }
            this.f30207g = true;
            this.f30203c.dispose();
            if (getAndIncrement() == 0) {
                b<T>[] bVarArr = this.f30206f;
                bVarArr[0].f30211b.clear();
                bVarArr[1].f30211b.clear();
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.o1$b */
    /* JADX INFO: compiled from: ObservableSequenceEqual.java */
    public static final class b<T> implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<T> f30210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Qc.c<T> f30211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30212c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f30213d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Throwable f30214e;

        public b(a<T> aVar, int i10, int i11) {
            this.f30210a = aVar;
            this.f30212c = i10;
            this.f30211b = new Qc.c<>(i11);
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30213d = true;
            this.f30210a.a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30214e = th;
            this.f30213d = true;
            this.f30210a.a();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f30211b.offer(t10);
            this.f30210a.a();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            this.f30210a.f30203c.a(this.f30212c, bVar);
        }
    }

    public C2940o1(Fc.o<? extends T> oVar, Fc.o<? extends T> oVar2, Ic.d<? super T, ? super T> dVar, int i10) {
        this.f30197a = oVar;
        this.f30198b = oVar2;
        this.f30199c = dVar;
        this.f30200d = i10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Boolean> qVar) {
        a aVar = new a(qVar, this.f30200d, this.f30197a, this.f30198b, this.f30199c);
        qVar.onSubscribe(aVar);
        b<T>[] bVarArr = aVar.f30206f;
        aVar.f30204d.subscribe(bVarArr[0]);
        aVar.f30205e.subscribe(bVarArr[1]);
    }
}
