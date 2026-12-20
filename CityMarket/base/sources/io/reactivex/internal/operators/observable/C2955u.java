package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableConcatMap.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2955u<T, U> extends AbstractC2896a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Fc.o<? extends U>> f30343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ErrorMode f30345d;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.u$a */
    /* JADX INFO: compiled from: ObservableConcatMap.java */
    public static final class a<T, R> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f30346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.o<? extends R>> f30347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30348c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Tc.b f30349d = new Tc.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C0368a<R> f30350e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f30351f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Kc.f<T> f30352g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Gc.b f30353h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f30354i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile boolean f30355j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public volatile boolean f30356k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f30357l;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableConcatMap.java */
        public static final class C0368a<R> extends AtomicReference<Gc.b> implements Fc.q<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Fc.q<? super R> f30358a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final a<?, R> f30359b;

            public C0368a(Fc.q<? super R> qVar, a<?, R> aVar) {
                this.f30358a = qVar;
                this.f30359b = aVar;
            }

            @Override // Fc.q
            public final void onComplete() {
                a<?, R> aVar = this.f30359b;
                aVar.f30354i = false;
                aVar.a();
            }

            @Override // Fc.q
            public final void onError(Throwable th) {
                a<?, R> aVar = this.f30359b;
                Tc.b bVar = aVar.f30349d;
                bVar.getClass();
                if (!Tc.f.a(bVar, th)) {
                    Vc.a.b(th);
                    return;
                }
                if (!aVar.f30351f) {
                    aVar.f30353h.dispose();
                }
                aVar.f30354i = false;
                aVar.a();
            }

            @Override // Fc.q
            public final void onNext(R r10) {
                this.f30358a.onNext(r10);
            }

            @Override // Fc.q
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.replace(this, bVar);
            }
        }

        public a(Fc.q<? super R> qVar, Ic.n<? super T, ? extends Fc.o<? extends R>> nVar, int i10, boolean z10) {
            this.f30346a = qVar;
            this.f30347b = nVar;
            this.f30348c = i10;
            this.f30351f = z10;
            this.f30350e = new C0368a<>(qVar, this);
        }

        public final void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            Fc.q<? super R> qVar = this.f30346a;
            Kc.f<T> fVar = this.f30352g;
            Tc.b bVar = this.f30349d;
            while (true) {
                if (!this.f30354i) {
                    if (this.f30356k) {
                        fVar.clear();
                        return;
                    }
                    if (!this.f30351f && bVar.get() != null) {
                        fVar.clear();
                        this.f30356k = true;
                        qVar.onError(Tc.f.b(bVar));
                        return;
                    }
                    boolean z10 = this.f30355j;
                    try {
                        T tPoll = fVar.poll();
                        boolean z11 = tPoll == null;
                        if (z10 && z11) {
                            this.f30356k = true;
                            bVar.getClass();
                            Throwable thB = Tc.f.b(bVar);
                            if (thB != null) {
                                qVar.onError(thB);
                                return;
                            } else {
                                qVar.onComplete();
                                return;
                            }
                        }
                        if (!z11) {
                            try {
                                Fc.o<? extends R> oVarApply = this.f30347b.apply(tPoll);
                                io.reactivex.internal.functions.a.b(oVarApply, "The mapper returned a null ObservableSource");
                                Fc.o<? extends R> oVar = oVarApply;
                                if (oVar instanceof Callable) {
                                    try {
                                        A.G.a aVar = (Object) ((Callable) oVar).call();
                                        if (aVar != null && !this.f30356k) {
                                            qVar.onNext(aVar);
                                        }
                                    } catch (Throwable th) {
                                        Hc.b.a(th);
                                        bVar.getClass();
                                        Tc.f.a(bVar, th);
                                    }
                                } else {
                                    this.f30354i = true;
                                    oVar.subscribe(this.f30350e);
                                }
                            } catch (Throwable th2) {
                                Hc.b.a(th2);
                                this.f30356k = true;
                                this.f30353h.dispose();
                                fVar.clear();
                                bVar.getClass();
                                Tc.f.a(bVar, th2);
                                qVar.onError(Tc.f.b(bVar));
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        Hc.b.a(th3);
                        this.f30356k = true;
                        this.f30353h.dispose();
                        bVar.getClass();
                        Tc.f.a(bVar, th3);
                        qVar.onError(Tc.f.b(bVar));
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30356k = true;
            this.f30353h.dispose();
            C0368a<R> c0368a = this.f30350e;
            c0368a.getClass();
            DisposableHelper.dispose(c0368a);
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30355j = true;
            a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f30349d;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
            } else {
                this.f30355j = true;
                a();
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30357l == 0) {
                this.f30352g.offer(t10);
            }
            a();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30353h, bVar)) {
                this.f30353h = bVar;
                if (bVar instanceof Kc.b) {
                    Kc.b bVar2 = (Kc.b) bVar;
                    int iRequestFusion = bVar2.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.f30357l = iRequestFusion;
                        this.f30352g = bVar2;
                        this.f30355j = true;
                        this.f30346a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.f30357l = iRequestFusion;
                        this.f30352g = bVar2;
                        this.f30346a.onSubscribe(this);
                        return;
                    }
                }
                this.f30352g = new Qc.c(this.f30348c);
                this.f30346a.onSubscribe(this);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.u$b */
    /* JADX INFO: compiled from: ObservableConcatMap.java */
    public static final class b<T, U> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super U> f30360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.o<? extends U>> f30361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a<U> f30362c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f30363d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Kc.f<T> f30364e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Gc.b f30365f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f30366g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f30367h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f30368i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f30369j;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.u$b$a */
        /* JADX INFO: compiled from: ObservableConcatMap.java */
        public static final class a<U> extends AtomicReference<Gc.b> implements Fc.q<U> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Fc.q<? super U> f30370a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final b<?, ?> f30371b;

            public a(Fc.q<? super U> qVar, b<?, ?> bVar) {
                this.f30370a = qVar;
                this.f30371b = bVar;
            }

            @Override // Fc.q
            public final void onComplete() {
                b<?, ?> bVar = this.f30371b;
                bVar.f30366g = false;
                bVar.a();
            }

            @Override // Fc.q
            public final void onError(Throwable th) {
                this.f30371b.dispose();
                this.f30370a.onError(th);
            }

            @Override // Fc.q
            public final void onNext(U u10) {
                this.f30370a.onNext(u10);
            }

            @Override // Fc.q
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.set(this, bVar);
            }
        }

        public b(Fc.q<? super U> qVar, Ic.n<? super T, ? extends Fc.o<? extends U>> nVar, int i10) {
            this.f30360a = qVar;
            this.f30361b = nVar;
            this.f30363d = i10;
            this.f30362c = new a<>(qVar, this);
        }

        public final void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.f30367h) {
                if (!this.f30366g) {
                    boolean z10 = this.f30368i;
                    try {
                        T tPoll = this.f30364e.poll();
                        boolean z11 = tPoll == null;
                        if (z10 && z11) {
                            this.f30367h = true;
                            this.f30360a.onComplete();
                            return;
                        }
                        if (!z11) {
                            try {
                                Fc.o<? extends U> oVarApply = this.f30361b.apply(tPoll);
                                io.reactivex.internal.functions.a.b(oVarApply, "The mapper returned a null ObservableSource");
                                Fc.o<? extends U> oVar = oVarApply;
                                this.f30366g = true;
                                oVar.subscribe(this.f30362c);
                            } catch (Throwable th) {
                                Hc.b.a(th);
                                dispose();
                                this.f30364e.clear();
                                this.f30360a.onError(th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        Hc.b.a(th2);
                        dispose();
                        this.f30364e.clear();
                        this.f30360a.onError(th2);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f30364e.clear();
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30367h = true;
            a<U> aVar = this.f30362c;
            aVar.getClass();
            DisposableHelper.dispose(aVar);
            this.f30365f.dispose();
            if (getAndIncrement() == 0) {
                this.f30364e.clear();
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f30368i) {
                return;
            }
            this.f30368i = true;
            a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f30368i) {
                Vc.a.b(th);
                return;
            }
            this.f30368i = true;
            dispose();
            this.f30360a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30368i) {
                return;
            }
            if (this.f30369j == 0) {
                this.f30364e.offer(t10);
            }
            a();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30365f, bVar)) {
                this.f30365f = bVar;
                if (bVar instanceof Kc.b) {
                    Kc.b bVar2 = (Kc.b) bVar;
                    int iRequestFusion = bVar2.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.f30369j = iRequestFusion;
                        this.f30364e = bVar2;
                        this.f30368i = true;
                        this.f30360a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.f30369j = iRequestFusion;
                        this.f30364e = bVar2;
                        this.f30360a.onSubscribe(this);
                        return;
                    }
                }
                this.f30364e = new Qc.c(this.f30363d);
                this.f30360a.onSubscribe(this);
            }
        }
    }

    public C2955u(Fc.o<T> oVar, Ic.n<? super T, ? extends Fc.o<? extends U>> nVar, int i10, ErrorMode errorMode) {
        super(oVar);
        this.f30343b = nVar;
        this.f30345d = errorMode;
        this.f30344c = Math.max(8, i10);
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super U> qVar) {
        Fc.o<T> oVar = this.f29856a;
        Ic.n<? super T, ? extends Fc.o<? extends U>> nVar = this.f30343b;
        if (C2931l1.a(qVar, nVar, oVar)) {
            return;
        }
        ErrorMode errorMode = ErrorMode.IMMEDIATE;
        int i10 = this.f30344c;
        ErrorMode errorMode2 = this.f30345d;
        if (errorMode2 == errorMode) {
            oVar.subscribe(new b(new io.reactivex.observers.d(qVar), nVar, i10));
        } else {
            oVar.subscribe(new a(qVar, nVar, i10, errorMode2 == ErrorMode.END));
        }
    }
}
