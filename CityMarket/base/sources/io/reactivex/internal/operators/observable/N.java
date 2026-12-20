package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableDoOnEach.java */
/* JADX INFO: loaded from: classes3.dex */
public final class N<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.f<? super T> f29474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.f<? super Throwable> f29475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ic.a f29476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ic.a f29477e;

    /* JADX INFO: compiled from: ObservableDoOnEach.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.f<? super T> f29479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ic.f<? super Throwable> f29480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Ic.a f29481d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Ic.a f29482e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Gc.b f29483f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f29484g;

        public a(Fc.q<? super T> qVar, Ic.f<? super T> fVar, Ic.f<? super Throwable> fVar2, Ic.a aVar, Ic.a aVar2) {
            this.f29478a = qVar;
            this.f29479b = fVar;
            this.f29480c = fVar2;
            this.f29481d = aVar;
            this.f29482e = aVar2;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29483f.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29484g) {
                return;
            }
            try {
                this.f29481d.run();
                this.f29484g = true;
                this.f29478a.onComplete();
                try {
                    this.f29482e.run();
                } catch (Throwable th) {
                    Hc.b.a(th);
                    Vc.a.b(th);
                }
            } catch (Throwable th2) {
                Hc.b.a(th2);
                onError(th2);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29484g) {
                Vc.a.b(th);
                return;
            }
            this.f29484g = true;
            try {
                this.f29480c.accept(th);
            } catch (Throwable th2) {
                Hc.b.a(th2);
                th = new Hc.a(th, th2);
            }
            this.f29478a.onError(th);
            try {
                this.f29482e.run();
            } catch (Throwable th3) {
                Hc.b.a(th3);
                Vc.a.b(th3);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29484g) {
                return;
            }
            try {
                this.f29479b.accept(t10);
                this.f29478a.onNext(t10);
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f29483f.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29483f, bVar)) {
                this.f29483f = bVar;
                this.f29478a.onSubscribe(this);
            }
        }
    }

    public N(Fc.o<T> oVar, Ic.f<? super T> fVar, Ic.f<? super Throwable> fVar2, Ic.a aVar, Ic.a aVar2) {
        super(oVar);
        this.f29474b = fVar;
        this.f29475c = fVar2;
        this.f29476d = aVar;
        this.f29477e = aVar2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29474b, this.f29475c, this.f29476d, this.f29477e));
    }
}
