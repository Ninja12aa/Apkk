package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservablePublish.java */
/* JADX INFO: loaded from: classes3.dex */
public final class U0<T> extends Uc.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<b<T>> f29648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fc.o<T> f29649c;

    /* JADX INFO: compiled from: ObservablePublish.java */
    public static final class a<T> extends AtomicReference<Object> implements Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29650a;

        public a(Fc.q<? super T> qVar) {
            this.f29650a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            Object andSet = getAndSet(this);
            if (andSet == null || andSet == this) {
                return;
            }
            ((b) andSet).a(this);
        }
    }

    /* JADX INFO: compiled from: ObservablePublish.java */
    public static final class b<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a[] f29651e = new a[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a[] f29652f = new a[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReference<b<T>> f29653a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29656d = new AtomicReference<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReference<a<T>[]> f29654b = new AtomicReference<>(f29651e);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicBoolean f29655c = new AtomicBoolean();

        public b(AtomicReference<b<T>> atomicReference) {
            this.f29653a = atomicReference;
        }

        public final void a(a<T> aVar) {
            a<T>[] aVarArr;
            while (true) {
                AtomicReference<a<T>[]> atomicReference = this.f29654b;
                a<T>[] aVarArr2 = atomicReference.get();
                int length = aVarArr2.length;
                if (length == 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (aVarArr2[i10].equals(aVar)) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr = f29651e;
                } else {
                    a<T>[] aVarArr3 = new a[length - 1];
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

        @Override // Gc.b
        public final void dispose() {
            AtomicReference<b<T>> atomicReference;
            AtomicReference<a<T>[]> atomicReference2 = this.f29654b;
            a<T>[] aVarArr = f29652f;
            if (atomicReference2.getAndSet(aVarArr) != aVarArr) {
                do {
                    atomicReference = this.f29653a;
                    if (atomicReference.compareAndSet(this, null)) {
                        break;
                    }
                } while (atomicReference.get() == this);
                DisposableHelper.dispose(this.f29656d);
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            AtomicReference<b<T>> atomicReference;
            do {
                atomicReference = this.f29653a;
                if (atomicReference.compareAndSet(this, null)) {
                    break;
                }
            } while (atomicReference.get() == this);
            for (a<T> aVar : this.f29654b.getAndSet(f29652f)) {
                aVar.f29650a.onComplete();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            AtomicReference<b<T>> atomicReference;
            do {
                atomicReference = this.f29653a;
                if (atomicReference.compareAndSet(this, null)) {
                    break;
                }
            } while (atomicReference.get() == this);
            a<T>[] andSet = this.f29654b.getAndSet(f29652f);
            if (andSet.length == 0) {
                Vc.a.b(th);
                return;
            }
            for (a<T> aVar : andSet) {
                aVar.f29650a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            for (a<T> aVar : this.f29654b.get()) {
                aVar.f29650a.onNext(t10);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f29656d, bVar);
        }
    }

    /* JADX INFO: compiled from: ObservablePublish.java */
    public static final class c<T> implements Fc.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReference<b<T>> f29657a;

        public c(AtomicReference<b<T>> atomicReference) {
            this.f29657a = atomicReference;
        }

        @Override // Fc.o
        public final void subscribe(Fc.q<? super T> qVar) {
            b<T> bVar;
            a<T> aVar = new a<>(qVar);
            qVar.onSubscribe(aVar);
            loop0: while (true) {
                AtomicReference<b<T>> atomicReference = this.f29657a;
                b<T> bVar2 = atomicReference.get();
                a<T>[] aVarArr = b.f29652f;
                if (bVar2 == null || bVar2.f29654b.get() == aVarArr) {
                    b<T> bVar3 = new b<>(atomicReference);
                    while (true) {
                        if (atomicReference.compareAndSet(bVar2, bVar3)) {
                            bVar = bVar3;
                        } else if (atomicReference.get() != bVar2) {
                        }
                    }
                } else {
                    bVar = bVar2;
                }
                while (true) {
                    AtomicReference<a<T>[]> atomicReference2 = bVar.f29654b;
                    a<T>[] aVarArr2 = atomicReference2.get();
                    if (aVarArr2 == aVarArr) {
                        break;
                    }
                    int length = aVarArr2.length;
                    a<T>[] aVarArr3 = new a[length + 1];
                    System.arraycopy(aVarArr2, 0, aVarArr3, 0, length);
                    aVarArr3[length] = aVar;
                    do {
                        if (atomicReference2.compareAndSet(aVarArr2, aVarArr3)) {
                            break loop0;
                        }
                    } while (atomicReference2.get() == aVarArr2);
                }
            }
            if (aVar.compareAndSet(null, bVar)) {
                return;
            }
            bVar.a(aVar);
        }
    }

    private U0(Fc.o<T> oVar, Fc.o<T> oVar2, AtomicReference<b<T>> atomicReference) {
        this.f29649c = oVar;
        this.f29647a = oVar2;
        this.f29648b = atomicReference;
    }

    public static U0 b(Fc.k kVar) {
        AtomicReference atomicReference = new AtomicReference();
        return new U0(new c(atomicReference), kVar, atomicReference);
    }

    @Override // Uc.a
    public final void a(Ic.f<? super Gc.b> fVar) {
        b<T> bVar;
        loop0: while (true) {
            AtomicReference<b<T>> atomicReference = this.f29648b;
            bVar = atomicReference.get();
            if (bVar != null && bVar.f29654b.get() != b.f29652f) {
                break;
            }
            b<T> bVar2 = new b<>(atomicReference);
            do {
                if (atomicReference.compareAndSet(bVar, bVar2)) {
                    bVar = bVar2;
                    break loop0;
                }
            } while (atomicReference.get() == bVar);
        }
        AtomicBoolean atomicBoolean = bVar.f29655c;
        boolean z10 = false;
        if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
            z10 = true;
        }
        try {
            fVar.accept(bVar);
            if (z10) {
                this.f29647a.subscribe(bVar);
            }
        } catch (Throwable th) {
            Hc.b.a(th);
            throw Tc.f.c(th);
        }
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29649c.subscribe(qVar);
    }
}
