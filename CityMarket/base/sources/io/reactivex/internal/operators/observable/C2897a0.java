package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableFlatMapSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2897a0<T, R> extends AbstractC2896a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Fc.u<? extends R>> f29857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29858c;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.a0$a */
    /* JADX INFO: compiled from: ObservableFlatMapSingle.java */
    public static final class a<T, R> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f29859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f29860b;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.u<? extends R>> f29864f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Gc.b f29866h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f29867i;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Gc.a f29861c = new Gc.a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Tc.b f29863e = new Tc.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicInteger f29862d = new AtomicInteger(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AtomicReference<Qc.c<R>> f29865g = new AtomicReference<>();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableFlatMapSingle.java */
        public final class C0363a extends AtomicReference<Gc.b> implements Fc.t<R>, Gc.b {
            public C0363a() {
            }

            @Override // Gc.b
            public final void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // Fc.t, Fc.b, Fc.h
            public final void onError(Throwable th) {
                a aVar = a.this;
                Gc.a aVar2 = aVar.f29861c;
                aVar2.c(this);
                Tc.b bVar = aVar.f29863e;
                bVar.getClass();
                if (!Tc.f.a(bVar, th)) {
                    Vc.a.b(th);
                    return;
                }
                if (!aVar.f29860b) {
                    aVar.f29866h.dispose();
                    aVar2.dispose();
                }
                aVar.f29862d.decrementAndGet();
                if (aVar.getAndIncrement() == 0) {
                    aVar.a();
                }
            }

            @Override // Fc.t, Fc.b, Fc.h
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
            @Override // Fc.t, Fc.h
            public final void onSuccess(R r10) {
                AtomicReference<Qc.c<R>> atomicReference;
                Qc.c<R> cVar;
                Qc.c<R> cVar2;
                a aVar = a.this;
                aVar.f29861c.c(this);
                if (aVar.get() == 0) {
                    if (aVar.compareAndSet(0, 1)) {
                        aVar.f29859a.onNext(r10);
                        boolean z10 = aVar.f29862d.decrementAndGet() == 0;
                        Qc.c<R> cVar3 = aVar.f29865g.get();
                        if (z10 && (cVar3 == null || cVar3.isEmpty())) {
                            Tc.b bVar = aVar.f29863e;
                            bVar.getClass();
                            Throwable thB = Tc.f.b(bVar);
                            if (thB != null) {
                                aVar.f29859a.onError(thB);
                                return;
                            } else {
                                aVar.f29859a.onComplete();
                                return;
                            }
                        }
                        if (aVar.decrementAndGet() == 0) {
                            return;
                        }
                    } else {
                        loop0: while (true) {
                            atomicReference = aVar.f29865g;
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
                        aVar.f29862d.decrementAndGet();
                        if (aVar.getAndIncrement() != 0) {
                            return;
                        }
                    }
                } else {
                    loop0: while (true) {
                        atomicReference = aVar.f29865g;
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
                        aVar.f29862d.decrementAndGet();
                        if (aVar.getAndIncrement() != 0) {
                            return;
                        }
                    }
                }
                aVar.a();
            }
        }

        public a(Fc.q<? super R> qVar, Ic.n<? super T, ? extends Fc.u<? extends R>> nVar, boolean z10) {
            this.f29859a = qVar;
            this.f29864f = nVar;
            this.f29860b = z10;
        }

        public final void a() {
            Fc.q<? super R> qVar = this.f29859a;
            AtomicInteger atomicInteger = this.f29862d;
            AtomicReference<Qc.c<R>> atomicReference = this.f29865g;
            int iAddAndGet = 1;
            while (!this.f29867i) {
                if (!this.f29860b && this.f29863e.get() != null) {
                    Tc.b bVar = this.f29863e;
                    bVar.getClass();
                    Throwable thB = Tc.f.b(bVar);
                    Qc.c<R> cVar = this.f29865g.get();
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
                    Tc.b bVar2 = this.f29863e;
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
            Qc.c<R> cVar3 = this.f29865g.get();
            if (cVar3 != null) {
                cVar3.clear();
            }
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29867i = true;
            this.f29866h.dispose();
            this.f29861c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29862d.decrementAndGet();
            if (getAndIncrement() == 0) {
                a();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29862d.decrementAndGet();
            Tc.b bVar = this.f29863e;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            if (!this.f29860b) {
                this.f29861c.dispose();
            }
            if (getAndIncrement() == 0) {
                a();
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            try {
                Fc.u<? extends R> uVarApply = this.f29864f.apply(t10);
                io.reactivex.internal.functions.a.b(uVarApply, "The mapper returned a null SingleSource");
                Fc.u<? extends R> uVar = uVarApply;
                this.f29862d.getAndIncrement();
                C0363a c0363a = new C0363a();
                if (this.f29867i || !this.f29861c.a(c0363a)) {
                    return;
                }
                uVar.a(c0363a);
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f29866h.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29866h, bVar)) {
                this.f29866h = bVar;
                this.f29859a.onSubscribe(this);
            }
        }
    }

    public C2897a0(Fc.o<T> oVar, Ic.n<? super T, ? extends Fc.u<? extends R>> nVar, boolean z10) {
        super(oVar);
        this.f29857b = nVar;
        this.f29858c = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29857b, this.f29858c));
    }
}
