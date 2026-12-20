package Fc;

/* JADX INFO: compiled from: Completable.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements c {
    @Override // Fc.c
    public final void a(b bVar) {
        io.reactivex.internal.functions.a.b(bVar, "s is null");
        try {
            d(bVar);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            Hc.b.a(th);
            Vc.a.b(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final Lc.i c(Ic.f fVar, Ic.a aVar) {
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        Lc.i iVar = new Lc.i(fVar, aVar);
        a(iVar);
        return iVar;
    }

    public abstract void d(b bVar);

    public final Mc.a e(r rVar) {
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        return new Mc.a(this, rVar);
    }
}
