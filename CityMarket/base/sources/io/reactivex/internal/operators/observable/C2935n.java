package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableBufferBoundarySupplier.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2935n<T, U extends Collection<? super T>, B> extends AbstractC2896a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Callable<? extends Fc.o<B>> f30168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Callable<U> f30169c;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.n$a */
    /* JADX INFO: compiled from: ObservableBufferBoundarySupplier.java */
    public static final class a<T, U extends Collection<? super T>, B> extends io.reactivex.observers.b<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b<T, U, B> f30170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f30171c;

        public a(b<T, U, B> bVar) {
            this.f30170b = bVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f30171c) {
                return;
            }
            this.f30171c = true;
            this.f30170b.f();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f30171c) {
                Vc.a.b(th);
            } else {
                this.f30171c = true;
                this.f30170b.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(B b10) {
            if (this.f30171c) {
                return;
            }
            this.f30171c = true;
            dispose();
            this.f30170b.f();
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.n$b */
    /* JADX INFO: compiled from: ObservableBufferBoundarySupplier.java */
    public static final class b<T, U extends Collection<? super T>, B> extends Lc.q<T, U, U> implements Gc.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Callable<U> f30172g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Callable<? extends Fc.o<B>> f30173h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Gc.b f30174i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AtomicReference<Gc.b> f30175j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public U f30176k;

        public b(Fc.q<? super U> qVar, Callable<U> callable, Callable<? extends Fc.o<B>> callable2) {
            super(qVar, new Qc.a());
            this.f30175j = new AtomicReference<>();
            this.f30172g = callable;
            this.f30173h = callable2;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Lc.q
        public final void a(Fc.q qVar, Object obj) {
            this.f4625b.onNext((Collection) obj);
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f4627d) {
                return;
            }
            this.f4627d = true;
            this.f30174i.dispose();
            DisposableHelper.dispose(this.f30175j);
            if (b()) {
                this.f4626c.clear();
            }
        }

        public final void f() {
            try {
                U uCall = this.f30172g.call();
                io.reactivex.internal.functions.a.b(uCall, "The buffer supplied is null");
                U u10 = uCall;
                try {
                    Fc.o<B> oVarCall = this.f30173h.call();
                    io.reactivex.internal.functions.a.b(oVarCall, "The boundary ObservableSource supplied is null");
                    Fc.o<B> oVar = oVarCall;
                    a aVar = new a(this);
                    if (DisposableHelper.replace(this.f30175j, aVar)) {
                        synchronized (this) {
                            try {
                                U u11 = this.f30176k;
                                if (u11 == null) {
                                    return;
                                }
                                this.f30176k = u10;
                                oVar.subscribe(aVar);
                                d(u11, this);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    Hc.b.a(th2);
                    this.f4627d = true;
                    this.f30174i.dispose();
                    this.f4625b.onError(th2);
                }
            } catch (Throwable th3) {
                Hc.b.a(th3);
                dispose();
                this.f4625b.onError(th3);
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            synchronized (this) {
                try {
                    U u10 = this.f30176k;
                    if (u10 == null) {
                        return;
                    }
                    this.f30176k = null;
                    this.f4626c.offer(u10);
                    this.f4628e = true;
                    if (b()) {
                        Tc.j.b(this.f4626c, this.f4625b, this, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            dispose();
            this.f4625b.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            synchronized (this) {
                try {
                    U u10 = this.f30176k;
                    if (u10 == null) {
                        return;
                    }
                    u10.add(t10);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30174i, bVar)) {
                this.f30174i = bVar;
                Fc.q<? super V> qVar = this.f4625b;
                try {
                    U uCall = this.f30172g.call();
                    io.reactivex.internal.functions.a.b(uCall, "The buffer supplied is null");
                    this.f30176k = uCall;
                    try {
                        Fc.o<B> oVarCall = this.f30173h.call();
                        io.reactivex.internal.functions.a.b(oVarCall, "The boundary ObservableSource supplied is null");
                        Fc.o<B> oVar = oVarCall;
                        a aVar = new a(this);
                        this.f30175j.set(aVar);
                        qVar.onSubscribe(this);
                        if (this.f4627d) {
                            return;
                        }
                        oVar.subscribe(aVar);
                    } catch (Throwable th) {
                        Hc.b.a(th);
                        this.f4627d = true;
                        bVar.dispose();
                        EmptyDisposable.error(th, qVar);
                    }
                } catch (Throwable th2) {
                    Hc.b.a(th2);
                    this.f4627d = true;
                    bVar.dispose();
                    EmptyDisposable.error(th2, qVar);
                }
            }
        }
    }

    public C2935n(Fc.o<T> oVar, Callable<? extends Fc.o<B>> callable, Callable<U> callable2) {
        super(oVar);
        this.f30168b = callable;
        this.f30169c = callable2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super U> qVar) {
        this.f29856a.subscribe(new b(new io.reactivex.observers.d(qVar), this.f30169c, this.f30168b));
    }
}
