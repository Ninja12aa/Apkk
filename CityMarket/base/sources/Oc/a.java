package Oc;

import Fc.e;
import Fc.f;
import Fc.h;
import Fc.i;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: MaybeToFlowable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T> extends e<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i<T> f5557b;

    /* JADX INFO: renamed from: Oc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaybeToFlowable.java */
    public static final class C0075a<T> extends Sc.b<T> implements h<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f5558c;

        public C0075a(Ue.b<? super T> bVar) {
            super(bVar);
        }

        @Override // Sc.b, Ue.c
        public final void cancel() {
            super.cancel();
            this.f5558c.dispose();
        }

        @Override // Fc.h
        public final void onComplete() {
            this.f7901a.onComplete();
        }

        @Override // Fc.h
        public final void onError(Throwable th) {
            this.f7901a.onError(th);
        }

        @Override // Fc.h
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f5558c, bVar)) {
                this.f5558c = bVar;
                this.f7901a.onSubscribe(this);
            }
        }
    }

    public a(i<T> iVar) {
        this.f5557b = iVar;
    }

    @Override // Fc.e
    public final void b(f fVar) {
        this.f5557b.a(new C0075a(fVar));
    }
}
