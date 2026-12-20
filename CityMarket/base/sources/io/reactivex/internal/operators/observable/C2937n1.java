package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableScanSeed.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2937n1<T, R> extends AbstractC2896a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.c<R, ? super T, R> f30180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Callable<R> f30181c;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.n1$a */
    /* JADX INFO: compiled from: ObservableScanSeed.java */
    public static final class a<T, R> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f30182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.c<R, ? super T, R> f30183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public R f30184c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Gc.b f30185d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f30186e;

        public a(Fc.q<? super R> qVar, Ic.c<R, ? super T, R> cVar, R r10) {
            this.f30182a = qVar;
            this.f30183b = cVar;
            this.f30184c = r10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30185d.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f30186e) {
                return;
            }
            this.f30186e = true;
            this.f30182a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f30186e) {
                Vc.a.b(th);
            } else {
                this.f30186e = true;
                this.f30182a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f30186e) {
                return;
            }
            try {
                R rApply = this.f30183b.apply(this.f30184c, t10);
                io.reactivex.internal.functions.a.b(rApply, "The accumulator returned a null value");
                this.f30184c = rApply;
                this.f30182a.onNext(rApply);
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f30185d.dispose();
                onError(th);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30185d, bVar)) {
                this.f30185d = bVar;
                Fc.q<? super R> qVar = this.f30182a;
                qVar.onSubscribe(this);
                qVar.onNext(this.f30184c);
            }
        }
    }

    public C2937n1(Fc.o<T> oVar, Callable<R> callable, Ic.c<R, ? super T, R> cVar) {
        super(oVar);
        this.f30180b = cVar;
        this.f30181c = callable;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        try {
            R rCall = this.f30181c.call();
            io.reactivex.internal.functions.a.b(rCall, "The seed supplied is null");
            this.f29856a.subscribe(new a(qVar, this.f30180b, rCall));
        } catch (Throwable th) {
            Hc.b.a(th);
            EmptyDisposable.error(th, qVar);
        }
    }
}
