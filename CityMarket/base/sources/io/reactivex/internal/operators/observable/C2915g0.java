package io.reactivex.internal.operators.observable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableFromPublisher.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2915g0<T> extends Fc.k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ue.a<? extends T> f29999a;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.g0$a */
    /* JADX INFO: compiled from: ObservableFromPublisher.java */
    public static final class a<T> implements Fc.f<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Ue.c f30001b;

        public a(Fc.q<? super T> qVar) {
            this.f30000a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30001b.cancel();
            this.f30001b = SubscriptionHelper.CANCELLED;
        }

        @Override // Ue.b
        public final void onComplete() {
            this.f30000a.onComplete();
        }

        @Override // Ue.b
        public final void onError(Throwable th) {
            this.f30000a.onError(th);
        }

        @Override // Ue.b
        public final void onNext(T t10) {
            this.f30000a.onNext(t10);
        }

        @Override // Ue.b
        public final void onSubscribe(Ue.c cVar) {
            if (SubscriptionHelper.validate(this.f30001b, cVar)) {
                this.f30001b = cVar;
                this.f30000a.onSubscribe(this);
                cVar.request(Long.MAX_VALUE);
            }
        }
    }

    public C2915g0(Ue.a<? extends T> aVar) {
        this.f29999a = aVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        a aVar = new a(qVar);
        Fc.e eVar = (Fc.e) this.f29999a;
        eVar.getClass();
        eVar.a(aVar);
    }
}
