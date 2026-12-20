package io.reactivex.internal.operators.observable;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableJoin.java */
/* JADX INFO: loaded from: classes3.dex */
public final class F0<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractC2896a<TLeft, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<? extends TRight> f29330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.n<? super TLeft, ? extends Fc.o<TLeftEnd>> f29331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ic.n<? super TRight, ? extends Fc.o<TRightEnd>> f29332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ic.c<? super TLeft, ? super TRight, ? extends R> f29333e;

    /* JADX INFO: compiled from: ObservableJoin.java */
    public static final class a<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Gc.b, C2927k0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f29334a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Ic.n<? super TLeft, ? extends Fc.o<TLeftEnd>> f29340g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Ic.n<? super TRight, ? extends Fc.o<TRightEnd>> f29341h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Ic.c<? super TLeft, ? super TRight, ? extends R> f29342i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f29344k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f29345l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public volatile boolean f29346m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Gc.a f29336c = new Gc.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Qc.c<Object> f29335b = new Qc.c<>(Fc.k.bufferSize());

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final LinkedHashMap f29337d = new LinkedHashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final LinkedHashMap f29338e = new LinkedHashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AtomicReference<Throwable> f29339f = new AtomicReference<>();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AtomicInteger f29343j = new AtomicInteger(2);

        public a(Fc.q<? super R> qVar, Ic.n<? super TLeft, ? extends Fc.o<TLeftEnd>> nVar, Ic.n<? super TRight, ? extends Fc.o<TRightEnd>> nVar2, Ic.c<? super TLeft, ? super TRight, ? extends R> cVar) {
            this.f29334a = qVar;
            this.f29340g = nVar;
            this.f29341h = nVar2;
            this.f29342i = cVar;
        }

        @Override // io.reactivex.internal.operators.observable.C2927k0.b
        public final void a(boolean z10, C2927k0.c cVar) {
            synchronized (this) {
                this.f29335b.a(z10 ? 3 : 4, cVar);
            }
            f();
        }

        @Override // io.reactivex.internal.operators.observable.C2927k0.b
        public final void b(Throwable th) {
            if (Tc.f.a(this.f29339f, th)) {
                f();
            } else {
                Vc.a.b(th);
            }
        }

        @Override // io.reactivex.internal.operators.observable.C2927k0.b
        public final void c(C2927k0.d dVar) {
            this.f29336c.c(dVar);
            this.f29343j.decrementAndGet();
            f();
        }

        @Override // io.reactivex.internal.operators.observable.C2927k0.b
        public final void d(Object obj, boolean z10) {
            synchronized (this) {
                this.f29335b.a(z10 ? 1 : 2, obj);
            }
            f();
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f29346m) {
                return;
            }
            this.f29346m = true;
            this.f29336c.dispose();
            if (getAndIncrement() == 0) {
                this.f29335b.clear();
            }
        }

        @Override // io.reactivex.internal.operators.observable.C2927k0.b
        public final void e(Throwable th) {
            if (!Tc.f.a(this.f29339f, th)) {
                Vc.a.b(th);
            } else {
                this.f29343j.decrementAndGet();
                f();
            }
        }

        public final void f() {
            if (getAndIncrement() != 0) {
                return;
            }
            Qc.c<?> cVar = this.f29335b;
            Fc.q<? super R> qVar = this.f29334a;
            int iAddAndGet = 1;
            while (!this.f29346m) {
                if (this.f29339f.get() != null) {
                    cVar.clear();
                    this.f29336c.dispose();
                    g(qVar);
                    return;
                }
                boolean z10 = this.f29343j.get() == 0;
                Integer num = (Integer) cVar.poll();
                boolean z11 = num == null;
                if (z10 && z11) {
                    this.f29337d.clear();
                    this.f29338e.clear();
                    this.f29336c.dispose();
                    qVar.onComplete();
                    return;
                }
                if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = cVar.poll();
                    if (num == 1) {
                        int i10 = this.f29344k;
                        this.f29344k = i10 + 1;
                        this.f29337d.put(Integer.valueOf(i10), objPoll);
                        try {
                            Fc.o oVarApply = this.f29340g.apply(objPoll);
                            io.reactivex.internal.functions.a.b(oVarApply, "The leftEnd returned a null ObservableSource");
                            Fc.o oVar = oVarApply;
                            C2927k0.c cVar2 = new C2927k0.c(this, true, i10);
                            this.f29336c.a(cVar2);
                            oVar.subscribe(cVar2);
                            if (this.f29339f.get() != null) {
                                cVar.clear();
                                this.f29336c.dispose();
                                g(qVar);
                                return;
                            }
                            Iterator it = this.f29338e.values().iterator();
                            while (it.hasNext()) {
                                try {
                                    R rApply = this.f29342i.apply(objPoll, it.next());
                                    io.reactivex.internal.functions.a.b(rApply, "The resultSelector returned a null value");
                                    qVar.onNext(rApply);
                                } catch (Throwable th) {
                                    h(th, qVar, cVar);
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            h(th2, qVar, cVar);
                            return;
                        }
                    } else if (num == 2) {
                        int i11 = this.f29345l;
                        this.f29345l = i11 + 1;
                        this.f29338e.put(Integer.valueOf(i11), objPoll);
                        try {
                            Fc.o oVarApply2 = this.f29341h.apply(objPoll);
                            io.reactivex.internal.functions.a.b(oVarApply2, "The rightEnd returned a null ObservableSource");
                            Fc.o oVar2 = oVarApply2;
                            C2927k0.c cVar3 = new C2927k0.c(this, false, i11);
                            this.f29336c.a(cVar3);
                            oVar2.subscribe(cVar3);
                            if (this.f29339f.get() != null) {
                                cVar.clear();
                                this.f29336c.dispose();
                                g(qVar);
                                return;
                            }
                            Iterator it2 = this.f29337d.values().iterator();
                            while (it2.hasNext()) {
                                try {
                                    R rApply2 = this.f29342i.apply(it2.next(), objPoll);
                                    io.reactivex.internal.functions.a.b(rApply2, "The resultSelector returned a null value");
                                    qVar.onNext(rApply2);
                                } catch (Throwable th3) {
                                    h(th3, qVar, cVar);
                                    return;
                                }
                            }
                        } catch (Throwable th4) {
                            h(th4, qVar, cVar);
                            return;
                        }
                    } else if (num == 3) {
                        C2927k0.c cVar4 = (C2927k0.c) objPoll;
                        this.f29337d.remove(Integer.valueOf(cVar4.f30108c));
                        this.f29336c.b(cVar4);
                    } else {
                        C2927k0.c cVar5 = (C2927k0.c) objPoll;
                        this.f29338e.remove(Integer.valueOf(cVar5.f30108c));
                        this.f29336c.b(cVar5);
                    }
                }
            }
            cVar.clear();
        }

        public final void g(Fc.q<?> qVar) {
            Throwable thB = Tc.f.b(this.f29339f);
            this.f29337d.clear();
            this.f29338e.clear();
            qVar.onError(thB);
        }

        public final void h(Throwable th, Fc.q<?> qVar, Qc.c<?> cVar) {
            Hc.b.a(th);
            Tc.f.a(this.f29339f, th);
            cVar.clear();
            this.f29336c.dispose();
            g(qVar);
        }
    }

    public F0(Fc.o<TLeft> oVar, Fc.o<? extends TRight> oVar2, Ic.n<? super TLeft, ? extends Fc.o<TLeftEnd>> nVar, Ic.n<? super TRight, ? extends Fc.o<TRightEnd>> nVar2, Ic.c<? super TLeft, ? super TRight, ? extends R> cVar) {
        super(oVar);
        this.f29330b = oVar2;
        this.f29331c = nVar;
        this.f29332d = nVar2;
        this.f29333e = cVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        a aVar = new a(qVar, this.f29331c, this.f29332d, this.f29333e);
        qVar.onSubscribe(aVar);
        C2927k0.d dVar = new C2927k0.d(aVar, true);
        Gc.a aVar2 = aVar.f29336c;
        aVar2.a(dVar);
        C2927k0.d dVar2 = new C2927k0.d(aVar, false);
        aVar2.a(dVar2);
        this.f29856a.subscribe(dVar);
        this.f29330b.subscribe(dVar2);
    }
}
