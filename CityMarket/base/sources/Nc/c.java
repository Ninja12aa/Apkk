package Nc;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableOnBackpressureBuffer.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c<T> extends Nc.a<T, T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ic.a f5115f;

    /* JADX INFO: compiled from: FlowableOnBackpressureBuffer.java */
    public static final class a<T> extends Sc.a<T> implements Fc.f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ue.b<? super T> f5116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Kc.e<T> f5117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f5118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Ic.a f5119d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Ue.c f5120e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f5121f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f5122g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Throwable f5123h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final AtomicLong f5124i = new AtomicLong();

        public a(Ue.b<? super T> bVar, int i10, boolean z10, boolean z11, Ic.a aVar) {
            this.f5116a = bVar;
            this.f5119d = aVar;
            this.f5118c = z11;
            this.f5117b = z10 ? new Qc.c<>(i10) : new Qc.b<>(i10);
        }

        public final boolean a(boolean z10, boolean z11, Ue.b<? super T> bVar) {
            if (this.f5121f) {
                this.f5117b.clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            if (this.f5118c) {
                if (!z11) {
                    return false;
                }
                Throwable th = this.f5123h;
                if (th != null) {
                    bVar.onError(th);
                } else {
                    bVar.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f5123h;
            if (th2 != null) {
                this.f5117b.clear();
                bVar.onError(th2);
                return true;
            }
            if (!z11) {
                return false;
            }
            bVar.onComplete();
            return true;
        }

        public final void b() {
            if (getAndIncrement() == 0) {
                Kc.e<T> eVar = this.f5117b;
                Ue.b<? super T> bVar = this.f5116a;
                int iAddAndGet = 1;
                while (!a(this.f5122g, eVar.isEmpty(), bVar)) {
                    long j10 = this.f5124i.get();
                    long j11 = 0;
                    while (j11 != j10) {
                        boolean z10 = this.f5122g;
                        T tPoll = eVar.poll();
                        boolean z11 = tPoll == null;
                        if (a(z10, z11, bVar)) {
                            return;
                        }
                        if (z11) {
                            break;
                        }
                        bVar.onNext(tPoll);
                        j11++;
                    }
                    if (j11 == j10 && a(this.f5122g, eVar.isEmpty(), bVar)) {
                        return;
                    }
                    if (j11 != 0 && j10 != Long.MAX_VALUE) {
                        this.f5124i.addAndGet(-j11);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // Ue.c
        public final void cancel() {
            if (this.f5121f) {
                return;
            }
            this.f5121f = true;
            this.f5120e.cancel();
            if (getAndIncrement() == 0) {
                this.f5117b.clear();
            }
        }

        @Override // Kc.f
        public final void clear() {
            this.f5117b.clear();
        }

        @Override // Kc.f
        public final boolean isEmpty() {
            return this.f5117b.isEmpty();
        }

        @Override // Ue.b
        public final void onComplete() {
            this.f5122g = true;
            b();
        }

        @Override // Ue.b
        public final void onError(Throwable th) {
            this.f5123h = th;
            this.f5122g = true;
            b();
        }

        @Override // Ue.b
        public final void onNext(T t10) {
            if (this.f5117b.offer(t10)) {
                b();
                return;
            }
            this.f5120e.cancel();
            Hc.c cVar = new Hc.c("Buffer is full");
            try {
                this.f5119d.run();
            } catch (Throwable th) {
                Hc.b.a(th);
                cVar.initCause(th);
            }
            onError(cVar);
        }

        @Override // Ue.b
        public final void onSubscribe(Ue.c cVar) {
            if (SubscriptionHelper.validate(this.f5120e, cVar)) {
                this.f5120e = cVar;
                this.f5116a.onSubscribe(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // Kc.f
        public final T poll() {
            return this.f5117b.poll();
        }

        @Override // Ue.c
        public final void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                Tc.c.a(this.f5124i, j10);
                b();
            }
        }
    }

    public c(Fc.e<T> eVar, int i10, boolean z10, boolean z11, Ic.a aVar) {
        super(eVar);
        this.f5112c = i10;
        this.f5113d = z10;
        this.f5114e = z11;
        this.f5115f = aVar;
    }

    @Override // Fc.e
    public final void b(Fc.f fVar) {
        this.f5108b.a(new a(fVar, this.f5112c, this.f5113d, this.f5114e, this.f5115f));
    }
}
