package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableToList.java */
/* JADX INFO: loaded from: classes3.dex */
public final class N1<T, U extends Collection<? super T>> extends AbstractC2896a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Callable<U> f29493b;

    /* JADX INFO: compiled from: ObservableToList.java */
    public static final class a<T, U extends Collection<? super T>> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public U f29494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fc.q<? super U> f29495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29496c;

        public a(Fc.q<? super U> qVar, U u10) {
            this.f29495b = qVar;
            this.f29494a = u10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29496c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            U u10 = this.f29494a;
            this.f29494a = null;
            Fc.q<? super U> qVar = this.f29495b;
            qVar.onNext(u10);
            qVar.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29494a = null;
            this.f29495b.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29494a.add(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29496c, bVar)) {
                this.f29496c = bVar;
                this.f29495b.onSubscribe(this);
            }
        }
    }

    public N1(Fc.o<T> oVar, int i10) {
        super(oVar);
        Functions.n nVar = Functions.f29184a;
        this.f29493b = new Functions.c(i10);
    }

    public N1(Fc.o<T> oVar, Callable<U> callable) {
        super(oVar);
        this.f29493b = callable;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super U> qVar) {
        try {
            U uCall = this.f29493b.call();
            io.reactivex.internal.functions.a.b(uCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f29856a.subscribe(new a(qVar, uCall));
        } catch (Throwable th) {
            Hc.b.a(th);
            EmptyDisposable.error(th, qVar);
        }
    }
}
