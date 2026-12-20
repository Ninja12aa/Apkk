package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableCollectSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2949s<T, U> extends Fc.s<U> implements Kc.a<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f30303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Callable<? extends U> f30304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.b<? super U, ? super T> f30305c;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.s$a */
    /* JADX INFO: compiled from: ObservableCollectSingle.java */
    public static final class a<T, U> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.t<? super U> f30306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.b<? super U, ? super T> f30307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final U f30308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Gc.b f30309d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f30310e;

        public a(Fc.t<? super U> tVar, U u10, Ic.b<? super U, ? super T> bVar) {
            this.f30306a = tVar;
            this.f30307b = bVar;
            this.f30308c = u10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30309d.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f30310e) {
                return;
            }
            this.f30310e = true;
            this.f30306a.onSuccess(this.f30308c);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f30310e) {
                Vc.a.b(th);
            } else {
                this.f30310e = true;
                this.f30306a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30310e) {
                return;
            }
            try {
                this.f30307b.a(this.f30308c, t10);
            } catch (Throwable th) {
                this.f30309d.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30309d, bVar)) {
                this.f30309d = bVar;
                this.f30306a.onSubscribe(this);
            }
        }
    }

    public C2949s(Fc.o<T> oVar, Callable<? extends U> callable, Ic.b<? super U, ? super T> bVar) {
        this.f30303a = oVar;
        this.f30304b = callable;
        this.f30305c = bVar;
    }

    @Override // Kc.a
    public final Fc.k<U> b() {
        return new r(this.f30303a, this.f30304b, this.f30305c);
    }

    @Override // Fc.s
    public final void c(Fc.t<? super U> tVar) {
        try {
            U uCall = this.f30304b.call();
            io.reactivex.internal.functions.a.b(uCall, "The initialSupplier returned a null value");
            this.f30303a.subscribe(new a(tVar, uCall, this.f30305c));
        } catch (Throwable th) {
            EmptyDisposable.error(th, tVar);
        }
    }
}
