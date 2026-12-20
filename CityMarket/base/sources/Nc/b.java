package Nc;

import Fc.k;
import Fc.q;

/* JADX INFO: compiled from: FlowableFromObservable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b<T> extends Fc.e<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k<T> f5109b;

    /* JADX INFO: compiled from: FlowableFromObservable.java */
    public static class a<T> implements q<T>, Ue.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ue.b<? super T> f5110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Gc.b f5111b;

        public a(Ue.b<? super T> bVar) {
            this.f5110a = bVar;
        }

        @Override // Ue.c
        public final void cancel() {
            this.f5111b.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f5110a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f5110a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f5110a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            this.f5111b = bVar;
            this.f5110a.onSubscribe(this);
        }

        @Override // Ue.c
        public final void request(long j10) {
        }
    }

    public b(k<T> kVar) {
        this.f5109b = kVar;
    }

    @Override // Fc.e
    public final void b(Fc.f fVar) {
        this.f5109b.subscribe(new a(fVar));
    }
}
