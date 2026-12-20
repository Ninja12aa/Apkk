package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableMergeWithSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class P0<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.u<? extends T> f29525b;

    /* JADX INFO: compiled from: ObservableMergeWithSingle.java */
    public static final class a<T> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29527b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C0357a<T> f29528c = new C0357a<>(this);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Tc.b f29529d = new Tc.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile Qc.c f29530e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public T f29531f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f29532g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f29533h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile int f29534i;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.P0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableMergeWithSingle.java */
        public static final class C0357a<T> extends AtomicReference<Gc.b> implements Fc.t<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a<T> f29535a;

            public C0357a(a<T> aVar) {
                this.f29535a = aVar;
            }

            @Override // Fc.t, Fc.b, Fc.h
            public final void onError(Throwable th) {
                a<T> aVar = this.f29535a;
                Tc.b bVar = aVar.f29529d;
                bVar.getClass();
                if (!Tc.f.a(bVar, th)) {
                    Vc.a.b(th);
                    return;
                }
                DisposableHelper.dispose(aVar.f29527b);
                if (aVar.getAndIncrement() == 0) {
                    aVar.a();
                }
            }

            @Override // Fc.t, Fc.b, Fc.h
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            @Override // Fc.t, Fc.h
            public final void onSuccess(T t10) {
                a<T> aVar = this.f29535a;
                if (aVar.compareAndSet(0, 1)) {
                    aVar.f29526a.onNext(t10);
                    aVar.f29534i = 2;
                } else {
                    aVar.f29531f = t10;
                    aVar.f29534i = 1;
                    if (aVar.getAndIncrement() != 0) {
                        return;
                    }
                }
                aVar.a();
            }
        }

        public a(Fc.q<? super T> qVar) {
            this.f29526a = qVar;
        }

        public final void a() {
            Fc.q<? super T> qVar = this.f29526a;
            int iAddAndGet = 1;
            while (!this.f29532g) {
                if (this.f29529d.get() != null) {
                    this.f29531f = null;
                    this.f29530e = null;
                    Tc.b bVar = this.f29529d;
                    bVar.getClass();
                    qVar.onError(Tc.f.b(bVar));
                    return;
                }
                int i10 = this.f29534i;
                if (i10 == 1) {
                    T t10 = this.f29531f;
                    this.f29531f = null;
                    this.f29534i = 2;
                    qVar.onNext(t10);
                    i10 = 2;
                }
                boolean z10 = this.f29533h;
                Qc.c cVar = this.f29530e;
                A.G.a.C0000a c0000a = cVar != null ? (Object) cVar.poll() : null;
                boolean z11 = c0000a == null;
                if (z10 && z11 && i10 == 2) {
                    this.f29530e = null;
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
            this.f29531f = null;
            this.f29530e = null;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29532g = true;
            DisposableHelper.dispose(this.f29527b);
            DisposableHelper.dispose(this.f29528c);
            if (getAndIncrement() == 0) {
                this.f29530e = null;
                this.f29531f = null;
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29533h = true;
            if (getAndIncrement() == 0) {
                a();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f29529d;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            DisposableHelper.dispose(this.f29527b);
            if (getAndIncrement() == 0) {
                a();
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (compareAndSet(0, 1)) {
                this.f29526a.onNext(t10);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                Qc.c cVar = this.f29530e;
                if (cVar == null) {
                    cVar = new Qc.c(Fc.k.bufferSize());
                    this.f29530e = cVar;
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
            DisposableHelper.setOnce(this.f29527b, bVar);
        }
    }

    public P0(Fc.k<T> kVar, Fc.u<? extends T> uVar) {
        super(kVar);
        this.f29525b = uVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        a aVar = new a(qVar);
        qVar.onSubscribe(aVar);
        this.f29856a.subscribe(aVar);
        this.f29525b.a(aVar.f29528c);
    }
}
