package l3;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import e3.b0;
import e3.c0;
import e3.f0;
import e3.h0;
import e3.k0;
import e3.q0;
import e3.s;
import e3.t;
import e3.u0;
import e3.v0;
import e3.w0;
import e3.x0;
import java.util.Iterator;
import java.util.List;
import k3.v;
import u3.g0;
import x3.n;

/* loaded from: classes.dex */
public class m extends i {
    private v0 A(x0 x0Var, t3.b bVar) {
        v0 v0Var = new v0(x0Var, bVar.l("@id"));
        v0Var.setName(bVar.i("@name", ""));
        v0Var.d(bVar.i("@description", ""));
        t3.b c10 = bVar.c("list");
        if (c10 != null) {
            v0Var.f(B(x0Var, v0Var, c10));
        }
        t3.b c11 = bVar.c("detail");
        if (c11 != null) {
            u(x0Var, v0Var, c11);
        }
        return v0Var;
    }

    private w0 B(x0 x0Var, v0 v0Var, t3.b bVar) {
        w0 w0Var = new w0(v0Var);
        w0Var.g0(bVar);
        w(w0Var.c(), bVar);
        C(x0Var, bVar, w0Var);
        K(w0Var, bVar);
        H(w0Var, bVar);
        l(w0Var);
        G(w0Var, bVar, w0Var.t());
        z(w0Var, bVar);
        return w0Var;
    }

    private static void C(x0 x0Var, t3.b bVar, c0 c0Var) {
        t(bVar, c0Var);
        if (g0.f34473r.i(x0Var.b())) {
            return;
        }
        Iterator<E> it = c0Var.j().iterator();
        while (it.hasNext()) {
            b0 b0Var = (b0) it.next();
            if (b0Var.d()) {
                x0Var.h(b0Var.q());
            }
        }
    }

    private static void D(c0 c0Var, t3.b bVar, List list) {
        t3.b c10 = bVar.c("components");
        if (c10 != null) {
            s(c0Var, c10.e("action"), list);
        }
    }

    public static void E(List list, t3.b bVar) {
        for (t3.b bVar2 : bVar.e("parameter")) {
            k0 k0Var = new k0(bVar2.getString("@name"), bVar2.l("@accessor"));
            k0Var.m1(bVar2);
            list.add(k0Var);
        }
    }

    private static e3.b F(h0 h0Var, t3.b bVar) {
        String l10 = bVar.l("@name");
        String l11 = bVar.l("@value");
        e3.b o10 = o(l10, l11, bVar.c("expression"));
        e3.h m10 = m(h0Var, l11);
        if (m10 != null) {
            o10.i(m10);
        }
        return o10;
    }

    private static void G(c0 c0Var, t3.b bVar, List list) {
        t3.b c10 = bVar.c("actions");
        if (c10 != null) {
            s(c0Var, c10.e("action"), list);
        }
    }

    private static void H(c0 c0Var, t3.b bVar) {
        t3.b c10 = bVar.c("rules");
        if (c10 != null) {
            c0Var.f0().a(c10);
        }
    }

    private static void I(x0 x0Var, t tVar, t3.b bVar) {
        q0 q0Var = new q0(tVar);
        q0Var.g0(bVar);
        w(q0Var.c(), bVar);
        t(bVar, q0Var);
        K(q0Var, bVar);
        H(q0Var, bVar);
        l(q0Var);
        G(q0Var, bVar, q0Var.t());
        z(q0Var, bVar);
        tVar.T0().add(q0Var);
    }

    private static void J(x0 x0Var, v0 v0Var, t tVar, t3.b bVar) {
        t3.b c10 = bVar.c("sections");
        if (c10 != null) {
            t3.a e10 = c10.e("section");
            for (int i10 = 0; i10 < e10.length(); i10++) {
                I(x0Var, tVar, e10.M(i10));
            }
        }
    }

    public static void K(h0 h0Var, t3.b bVar) {
        t3.b c10 = bVar.c("variables");
        if (c10 != null) {
            Iterator it = c10.e("variable").iterator();
            while (it.hasNext()) {
                h0Var.E().add(new u0((t3.b) it.next()));
            }
        }
    }

    private static void l(s sVar) {
        for (k0 k0Var : sVar.c()) {
            e3.h m10 = m(sVar, k0Var.getName());
            if (m10 != null) {
                k0Var.M0(m10.z0());
                k0Var.h1(m10.d());
                k0Var.g1(m10.e());
            }
        }
    }

    private static e3.h m(h0 h0Var, String str) {
        if (h0Var != null && !x2.h.h(str)) {
            u0 U = h0Var.U(str);
            if (U != null) {
                return U;
            }
            if (h0Var instanceof c0) {
                Iterator<E> it = ((c0) h0Var).j().iterator();
                while (it.hasNext()) {
                    e3.h l10 = ((b0) it.next()).l(str);
                    if (l10 != null) {
                        return l10;
                    }
                }
            }
        }
        return null;
    }

