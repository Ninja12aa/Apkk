package Nc;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableOnBackpressureDrop.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d<T> extends Nc.a<T, T> implements Ic.f<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.f<? super T> f5125c;

    /* JADX INFO: compiled from: FlowableOnBackpressureDrop.java */
    public static final class a<T> extends AtomicLong implements Fc.f<T>, Ue.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ue.b<? super T> f5126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.f<? super T> f5127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ue.c f5128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f5129d;

        public a(Ue.b<? super T> bVar, Ic.f<? super T> fVar) {
            this.f5126a = bVar;
            this.f5127b = fVar;
        }

        @Override // Ue.c
        public final void cancel() {
            this.f5128c.cancel();
        }

        @Override // Ue.b
        public final void onComplete() {
            if (this.f5129d) {
                return;
            }
            this.f5129d = true;
            this.f5126a.onComplete();
        }

        @Override // Ue.b
        public final void onError(Throwable th) {
            if (this.f5129d) {
                Vc.a.b(th);
            } else {
                this.f5129d = true;
                this.f5126a.onError(th);
            }
        }

        @Override // Ue.b
        public final void onNext(T t10) {
            if (this.f5129d) {
                return;
            }
            if (get() != 0) {
                this.f5126a.onNext(t10);
                Tc.c.b(this, 1L);
                return;
            }
            try {
                this.f5127b.accept(t10);
            } catch (Throwable th) {
                Hc.b.a(th);
                cancel();
                onError(th);
            }
        }

        @Override // Ue.b
        public final void onSubscribe(Ue.c cVar) {
            if (SubscriptionHelper.validate(this.f5128c, cVar)) {
                this.f5128c = cVar;
                this.f5126a.onSubscribe(this);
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

    public d(Fc.e<T> eVar) {
        super(eVar);
        this.f5125c = this;
    }

    public d(Fc.e<T> eVar, Ic.f<? super T> fVar) {
        super(eVar);
        this.f5125c = fVar;
    }

    @Override // Ic.f
    public final void accept(T t10) {
    }

    @Override // Fc.e
    public final void b(Fc.f fVar) {
        this.f5108b.a(new a(fVar, this.f5125c));
    }
}
