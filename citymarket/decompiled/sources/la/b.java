package la;

import aa.y;
import ia.r1;
import ia.x;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.v;
import n9.n;
import n9.o;
import r9.d;
import r9.g;
import t9.h;
import z9.p;

/* loaded from: classes3.dex */
public abstract class b {
    public static final void a(p pVar, Object obj, d dVar) {
        Object a10;
        Object c10;
        d a11 = h.a(dVar);
        try {
            g context = dVar.getContext();
            Object c11 = a0.c(context, null);
            try {
                a10 = ((p) y.c(pVar, 2)).n(obj, a11);
                c10 = s9.d.c();
                if (a10 == c10) {
                    return;
                }
            } finally {
                a0.a(context, c11);
            }
        } catch (Throwable th) {
            n.a aVar = n.f31755a;
            a10 = o.a(th);
        }
        a11.i(n.a(a10));
    }

    public static final Object b(v vVar, Object obj, p pVar) {
        Object xVar;
        Object c10;
        Object g02;
        Object c11;
        try {
            xVar = ((p) y.c(pVar, 2)).n(obj, vVar);
        } catch (Throwable th) {
            xVar = new x(th, false, 2, null);
        }
        c10 = s9.d.c();
        if (xVar == c10 || (g02 = vVar.g0(xVar)) == r1.f29432b) {
            c11 = s9.d.c();
            return c11;
        }
        if (g02 instanceof x) {
            throw ((x) g02).f29452a;
        }
        return r1.h(g02);
    }
}