    public static e3.b o(String str, String str2, t3.b bVar) {
        if (str2 != null) {
            str2 = str2.trim();
        }
        return new e3.b(str, str2, bVar != null ? g3.s.b(bVar) : null);
    }

    public static e3.a p(c0 c0Var, t3.b bVar) {
        if (bVar == null) {
            return null;
        }
        e3.a aVar = new e3.a(c0Var);
        aVar.g0(bVar);
        D(c0Var, bVar, aVar.Z0());
        x(c0Var, bVar, aVar.V0());
        return aVar;
    }

    public static void q(h0 h0Var, List list, t3.b bVar) {
        if (bVar != null) {
            t3.a e10 = bVar.e("parameter");
            for (int i10 = 0; i10 < e10.length(); i10++) {
                list.add(F(h0Var, e10.M(i10)));
            }
        }
    }

    public static void r(h0 h0Var, List list, t3.b bVar) {
        t3.b c10 = bVar.c("parameters");
        if (c10 == null) {
            c10 = bVar.c("Parameters");
        }
        if (c10 != null) {
            q(h0Var, list, c10);
        }
    }

    private static void s(c0 c0Var, t3.a aVar, List list) {
        if (aVar != null) {
            for (int i10 = 0; i10 < aVar.length(); i10++) {
                e3.a p10 = p(c0Var, aVar.M(i10));
                if (p10 != null) {
                    list.add(p10);
                }
            }
        }
    }

    private static void t(t3.b bVar, c0 c0Var) {
        String l10 = bVar.l("@DataProvider");
        t3.a e10 = bVar.e("data");
        e3.m mVar = null;
        for (int i10 = 0; i10 < e10.length(); i10++) {
            e3.m mVar2 = new e3.m(c0Var, e10.M(i10));
            c0Var.j().add(mVar2);
            if (mVar2.getName().equals(l10)) {
                mVar = mVar2;
            }
        }
        ((s) c0Var).Q0(mVar);
    }

    private void u(x0 x0Var, v0 v0Var, t3.b bVar) {
        t tVar = new t(v0Var);
        tVar.g0(bVar);
        J(x0Var, v0Var, tVar, bVar);
        w(tVar.c(), bVar);
        t(bVar, tVar);
        K(tVar, bVar);
        H(tVar, bVar);
        l(tVar);
        G(tVar, bVar, tVar.t());
        z(tVar, bVar);
        v0Var.e(tVar);
    }

    public static void v(h0 h0Var, List list, t3.b bVar) {
        t3.b c10 = bVar.c("eventParameters");
        if (c10 != null) {
            q(h0Var, list, c10);
        }
    }

    private static void w(List list, t3.b bVar) {
        t3.b c10 = bVar.c("parameters");
        if (c10 != null) {
            E(list, c10);
        }
    }

    private static void x(c0 c0Var, t3.b bVar, List list) {
        t3.a e10 = bVar.e("block");
        if (e10.length() == 0) {
            e10 = bVar.e("ForInStatementBlock");
        }
        if (e10.length() == 0) {
            e10 = bVar.e("ForEachLineStatementBlock");
        }
        s(c0Var, e10, list);
    }

    private static v y(c0 c0Var, t3.b bVar) {
        v vVar = new v(c0Var);
        vVar.B(bVar);
        return vVar;
    }

    private static void z(c0 c0Var, t3.b bVar) {
        t3.a e10 = bVar.e("layout");
        for (int i10 = 0; i10 < e10.length(); i10++) {
            v y10 = y(c0Var, e10.M(i10));
            if (n.k(y10)) {
                c0Var.a0().add(y10);
            }
        }
    }

    @Override // l3.i
    public f0 k(Context context, String str) {
        t3.b c10 = i.c(context, x3.v.i(str));
        if (c10 == null) {
            return null;
        }
        g0.f34465j.b(String.format("Loading '%s'.", str));
        return n(c10);
    }

    public x0 n(t3.b bVar) {
        x0 x0Var = new x0();
        t3.b c10 = bVar.c("instance");
        t3.a e10 = c10.e(FirebaseAnalytics.Param.LEVEL);
        String l10 = c10.l("@businessComponent");
        if (l10.length() > 0) {
            x0Var.h(l10);
        }
        x0Var.d().g0(c10.c("instanceProperties"));
        for (int i10 = 0; i10 < e10.length(); i10++) {
            x0Var.g().add(A(x0Var, e10.M(i10)));
        }
        return x0Var;
    }
}
