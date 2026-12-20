package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableThrottleFirstTimed.java */
/* JADX INFO: loaded from: classes3.dex */
public final class I1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f29387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fc.r f29388d;

    /* JADX INFO: compiled from: ObservableThrottleFirstTimed.java */
    public static final class a<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Gc.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TimeUnit f29391c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Fc.r.c f29392d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Gc.b f29393e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f29394f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f29395g;

        public a(Fc.q<? super T> qVar, long j10, TimeUnit timeUnit, Fc.r.c cVar) {
            this.f29389a = qVar;
            this.f29390b = j10;
            this.f29391c = timeUnit;
            this.f29392d = cVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29393e.dispose();
            this.f29392d.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29395g) {
                return;
            }
            this.f29395g = true;
            this.f29389a.onComplete();
            this.f29392d.dispose();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29395g) {
                Vc.a.b(th);
                return;
            }
            this.f29395g = true;
            this.f29389a.onError(th);
            this.f29392d.dispose();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29394f || this.f29395g) {
                return;
            }
            this.f29394f = true;
            this.f29389a.onNext(t10);
            Gc.b bVar = get();
            if (bVar != null) {
                bVar.dispose();
            }
            DisposableHelper.replace(this, this.f29392d.a(this, this.f29390b, this.f29391c));
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29393e, bVar)) {
                this.f29393e = bVar;
                this.f29389a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f29394f = false;
        }
    }

    public I1(Fc.o<T> oVar, long j10, TimeUnit timeUnit, Fc.r rVar) {
        super(oVar);
        this.f29386b = j10;
        this.f29387c = timeUnit;
        this.f29388d = rVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(new io.reactivex.observers.d(qVar), this.f29386b, this.f29387c, this.f29388d.a()));
    }
}
