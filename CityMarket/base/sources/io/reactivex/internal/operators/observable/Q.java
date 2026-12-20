package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableElementAtMaybe.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Q<T> extends Fc.g<T> implements Kc.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<T> f29541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29542b;

    /* JADX INFO: compiled from: ObservableElementAtMaybe.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.h<? super T> f29543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f29546d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f29547e;

        public a(Fc.h<? super T> hVar, long j10) {
            this.f29543a = hVar;
            this.f29544b = j10;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29545c.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29547e) {
                return;
            }
            this.f29547e = true;
            this.f29543a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29547e) {
                Vc.a.b(th);
            } else {
                this.f29547e = true;
                this.f29543a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29547e) {
                return;
            }
            long j10 = this.f29546d;
            if (j10 != this.f29544b) {
                this.f29546d = j10 + 1;
                return;
            }
            this.f29547e = true;
            this.f29545c.dispose();
            this.f29543a.onSuccess(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29545c, bVar)) {
                this.f29545c = bVar;
                this.f29543a.onSubscribe(this);
            }
        }
    }

    public Q(Fc.o<T> oVar, long j10) {
        this.f29541a = oVar;
        this.f29542b = j10;
    }

    @Override // Kc.a
    public final Fc.k<T> b() {
        return new P(this.f29541a, this.f29542b, null, false);
    }

    @Override // Fc.g
    public final void c(Fc.h<? super T> hVar) {
        this.f29541a.subscribe(new a(hVar, this.f29542b));
    }
}
