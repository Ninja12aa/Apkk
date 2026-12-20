package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableRepeat.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2904c1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29908b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.c1$a */
    /* JADX INFO: compiled from: ObservableRepeat.java */
    public static final class a<T> extends AtomicInteger implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Jc.d f29910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Fc.o<? extends T> f29911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f29912d;

        public a(Fc.q<? super T> qVar, long j10, Jc.d dVar, Fc.o<? extends T> oVar) {
            this.f29909a = qVar;
            this.f29910b = dVar;
            this.f29911c = oVar;
            this.f29912d = j10;
        }

        public final void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!DisposableHelper.isDisposed(this.f29910b.get())) {
                    this.f29911c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            long j10 = this.f29912d;
            if (j10 != Long.MAX_VALUE) {
                this.f29912d = j10 - 1;
            }
            if (j10 != 0) {
                a();
            } else {
                this.f29909a.onComplete();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29909a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29909a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            Jc.d dVar = this.f29910b;
            dVar.getClass();
            DisposableHelper.replace(dVar, bVar);
        }
    }

    public C2904c1(Fc.k<T> kVar, long j10) {
        super(kVar);
        this.f29908b = j10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        Jc.d dVar = new Jc.d();
        qVar.onSubscribe(dVar);
        long j10 = this.f29908b;
        new a(qVar, j10 != Long.MAX_VALUE ? j10 - 1 : Long.MAX_VALUE, dVar, this.f29856a).a();
    }
}
