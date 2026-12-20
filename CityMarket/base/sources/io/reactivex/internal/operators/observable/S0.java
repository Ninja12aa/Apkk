package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableOnErrorNext.java */
/* JADX INFO: loaded from: classes3.dex */
public final class S0<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super Throwable, ? extends Fc.o<? extends T>> f29601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29602c;

    /* JADX INFO: compiled from: ObservableOnErrorNext.java */
    public static final class a<T> implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super Throwable, ? extends Fc.o<? extends T>> f29604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f29605c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Jc.d f29606d = new Jc.d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f29607e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f29608f;

        public a(Fc.q<? super T> qVar, Ic.n<? super Throwable, ? extends Fc.o<? extends T>> nVar, boolean z10) {
            this.f29603a = qVar;
            this.f29604b = nVar;
            this.f29605c = z10;
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29608f) {
                return;
            }
            this.f29608f = true;
            this.f29607e = true;
            this.f29603a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            boolean z10 = this.f29607e;
            Fc.q<? super T> qVar = this.f29603a;
            if (z10) {
                if (this.f29608f) {
                    Vc.a.b(th);
                    return;
                } else {
                    qVar.onError(th);
                    return;
                }
            }
            this.f29607e = true;
            if (this.f29605c && !(th instanceof Exception)) {
                qVar.onError(th);
                return;
            }
            try {
                Fc.o<? extends T> oVarApply = this.f29604b.apply(th);
                if (oVarApply != null) {
                    oVarApply.subscribe(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th);
                qVar.onError(nullPointerException);
            } catch (Throwable th2) {
                Hc.b.a(th2);
                qVar.onError(new Hc.a(th, th2));
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29608f) {
                return;
            }
            this.f29603a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            Jc.d dVar = this.f29606d;
            dVar.getClass();
            DisposableHelper.replace(dVar, bVar);
        }
    }

    public S0(Fc.o<T> oVar, Ic.n<? super Throwable, ? extends Fc.o<? extends T>> nVar, boolean z10) {
        super(oVar);
        this.f29601b = nVar;
        this.f29602c = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        a aVar = new a(qVar, this.f29601b, this.f29602c);
        qVar.onSubscribe(aVar.f29606d);
        this.f29856a.subscribe(aVar);
    }
}
