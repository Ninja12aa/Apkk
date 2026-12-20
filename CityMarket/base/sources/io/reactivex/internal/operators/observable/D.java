package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableDebounceTimed.java */
/* JADX INFO: loaded from: classes3.dex */
public final class D<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f29266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fc.r f29267d;

    /* JADX INFO: compiled from: ObservableDebounceTimed.java */
    public static final class a<T> extends AtomicReference<Gc.b> implements Runnable, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f29268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b<T> f29270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicBoolean f29271d = new AtomicBoolean();

        public a(T t10, long j10, b<T> bVar) {
            this.f29268a = t10;
            this.f29269b = j10;
            this.f29270c = bVar;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f29271d.compareAndSet(false, true)) {
                b<T> bVar = this.f29270c;
                long j10 = this.f29269b;
                T t10 = this.f29268a;
                if (j10 == bVar.f29278g) {
                    bVar.f29272a.onNext(t10);
                    DisposableHelper.dispose(this);
                }
            }
        }
    }

    /* JADX INFO: compiled from: ObservableDebounceTimed.java */
    public static final class b<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TimeUnit f29274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Fc.r.c f29275d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Gc.b f29276e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public a f29277f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile long f29278g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f29279h;

        public b(Fc.q<? super T> qVar, long j10, TimeUnit timeUnit, Fc.r.c cVar) {
            this.f29272a = qVar;
            this.f29273b = j10;
            this.f29274c = timeUnit;
            this.f29275d = cVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29276e.dispose();
            this.f29275d.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29279h) {
                return;
            }
            this.f29279h = true;
            a aVar = this.f29277f;
            if (aVar != null) {
                DisposableHelper.dispose(aVar);
            }
            if (aVar != null) {
                aVar.run();
            }
            this.f29272a.onComplete();
            this.f29275d.dispose();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29279h) {
                Vc.a.b(th);
                return;
            }
            a aVar = this.f29277f;
            if (aVar != null) {
                DisposableHelper.dispose(aVar);
            }
            this.f29279h = true;
            this.f29272a.onError(th);
            this.f29275d.dispose();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29279h) {
                return;
            }
            long j10 = this.f29278g + 1;
            this.f29278g = j10;
            a aVar = this.f29277f;
            if (aVar != null) {
                DisposableHelper.dispose(aVar);
            }
            a aVar2 = new a(t10, j10, this);
            this.f29277f = aVar2;
            DisposableHelper.replace(aVar2, this.f29275d.a(aVar2, this.f29273b, this.f29274c));
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29276e, bVar)) {
                this.f29276e = bVar;
                this.f29272a.onSubscribe(this);
            }
        }
    }

    public D(Fc.o<T> oVar, long j10, TimeUnit timeUnit, Fc.r rVar) {
        super(oVar);
        this.f29265b = j10;
        this.f29266c = timeUnit;
        this.f29267d = rVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new b(new io.reactivex.observers.d(qVar), this.f29265b, this.f29266c, this.f29267d.a()));
    }
}
