package m6;

import h2.s0;
import h2.u0;
import java.sql.SQLException;
import java.util.Enumeration;

/* loaded from: classes.dex */
public class s extends x {
    public s(t tVar) {
        super(tVar);
        h2.f fVar = new h2.f(tVar.f31158k);
        a(fVar.h(), fVar.b(), fVar.n(), fVar.m(), fVar.l());
    }

    private void j(u0 u0Var, n6.a aVar, a aVar2) {
        String[] strArr = new String[1];
        String[] strArr2 = new String[1];
        boolean g10 = h2.c.b().g();
        int i10 = 0;
        while (aVar2.f31098a == null) {
            int i11 = i10 + 1;
            if (i10 < 3) {
                if (n(aVar, strArr, strArr2)) {
                    try {
                        aVar2.f31100c = strArr2[0];
                        aVar2.f31099b = strArr[0];
                        aVar2.f31098a = new n6.d(u0Var, aVar2.f31099b, aVar2.f31100c, aVar);
                    } catch (SQLException e10) {
                        h2.g.u1(null, e10.getMessage());
                    }
                }
                if (g10) {
                    i10 = i11;
                }
            }
            i10 = i11;
        }
        if (!g10 || i10 <= 3) {
            return;
        }
        System.out.println("Can't connect to to database. Exiting ...");
    }

    private a l(String str) {
        a aVar = (a) this.f31165c.get(str);
        k6.c cVar = aVar.f31098a;
        return (cVar == null || ((n6.d) cVar).w()) ? (a) this.f31165c.get("DEFAULT") : aVar;
    }

    private boolean n(n6.a aVar, String[] strArr, String[] strArr2) {
        if (!aVar.F) {
            return false;
        }
        strArr[0] = aVar.f31625c;
        strArr2[0] = aVar.f31626d;
        return true;
    }

    @Override // m6.x
    public void c() {
        Enumeration elements = this.f31165c.elements();
        while (elements.hasMoreElements()) {
            a aVar = (a) elements.nextElement();
            k6.c cVar = aVar.f31098a;
            if (cVar != null) {
                try {
                    try {
                        cVar.close();
                    } catch (SQLException e10) {
                        System.err.println("Error while closing a db connection " + e10.getMessage());
                    }
                } finally {
                    aVar.f31098a = null;
                }
            }
        }
    }

    @Override // m6.x
    public s0 e() {
        return super.e();
    }

    @Override // m6.x
    public t f() {
        return this.f31166d;
    }

    public n6.d k(u0 u0Var, String str) {
        a l10 = l(str);
        k6.c cVar = l10.f31098a;
        if (cVar == null || ((n6.d) cVar).w()) {
            l10 = new a();
            this.f31165c.put(str, l10);
            j(u0Var, this.f31166d.f(str), l10);
        }
        return (n6.d) l10.f31098a;
    }

    public boolean m(String str) {
        a l10 = l(str);
        return (l10 == null || l10.f31098a == null) ? false : true;
    }
}
