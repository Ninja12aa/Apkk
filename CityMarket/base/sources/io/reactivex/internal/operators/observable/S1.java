package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableWindowBoundary.java */
/* JADX INFO: loaded from: classes3.dex */
public final class S1<T, B> extends AbstractC2896a<T, Fc.k<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<B> f29609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29610c;

    /* JADX INFO: compiled from: ObservableWindowBoundary.java */
    public static final class a<T, B> extends io.reactivex.observers.b<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b<T, B> f29611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29612c;

        public a(b<T, B> bVar) {
            this.f29611b = bVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29612c) {
                return;
            }
            this.f29612c = true;
            b<T, B> bVar = this.f29611b;
            DisposableHelper.dispose(bVar.f29617d);
            bVar.f29622i = true;
            bVar.a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29612c) {
                Vc.a.b(th);
                return;
            }
            this.f29612c = true;
            b<T, B> bVar = this.f29611b;
            DisposableHelper.dispose(bVar.f29617d);
            Tc.b bVar2 = bVar.f29620g;
            bVar2.getClass();
            if (!Tc.f.a(bVar2, th)) {
                Vc.a.b(th);
            } else {
                bVar.f29622i = true;
                bVar.a();
            }
        }

        @Override // Fc.q
        public final void onNext(B b10) {
            if (this.f29612c) {
                return;
            }
            this.f29611b.b();
        }
    }

    /* JADX INFO: compiled from: ObservableWindowBoundary.java */
    public static final class b<T, B> extends AtomicInteger implements Fc.q<T>, Gc.b, Runnable {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final Object f29613k = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Fc.k<T>> f29614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a<T, B> f29616c = new a<>(this);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29617d = new AtomicReference<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicInteger f29618e = new AtomicInteger(1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Qc.a<Object> f29619f = new Qc.a<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Tc.b f29620g = new Tc.b();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final AtomicBoolean f29621h = new AtomicBoolean();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f29622i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Xc.d<T> f29623j;

        public b(Fc.q<? super Fc.k<T>> qVar, int i10) {
            this.f29614a = qVar;
            this.f29615b = i10;
        }

        public final void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            Fc.q<? super Fc.k<T>> qVar = this.f29614a;
            Qc.a<Object> aVar = this.f29619f;
            Tc.b bVar = this.f29620g;
            int iAddAndGet = 1;
            while (this.f29618e.get() != 0) {
                Xc.d<T> dVar = this.f29623j;
                boolean z10 = this.f29622i;
                if (z10 && bVar.get() != null) {
                    aVar.clear();
                    Throwable thB = Tc.f.b(bVar);
                    if (dVar != null) {
                        this.f29623j = null;
                        dVar.onError(thB);
                    }
                    qVar.onError(thB);
                    return;
                }
                Object objPoll = aVar.poll();
                boolean z11 = objPoll == null;
                if (z10 && z11) {
                    bVar.getClass();
                    Throwable thB2 = Tc.f.b(bVar);
                    if (thB2 == null) {
                        if (dVar != null) {
                            this.f29623j = null;
                            dVar.onComplete();
                        }
                        qVar.onComplete();
                        return;
                    }
                    if (dVar != null) {
                        this.f29623j = null;
                        dVar.onError(thB2);
                    }
                    qVar.onError(thB2);
                    return;
                }
                if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != f29613k) {
                    dVar.onNext((T) objPoll);
                } else {
                    if (dVar != null) {
                        this.f29623j = null;
                        dVar.onComplete();
                    }
                    if (!this.f29621h.get()) {
                        Xc.d<T> dVar2 = new Xc.d<>(this.f29615b, this, true);
                        this.f29623j = dVar2;
                        this.f29618e.getAndIncrement();
                        qVar.onNext(dVar2);
                    }
                }
            }
            aVar.clear();
            this.f29623j = null;
        }

        public final void b() {
            this.f29619f.offer(f29613k);
            a();
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f29621h.compareAndSet(false, true)) {
                this.f29616c.dispose();
                if (this.f29618e.decrementAndGet() == 0) {
                    DisposableHelper.dispose(this.f29617d);
                }
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29616c.dispose();
            this.f29622i = true;
            a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29616c.dispose();
            Tc.b bVar = this.f29620g;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
            } else {
                this.f29622i = true;
                a();
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29619f.offer(t10);
            a();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.setOnce(this.f29617d, bVar)) {
                b();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f29618e.decrementAndGet() == 0) {
                DisposableHelper.dispose(this.f29617d);
            }
        }
    }

    public S1(Fc.o<T> oVar, Fc.o<B> oVar2, int i10) {
        super(oVar);
        this.f29609b = oVar2;
        this.f29610c = i10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Fc.k<T>> qVar) {
        b bVar = new b(qVar, this.f29610c);
        qVar.onSubscribe(bVar);
        this.f29609b.subscribe(bVar.f29616c);
        this.f29856a.subscribe(bVar);
    }
}
