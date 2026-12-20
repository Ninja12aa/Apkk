package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableZip.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Y1<T, R> extends Fc.k<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<? extends T>[] f29813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterable<? extends Fc.o<? extends T>> f29814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.n<? super Object[], ? extends R> f29815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29817e;

    /* JADX INFO: compiled from: ObservableZip.java */
    public static final class a<T, R> extends AtomicInteger implements Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f29818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super Object[], ? extends R> f29819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b<T, R>[] f29820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final T[] f29821d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f29822e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f29823f;

        public a(Fc.q<? super R> qVar, Ic.n<? super Object[], ? extends R> nVar, int i10, boolean z10) {
            this.f29818a = qVar;
            this.f29819b = nVar;
            this.f29820c = new b[i10];
            this.f29821d = (T[]) new Object[i10];
            this.f29822e = z10;
        }

        public final void a() {
            b<T, R>[] bVarArr = this.f29820c;
            for (b<T, R> bVar : bVarArr) {
                bVar.f29825b.clear();
            }
            for (b<T, R> bVar2 : bVarArr) {
                DisposableHelper.dispose(bVar2.f29828e);
            }
        }

        public final void b() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T, R>[] bVarArr = this.f29820c;
            Fc.q<? super R> qVar = this.f29818a;
            T[] tArr = this.f29821d;
            boolean z10 = this.f29822e;
            int iAddAndGet = 1;
            while (true) {
                int i10 = 0;
                int i11 = 0;
                for (b<T, R> bVar : bVarArr) {
                    if (tArr[i11] == null) {
                        boolean z11 = bVar.f29826c;
                        T tPoll = bVar.f29825b.poll();
                        boolean z12 = tPoll == null;
                        if (this.f29823f) {
                            a();
                            return;
                        }
                        if (z11) {
                            if (!z10) {
                                Throwable th2 = bVar.f29827d;
                                if (th2 != null) {
                                    a();
                                    qVar.onError(th2);
                                    return;
                                } else if (z12) {
                                    a();
                                    qVar.onComplete();
                                    return;
                                }
                            } else if (z12) {
                                Throwable th3 = bVar.f29827d;
                                a();
                                if (th3 != null) {
                                    qVar.onError(th3);
                                    return;
                                } else {
                                    qVar.onComplete();
                                    return;
                                }
                            }
                        }
                        if (z12) {
                            i10++;
                        } else {
                            tArr[i11] = tPoll;
                        }
                    } else if (bVar.f29826c && !z10 && (th = bVar.f29827d) != null) {
                        a();
                        qVar.onError(th);
                        return;
                    }
                    i11++;
                }
                if (i10 != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rApply = this.f29819b.apply(tArr.clone());
                        io.reactivex.internal.functions.a.b(rApply, "The zipper returned a null value");
                        qVar.onNext(rApply);
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th4) {
                        Hc.b.a(th4);
                        a();
                        qVar.onError(th4);
                        return;
                    }
                }
            }
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f29823f) {
                return;
            }
            this.f29823f = true;
            for (b<T, R> bVar : this.f29820c) {
                DisposableHelper.dispose(bVar.f29828e);
            }
            if (getAndIncrement() == 0) {
                for (b<T, R> bVar2 : this.f29820c) {
                    bVar2.f29825b.clear();
                }
            }
        }
    }

    /* JADX INFO: compiled from: ObservableZip.java */
    public static final class b<T, R> implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<T, R> f29824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Qc.c<T> f29825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f29826c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Throwable f29827d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29828e = new AtomicReference<>();

        public b(a<T, R> aVar, int i10) {
            this.f29824a = aVar;
            this.f29825b = new Qc.c<>(i10);
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29826c = true;
            this.f29824a.b();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29827d = th;
            this.f29826c = true;
            this.f29824a.b();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29825b.offer(t10);
            this.f29824a.b();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f29828e, bVar);
        }
    }

    public Y1(Fc.o<? extends T>[] oVarArr, Iterable<? extends Fc.o<? extends T>> iterable, Ic.n<? super Object[], ? extends R> nVar, int i10, boolean z10) {
        this.f29813a = oVarArr;
        this.f29814b = iterable;
        this.f29815c = nVar;
        this.f29816d = i10;
        this.f29817e = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        int length;
        Fc.o<? extends T>[] oVarArr = this.f29813a;
        if (oVarArr == null) {
            oVarArr = new Fc.k[8];
            length = 0;
            for (Fc.o<? extends T> oVar : this.f29814b) {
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
        if (length == 0) {
            EmptyDisposable.complete(qVar);
            return;
        }
        a aVar = new a(qVar, this.f29815c, length, this.f29817e);
        int i10 = this.f29816d;
        b<T, R>[] bVarArr = aVar.f29820c;
        int length2 = bVarArr.length;
        for (int i11 = 0; i11 < length2; i11++) {
            bVarArr[i11] = new b<>(aVar, i10);
        }
        aVar.lazySet(0);
        aVar.f29818a.onSubscribe(aVar);
        for (int i12 = 0; i12 < length2 && !aVar.f29823f; i12++) {
            oVarArr[i12].subscribe(bVarArr[i12]);
        }
    }
}
