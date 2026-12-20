package la;

import kotlinx.coroutines.internal.e;
import n9.n;
import n9.o;
import n9.u;
import r9.d;
import s9.c;
import z9.l;
import z9.p;

/* loaded from: classes3.dex */
public abstract class a {
    private static final void a(d dVar, Throwable th) {
        n.a aVar = n.f31755a;
        dVar.i(n.a(o.a(th)));
        throw th;
    }

    public static final void b(d dVar, d dVar2) {
        d b10;
        try {
            b10 = c.b(dVar);
            n.a aVar = n.f31755a;
            e.c(b10, n.a(u.f31761a), null, 2, null);
        } catch (Throwable th) {
            a(dVar2, th);
        }
    }

    public static final void c(p pVar, Object obj, d dVar, l lVar) {
        d a10;
        d b10;
        try {
            a10 = c.a(pVar, obj, dVar);
            b10 = c.b(a10);
            n.a aVar = n.f31755a;
            e.b(b10, n.a(u.f31761a), lVar);
        } catch (Throwable th) {
            a(dVar, th);
        }
    }

    public static /* synthetic */ void d(p pVar, Object obj, d dVar, l lVar, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            lVar = null;
        }
        c(pVar, obj, dVar, lVar);
    }
}
