package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: ObservableWithLatestFromMany.java */
/* JADX INFO: loaded from: classes3.dex */
public final class X1<T, R> extends AbstractC2896a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<?>[] f29781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Iterable<? extends Fc.o<?>> f29782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ic.n<? super Object[], R> f29783d;

    /* JADX INFO: compiled from: ObservableWithLatestFromMany.java */
    public final class a implements Ic.n<T, R> {
        public a() {
        }

        @Override // Ic.n
        public final R apply(T t10) {
            R rApply = X1.this.f29783d.apply(new Object[]{t10});
            io.reactivex.internal.functions.a.b(rApply, "The combiner returned a null value");
            return rApply;
        }
    }

    /* JADX INFO: compiled from: ObservableWithLatestFromMany.java */
    public static final class b<T, R> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f29785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super Object[], R> f29786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c[] f29787c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReferenceArray<Object> f29788d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29789e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Tc.b f29790f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f29791g;

        public b(Fc.q<? super R> qVar, Ic.n<? super Object[], R> nVar, int i10) {
            this.f29785a = qVar;
            this.f29786b = nVar;
            c[] cVarArr = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cVarArr[i11] = new c(this, i11);
            }
            this.f29787c = cVarArr;
            this.f29788d = new AtomicReferenceArray<>(i10);
            this.f29789e = new AtomicReference<>();
            this.f29790f = new Tc.b();
        }

        public final void a(int i10) {
            int i11 = 0;
            while (true) {
                c[] cVarArr = this.f29787c;
                if (i11 >= cVarArr.length) {
                    return;
                }
                if (i11 != i10) {
                    c cVar = cVarArr[i11];
                    cVar.getClass();
                    DisposableHelper.dispose(cVar);
                }
                i11++;
            }
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this.f29789e);
            for (c cVar : this.f29787c) {
                cVar.getClass();
                DisposableHelper.dispose(cVar);
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29791g) {
                return;
            }
            this.f29791g = true;
            a(-1);
            Tc.g.a(this.f29785a, this, this.f29790f);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29791g) {
                Vc.a.b(th);
                return;
            }
            this.f29791g = true;
            a(-1);
            Tc.g.b(this.f29785a, th, this, this.f29790f);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29791g) {
                return;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.f29788d;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            int i10 = 0;
            objArr[0] = t10;
            while (i10 < length) {
                Object obj = atomicReferenceArray.get(i10);
                if (obj == null) {
                    return;
                }
                i10++;
                objArr[i10] = obj;
            }
            try {
                R rApply = this.f29786b.apply(objArr);
                io.reactivex.internal.functions.a.b(rApply, "combiner returned a null value");
                Tc.g.c(this.f29785a, rApply, this, this.f29790f);
            } catch (Throwable th) {
                Hc.b.a(th);
                dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f29789e, bVar);
        }
    }

    /* JADX INFO: compiled from: ObservableWithLatestFromMany.java */
    public static final class c extends AtomicReference<Gc.b> implements Fc.q<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<?, ?> f29792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29794c;

        public c(b<?, ?> bVar, int i10) {
            this.f29792a = bVar;
            this.f29793b = i10;
        }

        @Override // Fc.q
        public final void onComplete() {
            b<?, ?> bVar = this.f29792a;
            int i10 = this.f29793b;
            if (this.f29794c) {
                bVar.getClass();
                return;
            }
            bVar.f29791g = true;
            bVar.a(i10);
            Tc.g.a(bVar.f29785a, bVar, bVar.f29790f);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            b<?, ?> bVar = this.f29792a;
            int i10 = this.f29793b;
            bVar.f29791g = true;
            DisposableHelper.dispose(bVar.f29789e);
            bVar.a(i10);
            Tc.g.b(bVar.f29785a, th, bVar, bVar.f29790f);
        }

        @Override // Fc.q
        public final void onNext(Object obj) {
            if (!this.f29794c) {
                this.f29794c = true;
            }
            this.f29792a.f29788d.set(this.f29793b, obj);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    public X1(Fc.o<T> oVar, Iterable<? extends Fc.o<?>> iterable, Ic.n<? super Object[], R> nVar) {
        super(oVar);
        this.f29781b = null;
        this.f29782c = iterable;
        this.f29783d = nVar;
    }

    public X1(Fc.o<T> oVar, Fc.o<?>[] oVarArr, Ic.n<? super Object[], R> nVar) {
        super(oVar);
        this.f29781b = oVarArr;
        this.f29782c = null;
        this.f29783d = nVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        int length;
        Fc.o<?>[] oVarArr = this.f29781b;
        if (oVarArr == null) {
            oVarArr = new Fc.o[8];
            try {
                length = 0;
                for (Fc.o<?> oVar : this.f29782c) {
                    if (length == oVarArr.length) {
                        oVarArr = (Fc.o[]) Arrays.copyOf(oVarArr, (length >> 1) + length);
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
            new K0(this.f29856a, new a()).subscribeActual(qVar);
            return;
        }
        b bVar = new b(qVar, this.f29783d, length);
        qVar.onSubscribe(bVar);
        c[] cVarArr = bVar.f29787c;
        AtomicReference<Gc.b> atomicReference = bVar.f29789e;
        for (int i11 = 0; i11 < length && !DisposableHelper.isDisposed(atomicReference.get()) && !bVar.f29791g; i11++) {
            oVarArr[i11].subscribe(cVarArr[i11]);
        }
        this.f29856a.subscribe(bVar);
    }
}
