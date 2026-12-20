package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSampleWithObservable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2928k1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<?> f30111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30112c;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.k1$a */
    /* JADX INFO: compiled from: ObservableSampleWithObservable.java */
    public static final class a<T> extends c<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicInteger f30113e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f30114f;

        public a(Fc.q<? super T> qVar, Fc.o<?> oVar) {
            super(qVar, oVar);
            this.f30113e = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.observable.C2928k1.c
        public final void a() {
            this.f30114f = true;
            if (this.f30113e.getAndIncrement() == 0) {
                T andSet = getAndSet(null);
                if (andSet != null) {
                    this.f30115a.onNext(andSet);
                }
                this.f30115a.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.observable.C2928k1.c
        public final void b() {
            this.f30114f = true;
            if (this.f30113e.getAndIncrement() == 0) {
                T andSet = getAndSet(null);
                if (andSet != null) {
                    this.f30115a.onNext(andSet);
                }
                this.f30115a.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.observable.C2928k1.c
        public final void c() {
            if (this.f30113e.getAndIncrement() == 0) {
                do {
                    boolean z10 = this.f30114f;
                    T andSet = getAndSet(null);
                    if (andSet != null) {
                        this.f30115a.onNext(andSet);
                    }
                    if (z10) {
                        this.f30115a.onComplete();
                        return;
                    }
                } while (this.f30113e.decrementAndGet() != 0);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.k1$b */
    /* JADX INFO: compiled from: ObservableSampleWithObservable.java */
    public static final class b<T> extends c<T> {
        public b(Fc.q<? super T> qVar, Fc.o<?> oVar) {
            super(qVar, oVar);
        }

        @Override // io.reactivex.internal.operators.observable.C2928k1.c
        public final void a() {
            this.f30115a.onComplete();
        }

        @Override // io.reactivex.internal.operators.observable.C2928k1.c
        public final void b() {
            this.f30115a.onComplete();
        }

        @Override // io.reactivex.internal.operators.observable.C2928k1.c
        public final void c() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.f30115a.onNext(andSet);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.k1$c */
    /* JADX INFO: compiled from: ObservableSampleWithObservable.java */
    public static abstract class c<T> extends AtomicReference<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fc.o<?> f30116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReference<Gc.b> f30117c = new AtomicReference<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Gc.b f30118d;

        public c(Fc.q<? super T> qVar, Fc.o<?> oVar) {
            this.f30115a = qVar;
            this.f30116b = oVar;
        }

        public abstract void a();

        public abstract void b();

        public abstract void c();

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this.f30117c);
            this.f30118d.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            DisposableHelper.dispose(this.f30117c);
            a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            DisposableHelper.dispose(this.f30117c);
            this.f30115a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            lazySet(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30118d, bVar)) {
                this.f30118d = bVar;
                this.f30115a.onSubscribe(this);
                if (this.f30117c.get() == null) {
                    this.f30116b.subscribe(new d(this));
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.k1$d */
    /* JADX INFO: compiled from: ObservableSampleWithObservable.java */
    public static final class d<T> implements Fc.q<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c<T> f30119a;

        public d(c<T> cVar) {
            this.f30119a = cVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            c<T> cVar = this.f30119a;
            cVar.f30118d.dispose();
            cVar.b();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            c<T> cVar = this.f30119a;
            cVar.f30118d.dispose();
            cVar.f30115a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(Object obj) {
            this.f30119a.c();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f30119a.f30117c, bVar);
        }
    }

    public C2928k1(Fc.o<T> oVar, Fc.o<?> oVar2, boolean z10) {
        super(oVar);
        this.f30111b = oVar2;
        this.f30112c = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        io.reactivex.observers.d dVar = new io.reactivex.observers.d(qVar);
        boolean z10 = this.f30112c;
        Fc.o<?> oVar = this.f30111b;
        Fc.o<T> oVar2 = this.f29856a;
        if (z10) {
            oVar2.subscribe(new a(dVar, oVar));
        } else {
            oVar2.subscribe(new b(dVar, oVar));
        }
    }
}
