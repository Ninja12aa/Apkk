package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableInterval.java */
/* JADX INFO: loaded from: classes3.dex */
public final class D0 extends Fc.k<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.r f29280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeUnit f29283d;

    /* JADX INFO: compiled from: ObservableInterval.java */
    public static final class a extends AtomicReference<Gc.b> implements Gc.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Long> f29284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f29285b;

        public a(Fc.q<? super Long> qVar) {
            this.f29284a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (get() != DisposableHelper.DISPOSED) {
                long j10 = this.f29285b;
                this.f29285b = 1 + j10;
                this.f29284a.onNext(Long.valueOf(j10));
            }
        }
    }

    public D0(long j10, long j11, TimeUnit timeUnit, Fc.r rVar) {
        this.f29281b = j10;
        this.f29282c = j11;
        this.f29283d = timeUnit;
        this.f29280a = rVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Long> qVar) {
        a aVar = new a(qVar);
        qVar.onSubscribe(aVar);
        Fc.r rVar = this.f29280a;
        if (!(rVar instanceof Rc.m)) {
            DisposableHelper.setOnce(aVar, rVar.e(aVar, this.f29281b, this.f29282c, this.f29283d));
            return;
        }
        ((Rc.m) rVar).getClass();
        Rc.m.c cVar = new Rc.m.c();
        DisposableHelper.setOnce(aVar, cVar);
        cVar.c(aVar, this.f29281b, this.f29282c, this.f29283d);
    }
}
