package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableBufferExactBoundary.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2938o<T, U extends Collection<? super T>, B> extends AbstractC2896a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<B> f30187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Callable<U> f30188c;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.o$a */
    /* JADX INFO: compiled from: ObservableBufferExactBoundary.java */
    public static final class a<T, U extends Collection<? super T>, B> extends io.reactivex.observers.b<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b<T, U, B> f30189b;

        public a(b<T, U, B> bVar) {
            this.f30189b = bVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30189b.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30189b.onError(th);
        }

        @Override // Fc.q
        public final void onNext(B b10) {
            b<T, U, B> bVar = this.f30189b;
            bVar.getClass();
            try {
                U uCall = bVar.f30190g.call();
                io.reactivex.internal.functions.a.b(uCall, "The buffer supplied is null");
                U u10 = uCall;
                synchronized (bVar) {
                    try {
                        U u11 = bVar.f30194k;
                        if (u11 != null) {
                            bVar.f30194k = u10;
                            bVar.d(u11, bVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                Hc.b.a(th2);
                bVar.dispose();
                bVar.f4625b.onError(th2);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.o$b */
    /* JADX INFO: compiled from: ObservableBufferExactBoundary.java */
    public static final class b<T, U extends Collection<? super T>, B> extends Lc.q<T, U, U> implements Gc.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Callable<U> f30190g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Fc.o<B> f30191h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Gc.b f30192i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public a f30193j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public U f30194k;

        public b(Fc.q<? super U> qVar, Callable<U> callable, Fc.o<B> oVar) {
            super(qVar, new Qc.a());
            this.f30190g = callable;
            this.f30191h = oVar;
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
            this.f30193j.dispose();
            this.f30192i.dispose();
            if (b()) {
                this.f4626c.clear();
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            synchronized (this) {
                try {
                    U u10 = this.f30194k;
                    if (u10 == null) {
                        return;
                    }
                    this.f30194k = null;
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
                    U u10 = this.f30194k;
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
            if (DisposableHelper.validate(this.f30192i, bVar)) {
                this.f30192i = bVar;
                try {
                    U uCall = this.f30190g.call();
                    io.reactivex.internal.functions.a.b(uCall, "The buffer supplied is null");
                    this.f30194k = uCall;
                    a aVar = new a(this);
                    this.f30193j = aVar;
                    this.f4625b.onSubscribe(this);
                    if (this.f4627d) {
                        return;
                    }
                    this.f30191h.subscribe(aVar);
                } catch (Throwable th) {
                    Hc.b.a(th);
                    this.f4627d = true;
                    bVar.dispose();
                    EmptyDisposable.error(th, this.f4625b);
                }
            }
        }
    }

    public C2938o(Fc.o<T> oVar, Fc.o<B> oVar2, Callable<U> callable) {
        super(oVar);
        this.f30187b = oVar2;
        this.f30188c = callable;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super U> qVar) {
        this.f29856a.subscribe(new b(new io.reactivex.observers.d(qVar), this.f30188c, this.f30187b));
    }
}
