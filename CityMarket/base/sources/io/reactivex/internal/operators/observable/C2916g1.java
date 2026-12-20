package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableRetryBiPredicate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2916g1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.d<? super Integer, ? super Throwable> f30002b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.g1$a */
    /* JADX INFO: compiled from: ObservableRetryBiPredicate.java */
    public static final class a<T> extends AtomicInteger implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Jc.d f30004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Fc.o<? extends T> f30005c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Ic.d<? super Integer, ? super Throwable> f30006d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30007e;

        public a(Fc.q<? super T> qVar, Ic.d<? super Integer, ? super Throwable> dVar, Jc.d dVar2, Fc.o<? extends T> oVar) {
            this.f30003a = qVar;
            this.f30004b = dVar2;
            this.f30005c = oVar;
            this.f30006d = dVar;
        }

        public final void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!DisposableHelper.isDisposed(this.f30004b.get())) {
                    this.f30005c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30003a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Fc.q<? super T> qVar = this.f30003a;
            try {
                Ic.d<? super Integer, ? super Throwable> dVar = this.f30006d;
                int i10 = this.f30007e + 1;
                this.f30007e = i10;
                Integer numValueOf = Integer.valueOf(i10);
                ((io.reactivex.internal.functions.a.C0351a) dVar).getClass();
                if (io.reactivex.internal.functions.a.a(numValueOf, th)) {
                    a();
                } else {
                    qVar.onError(th);
                }
            } catch (Throwable th2) {
                Hc.b.a(th2);
                qVar.onError(new Hc.a(th, th2));
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f30003a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            Jc.d dVar = this.f30004b;
            dVar.getClass();
            DisposableHelper.set(dVar, bVar);
        }
    }

    public C2916g1(Fc.k<T> kVar, Ic.d<? super Integer, ? super Throwable> dVar) {
        super(kVar);
        this.f30002b = dVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        Jc.d dVar = new Jc.d();
        qVar.onSubscribe(dVar);
        new a(qVar, this.f30002b, dVar, this.f29856a).a();
    }
}
