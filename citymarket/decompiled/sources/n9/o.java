package n9;

import n9.n;

/* loaded from: classes3.dex */
public abstract class o {
    public static final Object a(Throwable th) {
        aa.k.f(th, "exception");
        return new n.b(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof n.b) {
            throw ((n.b) obj).f31756a;
        }
    }
}
