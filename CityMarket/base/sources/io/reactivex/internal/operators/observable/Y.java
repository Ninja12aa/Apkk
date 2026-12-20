package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableFlatMapCompletableCompletable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Y<T> extends Fc.a implements Kc.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Fc.c> f29796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29797c;

    /* JADX INFO: compiled from: ObservableFlatMapCompletableCompletable.java */
    public static final class a<T> extends AtomicInteger implements Gc.b, Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.b f29798a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.c> f29800c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f29801d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Gc.b f29803f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f29804g;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Tc.b f29799b = new Tc.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Gc.a f29802e = new Gc.a();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.Y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableFlatMapCompletableCompletable.java */
        public final class C0361a extends AtomicReference<Gc.b> implements Fc.b, Gc.b {
            public C0361a() {
            }

            @Override // Gc.b
            public final void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // Fc.b, Fc.h
            public final void onComplete() {
                a aVar = a.this;
                aVar.f29802e.c(this);
                aVar.onComplete();
            }

            @Override // Fc.b, Fc.h
            public final void onError(Throwable th) {
                a aVar = a.this;
                aVar.f29802e.c(this);
                aVar.onError(th);
            }

            @Override // Fc.b, Fc.h
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        public a(Fc.b bVar, Ic.n<? super T, ? extends Fc.c> nVar, boolean z10) {
            this.f29798a = bVar;
            this.f29800c = nVar;
            this.f29801d = z10;
            lazySet(1);
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29804g = true;
            this.f29803f.dispose();
            this.f29802e.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (decrementAndGet() == 0) {
                Tc.b bVar = this.f29799b;
                bVar.getClass();
                Throwable thB = Tc.f.b(bVar);
                Fc.b bVar2 = this.f29798a;
                if (thB != null) {
                    bVar2.onError(thB);
                } else {
                    bVar2.onComplete();
                }
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f29799b;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            boolean z10 = this.f29801d;
            Fc.b bVar2 = this.f29798a;
            if (z10) {
                if (decrementAndGet() == 0) {
                    bVar.getClass();
                    bVar2.onError(Tc.f.b(bVar));
                    return;
                }
                return;
            }
            dispose();
            if (getAndSet(0) > 0) {
                bVar.getClass();
                bVar2.onError(Tc.f.b(bVar));
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            try {
                Fc.c cVarApply = this.f29800c.apply(t10);
                io.reactivex.internal.functions.a.b(cVarApply, "The mapper returned a null CompletableSource");
                Fc.c cVar = cVarApply;
                getAndIncrement();
                C0361a c0361a = new C0361a();
                if (this.f29804g || !this.f29802e.a(c0361a)) {
                    return;
                }
                cVar.a(c0361a);
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f29803f.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29803f, bVar)) {
                this.f29803f = bVar;
                this.f29798a.onSubscribe(this);
            }
        }
    }

    public Y(Fc.o<T> oVar, Ic.n<? super T, ? extends Fc.c> nVar, boolean z10) {
        this.f29795a = oVar;
        this.f29796b = nVar;
        this.f29797c = z10;
    }

    @Override // Kc.a
    public final Fc.k<T> b() {
        return new X(this.f29795a, this.f29796b, this.f29797c);
    }

    @Override // Fc.a
    public final void d(Fc.b bVar) {
        this.f29795a.subscribe(new a(bVar, this.f29796b, this.f29797c));
    }
}
