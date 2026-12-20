package hc;

import java.util.Hashtable;

/* loaded from: classes3.dex */
public abstract class c {
    public static String a(he.n nVar) {
        if (nVar instanceof zb.f) {
            return ((zb.f) nVar).h();
        }
        return null;
    }

    public static he.a b(he.j jVar, String str) {
        return jVar.n0(str);
    }

    public static String c(he.j jVar, String str) {
        return jVar.b(str);
    }

    public static he.a[] d(he.j jVar) {
        he.m e10 = jVar.e();
        he.a[] aVarArr = new he.a[e10.getLength()];
        for (int i10 = 0; i10 < e10.getLength(); i10++) {
            aVarArr[i10] = (he.a) e10.d(i10);
        }
        return aVarArr;
    }

    public static he.g e(he.n nVar) {
        return nVar.r0();
    }

    public static he.j f(he.n nVar) {
        for (he.n firstChild = nVar.getFirstChild(); firstChild != null; firstChild = firstChild.m()) {
            if (firstChild.t0() == 1) {
                return (he.j) firstChild;
            }
        }
        return null;
    }

    public static he.j g(he.n nVar, Hashtable hashtable) {
        for (he.n firstChild = nVar.getFirstChild(); firstChild != null; firstChild = firstChild.m()) {
            if (firstChild.t0() == 1 && !r(firstChild, hashtable)) {
                return (he.j) firstChild;
            }
        }
        return null;
    }

    public static String h(he.n nVar) {
        String T = nVar.T();
        return T != null ? T : nVar.U();
    }

    public static String i(he.n nVar) {
        return nVar.U();
    }

    public static String j(he.n nVar) {
        return nVar.P();
    }

    public static he.j k(he.n nVar) {
        do {
            nVar = nVar.m();
            if (nVar == null) {
                return null;
            }
        } while (nVar.t0() != 1);
        return (he.j) nVar;
    }

    public static he.j l(he.n nVar, Hashtable hashtable) {
        while (true) {
            nVar = nVar.m();
            if (nVar == null) {
                return null;
            }
            if (nVar.t0() == 1 && !r(nVar, hashtable)) {
                return (he.j) nVar;
            }
        }
    }

    public static he.j m(he.j jVar) {
        he.n z10 = jVar.z();
        if (z10 instanceof he.j) {
            return (he.j) z10;
        }
        return null;
    }

    public static String n(he.n nVar) {
        return nVar.g();
    }

    public static he.j o(he.g gVar) {
        return gVar.G();
    }

    public static String p(he.n nVar) {
        if (nVar instanceof zb.f) {
            return ((zb.f) nVar).q();
        }
        return null;
    }

    public static String q(he.a aVar) {
        return aVar.getValue();
    }

    public static boolean r(he.n nVar, Hashtable hashtable) {
        return nVar instanceof zb.h ? ((zb.h) nVar).d() : hashtable.containsKey(nVar);
    }

    public static void s(he.n nVar, Hashtable hashtable) {
        if (nVar instanceof zb.h) {
            ((zb.h) nVar).f(true, false);
        } else {
            hashtable.put(nVar, "");
        }
    }

    public static void t(he.n nVar, Hashtable hashtable) {
        if (nVar instanceof zb.h) {
            ((zb.h) nVar).f(false, false);
        } else {
            hashtable.remove(nVar);
        }
    }
}
