package io.reactivex.internal.operators.single;

import Fc.s;
import Fc.t;
import Fc.u;
import Ic.n;

/* JADX INFO: compiled from: SingleMap.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T, R> extends s<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u<? extends T> f30456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n<? super T, ? extends R> f30457b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.single.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SingleMap.java */
    public static final class C0369a<T, R> implements t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t<? super R> f30458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n<? super T, ? extends R> f30459b;

        public C0369a(t<? super R> tVar, n<? super T, ? extends R> nVar) {
            this.f30458a = tVar;
            this.f30459b = nVar;
        }

        @Override // Fc.t, Fc.b, Fc.h
        public final void onError(Throwable th) {
            this.f30458a.onError(th);
        }

        @Override // Fc.t, Fc.b, Fc.h
        public final void onSubscribe(Gc.b bVar) {
            this.f30458a.onSubscribe(bVar);
        }

        @Override // Fc.t, Fc.h
        public final void onSuccess(T t10) {
            try {
                R rApply = this.f30459b.apply(t10);
                io.reactivex.internal.functions.a.b(rApply, "The mapper function returned a null value.");
                this.f30458a.onSuccess(rApply);
            } catch (Throwable th) {
                Hc.b.a(th);
                onError(th);
            }
        }
    }

    public a(u<? extends T> uVar, n<? super T, ? extends R> nVar) {
        this.f30456a = uVar;
        this.f30457b = nVar;
    }

    @Override // Fc.s
    public final void c(t<? super R> tVar) {
        this.f30456a.a(new C0369a(tVar, this.f30457b));
    }
}
