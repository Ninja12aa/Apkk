package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ObservableDelay.java */
/* JADX INFO: loaded from: classes3.dex */
public final class F<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f29316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fc.r f29317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29318e;

    /* JADX INFO: compiled from: ObservableDelay.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TimeUnit f29321c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Fc.r.c f29322d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f29323e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Gc.b f29324f;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.F$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableDelay.java */
        public final class RunnableC0353a implements Runnable {
            public RunnableC0353a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                try {
                    aVar.f29319a.onComplete();
                } finally {
                    aVar.f29322d.dispose();
                }
            }
        }

        /* JADX INFO: compiled from: ObservableDelay.java */
        public final class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Throwable f29326a;

            public b(Throwable th) {
                this.f29326a = th;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                try {
                    aVar.f29319a.onError(this.f29326a);
                } finally {
                    aVar.f29322d.dispose();
                }
            }
        }

        /* JADX INFO: compiled from: ObservableDelay.java */
        public final class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final T f29328a;

            public c(T t10) {
                this.f29328a = t10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.this.f29319a.onNext(this.f29328a);
            }
        }

        public a(Fc.q<? super T> qVar, long j10, TimeUnit timeUnit, Fc.r.c cVar, boolean z10) {
            this.f29319a = qVar;
            this.f29320b = j10;
            this.f29321c = timeUnit;
            this.f29322d = cVar;
            this.f29323e = z10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29324f.dispose();
            this.f29322d.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29322d.a(new RunnableC0353a(), this.f29320b, this.f29321c);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29322d.a(new b(th), this.f29323e ? this.f29320b : 0L, this.f29321c);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29322d.a(new c(t10), this.f29320b, this.f29321c);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29324f, bVar)) {
                this.f29324f = bVar;
                this.f29319a.onSubscribe(this);
            }
        }
    }

    public F(Fc.o<T> oVar, long j10, TimeUnit timeUnit, Fc.r rVar, boolean z10) {
        super(oVar);
        this.f29315b = j10;
        this.f29316c = timeUnit;
        this.f29317d = rVar;
        this.f29318e = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(this.f29318e ? qVar : new io.reactivex.observers.d(qVar), this.f29315b, this.f29316c, this.f29317d.a(), this.f29318e));
    }
}
