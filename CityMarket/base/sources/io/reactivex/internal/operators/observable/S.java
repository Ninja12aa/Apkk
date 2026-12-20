package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObservableElementAtSingle.java */
/* JADX INFO: loaded from: classes3.dex */
public final class S<T> extends Fc.s<T> implements Kc.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f29594c;

    /* JADX INFO: compiled from: ObservableElementAtSingle.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.t<? super T> f29595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final T f29597c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Gc.b f29598d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f29599e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f29600f;

        public a(Fc.t<? super T> tVar, long j10, T t10) {
            this.f29595a = tVar;
            this.f29596b = j10;
            this.f29597c = t10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29598d.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29600f) {
                return;
            }
            this.f29600f = true;
            Fc.t<? super T> tVar = this.f29595a;
            T t10 = this.f29597c;
            if (t10 != null) {
                tVar.onSuccess(t10);
            } else {
                tVar.onError(new NoSuchElementException());
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29600f) {
                Vc.a.b(th);
            } else {
                this.f29600f = true;
                this.f29595a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29600f) {
                return;
            }
            long j10 = this.f29599e;
            if (j10 != this.f29596b) {
                this.f29599e = j10 + 1;
                return;
            }
            this.f29600f = true;
            this.f29598d.dispose();
            this.f29595a.onSuccess(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29598d, bVar)) {
                this.f29598d = bVar;
                this.f29595a.onSubscribe(this);
            }
        }
    }

    public S(Fc.o<T> oVar, long j10, T t10) {
        this.f29592a = oVar;
        this.f29593b = j10;
        this.f29594c = t10;
    }

    @Override // Kc.a
    public final Fc.k<T> b() {
        return new P(this.f29592a, this.f29593b, this.f29594c, true);
    }

    @Override // Fc.s
    public final void c(Fc.t<? super T> tVar) {
        this.f29592a.subscribe(new a(tVar, this.f29593b, this.f29594c));
    }
}
