package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ErrorMode;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableConcatMapEager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2958v<T, R> extends AbstractC2896a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Fc.o<? extends R>> f30377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ErrorMode f30378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30380e;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.v$a */
    /* JADX INFO: compiled from: ObservableConcatMapEager.java */
    public static final class a<T, R> extends AtomicInteger implements Fc.q<T>, Gc.b, Lc.o<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f30381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.o<? extends R>> f30382b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30383c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f30384d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ErrorMode f30385e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Tc.b f30386f = new Tc.b();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ArrayDeque<Lc.n<R>> f30387g = new ArrayDeque<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Kc.f<T> f30388h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Gc.b f30389i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f30390j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f30391k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public volatile boolean f30392l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Lc.n<R> f30393m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f30394n;

        public a(Fc.q<? super R> qVar, Ic.n<? super T, ? extends Fc.o<? extends R>> nVar, int i10, int i11, ErrorMode errorMode) {
            this.f30381a = qVar;
            this.f30382b = nVar;
            this.f30383c = i10;
            this.f30384d = i11;
            this.f30385e = errorMode;
        }

        public final void a() {
            Lc.n<R> nVar = this.f30393m;
            if (nVar != null) {
                DisposableHelper.dispose(nVar);
            }
            while (true) {
                Lc.n<R> nVarPoll = this.f30387g.poll();
                if (nVarPoll == null) {
                    return;
                } else {
                    DisposableHelper.dispose(nVarPoll);
                }
            }
        }

        public final void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Kc.f<T> fVar = this.f30388h;
            ArrayDeque<Lc.n<R>> arrayDeque = this.f30387g;
            Fc.q<? super R> qVar = this.f30381a;
            ErrorMode errorMode = this.f30385e;
            int iAddAndGet = 1;
            while (true) {
                int i10 = this.f30394n;
                while (i10 != this.f30383c) {
                    if (this.f30392l) {
                        fVar.clear();
                        a();
                        return;
                    }
                    if (errorMode == ErrorMode.IMMEDIATE && this.f30386f.get() != null) {
                        fVar.clear();
                        a();
                        Tc.b bVar = this.f30386f;
                        bVar.getClass();
                        qVar.onError(Tc.f.b(bVar));
                        return;
                    }
                    try {
                        T tPoll = fVar.poll();
                        if (tPoll == null) {
                            break;
                        }
                        Fc.o<? extends R> oVarApply = this.f30382b.apply(tPoll);
                        io.reactivex.internal.functions.a.b(oVarApply, "The mapper returned a null ObservableSource");
                        Fc.o<? extends R> oVar = oVarApply;
                        Lc.n<R> nVar = new Lc.n<>(this, this.f30384d);
                        arrayDeque.offer(nVar);
                        oVar.subscribe(nVar);
                        i10++;
                    } catch (Throwable th) {
                        Hc.b.a(th);
                        this.f30389i.dispose();
                        fVar.clear();
                        a();
                        Tc.b bVar2 = this.f30386f;
                        bVar2.getClass();
                        Tc.f.a(bVar2, th);
                        Tc.b bVar3 = this.f30386f;
                        bVar3.getClass();
                        qVar.onError(Tc.f.b(bVar3));
                        return;
                    }
                }
                this.f30394n = i10;
                if (this.f30392l) {
                    fVar.clear();
                    a();
                    return;
                }
                if (errorMode == ErrorMode.IMMEDIATE && this.f30386f.get() != null) {
                    fVar.clear();
                    a();
                    Tc.b bVar4 = this.f30386f;
                    bVar4.getClass();
                    qVar.onError(Tc.f.b(bVar4));
                    return;
                }
                Lc.n<R> nVar2 = this.f30393m;
                if (nVar2 == null) {
                    if (errorMode == ErrorMode.BOUNDARY && this.f30386f.get() != null) {
                        fVar.clear();
                        a();
                        Tc.b bVar5 = this.f30386f;
                        bVar5.getClass();
                        qVar.onError(Tc.f.b(bVar5));
                        return;
                    }
                    boolean z10 = this.f30390j;
                    Lc.n<R> nVarPoll = arrayDeque.poll();
                    boolean z11 = nVarPoll == null;
                    if (z10 && z11) {
                        if (this.f30386f.get() == null) {
                            qVar.onComplete();
                            return;
                        }
                        fVar.clear();
                        a();
                        Tc.b bVar6 = this.f30386f;
                        bVar6.getClass();
                        qVar.onError(Tc.f.b(bVar6));
                        return;
                    }
                    if (!z11) {
                        this.f30393m = nVarPoll;
                    }
                    nVar2 = nVarPoll;
                }
                if (nVar2 != null) {
                    Kc.f<R> fVar2 = nVar2.f4618c;
                    while (true) {
                        if (this.f30392l) {
                            fVar.clear();
                            a();
                            return;
                        }
                        boolean z12 = nVar2.f4619d;
                        if (errorMode == ErrorMode.IMMEDIATE && this.f30386f.get() != null) {
                            fVar.clear();
                            a();
                            Tc.b bVar7 = this.f30386f;
                            bVar7.getClass();
                            qVar.onError(Tc.f.b(bVar7));
                            return;
                        }
                        try {
                            R rPoll = fVar2.poll();
                            boolean z13 = rPoll == null;
                            if (z12 && z13) {
                                this.f30393m = null;
                                this.f30394n--;
                            } else if (!z13) {
                                qVar.onNext(rPoll);
                            }
                        } catch (Throwable th2) {
                            Hc.b.a(th2);
                            Tc.b bVar8 = this.f30386f;
                            bVar8.getClass();
                            Tc.f.a(bVar8, th2);
                            this.f30393m = null;
                            this.f30394n--;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30392l = true;
            if (getAndIncrement() == 0) {
                this.f30388h.clear();
                a();
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30390j = true;
            b();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f30386f;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
            } else {
                this.f30390j = true;
                b();
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30391k == 0) {
                this.f30388h.offer(t10);
            }
            b();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30389i, bVar)) {
                this.f30389i = bVar;
                if (bVar instanceof Kc.b) {
                    Kc.b bVar2 = (Kc.b) bVar;
                    int iRequestFusion = bVar2.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.f30391k = iRequestFusion;
                        this.f30388h = bVar2;
                        this.f30390j = true;
                        this.f30381a.onSubscribe(this);
                        b();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.f30391k = iRequestFusion;
                        this.f30388h = bVar2;
                        this.f30381a.onSubscribe(this);
                        return;
                    }
                }
                this.f30388h = new Qc.c(this.f30384d);
                this.f30381a.onSubscribe(this);
            }
        }
    }

    public C2958v(Fc.o<T> oVar, Ic.n<? super T, ? extends Fc.o<? extends R>> nVar, ErrorMode errorMode, int i10, int i11) {
        super(oVar);
        this.f30377b = nVar;
        this.f30378c = errorMode;
        this.f30379d = i10;
        this.f30380e = i11;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f30377b, this.f30379d, this.f30380e, this.f30378c));
    }
}
