package Nc;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableOnBackpressureLatest.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f<T> extends Nc.a<T, T> {

    /* JADX INFO: compiled from: FlowableOnBackpressureLatest.java */
    public static final class a<T> extends AtomicInteger implements Fc.f<T>, Ue.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ue.b<? super T> f5133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ue.c f5134b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f5135c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Throwable f5136d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f5137e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AtomicLong f5138f = new AtomicLong();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AtomicReference<T> f5139g = new AtomicReference<>();

        public a(Ue.b<? super T> bVar) {
            this.f5133a = bVar;
        }

        public final boolean a(boolean z10, boolean z11, Ue.b<?> bVar, AtomicReference<T> atomicReference) {
            if (this.f5137e) {
                atomicReference.lazySet(null);
                return true;
            }
            if (!z10) {
                return false;
            }
            Throwable th = this.f5136d;
            if (th != null) {
                atomicReference.lazySet(null);
                bVar.onError(th);
                return true;
            }
            if (!z11) {
                return false;
            }
            bVar.onComplete();
            return true;
        }

        public final void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Ue.b<? super T> bVar = this.f5133a;
            AtomicLong atomicLong = this.f5138f;
            AtomicReference<T> atomicReference = this.f5139g;
            int iAddAndGet = 1;
            do {
                long j10 = 0;
                while (true) {
                    if (j10 == atomicLong.get()) {
                        break;
                    }
                    boolean z10 = this.f5135c;
                    T andSet = atomicReference.getAndSet(null);
                    boolean z11 = andSet == null;
                    if (a(z10, z11, bVar, atomicReference)) {
                        return;
                    }
                    if (z11) {
                        break;
                    }
                    bVar.onNext(andSet);
                    j10++;
                }
                if (j10 == atomicLong.get()) {
                    if (a(this.f5135c, atomicReference.get() == null, bVar, atomicReference)) {
                        return;
                    }
                }
                if (j10 != 0) {
                    Tc.c.b(atomicLong, j10);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // Ue.c
        public final void cancel() {
            if (this.f5137e) {
                return;
            }
            this.f5137e = true;
            this.f5134b.cancel();
            if (getAndIncrement() == 0) {
                this.f5139g.lazySet(null);
            }
        }

        @Override // Ue.b
        public final void onComplete() {
            this.f5135c = true;
            b();
        }

        @Override // Ue.b
        public final void onError(Throwable th) {
            this.f5136d = th;
            this.f5135c = true;
            b();
        }

        @Override // Ue.b
        public final void onNext(T t10) {
            this.f5139g.lazySet(t10);
            b();
        }

        @Override // Ue.b
        public final void onSubscribe(Ue.c cVar) {
            if (SubscriptionHelper.validate(this.f5134b, cVar)) {
                this.f5134b = cVar;
                this.f5133a.onSubscribe(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // Ue.c
        public final void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                Tc.c.a(this.f5138f, j10);
                b();
            }
        }
    }

    public f(Fc.e<T> eVar) {
        super(eVar);
    }

    @Override // Fc.e
    public final void b(Fc.f fVar) {
        this.f5108b.a(new a(fVar));
    }
}
