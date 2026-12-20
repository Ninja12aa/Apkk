package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableMergeWithMaybe.java */
/* JADX INFO: loaded from: classes3.dex */
public final class O0<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.i<? extends T> f29499b;

    /* JADX INFO: compiled from: ObservableMergeWithMaybe.java */
    public static final class a<T> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29501b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C0356a<T> f29502c = new C0356a<>(this);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Tc.b f29503d = new Tc.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile Qc.c f29504e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public T f29505f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f29506g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f29507h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile int f29508i;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.O0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableMergeWithMaybe.java */
        public static final class C0356a<T> extends AtomicReference<Gc.b> implements Fc.h<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a<T> f29509a;

            public C0356a(a<T> aVar) {
                this.f29509a = aVar;
            }

            @Override // Fc.h
            public final void onComplete() {
                a<T> aVar = this.f29509a;
                aVar.f29508i = 2;
                if (aVar.getAndIncrement() == 0) {
                    aVar.a();
                }
            }

            @Override // Fc.h
            public final void onError(Throwable th) {
                a<T> aVar = this.f29509a;
                Tc.b bVar = aVar.f29503d;
                bVar.getClass();
                if (!Tc.f.a(bVar, th)) {
                    Vc.a.b(th);
                    return;
                }
                DisposableHelper.dispose(aVar.f29501b);
                if (aVar.getAndIncrement() == 0) {
                    aVar.a();
                }
            }

            @Override // Fc.h
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // Fc.h
            public final void onSuccess(T t10) {
                a<T> aVar = this.f29509a;
                if (aVar.compareAndSet(0, 1)) {
                    aVar.f29500a.onNext(t10);
                    aVar.f29508i = 2;
                } else {
                    aVar.f29505f = t10;
                    aVar.f29508i = 1;
                    if (aVar.getAndIncrement() != 0) {
                        return;
                    }
                }
                aVar.a();
            }
        }

        public a(Fc.q<? super T> qVar) {
            this.f29500a = qVar;
        }

        public final void a() {
            Fc.q<? super T> qVar = this.f29500a;
            int iAddAndGet = 1;
            while (!this.f29506g) {
                if (this.f29503d.get() != null) {
                    this.f29505f = null;
                    this.f29504e = null;
                    Tc.b bVar = this.f29503d;
                    bVar.getClass();
                    qVar.onError(Tc.f.b(bVar));
                    return;
                }
                int i10 = this.f29508i;
                if (i10 == 1) {
                    T t10 = this.f29505f;
                    this.f29505f = null;
                    this.f29508i = 2;
                    qVar.onNext(t10);
                    i10 = 2;
                }
                boolean z10 = this.f29507h;
                Qc.c cVar = this.f29504e;
                A.G.a.C0000a c0000a = cVar != null ? (Object) cVar.poll() : null;
                boolean z11 = c0000a == null;
                if (z10 && z11 && i10 == 2) {
                    this.f29504e = null;
                    qVar.onComplete();
                    return;
                } else if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    qVar.onNext(c0000a);
                }
            }
            this.f29505f = null;
            this.f29504e = null;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29506g = true;
            DisposableHelper.dispose(this.f29501b);
            DisposableHelper.dispose(this.f29502c);
            if (getAndIncrement() == 0) {
                this.f29504e = null;
                this.f29505f = null;
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29507h = true;
            if (getAndIncrement() == 0) {
                a();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f29503d;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            DisposableHelper.dispose(this.f29501b);
            if (getAndIncrement() == 0) {
                a();
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (compareAndSet(0, 1)) {
                this.f29500a.onNext(t10);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                Qc.c cVar = this.f29504e;
                if (cVar == null) {
                    cVar = new Qc.c(Fc.k.bufferSize());
                    this.f29504e = cVar;
                }
                cVar.offer(t10);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            a();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f29501b, bVar);
        }
    }

    public O0(Fc.k<T> kVar, Fc.i<? extends T> iVar) {
        super(kVar);
        this.f29499b = iVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        a aVar = new a(qVar);
        qVar.onSubscribe(aVar);
        this.f29856a.subscribe(aVar);
        this.f29499b.a(aVar.f29502c);
    }
}
