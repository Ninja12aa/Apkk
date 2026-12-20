package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableFlatMap.java */
/* JADX INFO: loaded from: classes3.dex */
public final class W<T, U> extends AbstractC2896a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Fc.o<? extends U>> f29725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f29728e;

    /* JADX INFO: compiled from: ObservableFlatMap.java */
    public static final class a<T, U> extends AtomicReference<Gc.b> implements Fc.q<U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f29729a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b<T, U> f29730b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f29731c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile Kc.f<U> f29732d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f29733e;

        public a(b<T, U> bVar, long j10) {
            this.f29729a = j10;
            this.f29730b = bVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29731c = true;
            this.f29730b.c();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f29730b.f29743h;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            b<T, U> bVar2 = this.f29730b;
            if (!bVar2.f29738c) {
                bVar2.b();
            }
            this.f29731c = true;
            this.f29730b.c();
        }

        @Override // Fc.q
        public final void onNext(U u10) {
            if (this.f29733e != 0) {
                this.f29730b.c();
                return;
            }
            b<T, U> bVar = this.f29730b;
            if (bVar.get() == 0 && bVar.compareAndSet(0, 1)) {
                bVar.f29736a.onNext(u10);
                if (bVar.decrementAndGet() == 0) {
                    return;
                }
            } else {
                Kc.f cVar = this.f29732d;
                if (cVar == null) {
                    cVar = new Qc.c(bVar.f29740e);
                    this.f29732d = cVar;
                }
                cVar.offer(u10);
                if (bVar.getAndIncrement() != 0) {
                    return;
                }
            }
            bVar.d();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.setOnce(this, bVar) && (bVar instanceof Kc.b)) {
                Kc.b bVar2 = (Kc.b) bVar;
                int iRequestFusion = bVar2.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.f29733e = iRequestFusion;
                    this.f29732d = bVar2;
                    this.f29731c = true;
                    this.f29730b.c();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.f29733e = iRequestFusion;
                    this.f29732d = bVar2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ObservableFlatMap.java */
    public static final class b<T, U> extends AtomicInteger implements Gc.b, Fc.q<T> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a<?, ?>[] f29734q = new a[0];

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final a<?, ?>[] f29735r = new a[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super U> f29736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.o<? extends U>> f29737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f29738c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f29739d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f29740e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile Kc.e<U> f29741f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f29742g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Tc.b f29743h = new Tc.b();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f29744i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AtomicReference<a<?, ?>[]> f29745j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Gc.b f29746k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f29747l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f29748m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f29749n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final ArrayDeque f29750o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f29751p;

        public b(Fc.q<? super U> qVar, Ic.n<? super T, ? extends Fc.o<? extends U>> nVar, boolean z10, int i10, int i11) {
            this.f29736a = qVar;
            this.f29737b = nVar;
            this.f29738c = z10;
            this.f29739d = i10;
            this.f29740e = i11;
            if (i10 != Integer.MAX_VALUE) {
                this.f29750o = new ArrayDeque(i10);
            }
            this.f29745j = new AtomicReference<>(f29734q);
        }

        public final boolean a() {
            if (this.f29744i) {
                return true;
            }
            Throwable th = this.f29743h.get();
            if (this.f29738c || th == null) {
                return false;
            }
            b();
            Tc.b bVar = this.f29743h;
            bVar.getClass();
            Throwable thB = Tc.f.b(bVar);
            if (thB != Tc.f.f8196a) {
                this.f29736a.onError(thB);
            }
            return true;
        }

        public final boolean b() {
            a<?, ?>[] andSet;
            this.f29746k.dispose();
            AtomicReference<a<?, ?>[]> atomicReference = this.f29745j;
            a<?, ?>[] aVarArr = atomicReference.get();
            a<?, ?>[] aVarArr2 = f29735r;
            if (aVarArr == aVarArr2 || (andSet = atomicReference.getAndSet(aVarArr2)) == aVarArr2) {
                return false;
            }
            for (a<?, ?> aVar : andSet) {
                aVar.getClass();
                DisposableHelper.dispose(aVar);
            }
            return true;
        }

        public final void c() {
            if (getAndIncrement() == 0) {
                d();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void d() {
            int size;
            Fc.q<? super U> qVar = this.f29736a;
            int iAddAndGet = 1;
            while (!a()) {
                Kc.e<U> eVar = this.f29741f;
                if (eVar != null) {
                    while (!a()) {
                        U uPoll = eVar.poll();
                        if (uPoll != null) {
                            qVar.onNext(uPoll);
                        } else if (uPoll == null) {
                        }
                    }
                    return;
                }
                boolean z10 = this.f29742g;
                Kc.e<U> eVar2 = this.f29741f;
                a<?, ?>[] aVarArr = this.f29745j.get();
                int length = aVarArr.length;
                boolean z11 = false;
                if (this.f29739d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        size = this.f29750o.size();
                    }
                } else {
                    size = 0;
                }
                if (z10 && ((eVar2 == null || eVar2.isEmpty()) && length == 0 && size == 0)) {
                    Tc.b bVar = this.f29743h;
                    bVar.getClass();
                    Throwable thB = Tc.f.b(bVar);
                    if (thB != Tc.f.f8196a) {
                        if (thB == null) {
                            qVar.onComplete();
                            return;
                        } else {
                            qVar.onError(thB);
                            return;
                        }
                    }
                    return;
                }
                if (length != 0) {
                    long j10 = this.f29748m;
                    int i10 = this.f29749n;
                    if (length <= i10 || aVarArr[i10].f29729a != j10) {
                        if (length <= i10) {
                            i10 = 0;
                        }
                        for (int i11 = 0; i11 < length && aVarArr[i10].f29729a != j10; i11++) {
                            i10++;
                            if (i10 == length) {
                                i10 = 0;
                            }
                        }
                        this.f29749n = i10;
                        this.f29748m = aVarArr[i10].f29729a;
                    }
                    int i12 = 0;
                    boolean z12 = false;
                    while (i12 < length) {
                        if (a()) {
                            return;
                        }
                        a<T, U> aVar = aVarArr[i10];
                        while (!a()) {
                            Kc.f<U> fVar = aVar.f29732d;
                            if (fVar != null) {
                                do {
                                    try {
                                        U uPoll2 = fVar.poll();
                                        if (uPoll2 != null) {
                                            qVar.onNext(uPoll2);
                                        } else if (uPoll2 == null) {
                                        }
                                    } catch (Throwable th) {
                                        Hc.b.a(th);
                                        DisposableHelper.dispose(aVar);
                                        Tc.b bVar2 = this.f29743h;
                                        bVar2.getClass();
                                        Tc.f.a(bVar2, th);
                                        if (a()) {
                                            return;
                                        }
                                        e(aVar);
                                        i12++;
                                        z12 = true;
                                    }
                                } while (!a());
                                return;
                            }
                            boolean z13 = aVar.f29731c;
                            Kc.f<U> fVar2 = aVar.f29732d;
                            if (z13 && (fVar2 == null || fVar2.isEmpty())) {
                                e(aVar);
                                if (a()) {
                                    return;
                                } else {
                                    z12 = true;
                                }
                            }
                            i10++;
                            if (i10 == length) {
                                i10 = 0;
                            }
                            i12++;
                        }
                        return;
                    }
                    this.f29749n = i10;
                    this.f29748m = aVarArr[i10].f29729a;
                    z11 = z12;
                }
                if (!z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (this.f29739d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            Fc.o<? extends U> oVar = (Fc.o) this.f29750o.poll();
                            if (oVar == null) {
                                this.f29751p--;
                            } else {
                                f(oVar);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else {
                    continue;
                }
            }
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f29744i) {
                return;
            }
            this.f29744i = true;
            if (b()) {
                Tc.b bVar = this.f29743h;
                bVar.getClass();
                Throwable thB = Tc.f.b(bVar);
                if (thB == null || thB == Tc.f.f8196a) {
                    return;
                }
                Vc.a.b(thB);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void e(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            while (true) {
                AtomicReference<a<?, ?>[]> atomicReference = this.f29745j;
                a<?, ?>[] aVarArr2 = atomicReference.get();
                int length = aVarArr2.length;
                if (length == 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (aVarArr2[i10] == aVar) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr = f29734q;
                } else {
                    a<?, ?>[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr2, 0, aVarArr3, 0, i10);
                    System.arraycopy(aVarArr2, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                    aVarArr = aVarArr3;
                }
                while (!atomicReference.compareAndSet(aVarArr2, aVarArr)) {
                    if (atomicReference.get() != aVarArr2) {
                    }
                }
                return;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        /* JADX WARN: Type inference failed for: r3v5, types: [Kc.f] */
        public final void f(Fc.o<? extends U> oVar) {
            boolean z10;
            do {
                z10 = false;
                if (oVar instanceof Callable) {
                    try {
                        Object objCall = ((Callable) oVar).call();
                        if (objCall != null) {
                            if (get() == 0 && compareAndSet(0, 1)) {
                                this.f29736a.onNext(objCall);
                                if (decrementAndGet() != 0) {
                                    d();
                                }
                            } else {
                                Kc.e<U> eVar = this.f29741f;
                                ?? r10 = eVar;
                                if (eVar == false) {
                                    Kc.e<U> cVar = this.f29739d == Integer.MAX_VALUE ? new Qc.c(this.f29740e) : new Qc.b(this.f29739d);
                                    this.f29741f = cVar;
                                    r10 = cVar;
                                }
                                if (r10.offer(objCall)) {
                                    if (getAndIncrement() != 0) {
                                        return;
                                    }
                                    d();
                                } else {
                                    onError(new IllegalStateException("Scalar queue full?!"));
                                }
                            }
                        }
                    } catch (Throwable th) {
                        Hc.b.a(th);
                        Tc.b bVar = this.f29743h;
                        bVar.getClass();
                        Tc.f.a(bVar, th);
                        c();
                    }
                    if (this.f29739d == Integer.MAX_VALUE) {
                        return;
                    }
                    synchronized (this) {
                        try {
                            oVar = (Fc.o) this.f29750o.poll();
                            if (oVar == null) {
                                this.f29751p--;
                                z10 = true;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else {
                    long j10 = this.f29747l;
                    this.f29747l = 1 + j10;
                    a<?, ?> aVar = new a<>(this, j10);
                    while (true) {
                        AtomicReference<a<?, ?>[]> atomicReference = this.f29745j;
                        a<?, ?>[] aVarArr = atomicReference.get();
                        if (aVarArr == f29735r) {
                            DisposableHelper.dispose(aVar);
                            return;
                        }
                        int length = aVarArr.length;
                        a<?, ?>[] aVarArr2 = new a[length + 1];
                        System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                        aVarArr2[length] = aVar;
                        do {
                            if (atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                                oVar.subscribe(aVar);
                                return;
                            }
                        } while (atomicReference.get() == aVarArr);
                    }
                }
            } while (!z10);
            c();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29742g) {
                return;
            }
            this.f29742g = true;
            c();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29742g) {
                Vc.a.b(th);
                return;
            }
            Tc.b bVar = this.f29743h;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
            } else {
                this.f29742g = true;
                c();
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29742g) {
                return;
            }
            try {
                Fc.o<? extends U> oVarApply = this.f29737b.apply(t10);
                io.reactivex.internal.functions.a.b(oVarApply, "The mapper returned a null ObservableSource");
                Fc.o<? extends U> oVar = oVarApply;
                if (this.f29739d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i10 = this.f29751p;
                            if (i10 == this.f29739d) {
                                this.f29750o.offer(oVar);
                                return;
                            }
                            this.f29751p = i10 + 1;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                f(oVar);
            } catch (Throwable th2) {
                Hc.b.a(th2);
                this.f29746k.dispose();
                onError(th2);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29746k, bVar)) {
                this.f29746k = bVar;
                this.f29736a.onSubscribe(this);
            }
        }
    }

    public W(Fc.o<T> oVar, Ic.n<? super T, ? extends Fc.o<? extends U>> nVar, boolean z10, int i10, int i11) {
        super(oVar);
        this.f29725b = nVar;
        this.f29726c = z10;
        this.f29727d = i10;
        this.f29728e = i11;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super U> qVar) {
        Ic.n<? super T, ? extends Fc.o<? extends U>> nVar = this.f29725b;
        Fc.o<T> oVar = this.f29856a;
        if (C2931l1.a(qVar, nVar, oVar)) {
            return;
        }
        oVar.subscribe(new b(qVar, this.f29725b, this.f29726c, this.f29727d, this.f29728e));
    }
}
