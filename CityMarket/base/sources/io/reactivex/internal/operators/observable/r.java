package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableCollect.java */
/* JADX INFO: loaded from: classes3.dex */
public final class r<T, U> extends AbstractC2896a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Callable<? extends U> f30289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.b<? super U, ? super T> f30290c;

    /* JADX INFO: compiled from: ObservableCollect.java */
    public static final class a<T, U> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super U> f30291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.b<? super U, ? super T> f30292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final U f30293c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Gc.b f30294d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f30295e;

        public a(Fc.q<? super U> qVar, U u10, Ic.b<? super U, ? super T> bVar) {
            this.f30291a = qVar;
            this.f30292b = bVar;
            this.f30293c = u10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30294d.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f30295e) {
                return;
            }
            this.f30295e = true;
            Fc.q<? super U> qVar = this.f30291a;
            qVar.onNext(this.f30293c);
            qVar.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f30295e) {
                Vc.a.b(th);
            } else {
                this.f30295e = true;
                this.f30291a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30295e) {
                return;
            }
            try {
                this.f30292b.a(this.f30293c, t10);
            } catch (Throwable th) {
                this.f30294d.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30294d, bVar)) {
                this.f30294d = bVar;
                this.f30291a.onSubscribe(this);
            }
        }
    }

    public r(Fc.o<T> oVar, Callable<? extends U> callable, Ic.b<? super U, ? super T> bVar) {
        super(oVar);
        this.f30289b = callable;
        this.f30290c = bVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super U> qVar) {
        try {
            U uCall = this.f30289b.call();
            io.reactivex.internal.functions.a.b(uCall, "The initialSupplier returned a null value");
            this.f29856a.subscribe(new a(qVar, uCall, this.f30290c));
        } catch (Throwable th) {
            EmptyDisposable.error(th, qVar);
        }
    }
}
