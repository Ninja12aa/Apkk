package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableRetryPredicate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2919h1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.o<? super Throwable> f30018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f30019c;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.h1$a */
    /* JADX INFO: compiled from: ObservableRetryPredicate.java */
    public static final class a<T> extends AtomicInteger implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Jc.d f30021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Fc.o<? extends T> f30022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Ic.o<? super Throwable> f30023d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f30024e;

        public a(Fc.q<? super T> qVar, long j10, Ic.o<? super Throwable> oVar, Jc.d dVar, Fc.o<? extends T> oVar2) {
            this.f30020a = qVar;
            this.f30021b = dVar;
            this.f30022c = oVar2;
            this.f30023d = oVar;
            this.f30024e = j10;
        }

        public final void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!DisposableHelper.isDisposed(this.f30021b.get())) {
                    this.f30022c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30020a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            long j10 = this.f30024e;
            if (j10 != Long.MAX_VALUE) {
                this.f30024e = j10 - 1;
            }
            Fc.q<? super T> qVar = this.f30020a;
            if (j10 == 0) {
                qVar.onError(th);
                return;
            }
            try {
                if (this.f30023d.test(th)) {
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
            this.f30020a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            Jc.d dVar = this.f30021b;
            dVar.getClass();
            DisposableHelper.set(dVar, bVar);
        }
    }

    public C2919h1(Fc.k<T> kVar, long j10, Ic.o<? super Throwable> oVar) {
        super(kVar);
        this.f30018b = oVar;
        this.f30019c = j10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        Jc.d dVar = new Jc.d();
        qVar.onSubscribe(dVar);
        new a(qVar, this.f30019c, this.f30018b, dVar, this.f29856a).a();
    }
}
