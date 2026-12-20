package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableIntervalRange.java */
/* JADX INFO: loaded from: classes3.dex */
public final class E0 extends Fc.k<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.r f29290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f29293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f29294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeUnit f29295f;

    /* JADX INFO: compiled from: ObservableIntervalRange.java */
    public static final class a extends AtomicReference<Gc.b> implements Gc.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super Long> f29296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f29298c;

        public a(Fc.q<? super Long> qVar, long j10, long j11) {
            this.f29296a = qVar;
            this.f29298c = j10;
            this.f29297b = j11;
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
            long j10 = this.f29298c;
            Long lValueOf = Long.valueOf(j10);
            Fc.q<? super Long> qVar = this.f29296a;
            qVar.onNext(lValueOf);
            if (j10 != this.f29297b) {
                this.f29298c = j10 + 1;
            } else {
                DisposableHelper.dispose(this);
                qVar.onComplete();
            }
        }
    }

    public E0(long j10, long j11, long j12, long j13, TimeUnit timeUnit, Fc.r rVar) {
        this.f29293d = j12;
        this.f29294e = j13;
        this.f29295f = timeUnit;
        this.f29290a = rVar;
        this.f29291b = j10;
        this.f29292c = j11;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super Long> qVar) {
        a aVar = new a(qVar, this.f29291b, this.f29292c);
        qVar.onSubscribe(aVar);
        Fc.r rVar = this.f29290a;
        if (!(rVar instanceof Rc.m)) {
            DisposableHelper.setOnce(aVar, rVar.e(aVar, this.f29293d, this.f29294e, this.f29295f));
            return;
        }
        ((Rc.m) rVar).getClass();
        Rc.m.c cVar = new Rc.m.c();
        DisposableHelper.setOnce(aVar, cVar);
        cVar.c(aVar, this.f29293d, this.f29294e, this.f29295f);
    }
}
