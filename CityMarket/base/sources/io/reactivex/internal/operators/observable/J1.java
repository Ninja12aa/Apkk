package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ObservableTimeInterval.java */
/* JADX INFO: loaded from: classes3.dex */
public final class J1<T> extends AbstractC2896a<T, Wc.b<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.r f29400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f29401c;

    /* JADX INFO: compiled from: ObservableTimeInterval.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Wc.b<T>> f29402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TimeUnit f29403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Fc.r f29404c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f29405d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Gc.b f29406e;

        public a(Fc.q<? super Wc.b<T>> qVar, TimeUnit timeUnit, Fc.r rVar) {
            this.f29402a = qVar;
            this.f29404c = rVar;
            this.f29403b = timeUnit;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29406e.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29402a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29402a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29404c.getClass();
            TimeUnit timeUnit = this.f29403b;
            long jB = Fc.r.b(timeUnit);
            long j10 = this.f29405d;
            this.f29405d = jB;
            this.f29402a.onNext(new Wc.b(t10, jB - j10, timeUnit));
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29406e, bVar)) {
                this.f29406e = bVar;
                this.f29404c.getClass();
                this.f29405d = Fc.r.b(this.f29403b);
                this.f29402a.onSubscribe(this);
            }
        }
    }

    public J1(Fc.o<T> oVar, TimeUnit timeUnit, Fc.r rVar) {
        super(oVar);
        this.f29400b = rVar;
        this.f29401c = timeUnit;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Wc.b<T>> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29401c, this.f29400b));
    }
}
