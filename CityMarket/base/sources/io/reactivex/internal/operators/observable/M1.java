package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableTimer.java */
/* JADX INFO: loaded from: classes3.dex */
public final class M1 extends Fc.k<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.r f29470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f29472c;

    /* JADX INFO: compiled from: ObservableTimer.java */
    public static final class a extends AtomicReference<Gc.b> implements Gc.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Long> f29473a;

        public a(Fc.q<? super Long> qVar) {
            this.f29473a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (get() == DisposableHelper.DISPOSED) {
                return;
            }
            Fc.q<? super Long> qVar = this.f29473a;
            qVar.onNext(0L);
            lazySet(EmptyDisposable.INSTANCE);
            qVar.onComplete();
        }
    }

    public M1(long j10, TimeUnit timeUnit, Fc.r rVar) {
        this.f29471b = j10;
        this.f29472c = timeUnit;
        this.f29470a = rVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Long> qVar) {
        a aVar = new a(qVar);
        qVar.onSubscribe(aVar);
        DisposableHelper.trySet(aVar, this.f29470a.d(aVar, this.f29471b, this.f29472c));
    }
}
