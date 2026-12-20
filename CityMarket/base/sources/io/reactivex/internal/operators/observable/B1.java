package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: ObservableTake.java */
/* JADX INFO: loaded from: classes3.dex */
public final class B1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29242b;

    /* JADX INFO: compiled from: ObservableTake.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f29244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29245c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f29246d;

        public a(Fc.q<? super T> qVar, long j10) {
            this.f29243a = qVar;
            this.f29246d = j10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29245c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29244b) {
                return;
            }
            this.f29244b = true;
            this.f29245c.dispose();
            this.f29243a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29244b) {
                Vc.a.b(th);
                return;
            }
            this.f29244b = true;
            this.f29245c.dispose();
            this.f29243a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29244b) {
                return;
            }
            long j10 = this.f29246d;
            long j11 = j10 - 1;
            this.f29246d = j11;
            if (j10 > 0) {
                boolean z10 = j11 == 0;
                this.f29243a.onNext(t10);
                if (z10) {
                    onComplete();
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29245c, bVar)) {
                this.f29245c = bVar;
                long j10 = this.f29246d;
                Fc.q<? super T> qVar = this.f29243a;
                if (j10 != 0) {
                    qVar.onSubscribe(this);
                    return;
                }
                this.f29244b = true;
                bVar.dispose();
                EmptyDisposable.complete(qVar);
            }
        }
    }

    public B1(Fc.o<T> oVar, long j10) {
        super(oVar);
        this.f29242b = j10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29242b));
    }
}
