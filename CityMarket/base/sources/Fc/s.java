package Fc;

/* JADX INFO: compiled from: Single.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class s<T> implements u<T> {
    @Override // Fc.u
    public final void a(t<? super T> tVar) {
        io.reactivex.internal.functions.a.b(tVar, "subscriber is null");
        try {
            c(tVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            Hc.b.a(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void c(t<? super T> tVar);
}
