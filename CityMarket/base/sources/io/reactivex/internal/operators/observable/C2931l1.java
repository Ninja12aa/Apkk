package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableScalarXMap.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2931l1 {

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.l1$a */
    /* JADX INFO: compiled from: ObservableScalarXMap.java */
    public static final class a<T> extends AtomicInteger implements Kc.b<T>, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f30139b;

        public a(Fc.q<? super T> qVar, T t10) {
            this.f30138a = qVar;
            this.f30139b = t10;
        }

        @Override // Kc.f
        public final void clear() {
            lazySet(3);
        }

        @Override // Gc.b
        public final void dispose() {
            set(3);
        }

        @Override // Kc.f
        public final boolean isEmpty() {
            return get() != 1;
        }

        @Override // Kc.f
        public final boolean offer(T t10) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // Kc.f
        public final T poll() {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.f30139b;
        }

        @Override // Kc.c
        public final int requestFusion(int i10) {
            lazySet(1);
            return 1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                T t10 = this.f30139b;
                Fc.q<? super T> qVar = this.f30138a;
                qVar.onNext(t10);
                if (get() == 2) {
                    lazySet(3);
                    qVar.onComplete();
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.l1$b */
    /* JADX INFO: compiled from: ObservableScalarXMap.java */
    public static final class b<T, R> extends Fc.k<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f30140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.o<? extends R>> f30141b;

        public b(T t10, Ic.n<? super T, ? extends Fc.o<? extends R>> nVar) {
            this.f30140a = t10;
            this.f30141b = nVar;
        }

        @Override // Fc.k
        public final void subscribeActual(Fc.q<? super R> qVar) {
            try {
                Fc.o<? extends R> oVarApply = this.f30141b.apply(this.f30140a);
                io.reactivex.internal.functions.a.b(oVarApply, "The mapper returned a null ObservableSource");
                Fc.o<? extends R> oVar = oVarApply;
                if (!(oVar instanceof Callable)) {
                    oVar.subscribe(qVar);
                    return;
                }
                try {
                    Object objCall = ((Callable) oVar).call();
                    if (objCall == null) {
                        EmptyDisposable.complete(qVar);
                        return;
                    }
                    a aVar = new a(qVar, objCall);
                    qVar.onSubscribe(aVar);
                    aVar.run();
                } catch (Throwable th) {
                    Hc.b.a(th);
                    EmptyDisposable.error(th, qVar);
                }
            } catch (Throwable th2) {
                EmptyDisposable.error(th2, qVar);
            }
        }
    }

    private C2931l1() {
        throw new IllegalStateException("No instances!");
    }

    public static boolean a(Fc.q qVar, Ic.n nVar, Fc.o oVar) {
        if (!(oVar instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) oVar).call();
            if (objCall == null) {
                EmptyDisposable.complete((Fc.q<?>) qVar);
                return true;
            }
            try {
                Object objApply = nVar.apply(objCall);
                io.reactivex.internal.functions.a.b(objApply, "The mapper returned a null ObservableSource");
                Fc.o oVar2 = (Fc.o) objApply;
                if (oVar2 instanceof Callable) {
                    try {
                        Object objCall2 = ((Callable) oVar2).call();
                        if (objCall2 == null) {
                            EmptyDisposable.complete((Fc.q<?>) qVar);
                            return true;
                        }
                        a aVar = new a(qVar, objCall2);
                        qVar.onSubscribe(aVar);
                        aVar.run();
                    } catch (Throwable th) {
                        Hc.b.a(th);
                        EmptyDisposable.error(th, (Fc.q<?>) qVar);
                        return true;
                    }
                } else {
                    oVar2.subscribe(qVar);
                }
                return true;
            } catch (Throwable th2) {
                Hc.b.a(th2);
                EmptyDisposable.error(th2, (Fc.q<?>) qVar);
                return true;
            }
        } catch (Throwable th3) {
            Hc.b.a(th3);
            EmptyDisposable.error(th3, (Fc.q<?>) qVar);
            return true;
        }
    }
}
