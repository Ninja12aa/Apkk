package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableAllSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2914g<T> extends Fc.s<Boolean> implements Kc.a<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.o<? super T> f29994b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.g$a */
    /* JADX INFO: compiled from: ObservableAllSingle.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.t<? super Boolean> f29995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.o<? super T> f29996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29998d;

        public a(Fc.t<? super Boolean> tVar, Ic.o<? super T> oVar) {
            this.f29995a = tVar;
            this.f29996b = oVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29997c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29998d) {
                return;
            }
            this.f29998d = true;
            this.f29995a.onSuccess(Boolean.TRUE);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29998d) {
                Vc.a.b(th);
            } else {
                this.f29998d = true;
                this.f29995a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29998d) {
                return;
            }
            try {
                if (this.f29996b.test(t10)) {
                    return;
                }
                this.f29998d = true;
                this.f29997c.dispose();
                this.f29995a.onSuccess(Boolean.FALSE);
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f29997c.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29997c, bVar)) {
                this.f29997c = bVar;
                this.f29995a.onSubscribe(this);
            }
        }
    }

    public C2914g(Fc.o<T> oVar, Ic.o<? super T> oVar2) {
        this.f29993a = oVar;
        this.f29994b = oVar2;
    }

    @Override // Kc.a
    public final Fc.k<Boolean> b() {
        return new C2911f(this.f29993a, this.f29994b);
    }

    @Override // Fc.s
    public final void c(Fc.t<? super Boolean> tVar) {
        this.f29993a.subscribe(new a(tVar, this.f29994b));
    }
}
