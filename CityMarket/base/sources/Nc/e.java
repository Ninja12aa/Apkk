package Nc;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableOnBackpressureError.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e<T> extends Nc.a<T, T> {

    /* JADX INFO: compiled from: FlowableOnBackpressureError.java */
    public static final class a<T> extends AtomicLong implements Fc.f<T>, Ue.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ue.b<? super T> f5130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ue.c f5131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f5132c;

        public a(Ue.b<? super T> bVar) {
            this.f5130a = bVar;
        }

        @Override // Ue.c
        public final void cancel() {
            this.f5131b.cancel();
        }

        @Override // Ue.b
        public final void onComplete() {
            if (this.f5132c) {
                return;
            }
            this.f5132c = true;
            this.f5130a.onComplete();
        }

        @Override // Ue.b
        public final void onError(Throwable th) {
            if (this.f5132c) {
                Vc.a.b(th);
            } else {
                this.f5132c = true;
                this.f5130a.onError(th);
            }
        }

        @Override // Ue.b
        public final void onNext(T t10) {
            if (this.f5132c) {
                return;
            }
            if (get() == 0) {
                onError(new Hc.c("could not emit value due to lack of requests"));
            } else {
                this.f5130a.onNext(t10);
                Tc.c.b(this, 1L);
            }
        }

        @Override // Ue.b
        public final void onSubscribe(Ue.c cVar) {
            if (SubscriptionHelper.validate(this.f5131b, cVar)) {
                this.f5131b = cVar;
                this.f5130a.onSubscribe(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // Ue.c
        public final void request(long j10) {
            if (SubscriptionHelper.validate(j10)) {
                Tc.c.a(this, j10);
            }
        }
    }

    public e(Fc.e<T> eVar) {
        super(eVar);
    }

    @Override // Fc.e
    public final void b(Fc.f fVar) {
        this.f5108b.a(new a(fVar));
    }
}
