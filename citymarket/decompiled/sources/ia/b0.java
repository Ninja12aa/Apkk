package ia;

import n9.n;

/* loaded from: classes3.dex */
public abstract class b0 {
    public static final Object a(Object obj, r9.d dVar) {
        if (obj instanceof x) {
            n.a aVar = n9.n.f31755a;
            obj = n9.o.a(((x) obj).f29452a);
        }
        return n9.n.a(obj);
    }

    public static final Object b(Object obj, l lVar) {
        Throwable b10 = n9.n.b(obj);
        return b10 == null ? obj : new x(b10, false, 2, null);
    }

    public static final Object c(Object obj, z9.l lVar) {
        Throwable b10 = n9.n.b(obj);
        return b10 == null ? lVar != null ? new y(obj, lVar) : obj : new x(b10, false, 2, null);
    }

    public static /* synthetic */ Object d(Object obj, z9.l lVar, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            lVar = null;
        }
        return c(obj, lVar);
    }
}
