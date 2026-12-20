package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableRepeatUntil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2907d1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.d1$a */
    /* JADX INFO: compiled from: ObservableRepeatUntil.java */
    public static final class a<T> extends AtomicInteger implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Jc.d f29920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Fc.o<? extends T> f29921c;

        public a(Fc.q<? super T> qVar, Ic.e eVar, Jc.d dVar, Fc.o<? extends T> oVar) {
            this.f29919a = qVar;
            this.f29920b = dVar;
            this.f29921c = oVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            try {
                throw null;
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f29919a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29919a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29919a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            Jc.d dVar = this.f29920b;
            dVar.getClass();
            DisposableHelper.replace(dVar, bVar);
        }
    }

    public C2907d1(Fc.k<T> kVar, Ic.e eVar) {
        super(kVar);
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        Jc.d dVar = new Jc.d();
        qVar.onSubscribe(dVar);
        a aVar = new a(qVar, null, dVar, this.f29856a);
        if (aVar.getAndIncrement() == 0) {
            int iAddAndGet = 1;
            do {
                aVar.f29921c.subscribe(aVar);
                iAddAndGet = aVar.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }
}
