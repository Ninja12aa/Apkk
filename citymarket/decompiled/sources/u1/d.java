package u1;

import java.util.List;

/* loaded from: classes.dex */
public abstract class d {
    private static List a(v1.c cVar, float f10, k1.i iVar, n0 n0Var) {
        return u.a(cVar, iVar, f10, n0Var, false);
    }

    private static List b(v1.c cVar, k1.i iVar, n0 n0Var) {
        return u.a(cVar, iVar, 1.0f, n0Var, false);
    }

    static q1.a c(v1.c cVar, k1.i iVar) {
        return new q1.a(b(cVar, iVar, g.f34389a));
    }

    static q1.j d(v1.c cVar, k1.i iVar) {
        return new q1.j(a(cVar, w1.l.e(), iVar, i.f34394a));
    }

    public static q1.b e(v1.c cVar, k1.i iVar) {
        return f(cVar, iVar, true);
    }

    public static q1.b f(v1.c cVar, k1.i iVar, boolean z10) {
        return new q1.b(a(cVar, z10 ? w1.l.e() : 1.0f, iVar, l.f34411a));
    }

    static q1.c g(v1.c cVar, k1.i iVar, int i10) {
        return new q1.c(b(cVar, iVar, new o(i10)));
    }

    static q1.d h(v1.c cVar, k1.i iVar) {
        return new q1.d(b(cVar, iVar, r.f34424a));
    }

    static q1.f i(v1.c cVar, k1.i iVar) {
        return new q1.f(u.a(cVar, iVar, w1.l.e(), b0.f34379a, true));
    }

    static q1.g j(v1.c cVar, k1.i iVar) {
        return new q1.g(b(cVar, iVar, g0.f34390a));
    }

    static q1.h k(v1.c cVar, k1.i iVar) {
        return new q1.h(a(cVar, w1.l.e(), iVar, h0.f34392a));
    }
}
