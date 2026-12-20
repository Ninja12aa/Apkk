package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: ObservableTakeLastTimed.java */
/* JADX INFO: loaded from: classes3.dex */
public final class E1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeUnit f29301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fc.r f29302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f29303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f29304g;

    /* JADX INFO: compiled from: ObservableTakeLastTimed.java */
    public static final class a<T> extends AtomicBoolean implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f29307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final TimeUnit f29308d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Fc.r f29309e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Qc.c<Object> f29310f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f29311g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Gc.b f29312h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f29313i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Throwable f29314j;

        public a(Fc.q<? super T> qVar, long j10, long j11, TimeUnit timeUnit, Fc.r rVar, int i10, boolean z10) {
            this.f29305a = qVar;
            this.f29306b = j10;
            this.f29307c = j11;
            this.f29308d = timeUnit;
            this.f29309e = rVar;
            this.f29310f = new Qc.c<>(i10);
            this.f29311g = z10;
        }

        public final void a() {
            Throwable th;
            if (compareAndSet(false, true)) {
                Fc.q<? super T> qVar = this.f29305a;
                Qc.c<Object> cVar = this.f29310f;
                boolean z10 = this.f29311g;
                while (!this.f29313i) {
                    if (!z10 && (th = this.f29314j) != null) {
                        cVar.clear();
                        qVar.onError(th);
                        return;
                    }
                    Object objPoll = cVar.poll();
                    if (objPoll == null) {
                        Throwable th2 = this.f29314j;
                        if (th2 != null) {
                            qVar.onError(th2);
                            return;
                        } else {
                            qVar.onComplete();
                            return;
                        }
                    }
                    Object objPoll2 = cVar.poll();
                    long jLongValue = ((Long) objPoll).longValue();
                    Fc.r rVar = this.f29309e;
                    TimeUnit timeUnit = this.f29308d;
                    rVar.getClass();
                    if (jLongValue >= Fc.r.b(timeUnit) - this.f29307c) {
                        qVar.onNext(objPoll2);
                    }
                }
                cVar.clear();
            }
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f29313i) {
                return;
            }
            this.f29313i = true;
            this.f29312h.dispose();
            if (compareAndSet(false, true)) {
                this.f29310f.clear();
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29314j = th;
            a();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            long j10;
            long j11;
            this.f29309e.getClass();
            long jB = Fc.r.b(this.f29308d);
            long j12 = this.f29306b;
            boolean z10 = j12 == Long.MAX_VALUE;
            Long lValueOf = Long.valueOf(jB);
            Qc.c<Object> cVar = this.f29310f;
            cVar.a(lValueOf, t10);
            while (!cVar.isEmpty()) {
                if (((Long) cVar.b()).longValue() > jB - this.f29307c) {
                    if (z10) {
                        return;
                    }
                    AtomicLong atomicLong = cVar.f6356h;
                    long j13 = atomicLong.get();
                    while (true) {
                        j10 = cVar.f6349a.get();
                        j11 = atomicLong.get();
                        if (j13 == j11) {
                            break;
                        } else {
                            j13 = j11;
                        }
                    }
                    if ((((int) (j10 - j11)) >> 1) <= j12) {
                        return;
                    }
                }
                cVar.poll();
                cVar.poll();
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29312h, bVar)) {
                this.f29312h = bVar;
                this.f29305a.onSubscribe(this);
            }
        }
    }

    public E1(Fc.o<T> oVar, long j10, long j11, TimeUnit timeUnit, Fc.r rVar, int i10, boolean z10) {
        super(oVar);
        this.f29299b = j10;
        this.f29300c = j11;
        this.f29301d = timeUnit;
        this.f29302e = rVar;
        this.f29303f = i10;
        this.f29304g = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29299b, this.f29300c, this.f29301d, this.f29302e, this.f29303f, this.f29304g));
    }
}
