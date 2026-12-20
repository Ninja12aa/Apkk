package ia;

import n9.n;

/* loaded from: classes3.dex */
public abstract class l0 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(r9.d dVar) {
        Object a10;
        if (dVar instanceof kotlinx.coroutines.internal.d) {
            return dVar.toString();
        }
        try {
            n.a aVar = n9.n.f31755a;
            a10 = n9.n.a(dVar + '@' + b(dVar));
        } catch (Throwable th) {
            n.a aVar2 = n9.n.f31755a;
            a10 = n9.n.a(n9.o.a(th));
        }
        if (n9.n.b(a10) != null) {
            a10 = dVar.getClass().getName() + '@' + b(dVar);
        }
        return (String) a10;
    }
}
