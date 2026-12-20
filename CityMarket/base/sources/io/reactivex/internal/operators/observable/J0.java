package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableLift.java */
/* JADX INFO: loaded from: classes3.dex */
public final class J0<R, T> extends AbstractC2896a<T, R> {
    public J0(Fc.o<T> oVar, Fc.n<? extends R, ? super T> nVar) {
        super(oVar);
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        try {
            throw null;
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            Hc.b.a(th);
            Vc.a.b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
