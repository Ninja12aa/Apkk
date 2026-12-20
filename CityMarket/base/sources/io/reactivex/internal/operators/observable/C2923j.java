package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableAnySingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2923j<T> extends Fc.s<Boolean> implements Kc.a<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f30049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.o<? super T> f30050b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.j$a */
    /* JADX INFO: compiled from: ObservableAnySingle.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.t<? super Boolean> f30051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.o<? super T> f30052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f30053c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f30054d;

        public a(Fc.t<? super Boolean> tVar, Ic.o<? super T> oVar) {
            this.f30051a = tVar;
            this.f30052b = oVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30053c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f30054d) {
                return;
            }
            this.f30054d = true;
            this.f30051a.onSuccess(Boolean.FALSE);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f30054d) {
                Vc.a.b(th);
            } else {
                this.f30054d = true;
                this.f30051a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30054d) {
                return;
            }
            try {
                if (this.f30052b.test(t10)) {
                    this.f30054d = true;
                    this.f30053c.dispose();
                    this.f30051a.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f30053c.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30053c, bVar)) {
                this.f30053c = bVar;
                this.f30051a.onSubscribe(this);
            }
        }
    }

    public C2923j(Fc.o<T> oVar, Ic.o<? super T> oVar2) {
        this.f30049a = oVar;
        this.f30050b = oVar2;
    }

    @Override // Kc.a
    public final Fc.k<Boolean> b() {
        return new C2920i(this.f30049a, this.f30050b);
    }

    @Override // Fc.s
    public final void c(Fc.t<? super Boolean> tVar) {
        this.f30049a.subscribe(new a(tVar, this.f30050b));
    }
}
