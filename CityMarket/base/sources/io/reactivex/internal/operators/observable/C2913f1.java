package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.util.NotificationLite;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableReplay.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2913f1<T> extends Uc.a<T> implements Gc.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f29957e = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<j<T>> f29959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b<T> f29960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fc.o<T> f29961d;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$a */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static abstract class a<T> extends AtomicReference<f> implements h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f f29962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29963b;

        public a() {
            f fVar = new f(null);
            this.f29962a = fVar;
            set(fVar);
        }

        public Object a(Object obj) {
            return obj;
        }

        public f b() {
            return get();
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.h
        public final void c(d<T> dVar) {
            if (dVar.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                f fVarB = (f) dVar.f29967c;
                if (fVarB == null) {
                    fVarB = b();
                    dVar.f29967c = fVarB;
                }
                while (!dVar.f29968d) {
                    f fVar = fVarB.get();
                    if (fVar == null) {
                        dVar.f29967c = fVarB;
                        iAddAndGet = dVar.addAndGet(-iAddAndGet);
                    } else {
                        if (NotificationLite.accept(e(fVar.f29971a), dVar.f29966b)) {
                            dVar.f29967c = null;
                            return;
                        }
                        fVarB = fVar;
                    }
                }
                return;
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.h
        public final void d() {
            f fVar = new f(a(NotificationLite.complete()));
            this.f29962a.set(fVar);
            this.f29962a = fVar;
            this.f29963b++;
            h();
        }

        public Object e(Object obj) {
            return obj;
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.h
        public final void error(Throwable th) {
            f fVar = new f(a(NotificationLite.error(th)));
            this.f29962a.set(fVar);
            this.f29962a = fVar;
            this.f29963b++;
            h();
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.h
        public final void f(T t10) {
            f fVar = new f(a(NotificationLite.next(t10)));
            this.f29962a.set(fVar);
            this.f29962a = fVar;
            this.f29963b++;
            g();
        }

        public abstract void g();

        public void h() {
            f fVar = get();
            if (fVar.f29971a != null) {
                f fVar2 = new f(null);
                fVar2.lazySet(fVar.get());
                set(fVar2);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$b */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public interface b<T> {
        h<T> call();
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$c */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static final class c<R> implements Ic.f<Gc.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a2<R> f29964a;

        public c(a2<R> a2Var) {
            this.f29964a = a2Var;
        }

        @Override // Ic.f
        public final void accept(Gc.b bVar) {
            a2<R> a2Var = this.f29964a;
            a2Var.getClass();
            DisposableHelper.set(a2Var, bVar);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$d */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static final class d<T> extends AtomicInteger implements Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j<T> f29965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fc.q<? super T> f29966b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Serializable f29967c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f29968d;

        public d(j<T> jVar, Fc.q<? super T> qVar) {
            this.f29965a = jVar;
            this.f29966b = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f29968d) {
                return;
            }
            this.f29968d = true;
            this.f29965a.a(this);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$e */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static final class e<R, U> extends Fc.k<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Callable<? extends Uc.a<U>> f29969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super Fc.k<U>, ? extends Fc.o<R>> f29970b;

        public e(Callable<? extends Uc.a<U>> callable, Ic.n<? super Fc.k<U>, ? extends Fc.o<R>> nVar) {
            this.f29969a = callable;
            this.f29970b = nVar;
        }

        @Override // Fc.k
        public final void subscribeActual(Fc.q<? super R> qVar) {
            try {
                Uc.a<U> aVarCall = this.f29969a.call();
                io.reactivex.internal.functions.a.b(aVarCall, "The connectableFactory returned a null ConnectableObservable");
                Uc.a<U> aVar = aVarCall;
                Fc.o<R> oVarApply = this.f29970b.apply(aVar);
                io.reactivex.internal.functions.a.b(oVarApply, "The selector returned a null ObservableSource");
                Fc.o<R> oVar = oVarApply;
                a2 a2Var = new a2(qVar);
                oVar.subscribe(a2Var);
                aVar.a(new c(a2Var));
            } catch (Throwable th) {
                Hc.b.a(th);
                EmptyDisposable.error(th, qVar);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$f */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static final class f extends AtomicReference<f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f29971a;

        public f(Object obj) {
            this.f29971a = obj;
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$g */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static final class g<T> extends Uc.a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uc.a<T> f29972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fc.k<T> f29973b;

        public g(Uc.a<T> aVar, Fc.k<T> kVar) {
            this.f29972a = aVar;
            this.f29973b = kVar;
        }

        @Override // Uc.a
        public final void a(Ic.f<? super Gc.b> fVar) {
            this.f29972a.a(fVar);
        }

        @Override // Fc.k
        public final void subscribeActual(Fc.q<? super T> qVar) {
            this.f29973b.subscribe(qVar);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$h */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public interface h<T> {
        void c(d<T> dVar);

        void d();

        void error(Throwable th);

        void f(T t10);
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$i */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static final class i<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f29974a;

        public i(int i10) {
            this.f29974a = i10;
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.b
        public final h<T> call() {
            return new n(this.f29974a);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$j */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static final class j<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d[] f29975e = new d[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final d[] f29976f = new d[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h<T> f29977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f29978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReference<d[]> f29979c = new AtomicReference<>(f29975e);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicBoolean f29980d = new AtomicBoolean();

        public j(h<T> hVar) {
            this.f29977a = hVar;
        }

        public final void a(d<T> dVar) {
            d[] dVarArr;
            while (true) {
                AtomicReference<d[]> atomicReference = this.f29979c;
                d[] dVarArr2 = atomicReference.get();
                int length = dVarArr2.length;
                if (length == 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (dVarArr2[i10].equals(dVar)) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 < 0) {
                    return;
                }
                if (length == 1) {
                    dVarArr = f29975e;
                } else {
                    d[] dVarArr3 = new d[length - 1];
                    System.arraycopy(dVarArr2, 0, dVarArr3, 0, i10);
                    System.arraycopy(dVarArr2, i10 + 1, dVarArr3, i10, (length - i10) - 1);
                    dVarArr = dVarArr3;
                }
                while (!atomicReference.compareAndSet(dVarArr2, dVarArr)) {
                    if (atomicReference.get() != dVarArr2) {
                    }
                }
                return;
            }
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29979c.set(f29976f);
            DisposableHelper.dispose(this);
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29978b) {
                return;
            }
            this.f29978b = true;
            h<T> hVar = this.f29977a;
            hVar.d();
            for (d<T> dVar : this.f29979c.getAndSet(f29976f)) {
                hVar.c(dVar);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29978b) {
                Vc.a.b(th);
                return;
            }
            this.f29978b = true;
            h<T> hVar = this.f29977a;
            hVar.error(th);
            for (d<T> dVar : this.f29979c.getAndSet(f29976f)) {
                hVar.c(dVar);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29978b) {
                return;
            }
            h<T> hVar = this.f29977a;
            hVar.f(t10);
            for (d<T> dVar : this.f29979c.get()) {
                hVar.c(dVar);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                for (d<T> dVar : this.f29979c.get()) {
                    this.f29977a.c(dVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$k */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static final class k<T> implements Fc.o<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicReference<j<T>> f29981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b<T> f29982b;

        public k(AtomicReference<j<T>> atomicReference, b<T> bVar) {
            this.f29981a = atomicReference;
            this.f29982b = bVar;
        }

        @Override // Fc.o
        public final void subscribe(Fc.q<? super T> qVar) {
            j<T> jVar;
            loop0: while (true) {
                jVar = this.f29981a.get();
                if (jVar != null) {
                    break;
                }
                j<T> jVar2 = new j<>(this.f29982b.call());
                AtomicReference<j<T>> atomicReference = this.f29981a;
                do {
                    if (atomicReference.compareAndSet(null, jVar2)) {
                        jVar = jVar2;
                        break loop0;
                    }
                } while (atomicReference.get() == null);
            }
            d<T> dVar = new d<>(jVar, qVar);
            qVar.onSubscribe(dVar);
            loop2: while (true) {
                AtomicReference<d[]> atomicReference2 = jVar.f29979c;
                d[] dVarArr = atomicReference2.get();
                if (dVarArr == j.f29976f) {
                    break;
                }
                int length = dVarArr.length;
                d[] dVarArr2 = new d[length + 1];
                System.arraycopy(dVarArr, 0, dVarArr2, 0, length);
                dVarArr2[length] = dVar;
                do {
                    if (atomicReference2.compareAndSet(dVarArr, dVarArr2)) {
                        break loop2;
                    }
                } while (atomicReference2.get() == dVarArr);
            }
            if (dVar.f29968d) {
                jVar.a(dVar);
            } else {
                jVar.f29977a.c(dVar);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$l */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static final class l<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f29983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29984b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TimeUnit f29985c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Fc.r f29986d;

        public l(int i10, long j10, TimeUnit timeUnit, Fc.r rVar) {
            this.f29983a = i10;
            this.f29984b = j10;
            this.f29985c = timeUnit;
            this.f29986d = rVar;
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.b
        public final h<T> call() {
            return new m(this.f29983a, this.f29984b, this.f29985c, this.f29986d);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$m */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static final class m<T> extends a<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Fc.r f29987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f29988d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final TimeUnit f29989e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f29990f;

        public m(int i10, long j10, TimeUnit timeUnit, Fc.r rVar) {
            this.f29987c = rVar;
            this.f29990f = i10;
            this.f29988d = j10;
            this.f29989e = timeUnit;
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.a
        public final Object a(Object obj) {
            this.f29987c.getClass();
            TimeUnit timeUnit = this.f29989e;
            return new Wc.b(obj, Fc.r.b(timeUnit), timeUnit);
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.a
        public final f b() {
            f fVar;
            this.f29987c.getClass();
            long jB = Fc.r.b(this.f29989e) - this.f29988d;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 == null) {
                    break;
                }
                Wc.b bVar = (Wc.b) fVar2.f29971a;
                if (NotificationLite.isComplete(bVar.f9175a) || NotificationLite.isError(bVar.f9175a) || bVar.f9176b > jB) {
                    break;
                }
                fVar3 = fVar2.get();
            }
            return fVar;
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.a
        public final Object e(Object obj) {
            return ((Wc.b) obj).f9175a;
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.a
        public final void g() {
            f fVar;
            this.f29987c.getClass();
            long jB = Fc.r.b(this.f29989e) - this.f29988d;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            int i10 = 0;
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 != null) {
                    int i11 = this.f29963b;
                    if (i11 <= this.f29990f) {
                        if (((Wc.b) fVar2.f29971a).f9176b > jB) {
                            break;
                        }
                        i10++;
                        this.f29963b = i11 - 1;
                        fVar3 = fVar2.get();
                    } else {
                        i10++;
                        this.f29963b = i11 - 1;
                        fVar3 = fVar2.get();
                    }
                } else {
                    break;
                }
            }
            if (i10 != 0) {
                set(fVar);
            }
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.a
        public final void h() {
            f fVar;
            int i10;
            this.f29987c.getClass();
            long jB = Fc.r.b(this.f29989e) - this.f29988d;
            f fVar2 = get();
            f fVar3 = fVar2.get();
            int i11 = 0;
            while (true) {
                f fVar4 = fVar3;
                fVar = fVar2;
                fVar2 = fVar4;
                if (fVar2 == null || (i10 = this.f29963b) <= 1 || ((Wc.b) fVar2.f29971a).f9176b > jB) {
                    break;
                }
                i11++;
                this.f29963b = i10 - 1;
                fVar3 = fVar2.get();
            }
            if (i11 != 0) {
                set(fVar);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$n */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static final class n<T> extends a<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f29991c;

        public n(int i10) {
            this.f29991c = i10;
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.a
        public final void g() {
            if (this.f29963b > this.f29991c) {
                f fVar = get().get();
                this.f29963b--;
                set(fVar);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$o */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static final class o implements b<Object> {
        @Override // io.reactivex.internal.operators.observable.C2913f1.b
        public final h<Object> call() {
            return new p(16);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.f1$p */
    /* JADX INFO: compiled from: ObservableReplay.java */
    public static final class p<T> extends ArrayList<Object> implements h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile int f29992a;

        public p(int i10) {
            super(i10);
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.h
        public final void c(d<T> dVar) {
            if (dVar.getAndIncrement() != 0) {
                return;
            }
            Fc.q<? super T> qVar = dVar.f29966b;
            int iAddAndGet = 1;
            while (!dVar.f29968d) {
                int i10 = this.f29992a;
                Integer num = (Integer) dVar.f29967c;
                int iIntValue = num != null ? num.intValue() : 0;
                while (iIntValue < i10) {
                    if (NotificationLite.accept(get(iIntValue), qVar) || dVar.f29968d) {
                        return;
                    } else {
                        iIntValue++;
                    }
                }
                dVar.f29967c = Integer.valueOf(iIntValue);
                iAddAndGet = dVar.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.h
        public final void d() {
            add(NotificationLite.complete());
            this.f29992a++;
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.h
        public final void error(Throwable th) {
            add(NotificationLite.error(th));
            this.f29992a++;
        }

        @Override // io.reactivex.internal.operators.observable.C2913f1.h
        public final void f(T t10) {
            add(NotificationLite.next(t10));
            this.f29992a++;
        }
    }

    private C2913f1(Fc.o<T> oVar, Fc.o<T> oVar2, AtomicReference<j<T>> atomicReference, b<T> bVar) {
        this.f29961d = oVar;
        this.f29958a = oVar2;
        this.f29959b = atomicReference;
        this.f29960c = bVar;
    }

    public static C2913f1 b(Fc.k kVar, b bVar) {
        AtomicReference atomicReference = new AtomicReference();
        return new C2913f1(new k(atomicReference, bVar), kVar, atomicReference, bVar);
    }

    @Override // Uc.a
    public final void a(Ic.f<? super Gc.b> fVar) {
        j<T> jVar;
        loop0: while (true) {
            AtomicReference<j<T>> atomicReference = this.f29959b;
            jVar = atomicReference.get();
            if (jVar != null && jVar.f29979c.get() != j.f29976f) {
                break;
            }
            j<T> jVar2 = new j<>(this.f29960c.call());
            do {
                if (atomicReference.compareAndSet(jVar, jVar2)) {
                    jVar = jVar2;
                    break loop0;
                }
            } while (atomicReference.get() == jVar);
        }
        AtomicBoolean atomicBoolean = jVar.f29980d;
        boolean z10 = !atomicBoolean.get() && atomicBoolean.compareAndSet(false, true);
        try {
            fVar.accept(jVar);
            if (z10) {
                this.f29958a.subscribe(jVar);
            }
        } catch (Throwable th) {
            if (z10) {
                atomicBoolean.compareAndSet(true, false);
            }
            Hc.b.a(th);
            throw Tc.f.c(th);
        }
    }

    @Override // Gc.b
    public final void dispose() {
        this.f29959b.lazySet(null);
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29961d.subscribe(qVar);
    }
}
