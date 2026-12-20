package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSkipLastTimed.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2960v1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f30396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f30397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fc.r f30398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f30400f;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.v1$a */
    /* JADX INFO: compiled from: ObservableSkipLastTimed.java */
    public static final class a<T> extends AtomicInteger implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f30402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TimeUnit f30403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Fc.r f30404d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Qc.c<Object> f30405e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f30406f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Gc.b f30407g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f30408h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f30409i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Throwable f30410j;

        public a(Fc.q<? super T> qVar, long j10, TimeUnit timeUnit, Fc.r rVar, int i10, boolean z10) {
            this.f30401a = qVar;
            this.f30402b = j10;
            this.f30403c = timeUnit;
            this.f30404d = rVar;
            this.f30405e = new Qc.c<>(i10);
            this.f30406f = z10;
        }

        public final void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            Fc.q<? super T> qVar = this.f30401a;
            Qc.c<Object> cVar = this.f30405e;
            boolean z10 = this.f30406f;
            TimeUnit timeUnit = this.f30403c;
            Fc.r rVar = this.f30404d;
            long j10 = this.f30402b;
            int iAddAndGet = 1;
            while (!this.f30408h) {
                boolean z11 = this.f30409i;
                Long l9 = (Long) cVar.b();
                boolean z12 = l9 == null;
                rVar.getClass();
                long jB = Fc.r.b(timeUnit);
                if (!z12 && l9.longValue() > jB - j10) {
                    z12 = true;
                }
                if (z11) {
                    if (!z10) {
                        Throwable th = this.f30410j;
                        if (th != null) {
                            this.f30405e.clear();
                            qVar.onError(th);
                            return;
                        } else if (z12) {
                            qVar.onComplete();
                            return;
                        }
                    } else if (z12) {
                        Throwable th2 = this.f30410j;
                        if (th2 != null) {
                            qVar.onError(th2);
                            return;
                        } else {
                            qVar.onComplete();
                            return;
                        }
                    }
                }
                if (z12) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    cVar.poll();
                    qVar.onNext(cVar.poll());
                }
            }
            this.f30405e.clear();
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f30408h) {
                return;
            }
            this.f30408h = true;
            this.f30407g.dispose();
            if (getAndIncrement() == 0) {
                this.f30405e.clear();
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30409i = true;
            a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30410j = th;
            this.f30409i = true;
            a();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f30404d.getClass();
            this.f30405e.a(Long.valueOf(Fc.r.b(this.f30403c)), t10);
            a();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30407g, bVar)) {
                this.f30407g = bVar;
                this.f30401a.onSubscribe(this);
            }
        }
    }

    public C2960v1(Fc.o<T> oVar, long j10, TimeUnit timeUnit, Fc.r rVar, int i10, boolean z10) {
        super(oVar);
        this.f30396b = j10;
        this.f30397c = timeUnit;
        this.f30398d = rVar;
        this.f30399e = i10;
        this.f30400f = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f30396b, this.f30397c, this.f30398d, this.f30399e, this.f30400f));
    }
}
