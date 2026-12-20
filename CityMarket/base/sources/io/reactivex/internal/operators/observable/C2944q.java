package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableCache.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2944q<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a<T> f30274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f30275c;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.q$a */
    /* JADX INFO: compiled from: ObservableCache.java */
    public static final class a<T> extends Tc.h implements Fc.q<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final b[] f30276j = new b[0];

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final b[] f30277k = new b[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Fc.k<? extends T> f30278f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Jc.d f30279g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final AtomicReference<b<T>[]> f30280h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f30281i;

        public a(Fc.k<? extends T> kVar, int i10) {
            super(i10);
            this.f30278f = kVar;
            this.f30280h = new AtomicReference<>(f30276j);
            this.f30279g = new Jc.d();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f30281i) {
                return;
            }
            this.f30281i = true;
            a(NotificationLite.complete());
            Jc.d dVar = this.f30279g;
            dVar.getClass();
            DisposableHelper.dispose(dVar);
            for (b<T> bVar : this.f30280h.getAndSet(f30277k)) {
                bVar.a();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f30281i) {
                return;
            }
            this.f30281i = true;
            a(NotificationLite.error(th));
            Jc.d dVar = this.f30279g;
            dVar.getClass();
            DisposableHelper.dispose(dVar);
            for (b<T> bVar : this.f30280h.getAndSet(f30277k)) {
                bVar.a();
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30281i) {
                return;
            }
            a(NotificationLite.next(t10));
            for (b<T> bVar : this.f30280h.get()) {
                bVar.a();
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            Jc.d dVar = this.f30279g;
            dVar.getClass();
            DisposableHelper.set(dVar, bVar);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.q$b */
    /* JADX INFO: compiled from: ObservableCache.java */
    public static final class b<T> extends AtomicInteger implements Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a<T> f30283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object[] f30284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30285d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30286e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f30287f;

        public b(Fc.q<? super T> qVar, a<T> aVar) {
            this.f30282a = qVar;
            this.f30283b = aVar;
        }

        public final void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            Fc.q<? super T> qVar = this.f30282a;
            int iAddAndGet = 1;
            while (!this.f30287f) {
                int i10 = this.f30283b.f8200d;
                if (i10 != 0) {
                    Object[] objArr = this.f30284c;
                    if (objArr == null) {
                        objArr = this.f30283b.f8198b;
                        this.f30284c = objArr;
                    }
                    int length = objArr.length - 1;
                    int i11 = this.f30286e;
                    int i12 = this.f30285d;
                    while (i11 < i10) {
                        if (this.f30287f) {
                            return;
                        }
                        if (i12 == length) {
                            objArr = (Object[]) objArr[length];
                            i12 = 0;
                        }
                        if (NotificationLite.accept(objArr[i12], qVar)) {
                            return;
                        }
                        i12++;
                        i11++;
                    }
                    if (this.f30287f) {
                        return;
                    }
                    this.f30286e = i11;
                    this.f30285d = i12;
                    this.f30284c = objArr;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // Gc.b
        public final void dispose() {
            b<T>[] bVarArr;
            if (this.f30287f) {
                return;
            }
            this.f30287f = true;
            a<T> aVar = this.f30283b;
            while (true) {
                AtomicReference<b<T>[]> atomicReference = aVar.f30280h;
                b<T>[] bVarArr2 = atomicReference.get();
                int length = bVarArr2.length;
                if (length == 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (bVarArr2[i10].equals(this)) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 < 0) {
                    return;
                }
                if (length == 1) {
                    bVarArr = a.f30276j;
                } else {
                    b<T>[] bVarArr3 = new b[length - 1];
                    System.arraycopy(bVarArr2, 0, bVarArr3, 0, i10);
                    System.arraycopy(bVarArr2, i10 + 1, bVarArr3, i10, (length - i10) - 1);
                    bVarArr = bVarArr3;
                }
                while (!atomicReference.compareAndSet(bVarArr2, bVarArr)) {
                    if (atomicReference.get() != bVarArr2) {
                    }
                }
                return;
            }
        }
    }

    private C2944q(Fc.k<T> kVar, a<T> aVar) {
        super(kVar);
        this.f30274b = aVar;
        this.f30275c = new AtomicBoolean();
    }

    public static C2944q a(Fc.k kVar, int i10) {
        io.reactivex.internal.functions.a.c(i10, "capacityHint");
        return new C2944q(kVar, new a(kVar, i10));
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        a<T> aVar = this.f30274b;
        b<T> bVar = new b<>(qVar, aVar);
        qVar.onSubscribe(bVar);
        loop0: while (true) {
            AtomicReference<b<T>[]> atomicReference = aVar.f30280h;
            b<T>[] bVarArr = atomicReference.get();
            if (bVarArr == a.f30277k) {
                break;
            }
            int length = bVarArr.length;
            b<T>[] bVarArr2 = new b[length + 1];
            System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
            bVarArr2[length] = bVar;
            do {
                if (atomicReference.compareAndSet(bVarArr, bVarArr2)) {
                    break loop0;
                }
            } while (atomicReference.get() == bVarArr);
        }
        AtomicBoolean atomicBoolean = this.f30275c;
        if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
            aVar.f30278f.subscribe(aVar);
        }
        bVar.a();
    }
}
