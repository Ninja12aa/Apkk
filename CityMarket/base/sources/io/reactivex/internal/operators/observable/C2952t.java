package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableCombineLatest.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2952t<T, R> extends Fc.k<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<? extends T>[] f30320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterable<? extends Fc.o<? extends T>> f30321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.n<? super Object[], ? extends R> f30322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30324e;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.t$a */
    /* JADX INFO: compiled from: ObservableCombineLatest.java */
    public static final class a<T, R> extends AtomicReference<Gc.b> implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T, R> f30325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30326b;

        public a(b<T, R> bVar, int i10) {
            this.f30325a = bVar;
            this.f30326b = i10;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x001f A[Catch: all -> 0x000b, TryCatch #0 {all -> 0x000b, blocks: (B:4:0x0005, B:6:0x0009, B:10:0x000d, B:15:0x0017, B:18:0x0021, B:17:0x001f), top: B:25:0x0005 }] */
        @Override // Fc.q
        public final void onComplete() {
            b<T, R> bVar = this.f30325a;
            int i10 = this.f30326b;
            synchronized (bVar) {
                try {
                    Object[] objArr = bVar.f30330d;
                    if (objArr == null) {
                        return;
                    }
                    boolean z10 = objArr[i10] == null;
                    if (z10) {
                        bVar.f30334h = true;
                    } else {
                        int i11 = bVar.f30337k + 1;
                        bVar.f30337k = i11;
                        if (i11 == objArr.length) {
                            bVar.f30334h = true;
                        }
                    }
                    if (z10) {
                        bVar.a();
                    }
                    bVar.c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:20:0x002e A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0015, B:9:0x0019, B:13:0x001d, B:18:0x0026, B:21:0x0030, B:20:0x002e), top: B:30:0x0015 }] */
        @Override // Fc.q
        public final void onError(Throwable th) {
            b<T, R> bVar = this.f30325a;
            int i10 = this.f30326b;
            Tc.b bVar2 = bVar.f30335i;
            bVar2.getClass();
            if (!Tc.f.a(bVar2, th)) {
                Vc.a.b(th);
                return;
            }
            boolean z10 = true;
            if (bVar.f30332f) {
                synchronized (bVar) {
                    try {
                        Object[] objArr = bVar.f30330d;
                        if (objArr == null) {
                            return;
                        }
                        boolean z11 = objArr[i10] == null;
                        if (z11) {
                            bVar.f30334h = true;
                        } else {
                            int i11 = bVar.f30337k + 1;
                            bVar.f30337k = i11;
                            if (i11 == objArr.length) {
                                bVar.f30334h = true;
                            }
                        }
                        z10 = z11;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z10) {
                bVar.a();
            }
            bVar.c();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            boolean z10;
            b<T, R> bVar = this.f30325a;
            int i10 = this.f30326b;
            synchronized (bVar) {
                try {
                    Object[] objArr = bVar.f30330d;
                    if (objArr == null) {
                        return;
                    }
                    Object obj = objArr[i10];
                    int i11 = bVar.f30336j;
                    if (obj == null) {
                        i11++;
                        bVar.f30336j = i11;
                    }
                    objArr[i10] = t10;
                    if (i11 == objArr.length) {
                        bVar.f30331e.offer((Object[]) objArr.clone());
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        bVar.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.t$b */
    /* JADX INFO: compiled from: ObservableCombineLatest.java */
    public static final class b<T, R> extends AtomicInteger implements Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f30327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super Object[], ? extends R> f30328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a<T, R>[] f30329c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object[] f30330d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Qc.c<Object[]> f30331e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f30332f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f30333g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f30334h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Tc.b f30335i = new Tc.b();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f30336j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f30337k;

        public b(Fc.q<? super R> qVar, Ic.n<? super Object[], ? extends R> nVar, int i10, int i11, boolean z10) {
            this.f30327a = qVar;
            this.f30328b = nVar;
            this.f30332f = z10;
            this.f30330d = new Object[i10];
            a<T, R>[] aVarArr = new a[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                aVarArr[i12] = new a<>(this, i12);
            }
            this.f30329c = aVarArr;
            this.f30331e = new Qc.c<>(i11);
        }

        public final void a() {
            for (a<T, R> aVar : this.f30329c) {
                aVar.getClass();
                DisposableHelper.dispose(aVar);
            }
        }

        public final void b(Qc.c<?> cVar) {
            synchronized (this) {
                this.f30330d = null;
            }
            cVar.clear();
        }

        public final void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            Qc.c<Object[]> cVar = this.f30331e;
            Fc.q<? super R> qVar = this.f30327a;
            boolean z10 = this.f30332f;
            int iAddAndGet = 1;
            while (!this.f30333g) {
                if (!z10 && this.f30335i.get() != null) {
                    a();
                    b(cVar);
                    Tc.b bVar = this.f30335i;
                    bVar.getClass();
                    qVar.onError(Tc.f.b(bVar));
                    return;
                }
                boolean z11 = this.f30334h;
                Object[] objArrPoll = cVar.poll();
                boolean z12 = objArrPoll == null;
                if (z11 && z12) {
                    b(cVar);
                    Tc.b bVar2 = this.f30335i;
                    bVar2.getClass();
                    Throwable thB = Tc.f.b(bVar2);
                    if (thB == null) {
                        qVar.onComplete();
                        return;
                    } else {
                        qVar.onError(thB);
                        return;
                    }
                }
                if (z12) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rApply = this.f30328b.apply(objArrPoll);
                        io.reactivex.internal.functions.a.b(rApply, "The combiner returned a null value");
                        qVar.onNext(rApply);
                    } catch (Throwable th) {
                        Hc.b.a(th);
                        Tc.b bVar3 = this.f30335i;
                        bVar3.getClass();
                        Tc.f.a(bVar3, th);
                        a();
                        b(cVar);
                        Tc.b bVar4 = this.f30335i;
                        bVar4.getClass();
                        qVar.onError(Tc.f.b(bVar4));
                        return;
                    }
                }
            }
            b(cVar);
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f30333g) {
                return;
            }
            this.f30333g = true;
            a();
            if (getAndIncrement() == 0) {
                b(this.f30331e);
            }
        }
    }

    public C2952t(Fc.o<? extends T>[] oVarArr, Iterable<? extends Fc.o<? extends T>> iterable, Ic.n<? super Object[], ? extends R> nVar, int i10, boolean z10) {
        this.f30320a = oVarArr;
        this.f30321b = iterable;
        this.f30322c = nVar;
        this.f30323d = i10;
        this.f30324e = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        int length;
        Fc.o<? extends T>[] oVarArr = this.f30320a;
        if (oVarArr == null) {
            oVarArr = new Fc.k[8];
            length = 0;
            for (Fc.o<? extends T> oVar : this.f30321b) {
                if (length == oVarArr.length) {
                    Fc.o<? extends T>[] oVarArr2 = new Fc.o[(length >> 2) + length];
                    System.arraycopy(oVarArr, 0, oVarArr2, 0, length);
                    oVarArr = oVarArr2;
                }
                oVarArr[length] = oVar;
                length++;
            }
        } else {
            length = oVarArr.length;
        }
        int i10 = length;
        if (i10 == 0) {
            EmptyDisposable.complete(qVar);
            return;
        }
        b bVar = new b(qVar, this.f30322c, i10, this.f30323d, this.f30324e);
        a<T, R>[] aVarArr = bVar.f30329c;
        int length2 = aVarArr.length;
        bVar.f30327a.onSubscribe(bVar);
        for (int i11 = 0; i11 < length2 && !bVar.f30334h && !bVar.f30333g; i11++) {
            oVarArr[i11].subscribe(aVarArr[i11]);
        }
    }
}
