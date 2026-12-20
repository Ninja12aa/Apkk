package r3;

import e3.j0;
import e3.s0;
import e3.t0;
import java.util.Iterator;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public abstract class d {
    private static s0 a(String str) {
        return g0.f34456a.get().h().v(str);
    }

    private static s0 b(String str) {
        s0 a10 = a(str);
        if (a10 != null) {
            return a10;
        }
        throw new IllegalArgumentException(String.format("SDT definition for '%s' is missing.", str));
    }

    public static b c(String str) {
        t0 f10 = g0.f34456a.getDefinition().f(str);
        if (f10 == null) {
            throw new IllegalArgumentException(String.format("BC definition for '%s' is missing.", str));
        }
        b f11 = f(f10);
        f11.initialize();
        return f11;
    }

    public static b d(String str, String str2) {
        t0 f10 = g0.f34456a.getDefinition().f(str);
        if (f10 == null) {
            throw new IllegalArgumentException(String.format("BC definition for '%s' is missing.", str));
        }
        j0 h10 = f10.h(str2);
        if (h10 == null) {
            throw new IllegalArgumentException(String.format("BC Level definition for '%s.%s' is missing.", str, str2));
        }
        b g10 = g(f10, h10);
        g10.initialize();
        return g10;
    }

    public static b e() {
        return f(t0.f27211e);
    }

    public static b f(t0 t0Var) {
        return h(t0Var, t0Var.f27214c, g.f33389d);
    }

    public static b g(t0 t0Var, j0 j0Var) {
        return h(t0Var, j0Var, g.f33389d);
    }

    public static b h(t0 t0Var, j0 j0Var, g gVar) {
        i iVar = new i(t0Var, j0Var);
        iVar.initialize();
        return new c(iVar, gVar);
    }

    public static b i(t0 t0Var, g gVar) {
        return h(t0Var, t0Var.f27214c, gVar);
    }

    public static b j(String str) {
        b f10 = f(b(str).i());
        f10.initialize();
        return f10;
    }

    public static b k(String str, String str2) {
        s0 b10 = b(str);
        j0 O0 = b10.O0(str2);
        if (O0 != null) {
            return h(b10.i(), O0, g.f33389d);
        }
        throw new IllegalArgumentException(String.format("SDT '%s' does not contain a level with name '%s'.", str, str2));
    }

    public static t3.a l(String str, List list) {
        s0 b10 = b(str);
        if (b10.P0().f27142s.isEmpty()) {
            throw new IllegalArgumentException(String.format("SDT '%s' does not contain an item inside.", str));
        }
        e3.h hVar = (e3.h) b10.P0().f27142s.get(0);
        t3.a b11 = g0.f34472q.b();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            t3.b a10 = g0.f34472q.a();
            a10.b(hVar.getName(), str2);
            b11.b0(a10);
        }
        return b11;
    }
}
