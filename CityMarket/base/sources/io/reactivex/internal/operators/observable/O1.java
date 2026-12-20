package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableToListSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class O1<T, U extends Collection<? super T>> extends Fc.s<U> implements Kc.a<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Callable<U> f29511b;

    /* JADX INFO: compiled from: ObservableToListSingle.java */
    public static final class a<T, U extends Collection<? super T>> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.t<? super U> f29512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public U f29513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29514c;

        public a(Fc.t<? super U> tVar, U u10) {
            this.f29512a = tVar;
            this.f29513b = u10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29514c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            U u10 = this.f29513b;
            this.f29513b = null;
            this.f29512a.onSuccess(u10);
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29513b = null;
            this.f29512a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29513b.add(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29514c, bVar)) {
                this.f29514c = bVar;
                this.f29512a.onSubscribe(this);
            }
        }
    }

    public O1(Fc.o<T> oVar, int i10) {
        this.f29510a = oVar;
        Functions.n nVar = Functions.f29184a;
        this.f29511b = new Functions.c(i10);
    }

    public O1(Fc.o<T> oVar, Callable<U> callable) {
        this.f29510a = oVar;
        this.f29511b = callable;
    }

    @Override // Kc.a
    public final Fc.k<U> b() {
        return new N1(this.f29510a, this.f29511b);
    }

    @Override // Fc.s
    public final void c(Fc.t<? super U> tVar) {
        try {
            U uCall = this.f29511b.call();
            io.reactivex.internal.functions.a.b(uCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f29510a.subscribe(new a(tVar, uCall));
        } catch (Throwable th) {
            Hc.b.a(th);
            EmptyDisposable.error(th, tVar);
        }
    }
}
