package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableWindowBoundarySupplier.java */
/* JADX INFO: loaded from: classes3.dex */
public final class U1<T, B> extends AbstractC2896a<T, Fc.k<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Callable<? extends Fc.o<B>> f29658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29659c;

    /* JADX INFO: compiled from: ObservableWindowBoundarySupplier.java */
    public static final class a<T, B> extends io.reactivex.observers.b<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b<T, B> f29660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29661c;

        public a(b<T, B> bVar) {
            this.f29660b = bVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29661c) {
                return;
            }
            this.f29661c = true;
            b<T, B> bVar = this.f29660b;
            bVar.f29672i.dispose();
            bVar.f29673j = true;
            bVar.b();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29661c) {
                Vc.a.b(th);
                return;
            }
            this.f29661c = true;
            b<T, B> bVar = this.f29660b;
            bVar.f29672i.dispose();
            Tc.b bVar2 = bVar.f29669f;
            bVar2.getClass();
            if (!Tc.f.a(bVar2, th)) {
                Vc.a.b(th);
            } else {
                bVar.f29673j = true;
                bVar.b();
            }
        }

        @Override // Fc.q
        public final void onNext(B b10) {
            if (this.f29661c) {
                return;
            }
            this.f29661c = true;
            dispose();
            b<T, B> bVar = this.f29660b;
            AtomicReference<a<T, B>> atomicReference = bVar.f29666c;
            while (!atomicReference.compareAndSet(this, null) && atomicReference.get() == this) {
            }
            bVar.f29668e.offer(b.f29663m);
            bVar.b();
        }
    }

    /* JADX INFO: compiled from: ObservableWindowBoundarySupplier.java */
    public static final class b<T, B> extends AtomicInteger implements Fc.q<T>, Gc.b, Runnable {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a<Object, Object> f29662l = new a<>(null);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final Object f29663m = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Fc.k<T>> f29664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReference<a<T, B>> f29666c = new AtomicReference<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicInteger f29667d = new AtomicInteger(1);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Qc.a<Object> f29668e = new Qc.a<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Tc.b f29669f = new Tc.b();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AtomicBoolean f29670g = new AtomicBoolean();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Callable<? extends Fc.o<B>> f29671h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Gc.b f29672i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f29673j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Xc.d<T> f29674k;

        public b(Fc.q<? super Fc.k<T>> qVar, int i10, Callable<? extends Fc.o<B>> callable) {
            this.f29664a = qVar;
            this.f29665b = i10;
            this.f29671h = callable;
        }

        public final void a() {
            AtomicReference<a<T, B>> atomicReference = this.f29666c;
            a<Object, Object> aVar = f29662l;
            a<T, B> andSet = atomicReference.getAndSet((a<T, B>) aVar);
            if (andSet == null || andSet == aVar) {
                return;
            }
            andSet.dispose();
        }

        public final void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Fc.q<? super Fc.k<T>> qVar = this.f29664a;
            Qc.a<Object> aVar = this.f29668e;
            Tc.b bVar = this.f29669f;
            int iAddAndGet = 1;
            while (this.f29667d.get() != 0) {
                Xc.d<T> dVar = this.f29674k;
                boolean z10 = this.f29673j;
                if (z10 && bVar.get() != null) {
                    aVar.clear();
                    Throwable thB = Tc.f.b(bVar);
                    if (dVar != null) {
                        this.f29674k = null;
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
                            this.f29674k = null;
                            dVar.onComplete();
                        }
                        qVar.onComplete();
                        return;
                    }
                    if (dVar != null) {
                        this.f29674k = null;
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
                } else if (objPoll != f29663m) {
                    dVar.onNext((T) objPoll);
                } else {
                    if (dVar != null) {
                        this.f29674k = null;
                        dVar.onComplete();
                    }
                    if (!this.f29670g.get()) {
                        Xc.d<T> dVar2 = new Xc.d<>(this.f29665b, this, true);
                        this.f29674k = dVar2;
                        this.f29667d.getAndIncrement();
                        try {
                            Fc.o<B> oVarCall = this.f29671h.call();
                            io.reactivex.internal.functions.a.b(oVarCall, "The other Callable returned a null ObservableSource");
                            Fc.o<B> oVar = oVarCall;
                            a<T, B> aVar2 = new a<>(this);
                            AtomicReference<a<T, B>> atomicReference = this.f29666c;
                            do {
                                if (atomicReference.compareAndSet(null, aVar2)) {
                                    oVar.subscribe(aVar2);
                                    qVar.onNext(dVar2);
                                    break;
                                }
                            } while (atomicReference.get() == null);
                        } catch (Throwable th) {
                            Hc.b.a(th);
                            bVar.getClass();
                            Tc.f.a(bVar, th);
                            this.f29673j = true;
                        }
                    }
                }
            }
            aVar.clear();
            this.f29674k = null;
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f29670g.compareAndSet(false, true)) {
                a();
                if (this.f29667d.decrementAndGet() == 0) {
                    this.f29672i.dispose();
                }
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            a();
            this.f29673j = true;
            b();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            a();
            Tc.b bVar = this.f29669f;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
            } else {
                this.f29673j = true;
                b();
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29668e.offer(t10);
            b();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29672i, bVar)) {
                this.f29672i = bVar;
                this.f29664a.onSubscribe(this);
                this.f29668e.offer(f29663m);
                b();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f29667d.decrementAndGet() == 0) {
                this.f29672i.dispose();
            }
        }
    }

    public U1(Fc.o<T> oVar, Callable<? extends Fc.o<B>> callable, int i10) {
        super(oVar);
        this.f29658b = callable;
        this.f29659c = i10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Fc.k<T>> qVar) {
        this.f29856a.subscribe(new b(qVar, this.f29659c, this.f29658b));
    }
}
