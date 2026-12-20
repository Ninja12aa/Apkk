package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableMapNotification.java */
/* JADX INFO: loaded from: classes3.dex */
public final class L0<T, R> extends AbstractC2896a<T, Fc.o<? extends R>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Fc.o<? extends R>> f29432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.n<? super Throwable, ? extends Fc.o<? extends R>> f29433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Callable<? extends Fc.o<? extends R>> f29434d;

    /* JADX INFO: compiled from: ObservableMapNotification.java */
    public static final class a<T, R> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Fc.o<? extends R>> f29435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.o<? extends R>> f29436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ic.n<? super Throwable, ? extends Fc.o<? extends R>> f29437c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Callable<? extends Fc.o<? extends R>> f29438d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Gc.b f29439e;

        public a(Fc.q<? super Fc.o<? extends R>> qVar, Ic.n<? super T, ? extends Fc.o<? extends R>> nVar, Ic.n<? super Throwable, ? extends Fc.o<? extends R>> nVar2, Callable<? extends Fc.o<? extends R>> callable) {
            this.f29435a = qVar;
            this.f29436b = nVar;
            this.f29437c = nVar2;
            this.f29438d = callable;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29439e.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            Fc.q<? super Fc.o<? extends R>> qVar = this.f29435a;
            try {
                Fc.o<? extends R> oVarCall = this.f29438d.call();
                io.reactivex.internal.functions.a.b(oVarCall, "The onComplete ObservableSource returned is null");
                qVar.onNext(oVarCall);
                qVar.onComplete();
            } catch (Throwable th) {
                Hc.b.a(th);
                qVar.onError(th);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Fc.q<? super Fc.o<? extends R>> qVar = this.f29435a;
            try {
                Fc.o<? extends R> oVarApply = this.f29437c.apply(th);
                io.reactivex.internal.functions.a.b(oVarApply, "The onError ObservableSource returned is null");
                qVar.onNext(oVarApply);
                qVar.onComplete();
            } catch (Throwable th2) {
                Hc.b.a(th2);
                qVar.onError(new Hc.a(th, th2));
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            Fc.q<? super Fc.o<? extends R>> qVar = this.f29435a;
            try {
                Fc.o<? extends R> oVarApply = this.f29436b.apply(t10);
                io.reactivex.internal.functions.a.b(oVarApply, "The onNext ObservableSource returned is null");
                qVar.onNext(oVarApply);
            } catch (Throwable th) {
                Hc.b.a(th);
                qVar.onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29439e, bVar)) {
                this.f29439e = bVar;
                this.f29435a.onSubscribe(this);
            }
        }
    }

    public L0(Fc.o<T> oVar, Ic.n<? super T, ? extends Fc.o<? extends R>> nVar, Ic.n<? super Throwable, ? extends Fc.o<? extends R>> nVar2, Callable<? extends Fc.o<? extends R>> callable) {
        super(oVar);
        this.f29432b = nVar;
        this.f29433c = nVar2;
        this.f29434d = callable;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Fc.o<? extends R>> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29432b, this.f29433c, this.f29434d));
    }
}
