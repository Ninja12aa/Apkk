package ia;

/* loaded from: classes3.dex */
public abstract class g0 {
    public static final void a(r9.g gVar, Throwable th) {
        try {
            e0 e0Var = (e0) gVar.c(e0.T2);
            if (e0Var != null) {
                e0Var.d(gVar, th);
            } else {
                f0.a(gVar, th);
            }
        } catch (Throwable th2) {
            f0.a(gVar, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        n9.b.a(runtimeException, th);
        return runtimeException;
    }
}
