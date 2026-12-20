package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ObservableUsing.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Q1<T, D> extends Fc.k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Callable<? extends D> f29549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super D, ? extends Fc.o<? extends T>> f29550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.f<? super D> f29551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29552d;

    /* JADX INFO: compiled from: ObservableUsing.java */
    public static final class a<T, D> extends AtomicBoolean implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final D f29554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ic.f<? super D> f29555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f29556d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Gc.b f29557e;

        public a(Fc.q<? super T> qVar, D d10, Ic.f<? super D> fVar, boolean z10) {
            this.f29553a = qVar;
            this.f29554b = d10;
            this.f29555c = fVar;
            this.f29556d = z10;
        }

        public final void a() {
            if (compareAndSet(false, true)) {
                try {
                    this.f29555c.accept(this.f29554b);
                } catch (Throwable th) {
                    Hc.b.a(th);
                    Vc.a.b(th);
                }
            }
        }

        @Override // Gc.b
        public final void dispose() {
            a();
            this.f29557e.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            boolean z10 = this.f29556d;
            Fc.q<? super T> qVar = this.f29553a;
            if (!z10) {
                qVar.onComplete();
                this.f29557e.dispose();
                a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f29555c.accept(this.f29554b);
                } catch (Throwable th) {
                    Hc.b.a(th);
                    qVar.onError(th);
                    return;
                }
            }
            this.f29557e.dispose();
            qVar.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            boolean z10 = this.f29556d;
            Fc.q<? super T> qVar = this.f29553a;
            if (!z10) {
                qVar.onError(th);
                this.f29557e.dispose();
                a();
                return;
            }
            if (compareAndSet(false, true)) {
                try {
                    this.f29555c.accept(this.f29554b);
                } catch (Throwable th2) {
                    Hc.b.a(th2);
                    th = new Hc.a(th, th2);
                }
            }
            this.f29557e.dispose();
            qVar.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29553a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29557e, bVar)) {
                this.f29557e = bVar;
                this.f29553a.onSubscribe(this);
            }
        }
    }

    public Q1(Callable<? extends D> callable, Ic.n<? super D, ? extends Fc.o<? extends T>> nVar, Ic.f<? super D> fVar, boolean z10) {
        this.f29549a = callable;
        this.f29550b = nVar;
        this.f29551c = fVar;
        this.f29552d = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        Ic.f<? super D> fVar = this.f29551c;
        try {
            D dCall = this.f29549a.call();
            try {
                Fc.o<? extends T> oVarApply = this.f29550b.apply(dCall);
                io.reactivex.internal.functions.a.b(oVarApply, "The sourceSupplier returned a null ObservableSource");
                oVarApply.subscribe(new a(qVar, dCall, fVar, this.f29552d));
            } catch (Throwable th) {
                Hc.b.a(th);
                try {
                    fVar.accept(dCall);
                    EmptyDisposable.error(th, qVar);
                } catch (Throwable th2) {
                    Hc.b.a(th2);
                    EmptyDisposable.error(new Hc.a(th, th2), qVar);
                }
            }
        } catch (Throwable th3) {
            Hc.b.a(th3);
            EmptyDisposable.error(th3, qVar);
        }
    }
}
