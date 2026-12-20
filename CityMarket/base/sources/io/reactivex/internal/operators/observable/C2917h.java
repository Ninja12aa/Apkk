package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableAmb.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2917h<T> extends Fc.k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<? extends T>[] f30008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterable<? extends Fc.o<? extends T>> f30009b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.h$a */
    /* JADX INFO: compiled from: ObservableAmb.java */
    public static final class a<T> implements Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b<T>[] f30011b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicInteger f30012c = new AtomicInteger();

        public a(Fc.q<? super T> qVar, int i10) {
            this.f30010a = qVar;
            this.f30011b = new b[i10];
        }

        public final boolean a(int i10) {
            AtomicInteger atomicInteger = this.f30012c;
            int i11 = atomicInteger.get();
            int i12 = 0;
            if (i11 != 0) {
                return i11 == i10;
            }
            if (!atomicInteger.compareAndSet(0, i10)) {
                return false;
            }
            b<T>[] bVarArr = this.f30011b;
            int length = bVarArr.length;
            while (i12 < length) {
                int i13 = i12 + 1;
                if (i13 != i10) {
                    b<T> bVar = bVarArr[i12];
                    bVar.getClass();
                    DisposableHelper.dispose(bVar);
                }
                i12 = i13;
            }
            return true;
        }

        @Override // Gc.b
        public final void dispose() {
            AtomicInteger atomicInteger = this.f30012c;
            if (atomicInteger.get() != -1) {
                atomicInteger.lazySet(-1);
                for (b<T> bVar : this.f30011b) {
                    bVar.getClass();
                    DisposableHelper.dispose(bVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.h$b */
    /* JADX INFO: compiled from: ObservableAmb.java */
    public static final class b<T> extends AtomicReference<Gc.b> implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<T> f30013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Fc.q<? super T> f30015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f30016d;

        public b(a<T> aVar, int i10, Fc.q<? super T> qVar) {
            this.f30013a = aVar;
            this.f30014b = i10;
            this.f30015c = qVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            boolean z10 = this.f30016d;
            Fc.q<? super T> qVar = this.f30015c;
            if (z10) {
                qVar.onComplete();
            } else if (this.f30013a.a(this.f30014b)) {
                this.f30016d = true;
                qVar.onComplete();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            boolean z10 = this.f30016d;
            Fc.q<? super T> qVar = this.f30015c;
            if (z10) {
                qVar.onError(th);
            } else if (!this.f30013a.a(this.f30014b)) {
                Vc.a.b(th);
            } else {
                this.f30016d = true;
                qVar.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            boolean z10 = this.f30016d;
            Fc.q<? super T> qVar = this.f30015c;
            if (z10) {
                qVar.onNext(t10);
            } else if (!this.f30013a.a(this.f30014b)) {
                get().dispose();
            } else {
                this.f30016d = true;
                qVar.onNext(t10);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public C2917h(Fc.o<? extends T>[] oVarArr, Iterable<? extends Fc.o<? extends T>> iterable) {
        this.f30008a = oVarArr;
        this.f30009b = iterable;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        int length;
        Fc.q<? super T> qVar2;
        Fc.o<? extends T>[] oVarArr = this.f30008a;
        if (oVarArr == null) {
            oVarArr = new Fc.k[8];
            try {
                length = 0;
                for (Fc.o<? extends T> oVar : this.f30009b) {
                    if (oVar == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), qVar);
                        return;
                    }
                    if (length == oVarArr.length) {
                        Fc.o<? extends T>[] oVarArr2 = new Fc.o[(length >> 2) + length];
                        System.arraycopy(oVarArr, 0, oVarArr2, 0, length);
                        oVarArr = oVarArr2;
                    }
                    int i10 = length + 1;
                    oVarArr[length] = oVar;
                    length = i10;
                }
            } catch (Throwable th) {
                Hc.b.a(th);
                EmptyDisposable.error(th, qVar);
                return;
            }
        } else {
            length = oVarArr.length;
        }
        if (length == 0) {
            EmptyDisposable.complete(qVar);
            return;
        }
        if (length == 1) {
            oVarArr[0].subscribe(qVar);
            return;
        }
        a aVar = new a(qVar, length);
        b<T>[] bVarArr = aVar.f30011b;
        int length2 = bVarArr.length;
        int i11 = 0;
        while (true) {
            qVar2 = aVar.f30010a;
            if (i11 >= length2) {
                break;
            }
            int i12 = i11 + 1;
            bVarArr[i11] = new b<>(aVar, i12, qVar2);
            i11 = i12;
        }
        AtomicInteger atomicInteger = aVar.f30012c;
        atomicInteger.lazySet(0);
        qVar2.onSubscribe(aVar);
        for (int i13 = 0; i13 < length2 && atomicInteger.get() == 0; i13++) {
            oVarArr[i13].subscribe(bVarArr[i13]);
        }
    }
}
