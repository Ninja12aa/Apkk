package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableFlatMapCompletable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class X<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Fc.c> f29765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29766c;

    /* JADX INFO: compiled from: ObservableFlatMapCompletable.java */
    public static final class a<T> extends Lc.b<T> implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29767a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.c> f29769c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f29770d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Gc.b f29772f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f29773g;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Tc.b f29768b = new Tc.b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Gc.a f29771e = new Gc.a();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.X$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableFlatMapCompletable.java */
        public final class C0360a extends AtomicReference<Gc.b> implements Fc.b, Gc.b {
            public C0360a() {
            }

            @Override // Gc.b
            public final void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // Fc.b, Fc.h
            public final void onComplete() {
                a aVar = a.this;
                aVar.f29771e.c(this);
                aVar.onComplete();
            }

            @Override // Fc.b, Fc.h
            public final void onError(Throwable th) {
                a aVar = a.this;
                aVar.f29771e.c(this);
                aVar.onError(th);
            }

            @Override // Fc.b, Fc.h
            public final void onSubscribe(Gc.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        public a(Fc.q<? super T> qVar, Ic.n<? super T, ? extends Fc.c> nVar, boolean z10) {
            this.f29767a = qVar;
            this.f29769c = nVar;
            this.f29770d = z10;
            lazySet(1);
        }

        @Override // Kc.f
        public final void clear() {
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29773g = true;
            this.f29772f.dispose();
            this.f29771e.dispose();
        }

        @Override // Kc.f
        public final boolean isEmpty() {
            return true;
        }

        @Override // Fc.q
        public final void onComplete() {
            if (decrementAndGet() == 0) {
                Tc.b bVar = this.f29768b;
                bVar.getClass();
                Throwable thB = Tc.f.b(bVar);
                Fc.q<? super T> qVar = this.f29767a;
                if (thB != null) {
                    qVar.onError(thB);
                } else {
                    qVar.onComplete();
                }
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Tc.b bVar = this.f29768b;
            bVar.getClass();
            if (!Tc.f.a(bVar, th)) {
                Vc.a.b(th);
                return;
            }
            boolean z10 = this.f29770d;
            Fc.q<? super T> qVar = this.f29767a;
            if (z10) {
                if (decrementAndGet() == 0) {
                    bVar.getClass();
                    qVar.onError(Tc.f.b(bVar));
                    return;
                }
                return;
            }
            dispose();
            if (getAndSet(0) > 0) {
                bVar.getClass();
                qVar.onError(Tc.f.b(bVar));
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            try {
                Fc.c cVarApply = this.f29769c.apply(t10);
                io.reactivex.internal.functions.a.b(cVarApply, "The mapper returned a null CompletableSource");
                Fc.c cVar = cVarApply;
                getAndIncrement();
                C0360a c0360a = new C0360a();
                if (this.f29773g || !this.f29771e.a(c0360a)) {
                    return;
                }
                cVar.a(c0360a);
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f29772f.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29772f, bVar)) {
                this.f29772f = bVar;
                this.f29767a.onSubscribe(this);
            }
        }

        @Override // Kc.f
        public final T poll() {
            return null;
        }

        @Override // Kc.c
        public final int requestFusion(int i10) {
            return 2;
        }
    }

    public X(Fc.o<T> oVar, Ic.n<? super T, ? extends Fc.c> nVar, boolean z10) {
        super(oVar);
        this.f29765b = nVar;
        this.f29766c = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29765b, this.f29766c));
    }
}
