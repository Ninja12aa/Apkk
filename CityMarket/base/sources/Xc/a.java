package Xc;

import Fc.q;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: PublishSubject.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T> extends c<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0134a[] f9826c = new C0134a[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0134a[] f9827d = new C0134a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<C0134a<T>[]> f9828a = new AtomicReference<>(f9827d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f9829b;

    /* JADX INFO: renamed from: Xc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PublishSubject.java */
    public static final class C0134a<T> extends AtomicBoolean implements Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q<? super T> f9830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a<T> f9831b;

        public C0134a(q<? super T> qVar, a<T> aVar) {
            this.f9830a = qVar;
            this.f9831b = aVar;
        }

        @Override // Gc.b
        public final void dispose() {
            if (compareAndSet(false, true)) {
                this.f9831b.a(this);
            }
        }
    }

    public final void a(C0134a<T> c0134a) {
        C0134a<T>[] c0134aArr;
        while (true) {
            AtomicReference<C0134a<T>[]> atomicReference = this.f9828a;
            C0134a<T>[] c0134aArr2 = atomicReference.get();
            if (c0134aArr2 == f9826c || c0134aArr2 == (c0134aArr = f9827d)) {
                return;
            }
            int length = c0134aArr2.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (c0134aArr2[i10] == c0134a) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length != 1) {
                c0134aArr = new C0134a[length - 1];
                System.arraycopy(c0134aArr2, 0, c0134aArr, 0, i10);
                System.arraycopy(c0134aArr2, i10 + 1, c0134aArr, i10, (length - i10) - 1);
            }
            while (!atomicReference.compareAndSet(c0134aArr2, c0134aArr)) {
                if (atomicReference.get() != c0134aArr2) {
                }
            }
            return;
        }
    }

    @Override // Fc.q
    public final void onComplete() {
        AtomicReference<C0134a<T>[]> atomicReference = this.f9828a;
        C0134a<T>[] c0134aArr = atomicReference.get();
        C0134a<T>[] c0134aArr2 = f9826c;
        if (c0134aArr == c0134aArr2) {
            return;
        }
        C0134a<T>[] andSet = atomicReference.getAndSet(c0134aArr2);
        for (C0134a<T> c0134a : andSet) {
            if (!c0134a.get()) {
                c0134a.f9830a.onComplete();
            }
        }
    }

    @Override // Fc.q
    public final void onError(Throwable th) {
        io.reactivex.internal.functions.a.b(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference<C0134a<T>[]> atomicReference = this.f9828a;
        C0134a<T>[] c0134aArr = atomicReference.get();
        C0134a<T>[] c0134aArr2 = f9826c;
        if (c0134aArr == c0134aArr2) {
            Vc.a.b(th);
            return;
        }
        this.f9829b = th;
        C0134a<T>[] andSet = atomicReference.getAndSet(c0134aArr2);
        for (C0134a<T> c0134a : andSet) {
            if (c0134a.get()) {
                Vc.a.b(th);
            } else {
                c0134a.f9830a.onError(th);
            }
        }
    }

    @Override // Fc.q
    public final void onNext(T t10) {
        io.reactivex.internal.functions.a.b(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (C0134a<T> c0134a : this.f9828a.get()) {
            if (!c0134a.get()) {
                c0134a.f9830a.onNext(t10);
            }
        }
    }

    @Override // Fc.q
    public final void onSubscribe(Gc.b bVar) {
        if (this.f9828a.get() == f9826c) {
            bVar.dispose();
        }
    }

    @Override // Fc.k
    public final void subscribeActual(q<? super T> qVar) {
        C0134a<T> c0134a = new C0134a<>(qVar, this);
        qVar.onSubscribe(c0134a);
        while (true) {
            AtomicReference<C0134a<T>[]> atomicReference = this.f9828a;
            C0134a<T>[] c0134aArr = atomicReference.get();
            if (c0134aArr == f9826c) {
                Throwable th = this.f9829b;
                if (th != null) {
                    qVar.onError(th);
                    return;
                } else {
                    qVar.onComplete();
                    return;
                }
            }
            int length = c0134aArr.length;
            C0134a<T>[] c0134aArr2 = new C0134a[length + 1];
            System.arraycopy(c0134aArr, 0, c0134aArr2, 0, length);
            c0134aArr2[length] = c0134a;
            do {
                if (atomicReference.compareAndSet(c0134aArr, c0134aArr2)) {
                    if (c0134a.get()) {
                        a(c0134a);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == c0134aArr);
        }
    }
}
