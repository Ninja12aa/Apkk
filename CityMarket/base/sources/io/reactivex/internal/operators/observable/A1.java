package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableSwitchMap.java */
/* JADX INFO: loaded from: classes3.dex */
public final class A1<T, R> extends AbstractC2896a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Fc.o<? extends R>> f29218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29220d;

    /* JADX INFO: compiled from: ObservableSwitchMap.java */
    public static final class a<T, R> extends AtomicReference<Gc.b> implements Fc.q<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T, R> f29221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f29223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile Kc.f<R> f29224d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f29225e;

        public a(b<T, R> bVar, long j10, int i10) {
            this.f29221a = bVar;
            this.f29222b = j10;
            this.f29223c = i10;
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29222b == this.f29221a.f29236j) {
                this.f29225e = true;
                this.f29221a.b();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            b<T, R> bVar = this.f29221a;
            bVar.getClass();
            if (this.f29222b == bVar.f29236j) {
                Tc.b bVar2 = bVar.f29231e;
                bVar2.getClass();
                if (Tc.f.a(bVar2, th)) {
                    if (!bVar.f29230d) {
                        bVar.f29234h.dispose();
                    }
                    this.f29225e = true;
                    bVar.b();
                    return;
                }
            }
            Vc.a.b(th);
        }

        @Override // Fc.q
        public final void onNext(R r10) {
            if (this.f29222b == this.f29221a.f29236j) {
                if (r10 != null) {
                    this.f29224d.offer(r10);
                }
                this.f29221a.b();
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                if (bVar instanceof Kc.b) {
                    Kc.b bVar2 = (Kc.b) bVar;
                    int iRequestFusion = bVar2.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.f29224d = bVar2;
                        this.f29225e = true;
                        this.f29221a.b();
                        return;
                    } else if (iRequestFusion == 2) {
                        this.f29224d = bVar2;
                        return;
                    }
                }
                this.f29224d = new Qc.c(this.f29223c);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableSwitchMap.java */
    public static final class b<T, R> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a<Object, Object> f29226k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f29227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.o<? extends R>> f29228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f29229c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f29230d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f29232f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f29233g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Gc.b f29234h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile long f29236j;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final AtomicReference<a<T, R>> f29235i = new AtomicReference<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Tc.b f29231e = new Tc.b();

        static {
            a<Object, Object> aVar = new a<>(null, -1L, 1);
            f29226k = aVar;
            DisposableHelper.dispose(aVar);
        }

        public b(Fc.q<? super R> qVar, Ic.n<? super T, ? extends Fc.o<? extends R>> nVar, int i10, boolean z10) {
            this.f29227a = qVar;
            this.f29228b = nVar;
            this.f29229c = i10;
            this.f29230d = z10;
        }

        public final void a() {
            a<T, R> andSet;
            AtomicReference<a<T, R>> atomicReference = this.f29235i;
            a<T, R> aVar = atomicReference.get();
            a<Object, Object> aVar2 = f29226k;
            if (aVar == aVar2 || (andSet = atomicReference.getAndSet((a<T, R>) aVar2)) == aVar2 || andSet == null) {
                return;
            }
            DisposableHelper.dispose(andSet);
        }

        /* JADX WARN: Code duplicated, block: B:115:0x0120 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:122:0x000f A[SYNTHETIC] */
        public final void b() {
            Kc.f<R> fVar;
            A.G.a.C0000a c0000aPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            Fc.q<? super R> qVar = this.f29227a;
            AtomicReference<a<T, R>> atomicReference = this.f29235i;
            boolean z10 = this.f29230d;
            int iAddAndGet = 1;
            while (!this.f29233g) {
                if (this.f29232f) {
                    boolean z11 = atomicReference.get() == null;
                    if (z10) {
                        if (z11) {
                            Throwable th = this.f29231e.get();
                            if (th != null) {
                                qVar.onError(th);
                                return;
                            } else {
                                qVar.onComplete();
                                return;
                            }
                        }
                    } else if (this.f29231e.get() != null) {
                        Tc.b bVar = this.f29231e;
                        bVar.getClass();
                        qVar.onError(Tc.f.b(bVar));
                        return;
                    } else if (z11) {
                        qVar.onComplete();
                        return;
                    }
                }
                a<T, R> aVar = atomicReference.get();
                if (aVar != null && (fVar = aVar.f29224d) != null) {
                    if (aVar.f29225e) {
                        boolean zIsEmpty = fVar.isEmpty();
                        if (z10) {
                            if (zIsEmpty) {
                                while (!atomicReference.compareAndSet(aVar, null) && atomicReference.get() == aVar) {
                                }
                            }
                        } else if (this.f29231e.get() != null) {
                            Tc.b bVar2 = this.f29231e;
                            bVar2.getClass();
                            qVar.onError(Tc.f.b(bVar2));
                            return;
                        } else if (zIsEmpty) {
                            while (!atomicReference.compareAndSet(aVar, null) && atomicReference.get() == aVar) {
                            }
                        }
                    }
                    boolean z12 = false;
                    while (!this.f29233g) {
                        if (aVar == atomicReference.get()) {
                            if (!z10 && this.f29231e.get() != null) {
                                Tc.b bVar3 = this.f29231e;
                                bVar3.getClass();
                                qVar.onError(Tc.f.b(bVar3));
                                return;
                            }
                            boolean z13 = aVar.f29225e;
                            try {
                                c0000aPoll = fVar.poll();
                            } catch (Throwable th2) {
                                Hc.b.a(th2);
                                Tc.b bVar4 = this.f29231e;
                                bVar4.getClass();
                                Tc.f.a(bVar4, th2);
                                while (!atomicReference.compareAndSet(aVar, null) && atomicReference.get() == aVar) {
                                }
                                if (z10) {
                                    DisposableHelper.dispose(aVar);
                                } else {
                                    a();
                                    this.f29234h.dispose();
                                    this.f29232f = true;
                                }
                                z12 = true;
                                c0000aPoll = null;
                            }
                            boolean z14 = c0000aPoll == null;
                            if (z13 && z14) {
                                while (!atomicReference.compareAndSet(aVar, null) && atomicReference.get() == aVar) {
                                }
                            } else if (!z14) {
                                qVar.onNext(c0000aPoll);
                            }
                            if (z12) {
                                continue;
                            }
                        }
                        z12 = true;
                        if (z12) {
                            continue;
                        }
                    }
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f29233g) {
                return;
            }
            this.f29233g = true;
            this.f29234h.dispose();
            a();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29232f) {
                return;
            }
            this.f29232f = true;
            b();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (!this.f29232f) {
                Tc.b bVar = this.f29231e;
                bVar.getClass();
                if (Tc.f.a(bVar, th)) {
                    if (!this.f29230d) {
                        a();
                    }
                    this.f29232f = true;
                    b();
                    return;
                }
            }
            Vc.a.b(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            long j10 = this.f29236j + 1;
            this.f29236j = j10;
            a<T, R> aVar = this.f29235i.get();
            if (aVar != null) {
                DisposableHelper.dispose(aVar);
            }
            try {
                Fc.o<? extends R> oVarApply = this.f29228b.apply(t10);
                io.reactivex.internal.functions.a.b(oVarApply, "The ObservableSource returned is null");
                Fc.o<? extends R> oVar = oVarApply;
                a<T, R> aVar2 = new a<>(this, j10, this.f29229c);
                while (true) {
                    a<T, R> aVar3 = this.f29235i.get();
                    if (aVar3 == f29226k) {
                        return;
                    }
                    AtomicReference<a<T, R>> atomicReference = this.f29235i;
                    do {
                        if (atomicReference.compareAndSet(aVar3, aVar2)) {
                            oVar.subscribe(aVar2);
                            return;
                        }
                    } while (atomicReference.get() == aVar3);
                }
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f29234h.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29234h, bVar)) {
                this.f29234h = bVar;
                this.f29227a.onSubscribe(this);
            }
        }
    }

    public A1(Fc.o<T> oVar, Ic.n<? super T, ? extends Fc.o<? extends R>> nVar, int i10, boolean z10) {
        super(oVar);
        this.f29218b = nVar;
        this.f29219c = i10;
        this.f29220d = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        Fc.o<T> oVar = this.f29856a;
        Ic.n<? super T, ? extends Fc.o<? extends R>> nVar = this.f29218b;
        if (C2931l1.a(qVar, nVar, oVar)) {
            return;
        }
        oVar.subscribe(new b(qVar, nVar, this.f29219c, this.f29220d));
    }
}
