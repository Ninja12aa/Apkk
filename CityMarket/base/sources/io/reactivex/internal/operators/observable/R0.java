package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableObserveOn.java */
/* JADX INFO: loaded from: classes3.dex */
public final class R0<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.r f29558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29560d;

    /* JADX INFO: compiled from: ObservableObserveOn.java */
    public static final class a<T> extends Lc.b<T> implements Fc.q<T>, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fc.r.c f29562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f29563c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f29564d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Kc.f<T> f29565e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Gc.b f29566f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Throwable f29567g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f29568h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f29569i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f29570j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f29571k;

        public a(Fc.q<? super T> qVar, Fc.r.c cVar, boolean z10, int i10) {
            this.f29561a = qVar;
            this.f29562b = cVar;
            this.f29563c = z10;
            this.f29564d = i10;
        }

        public final boolean a(boolean z10, boolean z11, Fc.q<? super T> qVar) {
            if (this.f29569i) {
                this.f29565e.clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            Throwable th = this.f29567g;
            if (this.f29563c) {
                if (!z11) {
                    return false;
                }
                if (th != null) {
                    qVar.onError(th);
                } else {
                    qVar.onComplete();
                }
                this.f29562b.dispose();
                return true;
            }
            if (th != null) {
                this.f29565e.clear();
                qVar.onError(th);
                this.f29562b.dispose();
                return true;
            }
            if (!z11) {
                return false;
            }
            qVar.onComplete();
            this.f29562b.dispose();
            return true;
        }

        @Override // Kc.f
        public final void clear() {
            this.f29565e.clear();
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f29569i) {
                return;
            }
            this.f29569i = true;
            this.f29566f.dispose();
            this.f29562b.dispose();
            if (getAndIncrement() == 0) {
                this.f29565e.clear();
            }
        }

        @Override // Kc.f
        public final boolean isEmpty() {
            return this.f29565e.isEmpty();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29568h) {
                return;
            }
            this.f29568h = true;
            if (getAndIncrement() == 0) {
                this.f29562b.b(this);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29568h) {
                Vc.a.b(th);
                return;
            }
            this.f29567g = th;
            this.f29568h = true;
            if (getAndIncrement() == 0) {
                this.f29562b.b(this);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29568h) {
                return;
            }
            if (this.f29570j != 2) {
                this.f29565e.offer(t10);
            }
            if (getAndIncrement() == 0) {
                this.f29562b.b(this);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29566f, bVar)) {
                this.f29566f = bVar;
                if (bVar instanceof Kc.b) {
                    Kc.b bVar2 = (Kc.b) bVar;
                    int iRequestFusion = bVar2.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.f29570j = iRequestFusion;
                        this.f29565e = bVar2;
                        this.f29568h = true;
                        this.f29561a.onSubscribe(this);
                        if (getAndIncrement() == 0) {
                            this.f29562b.b(this);
                            return;
                        }
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.f29570j = iRequestFusion;
                        this.f29565e = bVar2;
                        this.f29561a.onSubscribe(this);
                        return;
                    }
                }
                this.f29565e = new Qc.c(this.f29564d);
                this.f29561a.onSubscribe(this);
            }
        }

        @Override // Kc.f
        public final T poll() {
            return this.f29565e.poll();
        }

        @Override // Kc.c
        public final int requestFusion(int i10) {
            this.f29571k = true;
            return 2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int iAddAndGet = 1;
            if (this.f29571k) {
                while (!this.f29569i) {
                    boolean z10 = this.f29568h;
                    Throwable th = this.f29567g;
                    if (!this.f29563c && z10 && th != null) {
                        this.f29561a.onError(th);
                        this.f29562b.dispose();
                        return;
                    }
                    this.f29561a.onNext(null);
                    if (z10) {
                        Throwable th2 = this.f29567g;
                        if (th2 != null) {
                            this.f29561a.onError(th2);
                        } else {
                            this.f29561a.onComplete();
                        }
                        this.f29562b.dispose();
                        return;
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
                return;
            }
            Kc.f<T> fVar = this.f29565e;
            Fc.q<? super T> qVar = this.f29561a;
            int iAddAndGet2 = 1;
            while (!a(this.f29568h, fVar.isEmpty(), qVar)) {
                while (true) {
                    boolean z11 = this.f29568h;
                    try {
                        T tPoll = fVar.poll();
                        boolean z12 = tPoll == null;
                        if (a(z11, z12, qVar)) {
                            return;
                        }
                        if (z12) {
                            break;
                        } else {
                            qVar.onNext(tPoll);
                        }
                    } catch (Throwable th3) {
                        Hc.b.a(th3);
                        this.f29566f.dispose();
                        fVar.clear();
                        qVar.onError(th3);
                        this.f29562b.dispose();
                        return;
                    }
                }
                iAddAndGet2 = addAndGet(-iAddAndGet2);
                if (iAddAndGet2 == 0) {
                    return;
                }
            }
        }
    }

    public R0(Fc.o<T> oVar, Fc.r rVar, boolean z10, int i10) {
        super(oVar);
        this.f29558b = rVar;
        this.f29559c = z10;
        this.f29560d = i10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        Fc.r rVar = this.f29558b;
        boolean z10 = rVar instanceof Rc.m;
        Fc.o<T> oVar = this.f29856a;
        if (z10) {
            oVar.subscribe(qVar);
        } else {
            oVar.subscribe(new a(qVar, rVar.a(), this.f29559c, this.f29560d));
        }
    }
}
