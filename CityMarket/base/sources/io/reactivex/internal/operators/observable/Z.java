package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableFlatMapMaybe.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Z<T, R> extends AbstractC2896a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Fc.i<? extends R>> f29829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29830c;

    /* JADX INFO: compiled from: ObservableFlatMapMaybe.java */
    public static final class a<T, R> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f29831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f29832b;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.i<? extends R>> f29836f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Gc.b f29838h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f29839i;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Gc.a f29833c = new Gc.a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Tc.b f29835e = new Tc.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicInteger f29834d = new AtomicInteger(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AtomicReference<Qc.c<R>> f29837g = new AtomicReference<>();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.Z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableFlatMapMaybe.java */
        public final class C0362a extends AtomicReference<Gc.b> implements Fc.h<R>, Gc.b {
            public C0362a() {
            }

            @Override // Gc.b
            public final void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // Fc.h
            public final void onComplete() {
                a aVar = a.this;
                aVar.f29833c.c(this);
                int i10 = aVar.get();
                AtomicInteger atomicInteger = aVar.f29834d;
                if (i10 == 0) {
                    if (aVar.compareAndSet(0, 1)) {
                        boolean z10 = atomicInteger.decrementAndGet() == 0;
                        Qc.c<R> cVar = aVar.f29837g.get();
                        if (!z10 || (cVar != null && !cVar.isEmpty())) {
                            if (aVar.decrementAndGet() == 0) {
                                return;
                            }
                            aVar.a();
                            return;
                        }
                        Tc.b bVar = aVar.f29835e;
                        bVar.getClass();
                        Throwable thB = Tc.f.b(bVar);
                        Fc.q<? super R> qVar = aVar.f29831a;
                        if (thB != null) {
                            qVar.onError(thB);
                            return;
                        } else {
                            qVar.onComplete();
                            return;
                        }
                    }
                }
                atomicInteger.decrementAndGet();
                if (aVar.getAndIncrement() == 0) {
                    aVar.a();
                }
            }

            @Override // Fc.h
            public final void onError(Throwable th) {
                a aVar = a.this;
                Gc.a aVar2 = aVar.f29833c;
                aVar2.c(this);
                Tc.b bVar = aVar.f29835e;
                bVar.getClass();
                if (!Tc.f.a(bVar, th)) {
                    Vc.a.b(th);
                    return;
                }
                if (!aVar.f29832b) {
                    aVar.f29838h.dispose();
                    aVar2.dispose();
                }
                aVar.f29834d.decrementAndGet();
                if (aVar.getAndIncrement() == 0) {
                    aVar.a();
                }
            }

            @Override // Fc.h
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }

            /* JADX WARN: Code duplicated, block: B:24:0x005f  */
            /* JADX WARN: Code duplicated, block: B:39:0x0088  */
            /* JADX WARN: Code duplicated, block: B:42:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:44:0x005d A[EDGE_INSN: B:44:0x005d->B:23:0x005d BREAK  A[LOOP:0: B:21:0x0053->B:47:?], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:45:0x005d A[EDGE_INSN: B:45:0x005d->B:23:0x005d BREAK  A[LOOP:0: B:21:0x0053->B:47:?, LOOP_LABEL: LOOP:0: B:21:0x0053->B:47:?], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:46:? A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
            @Override // Fc.h
            public final void onSuccess(R r10) {
                AtomicReference<Qc.c<R>> atomicReference;
                Qc.c<R> cVar;
                Qc.c<R> cVar2;
                a aVar = a.this;
                aVar.f29833c.c(this);
                if (aVar.get() == 0) {
                    if (aVar.compareAndSet(0, 1)) {
                        aVar.f29831a.onNext(r10);
                        boolean z10 = aVar.f29834d.decrementAndGet() == 0;
                        Qc.c<R> cVar3 = aVar.f29837g.get();
                        if (z10 && (cVar3 == null || cVar3.isEmpty())) {
                            Tc.b bVar = aVar.f29835e;
                            bVar.getClass();
                            Throwable thB = Tc.f.b(bVar);
                            if (thB != null) {
                                aVar.f29831a.onError(thB);
                                return;
                            } else {
                                aVar.f29831a.onComplete();
                                return;
                            }
                        }
                        if (aVar.decrementAndGet() == 0) {
                            return;
                        }
                    } else {
                        loop0: while (true) {
                            atomicReference = aVar.f29837g;
                            cVar = atomicReference.get();
                            if (cVar != null) {
                                break;
                            }
                            cVar = new Qc.c<>(Fc.k.bufferSize());
                            do {
                                if (atomicReference.compareAndSet(null, cVar)) {
                                    break loop0;
                                }
                            } while (atomicReference.get() == null);
                        }
                        cVar2 = cVar;
                        synchronized (cVar2) {
                            cVar2.offer(r10);
                        }
                        aVar.f29834d.decrementAndGet();
                        if (aVar.getAndIncrement() != 0) {
                            return;
                        }
                    }
                } else {
                    loop0: while (true) {
                        atomicReference = aVar.f29837g;
                        cVar = atomicReference.get();
                        if (cVar != null) {
                            break;
                            break;
                        }
                        cVar = new Qc.c<>(Fc.k.bufferSize());
                        do {
                            if (atomicReference.compareAndSet(null, cVar)) {
                                break loop0;
                                break loop0;
                            }
                        } while (atomicReference.get() == null);
                    }
                    cVar2 = cVar;
                    synchronized (cVar2) {
                        cVar2.offer(r10);
                        aVar.f29834d.decrementAndGet();
                        if (aVar.getAndIncrement() != 0) {
                            return;
                        }
                    }
                }
                aVar.a();
            }
        }

        public a(Fc.q<? super R> qVar, Ic.n<? super T, ? extends Fc.i<? extends R>> nVar, boolean z10) {
            this.f29831a = qVar;
            this.f29836f = nVar;
            this.f29832b = z10;
        }

        public final void a() {
            Fc.q<? super R> qVar = this.f29831a;
            AtomicInteger atomicInteger = this.f29834d;
            AtomicReference<Qc.c<R>> atomicReference = this.f29837g;
            int iAddAndGet = 1;
            while (!this.f29839i) {
                if (!this.f29832b && this.f29835e.get() != null) {
                    Tc.b bVar = this.f29835e;
                    bVar.getClass();
                    Throwable thB = Tc.f.b(bVar);
                    Qc.c<R> cVar = this.f29837g.get();
                    if (cVar != null) {
                        cVar.clear();
                    }
                    qVar.onError(thB);
                    return;
                }
                boolean z10 = atomicInteger.get() == 0;
                Qc.c<R> cVar2 = atomicReference.get();
                A.G.a.C0000a c0000aPoll = cVar2 != null ? cVar2.poll() : null;
                boolean z11 = c0000aPoll == null;
                if (z10 && z11) {
                    Tc.b bVar2 = this.f29835e;
                    bVar2.getClass();
                    Throwable thB2 = Tc.f.b(bVar2);
                    if (thB2 != null) {
                        qVar.onError(thB2);
                        return;
                    } else {
                        qVar.onComplete();
                        return;
                    }
                }
                if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    qVar.onNext(c0000aPoll);
                }
            }
            Qc.c<R> cVar3 = this.f29837g.get();
            if (cVar3 != null) {
                cVar3.clear();
            }
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29839i = true;
            this.f29838h.dispose();
            this.f29833c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29834d.decrementAndGet();
            if (getAndIncrement() == 0) {
                a();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29834d.decrementAndGet();
            Tc.b bVar = this.f29835e;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            if (!this.f29832b) {
                this.f29833c.dispose();
            }
            if (getAndIncrement() == 0) {
                a();
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            try {
                Fc.i<? extends R> iVarApply = this.f29836f.apply(t10);
                io.reactivex.internal.functions.a.b(iVarApply, "The mapper returned a null MaybeSource");
                Fc.i<? extends R> iVar = iVarApply;
                this.f29834d.getAndIncrement();
                C0362a c0362a = new C0362a();
                if (this.f29839i || !this.f29833c.a(c0362a)) {
                    return;
                }
                iVar.a(c0362a);
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f29838h.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29838h, bVar)) {
                this.f29838h = bVar;
                this.f29831a.onSubscribe(this);
            }
        }
    }

    public Z(Fc.o<T> oVar, Ic.n<? super T, ? extends Fc.i<? extends R>> nVar, boolean z10) {
        super(oVar);
        this.f29829b = nVar;
        this.f29830c = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29829b, this.f29830c));
    }
}
