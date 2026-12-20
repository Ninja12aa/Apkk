package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableDebounce.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C<T, U> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Fc.o<U>> f29247b;

    /* JADX INFO: compiled from: ObservableDebounce.java */
    public static final class a<T, U> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.o<U>> f29249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29250c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29251d = new AtomicReference<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile long f29252e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f29253f;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.C$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableDebounce.java */
        public static final class C0352a<T, U> extends io.reactivex.observers.b<U> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final a<T, U> f29254b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final long f29255c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final T f29256d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f29257e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final AtomicBoolean f29258f = new AtomicBoolean();

            public C0352a(a<T, U> aVar, long j10, T t10) {
                this.f29254b = aVar;
                this.f29255c = j10;
                this.f29256d = t10;
            }

            public final void a() {
                if (this.f29258f.compareAndSet(false, true)) {
                    a<T, U> aVar = this.f29254b;
                    long j10 = this.f29255c;
                    T t10 = this.f29256d;
                    if (j10 == aVar.f29252e) {
                        aVar.f29248a.onNext(t10);
                    }
                }
            }

            @Override // Fc.q
            public final void onComplete() {
                if (this.f29257e) {
                    return;
                }
                this.f29257e = true;
                a();
            }

            @Override // Fc.q
            public final void onError(Throwable th) {
                if (this.f29257e) {
                    Vc.a.b(th);
                } else {
                    this.f29257e = true;
                    this.f29254b.onError(th);
                }
            }

            @Override // Fc.q
            public final void onNext(U u10) {
                if (this.f29257e) {
                    return;
                }
                this.f29257e = true;
                dispose();
                a();
            }
        }

        public a(Fc.q<? super T> qVar, Ic.n<? super T, ? extends Fc.o<U>> nVar) {
            this.f29248a = qVar;
            this.f29249b = nVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29250c.dispose();
            DisposableHelper.dispose(this.f29251d);
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29253f) {
                return;
            }
            this.f29253f = true;
            AtomicReference<Gc.b> atomicReference = this.f29251d;
            Gc.b bVar = atomicReference.get();
            if (bVar != DisposableHelper.DISPOSED) {
                ((C0352a) bVar).a();
                DisposableHelper.dispose(atomicReference);
                this.f29248a.onComplete();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            DisposableHelper.dispose(this.f29251d);
            this.f29248a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29253f) {
                return;
            }
            long j10 = this.f29252e + 1;
            this.f29252e = j10;
            Gc.b bVar = this.f29251d.get();
            if (bVar != null) {
                bVar.dispose();
            }
            try {
                Fc.o<U> oVarApply = this.f29249b.apply(t10);
                io.reactivex.internal.functions.a.b(oVarApply, "The ObservableSource supplied is null");
                Fc.o<U> oVar = oVarApply;
                C0352a c0352a = new C0352a(this, j10, t10);
                AtomicReference<Gc.b> atomicReference = this.f29251d;
                while (!atomicReference.compareAndSet(bVar, c0352a)) {
                    if (atomicReference.get() != bVar) {
                        return;
                    }
                }
                oVar.subscribe(c0352a);
            } catch (Throwable th) {
                Hc.b.a(th);
                dispose();
                this.f29248a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29250c, bVar)) {
                this.f29250c = bVar;
                this.f29248a.onSubscribe(this);
            }
        }
    }

    public C(Fc.o<T> oVar, Ic.n<? super T, ? extends Fc.o<U>> nVar) {
        super(oVar);
        this.f29247b = nVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(new io.reactivex.observers.d(qVar), this.f29247b));
    }
}
