package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObservableElementAt.java */
/* JADX INFO: loaded from: classes3.dex */
public final class P<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f29516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29517d;

    /* JADX INFO: compiled from: ObservableElementAt.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final T f29520c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f29521d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Gc.b f29522e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f29523f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f29524g;

        public a(Fc.q<? super T> qVar, long j10, T t10, boolean z10) {
            this.f29518a = qVar;
            this.f29519b = j10;
            this.f29520c = t10;
            this.f29521d = z10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29522e.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29524g) {
                return;
            }
            this.f29524g = true;
            Fc.q<? super T> qVar = this.f29518a;
            T t10 = this.f29520c;
            if (t10 == null && this.f29521d) {
                qVar.onError(new NoSuchElementException());
                return;
            }
            if (t10 != null) {
                qVar.onNext(t10);
            }
            qVar.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29524g) {
                Vc.a.b(th);
            } else {
                this.f29524g = true;
                this.f29518a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29524g) {
                return;
            }
            long j10 = this.f29523f;
            if (j10 != this.f29519b) {
                this.f29523f = j10 + 1;
                return;
            }
            this.f29524g = true;
            this.f29522e.dispose();
            Fc.q<? super T> qVar = this.f29518a;
            qVar.onNext(t10);
            qVar.onComplete();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29522e, bVar)) {
                this.f29522e = bVar;
                this.f29518a.onSubscribe(this);
            }
        }
    }

    public P(Fc.o<T> oVar, long j10, T t10, boolean z10) {
        super(oVar);
        this.f29515b = j10;
        this.f29516c = t10;
        this.f29517d = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29515b, this.f29516c, this.f29517d));
    }
}
