package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableReduceMaybe.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Y0<T> extends Fc.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.c<T, T, T> f29807b;

    /* JADX INFO: compiled from: ObservableReduceMaybe.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.h<? super T> f29808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.c<T, T, T> f29809b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29810c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public T f29811d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Gc.b f29812e;

        public a(Fc.h<? super T> hVar, Ic.c<T, T, T> cVar) {
            this.f29808a = hVar;
            this.f29809b = cVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29812e.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29810c) {
                return;
            }
            this.f29810c = true;
            T t10 = this.f29811d;
            this.f29811d = null;
            Fc.h<? super T> hVar = this.f29808a;
            if (t10 != null) {
                hVar.onSuccess(t10);
            } else {
                hVar.onComplete();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29810c) {
                Vc.a.b(th);
                return;
            }
            this.f29810c = true;
            this.f29811d = null;
            this.f29808a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29810c) {
                return;
            }
            T t11 = this.f29811d;
            if (t11 == null) {
                this.f29811d = t10;
                return;
            }
            try {
                T tApply = this.f29809b.apply(t11, t10);
                io.reactivex.internal.functions.a.b(tApply, "The reducer returned a null value");
                this.f29811d = tApply;
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f29812e.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29812e, bVar)) {
                this.f29812e = bVar;
                this.f29808a.onSubscribe(this);
            }
        }
    }

    public Y0(Fc.o<T> oVar, Ic.c<T, T, T> cVar) {
        this.f29806a = oVar;
        this.f29807b = cVar;
    }

    @Override // Fc.g
    public final void c(Fc.h<? super T> hVar) {
        this.f29806a.subscribe(new a(hVar, this.f29807b));
    }
}
