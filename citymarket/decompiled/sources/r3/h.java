package r3;

import e3.j0;
import e3.t0;
import g3.q;
import java.math.BigDecimal;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    private final b f33393a;

    h(b bVar) {
        this.f33393a = bVar;
    }

    private f a(Object obj, j0 j0Var) {
        t3.a<t3.b> f10 = g0.f34472q.f(obj);
        if (f10 == null) {
            g0.f34465j.t("EntitySerializer", String.format("Failed Grid collection deserialization (%s, '%s').", obj.getClass(), obj));
            return null;
        }
        f fVar = new f();
        for (t3.b bVar : f10) {
            b h10 = d.h(j0Var.i(), j0Var, g.f33389d);
            h10.g0(bVar);
            fVar.z(h10);
        }
        return fVar;
    }

    private Object b(Object obj, e3.g0 g0Var) {
        if (g0Var != null) {
            if ("numeric".equalsIgnoreCase(g0Var.getType()) && g0Var.l() == 0) {
                BigDecimal d10 = g0.f34473r.d(String.valueOf(obj));
                if (d10 != null) {
                    return String.valueOf(d10.longValue());
                }
            } else if (g0Var instanceof q3.e) {
                return obj;
            }
        }
        return String.valueOf(obj);
    }

    private f c(String str, Object obj, q3.c cVar) {
        if (obj instanceof f) {
            return (f) obj;
        }
        q.a g10 = g(cVar.getType());
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.size() == 0 || (list.get(0) instanceof b)) {
                f fVar = new f(list, cVar.i());
                fVar.H(g10);
                return fVar;
            }
        }
        t3.a<t3.b> f10 = g0.f34472q.f(obj);
        if (f10 == null) {
            g0.f34465j.t("EntitySerializer", String.format("Failed SDT collection deserialization (%s, '%s').", obj.getClass(), obj));
            return null;
        }
        f fVar2 = new f();
        fVar2.H(g10);
        g a10 = g.a(this.f33393a, str, fVar2);
        for (t3.b bVar : f10) {
            b i10 = d.i(cVar.i(), a10);
            i10.g0(bVar);
            fVar2.z(i10);
        }
        return fVar2;
    }

    private b d(String str, Object obj, t0 t0Var) {
        if (obj instanceof b) {
            return (b) obj;
        }
        t3.b e10 = g0.f34472q.e(obj);
        if (e10 == null) {
            g0.f34465j.t("EntitySerializer", String.format("Failed SDT item deserialization (%s, '%s').", obj.getClass(), obj));
            return null;
        }
        b i10 = d.i(t0Var, g.f(this.f33393a, str));
        i10.g0(e10);
        return i10;
    }

    private l f(Object obj, e3.g0 g0Var) {
        if (obj instanceof l) {
            return (l) obj;
        }
        t3.a f10 = g0.f34472q.f(obj);
        if (f10 == null) {
            g0.f34465j.t("EntitySerializer", String.format("Failed value collection deserialization (%s, '%s').", obj.getClass(), obj));
            return null;
        }
        l lVar = new l(g0Var);
        for (int i10 = 0; i10 < f10.length(); i10++) {
            lVar.add(b(f10.getString(i10), g0Var).toString());
        }
        return lVar;
    }

    private q.a g(String str) {
        if (str.equalsIgnoreCase("gx_sdt")) {
            return q.a.SDT;
        }
        if (str.equalsIgnoreCase("gx_buscomp")) {
            return q.a.BC;
        }
        throw new IllegalArgumentException(String.format("Unsupported type for entity list '%s'.", str));
    }

    public Object e(String str, Object obj) {
        if (obj == null) {
            return null;
        }
        e3.h N = this.f33393a.N(str);
        if (N == null) {
            g0.f34465j.t("EntitySerializer", String.format("Failed deserialization of property '%s' because property definition was not found. Value was '%s'.", str, obj));
            return null;
        }
        q3.c cVar = (q3.c) N.a1(q3.c.class);
        if (cVar == null) {
            if (!N.d()) {
                return b(obj, N.e());
            }
            j0 j0Var = (j0) n5.d.a(j0.class, N);
            return (j0Var == null || !j0Var.q1()) ? f(obj, N.e()) : a(obj, j0Var);
        }
        if (!N.d() && !cVar.d()) {
            b d10 = d(str, obj, cVar.i());
            d10.F(g.f(this.f33393a, str));
            return d10;
        }
        f c10 = c(str, obj, cVar);
        if (c10 != null) {
            return new f(this.f33393a, str, c10);
        }
        g0.f34465j.c(String.format("Unexpected failure during deserialization of '%s'.", obj));
        return null;
    }
}
