package x2;

import android.app.Activity;
import com.genexus.android.core.externalobjects.FileBaseAPI;
import g3.q;
import java.util.Map;

/* loaded from: classes.dex */
class p extends l {

    /* renamed from: i, reason: collision with root package name */
    private final e3.t0 f35995i;

    /* renamed from: j, reason: collision with root package name */
    private final String f35996j;

    /* renamed from: k, reason: collision with root package name */
    private c3.g f35997k;

    p(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        this.f35995i = u3.g0.f34456a.getDefinition().f(aVar.S0());
        this.f35996j = aVar.k("@bcVariable");
    }

    private c3.g M(e3.t0 t0Var, Map map) {
        c3.g P;
        r3.b bVar;
        if (t0Var == null) {
            return c3.g.a(String.format("Structure definition for '%s' not found.", p().S0()));
        }
        s3.b m10 = m(t0Var);
        c3.a k10 = m10.k(t0Var.getName());
        short O = O();
        if (O == 3) {
            bVar = r3.d.f(t0Var);
            bVar.initialize();
            P = P(m10, k10, bVar, map);
        } else if (O == 1 || O == 2) {
            r3.b f10 = r3.d.f(t0Var);
            c3.g b10 = k10.b(f10, x3.m.b(map, t0Var));
            P = b10.f() ? O == 1 ? P(m10, k10, f10, map) : k10.delete() : b10;
            bVar = f10;
        } else {
            bVar = null;
            P = null;
        }
        if (P != null && P.f()) {
            F(this.f35996j, q.b.r(bVar));
        }
        v4.k.g(P.c(), this.f35996j);
        return P;
    }

    private Map N() {
        return h.e(this);
    }

    private short O() {
        if (p().k("@bcMode").equalsIgnoreCase(FileBaseAPI.METHOD_DELETE)) {
            return (short) 2;
        }
        return p().k("@bcMode").equalsIgnoreCase("Update") ? (short) 1 : (short) 3;
    }

    private static c3.g P(s3.b bVar, c3.a aVar, r3.b bVar2, Map map) {
        x3.r Q = Q(bVar, aVar.getName(), bVar2, map);
        return !Q.f() ? c3.g.a(Q.e()) : aVar.f(bVar2);
    }

    private static x3.r Q(s3.b bVar, String str, r3.b bVar2, Map map) {
        if (map == null) {
            return x3.r.g();
        }
        for (e3.h hVar : bVar2.getLevel().f27142s) {
            String str2 = (String) map.get(hVar.getName());
            if (u3.g0.f34473r.i(str2)) {
                bVar2.b(hVar.getName(), str2);
                x3.r b10 = o.b(bVar, str, hVar.W0(), bVar2, hVar);
                if (!b10.f()) {
                    return b10;
                }
            }
        }
        return x3.r.g();
    }

    @Override // x2.l, x2.u0
    public c3.g a() {
        return this.f35997k;
    }

    @Override // x2.l, x2.b, x2.u0
    public Activity b() {
        return super.b();
    }

    @Override // x2.b
    public boolean d() {
        c3.g M = M(this.f35995i, N());
        this.f35997k = M;
        return M.f();
    }

    @Override // x2.b
    public boolean h() {
        return false;
    }
}
