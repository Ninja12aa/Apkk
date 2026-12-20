package Fc;

/* JADX INFO: compiled from: Maybe.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g<T> implements i<T> {
    @Override // Fc.i
    public final void a(h<? super T> hVar) {
        io.reactivex.internal.functions.a.b(hVar, "observer is null");
        try {
            c(hVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            Hc.b.a(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void c(h<? super T> hVar);
}
