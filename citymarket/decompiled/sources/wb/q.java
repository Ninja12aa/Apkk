package wb;

import java.util.Collections;
import java.util.Comparator;
import java.util.Vector;

/* loaded from: classes3.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private static b0 f35767a;

    /* renamed from: b, reason: collision with root package name */
    private static final Comparator f35768b;

    static class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            t tVar = (t) ((b0) obj).f35499b;
            t tVar2 = (t) ((b0) obj2).f35499b;
            String i10 = tVar.i();
            String i11 = tVar2.i();
            String name = tVar.getName();
            String name2 = tVar2.getName();
            int compareTo = i10 == i11 ? 0 : i10 != null ? i11 != null ? i10.compareTo(i11) : 1 : -1;
            return compareTo != 0 ? compareTo : name.compareTo(name2);
        }
    }

    static {
        android.support.v4.media.session.b.a(e.M.G("string"));
        f35767a = null;
        f35768b = new a();
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean A(b0 b0Var, h hVar, b0 b0Var2, h hVar2, boolean z10) {
        short s10;
        Vector vector;
        h hVar3;
        Vector vector2;
        int i10;
        int i11;
        short s11;
        b0 b0Var3;
        Vector vector3;
        Vector vector4;
        h hVar4;
        short s12;
        boolean z11;
        t tVar;
        b0 b0Var4 = b0Var;
        if (b0Var.m() && !b0Var2.k()) {
            throw new i("cos-particle-restrict.a", null);
        }
        if (!b0Var.m() && b0Var2.m()) {
            throw new i("cos-particle-restrict.b", null);
        }
        short s13 = b0Var4.f35498a;
        if (s13 == 3) {
            short s14 = ((y) b0Var4.f35499b).f35799a;
            b0 u10 = u(b0Var);
            if (u10 != b0Var4) {
                short s15 = u10.f35498a;
                if (s15 == 3) {
                    s15 = ((y) u10.f35499b).f35799a;
                }
                s14 = s15;
            } else {
                u10 = b0Var4;
            }
            short s16 = s14;
            vector = B(u10);
            b0Var4 = u10;
            s10 = s16;
        } else {
            s10 = s13;
            vector = null;
        }
        int i12 = b0Var4.f35500c;
        int i13 = b0Var4.f35501d;
        if (hVar != null && s10 == 1) {
            t tVar2 = (t) b0Var4.f35499b;
            if (tVar2.f35779f == 1) {
                t[] e10 = hVar.e(tVar2);
                if (e10.length > 0) {
                    Vector vector5 = new Vector(e10.length + 1);
                    for (t tVar3 : e10) {
                        b(vector5, tVar3);
                    }
                    b(vector5, tVar2);
                    Collections.sort(vector5, f35768b);
                    vector2 = vector5;
                    i10 = i12;
                    i11 = i13;
                    s10 = 101;
                    hVar3 = null;
                    s11 = b0Var2.f35498a;
                    if (s11 != 3) {
                        s11 = ((y) b0Var2.f35499b).f35799a;
                        b0Var3 = u(b0Var2);
                        if (b0Var3 != b0Var2) {
                            short s17 = b0Var3.f35498a;
                            if (s17 == 3) {
                                s17 = ((y) b0Var3.f35499b).f35799a;
                            }
                            s11 = s17;
                        } else {
                            b0Var3 = b0Var2;
                        }
                        vector3 = B(b0Var3);
                    } else {
                        b0Var3 = b0Var2;
                        vector3 = null;
                    }
                    int i14 = b0Var3.f35500c;
                    int i15 = b0Var3.f35501d;
                    if (hVar2 != null && s11 == 1) {
                        tVar = (t) b0Var3.f35499b;
                        if (tVar.f35779f == 1) {
                            t[] e11 = hVar2.e(tVar);
                            if (e11.length > 0) {
                                Vector vector6 = new Vector(e11.length + 1);
                                for (t tVar4 : e11) {
                                    b(vector6, tVar4);
                                }
                                b(vector6, tVar);
                                Collections.sort(vector6, f35768b);
                                vector4 = vector6;
                                z11 = true;
                                s12 = 101;
                                hVar4 = null;
                                if (s10 == 1) {
                                    if (s12 == 1) {
                                        j((t) b0Var4.f35499b, i12, i13, (t) b0Var3.f35499b, i14, i15);
                                        return z11;
                                    }
                                    if (s12 == 2) {
                                        g((t) b0Var4.f35499b, i12, i13, (c0) b0Var3.f35499b, i14, i15, z10);
                                        return z11;
                                    }
                                    switch (s12) {
                                        case 101:
                                            Vector vector7 = new Vector();
                                            vector7.addElement(b0Var4);
                                            m(vector7, 1, 1, hVar3, vector4, i14, i15, hVar4);
                                            return z11;
                                        case 102:
                                        case 103:
                                            Vector vector8 = new Vector();
                                            vector8.addElement(b0Var4);
                                            l(vector8, 1, 1, hVar3, vector4, i14, i15, hVar4);
                                            return z11;
                                        default:
                                            throw new i("Internal-Error", new Object[]{"in particleValidRestriction"});
                                    }
                                }
                                if (s10 == 2) {
                                    if (s12 != 1) {
                                        if (s12 == 2) {
                                            i((c0) b0Var4.f35499b, i12, i13, (c0) b0Var3.f35499b, i14, i15);
                                            return z11;
                                        }
                                        switch (s12) {
                                            case 101:
                                            case 102:
                                            case 103:
                                                break;
                                            default:
                                                throw new i("Internal-Error", new Object[]{"in particleValidRestriction"});
                                        }
                                    }
                                    throw new i("cos-particle-restrict.2", new Object[]{"any:choice,sequence,all,elt"});
                                }
                                switch (s10) {
                                    case 101:
                                        if (s12 != 1) {
                                            if (s12 == 2) {
                                                if (i10 == -2) {
                                                    i10 = b0Var4.o();
                                                }
                                                h(vector2, i10, i11 == -2 ? b0Var4.n() : i11, hVar3, b0Var3, i14, i15, z10);
                                                return z11;
                                            }
                                            switch (s12) {
                                                case 101:
                                                    m(vector2, i12, i13, hVar3, vector4, i14, i15, hVar4);
                                                    return z11;
                                                case 102:
                                                case 103:
                                                    break;
                                                default:
                                                    throw new i("Internal-Error", new Object[]{"in particleValidRestriction"});
                                            }
                                        }
                                        throw new i("cos-particle-restrict.2", new Object[]{"choice:all,sequence,elt"});
                                    case 102:
                                        if (s12 == 1) {
                                            throw new i("cos-particle-restrict.2", new Object[]{"seq:elt"});
                                        }
                                        if (s12 == 2) {
                                            if (i10 == -2) {
                                                i10 = b0Var4.o();
                                            }
                                            h(vector2, i10, i11 == -2 ? b0Var4.n() : i11, hVar3, b0Var3, i14, i15, z10);
                                            return z11;
                                        }
                                        switch (s12) {
                                            case 101:
                                                int size = i12 * vector2.size();
                                                if (i13 != -1) {
                                                    i13 *= vector2.size();
                                                }
                                                f(vector2, size, i13, hVar3, vector4, i14, i15, hVar4);
                                                return z11;
                                            case 102:
                                                l(vector2, i12, i13, hVar3, vector4, i14, i15, hVar4);
                                                return z11;
                                            case 103:
                                                n(vector2, i12, i13, hVar3, vector4, i14, i15, hVar4);
                                                return z11;
                                            default:
                                                throw new i("Internal-Error", new Object[]{"in particleValidRestriction"});
                                        }
                                    case 103:
                                        if (s12 != 1) {
                                            if (s12 == 2) {
                                                if (i10 == -2) {
                                                    i10 = b0Var4.o();
                                                }
                                                h(vector2, i10, i11 == -2 ? b0Var4.n() : i11, hVar3, b0Var3, i14, i15, z10);
                                                return z11;
                                            }
                                            switch (s12) {
                                                case 101:
                                                case 102:
                                                    break;
                                                case 103:
                                                    l(vector2, i12, i13, hVar3, vector4, i14, i15, hVar4);
                                                    return z11;
                                                default:
                                                    throw new i("Internal-Error", new Object[]{"in particleValidRestriction"});
                                            }
                                        }
                                        throw new i("cos-particle-restrict.2", new Object[]{"all:choice,sequence,elt"});
                                    default:
                                        return z11;
                                }
                            }
                        }
                    }
                    vector4 = vector3;
                    hVar4 = hVar2;
                    s12 = s11;
                    z11 = false;
                    if (s10 == 1) {
                    }
                }
            }
        }
        hVar3 = hVar;
        vector2 = vector;
        i10 = -2;
        i11 = -2;
        s11 = b0Var2.f35498a;
        if (s11 != 3) {
        }
        int i142 = b0Var3.f35500c;
        int i152 = b0Var3.f35501d;
        if (hVar2 != null) {
            tVar = (t) b0Var3.f35499b;
            if (tVar.f35779f == 1) {
            }
        }
        vector4 = vector3;
        hVar4 = hVar2;
        s12 = s11;
        z11 = false;
        if (s10 == 1) {
        }
    }

    private static Vector B(b0 b0Var) {
        short s10 = b0Var.f35498a;
        if (s10 == 1 || s10 == 2) {
            return null;
        }
        Vector vector = new Vector();
        y yVar = (y) b0Var.f35499b;
        for (int i10 = 0; i10 < yVar.f35801c; i10++) {
            s(yVar.f35799a, yVar.f35800b[i10], vector);
        }
        return vector;
    }

    static void C(ob.n nVar, bc.b bVar, String str, Object[] objArr) {
        if (bVar != null) {
            nVar.h(bVar, "http://www.w3.org/TR/xml-schema-1", str, objArr, (short) 1);
        } else {
            nVar.j("http://www.w3.org/TR/xml-schema-1", str, objArr, (short) 1);
        }
    }

    public static Object a(lc.u uVar, String str, org.apache.xerces.impl.dv.i iVar, org.apache.xerces.impl.dv.h hVar) {
        if (uVar.g() == 16) {
            android.support.v4.media.session.b.a(uVar);
            throw null;
        }
        p pVar = (p) uVar;
        short s10 = pVar.f35761i;
        if (s10 == 1) {
            throw null;
        }
        if (s10 == 3 && ((b0) pVar.r()).k()) {
            throw null;
        }
        return null;
    }

    private static void b(Vector vector, t tVar) {
        b0 b0Var = new b0();
        b0Var.f35499b = tVar;
        b0Var.f35498a = (short) 1;
        vector.addElement(b0Var);
    }

    private static boolean c(p pVar, lc.u uVar, short s10) {
        if (pVar == uVar) {
            return true;
        }
        if ((pVar.f35756d & s10) != 0) {
            return false;
        }
        lc.u uVar2 = pVar.f35755c;
        if (uVar2 == uVar) {
            return true;
        }
        p pVar2 = e.L;
        if (uVar2 != pVar2 && uVar2 != null) {
            if (uVar2.g() == 15) {
                return c((p) uVar2, uVar, s10);
            }
            if (uVar2.g() == 16) {
                if (uVar.g() == 15) {
                    if (uVar != pVar2) {
                        return false;
                    }
                    uVar = null;
                }
                android.support.v4.media.session.b.a(uVar2);
                android.support.v4.media.session.b.a(uVar);
                return o(null, null, s10);
            }
        }
        return false;
    }

    public static void d(p pVar, b0 b0Var, hc.p pVar2, h hVar) {
        short s10 = b0Var.f35498a;
        if (s10 == 2) {
            return;
        }
        int i10 = 0;
        lc.t tVar = b0Var.f35499b;
        if (s10 != 1) {
            y yVar = (y) tVar;
            while (i10 < yVar.f35801c) {
                d(pVar, yVar.f35800b[i10], pVar2, hVar);
                i10++;
            }
            return;
        }
        t tVar2 = (t) tVar;
        q(pVar, tVar2, pVar2);
        if (tVar2.f35779f == 1) {
            t[] e10 = hVar.e(tVar2);
            while (i10 < e10.length) {
                q(pVar, e10[i10], pVar2);
                i10++;
            }
        }
    }

    private static void e(t tVar, t tVar2) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        r8 = r8 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void f(Vector vector, int i10, int i11, h hVar, Vector vector2, int i12, int i13, h hVar2) {
        if (!k(i10, i11, i12, i13)) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.toString(i10);
            objArr[1] = i11 == -1 ? "unbounded" : Integer.toString(i11);
            objArr[2] = Integer.toString(i12);
            objArr[3] = i13 != -1 ? Integer.toString(i13) : "unbounded";
            throw new i("rcase-MapAndSum.2", objArr);
        }
        int size = vector.size();
        int size2 = vector2.size();
        int i14 = 0;
        while (i14 < size) {
            b0 b0Var = (b0) vector.elementAt(i14);
            for (int i15 = 0; i15 < size2; i15++) {
                try {
                    z(b0Var, hVar, (b0) vector2.elementAt(i15), hVar2);
                    break;
                } catch (i unused) {
                }
            }
            throw new i("rcase-MapAndSum.1", null);
        }
    }

    private static void g(t tVar, int i10, int i11, c0 c0Var, int i12, int i13, boolean z10) {
        if (!z10 || k(i10, i11, i12, i13)) {
            if (!c0Var.j(tVar.f35775b)) {
                throw new i("rcase-NSCompat.1", new Object[]{tVar.f35774a, tVar.f35775b});
            }
            return;
        }
        Object[] objArr = new Object[5];
        objArr[0] = tVar.f35774a;
        objArr[1] = Integer.toString(i10);
        objArr[2] = i11 == -1 ? "unbounded" : Integer.toString(i11);
        objArr[3] = Integer.toString(i12);
        objArr[4] = i13 != -1 ? Integer.toString(i13) : "unbounded";
        throw new i("rcase-NSCompat.2", objArr);
    }

    private static void h(Vector vector, int i10, int i11, h hVar, b0 b0Var, int i12, int i13, boolean z10) {
        if (z10 && !k(i10, i11, i12, i13)) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.toString(i10);
            objArr[1] = i11 == -1 ? "unbounded" : Integer.toString(i11);
            objArr[2] = Integer.toString(i12);
            objArr[3] = i13 != -1 ? Integer.toString(i13) : "unbounded";
            throw new i("rcase-NSRecurseCheckCardinality.2", objArr);
        }
        int size = vector.size();
        for (int i14 = 0; i14 < size; i14++) {
            try {
                A((b0) vector.elementAt(i14), hVar, b0Var, null, false);
            } catch (i unused) {
                throw new i("rcase-NSRecurseCheckCardinality.1", null);
            }
        }
    }

    private static void i(c0 c0Var, int i10, int i11, c0 c0Var2, int i12, int i13) {
        if (k(i10, i11, i12, i13)) {
            if (!c0Var.o(c0Var2)) {
                throw new i("rcase-NSSubset.1", null);
            }
            if (c0Var.t(c0Var2)) {
                throw new i("rcase-NSSubset.3", new Object[]{c0Var.m(), c0Var2.m()});
            }
            return;
        }
        Object[] objArr = new Object[4];
        objArr[0] = Integer.toString(i10);
        objArr[1] = i11 == -1 ? "unbounded" : Integer.toString(i11);
        objArr[2] = Integer.toString(i12);
        objArr[3] = i13 != -1 ? Integer.toString(i13) : "unbounded";
        throw new i("rcase-NSSubset.2", objArr);
    }

    private static void j(t tVar, int i10, int i11, t tVar2, int i12, int i13) {
        if (tVar.f35774a != tVar2.f35774a || tVar.f35775b != tVar2.f35775b) {
            throw new i("rcase-NameAndTypeOK.1", new Object[]{tVar.f35774a, tVar.f35775b, tVar2.f35774a, tVar2.f35775b});
        }
        if (!tVar2.n() && tVar.n()) {
            throw new i("rcase-NameAndTypeOK.2", new Object[]{tVar.f35774a});
        }
        if (!k(i10, i11, i12, i13)) {
            Object[] objArr = new Object[5];
            objArr[0] = tVar.f35774a;
            objArr[1] = Integer.toString(i10);
            objArr[2] = i11 == -1 ? "unbounded" : Integer.toString(i11);
            objArr[3] = Integer.toString(i12);
            objArr[4] = i13 != -1 ? Integer.toString(i13) : "unbounded";
            throw new i("rcase-NameAndTypeOK.3", objArr);
        }
        if (tVar2.l() == 2) {
            if (tVar.l() != 2) {
                throw new i("rcase-NameAndTypeOK.4.a", new Object[]{tVar.f35774a, tVar2.f35784k.k()});
            }
            boolean z10 = tVar.f35776c.g() == 16 || ((p) tVar.f35776c).f35761i == 1;
            if ((!z10 && !tVar2.f35784k.f32451a.equals(tVar.f35784k.f32451a)) || (z10 && !tVar2.f35784k.f32452b.equals(tVar.f35784k.f32452b))) {
                throw new i("rcase-NameAndTypeOK.4.b", new Object[]{tVar.f35774a, tVar.f35784k.k(), tVar2.f35784k.k()});
            }
        }
        e(tVar, tVar2);
        short s10 = tVar.f35781h;
        short s11 = tVar2.f35781h;
        if ((s10 & s11) != s11 || (s10 == 0 && s11 != 0)) {
            throw new i("rcase-NameAndTypeOK.6", new Object[]{tVar.f35774a});
        }
        if (!p(tVar.f35776c, tVar2.f35776c, (short) 25)) {
            throw new i("rcase-NameAndTypeOK.7", new Object[]{tVar.f35774a, tVar.f35776c.getName(), tVar2.f35776c.getName()});
        }
    }

    private static boolean k(int i10, int i11, int i12, int i13) {
        if (i10 < i12) {
            return false;
        }
        if (i13 != -1) {
            return i11 != -1 && i11 <= i13;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        r1 = r1 + 1;
        r11 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void l(Vector vector, int i10, int i11, h hVar, Vector vector2, int i12, int i13, h hVar2) {
        int i14 = 0;
        if (!k(i10, i11, i12, i13)) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.toString(i10);
            objArr[1] = i11 == -1 ? "unbounded" : Integer.toString(i11);
            objArr[2] = Integer.toString(i12);
            objArr[3] = i13 != -1 ? Integer.toString(i13) : "unbounded";
            throw new i("rcase-Recurse.1", objArr);
        }
        int size = vector.size();
        int size2 = vector2.size();
        int i15 = 0;
        while (i14 < size) {
            b0 b0Var = (b0) vector.elementAt(i14);
            int i16 = i15;
            while (i15 < size2) {
                b0 b0Var2 = (b0) vector2.elementAt(i15);
                i16++;
                try {
                    z(b0Var, hVar, b0Var2, hVar2);
                    break;
                } catch (i unused) {
                    if (!b0Var2.k()) {
                        throw new i("rcase-Recurse.2", null);
                    }
                    i15++;
                }
            }
            throw new i("rcase-Recurse.2", null);
        }
        while (i15 < size2) {
            if (!((b0) vector2.elementAt(i15)).k()) {
                throw new i("rcase-Recurse.2", null);
            }
            i15++;
        }
    }

    private static void m(Vector vector, int i10, int i11, h hVar, Vector vector2, int i12, int i13, h hVar2) {
        if (!k(i10, i11, i12, i13)) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.toString(i10);
            objArr[1] = i11 == -1 ? "unbounded" : Integer.toString(i11);
            objArr[2] = Integer.toString(i12);
            objArr[3] = i13 != -1 ? Integer.toString(i13) : "unbounded";
            throw new i("rcase-RecurseLax.1", objArr);
        }
        int size = vector.size();
        int size2 = vector2.size();
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            b0 b0Var = (b0) vector.elementAt(i15);
            int i16 = i14;
            while (i14 < size2) {
                int i17 = i16 + 1;
                try {
                    i14 = z(b0Var, hVar, (b0) vector2.elementAt(i14), hVar2) ? i16 : i17;
                } catch (i unused) {
                    i14++;
                    i16 = i17;
                }
            }
            throw new i("rcase-RecurseLax.2", null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        r12[r5] = true;
        r13 = r13 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void n(Vector vector, int i10, int i11, h hVar, Vector vector2, int i12, int i13, h hVar2) {
        if (!k(i10, i11, i12, i13)) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.toString(i10);
            objArr[1] = i11 == -1 ? "unbounded" : Integer.toString(i11);
            objArr[2] = Integer.toString(i12);
            objArr[3] = i13 != -1 ? Integer.toString(i13) : "unbounded";
            throw new i("rcase-RecurseUnordered.1", objArr);
        }
        int size = vector.size();
        int size2 = vector2.size();
        boolean[] zArr = new boolean[size2];
        int i14 = 0;
        while (i14 < size) {
            b0 b0Var = (b0) vector.elementAt(i14);
            int i15 = 0;
            while (i15 < size2) {
                try {
                    z(b0Var, hVar, (b0) vector2.elementAt(i15), hVar2);
                    if (!zArr[i15]) {
                        break;
                    } else {
                        throw new i("rcase-RecurseUnordered.2", null);
                    }
                } catch (i unused) {
                    i15++;
                }
            }
            throw new i("rcase-RecurseUnordered.2", null);
        }
        for (int i16 = 0; i16 < size2; i16++) {
            b0 b0Var2 = (b0) vector2.elementAt(i16);
            if (!zArr[i16] && !b0Var2.k()) {
                throw new i("rcase-RecurseUnordered.2", null);
            }
        }
    }

    private static boolean o(org.apache.xerces.impl.dv.k kVar, org.apache.xerces.impl.dv.k kVar2, short s10) {
        if (kVar == kVar2) {
            return true;
        }
        if ((s10 & 2) == 0 && (kVar.e().c() & 2) == 0) {
            android.support.v4.media.session.b.a(kVar.e());
            if (kVar2 == null) {
                return true;
            }
            p pVar = e.L;
            if ((kVar.a() == 2 || kVar.a() == 3) && kVar2 == null) {
                return true;
            }
            if (kVar2.a() == 3) {
                lc.q d10 = kVar2.d();
                int length = d10.getLength();
                for (int i10 = 0; i10 < length; i10++) {
                    android.support.v4.media.session.b.a(d10.d(i10));
                    if (o(kVar, null, s10)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean p(lc.u uVar, lc.u uVar2, short s10) {
        p pVar = e.L;
        if (uVar == pVar) {
            return uVar == uVar2;
        }
        if (uVar == null) {
            return uVar2 == pVar || uVar2 == null;
        }
        if (uVar.g() != 16) {
            return c((p) uVar, uVar2, s10);
        }
        if (uVar2.g() == 15) {
            if (uVar2 != pVar) {
                return false;
            }
            uVar2 = null;
        }
        android.support.v4.media.session.b.a(uVar);
        android.support.v4.media.session.b.a(uVar2);
        return o(null, null, s10);
    }

    public static void q(p pVar, t tVar, hc.p pVar2) {
        String str = tVar.f35774a + "," + tVar.f35775b;
        t tVar2 = (t) pVar2.b(str);
        if (tVar2 == null) {
            pVar2.h(str, tVar);
        } else if (tVar != tVar2 && tVar.f35776c != tVar2.f35776c) {
            throw new i("cos-element-consistent", new Object[]{pVar.f35753a, tVar.f35774a});
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x018e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0197 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void r(v vVar, h hVar, yb.a aVar, ob.n nVar) {
        boolean z10;
        yb.h p10;
        boolean e10;
        e[] b10 = vVar.b();
        int i10 = 1;
        for (int length = b10.length - 1; length >= 0; length--) {
            hVar.a(b10[length].O());
        }
        b0 b0Var = new b0();
        b0 b0Var2 = new b0();
        b0Var.f35498a = (short) 3;
        b0Var2.f35498a = (short) 3;
        int length2 = b10.length - 1;
        while (length2 >= 0) {
            w[] M = b10[length2].M();
            bc.b[] L = b10[length2].L();
            int i11 = 0;
            while (i11 < M.length) {
                w wVar = M[i11];
                y yVar = wVar.f35794c;
                int i12 = i11 + 2;
                y yVar2 = M[i11 + 1].f35794c;
                b0Var.f35499b = yVar;
                b0Var2.f35499b = yVar2;
                if (yVar2 == null) {
                    if (yVar != null) {
                        bc.b bVar = L[(i12 / 2) - i10];
                        Object[] objArr = new Object[2];
                        objArr[0] = wVar.f35792a;
                        objArr[i10] = "rcase-Recurse.2";
                        C(nVar, bVar, "src-redefine.6.2.2", objArr);
                    }
                } else if (yVar != null) {
                    try {
                        z(b0Var, hVar, b0Var2, hVar);
                    } catch (i e11) {
                        String b11 = e11.b();
                        int i13 = (i12 / 2) - i10;
                        C(nVar, L[i13], b11, e11.a());
                        C(nVar, L[i13], "src-redefine.6.2.2", new Object[]{wVar.f35792a, b11});
                    }
                } else if (!b0Var2.k()) {
                    bc.b bVar2 = L[(i12 / 2) - i10];
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = wVar.f35792a;
                    objArr2[i10] = "rcase-Recurse.2";
                    C(nVar, bVar2, "src-redefine.6.2.2", objArr2);
                }
                i11 = i12;
                i10 = 1;
            }
            length2--;
            i10 = 1;
        }
        hc.p pVar = new hc.p();
        for (int length3 = b10.length - 1; length3 >= 0; length3--) {
            e eVar = b10[length3];
            boolean z11 = eVar.E;
            p[] S = eVar.S();
            bc.b[] R = b10[length3].R();
            int i14 = 0;
            for (int i15 = 0; i15 < S.length; i15++) {
                if (!z11 && S[i15].f35762j != null) {
                    pVar.a();
                    try {
                        p pVar2 = S[i15];
                        d(pVar2, pVar2.f35762j, pVar, hVar);
                    } catch (i e12) {
                        C(nVar, R[i15], e12.b(), e12.a());
                    }
                }
                p pVar3 = S[i15];
                lc.u uVar = pVar3.f35755c;
                if (uVar != null && uVar != e.L && pVar3.f35756d == 2 && (uVar instanceof p)) {
                    b0 b0Var3 = pVar3.f35762j;
                    b0 b0Var4 = ((p) uVar).f35762j;
                    if (b0Var3 != null) {
                        if (b0Var4 != null) {
                            try {
                                z(b0Var3, hVar, ((p) uVar).f35762j, hVar);
                            } catch (i e13) {
                                C(nVar, R[i15], e13.b(), e13.a());
                                z10 = true;
                                C(nVar, R[i15], "derivation-ok-restriction.5.4.2", new Object[]{S[i15].f35753a});
                            }
                        } else {
                            z10 = true;
                            C(nVar, R[i15], "derivation-ok-restriction.5.4.2", new Object[]{pVar3.f35753a});
                        }
                        p10 = S[i15].p(aVar, z10);
                        if (p10 != null) {
                            try {
                                e10 = p10.e(hVar);
                            } catch (i e14) {
                                C(nVar, R[i15], e14.b(), e14.a());
                            }
                            if (z11 && e10) {
                                S[i14] = S[i15];
                                i14++;
                            }
                        }
                        e10 = false;
                        if (z11) {
                            S[i14] = S[i15];
                            i14++;
                        }
                    } else if (b0Var4 != null && !b0Var4.k()) {
                        C(nVar, R[i15], "derivation-ok-restriction.5.3.2", new Object[]{S[i15].f35753a, S[i15].f35755c.getName()});
                    }
                }
                z10 = true;
                p10 = S[i15].p(aVar, z10);
                if (p10 != null) {
                }
                e10 = false;
                if (z11) {
                }
            }
            if (!z11) {
                b10[length3].b0(i14);
                b10[length3].E = true;
            }
        }
    }

    private static void s(int i10, b0 b0Var, Vector vector) {
        int i11 = b0Var.f35500c;
        int i12 = b0Var.f35501d;
        short s10 = b0Var.f35498a;
        if (s10 == 3) {
            s10 = ((y) b0Var.f35499b).f35799a;
        }
        if (s10 == 1 || s10 == 2) {
            vector.addElement(b0Var);
            return;
        }
        if (i11 == 1 && i12 == 1) {
            if (i10 == s10) {
                y yVar = (y) b0Var.f35499b;
                for (int i13 = 0; i13 < yVar.f35801c; i13++) {
                    s(s10, yVar.f35800b[i13], vector);
                }
                return;
            }
            if (b0Var.m()) {
                return;
            }
        }
        vector.addElement(b0Var);
    }

    public static b0 t() {
        if (f35767a == null) {
            y yVar = new y();
            yVar.f35799a = (short) 102;
            yVar.f35801c = 0;
            yVar.f35800b = null;
            bc.f fVar = bc.f.f5314c;
            yVar.f35802d = fVar;
            b0 b0Var = new b0();
            b0Var.f35498a = (short) 3;
            b0Var.f35499b = yVar;
            b0Var.f35502e = fVar;
            f35767a = b0Var;
        }
        return f35767a;
    }

    private static b0 u(b0 b0Var) {
        lc.t tVar;
        short s10 = b0Var.f35498a;
        return (s10 == 1 || s10 == 2 || b0Var.f35500c != 1 || b0Var.f35501d != 1 || (tVar = b0Var.f35499b) == null || ((y) tVar).f35801c != 1) ? b0Var : u(((y) tVar).f35800b[0]);
    }

    public static boolean v(Object obj, Object obj2, h hVar) {
        if (!(obj instanceof t)) {
            return obj2 instanceof t ? x((t) obj2, (c0) obj, hVar) : y((c0) obj, (c0) obj2);
        }
        t tVar = (t) obj;
        return obj2 instanceof t ? w(tVar, (t) obj2, hVar) : x(tVar, (c0) obj2, hVar);
    }

    public static boolean w(t tVar, t tVar2, h hVar) {
        if (tVar.f35774a == tVar2.f35774a && tVar.f35775b == tVar2.f35775b) {
            return true;
        }
        t[] e10 = hVar.e(tVar);
        for (int length = e10.length - 1; length >= 0; length--) {
            t tVar3 = e10[length];
            if (tVar3.f35774a == tVar2.f35774a && tVar3.f35775b == tVar2.f35775b) {
                return true;
            }
        }
        t[] e11 = hVar.e(tVar2);
        for (int length2 = e11.length - 1; length2 >= 0; length2--) {
            t tVar4 = e11[length2];
            if (tVar4.f35774a == tVar.f35774a && tVar4.f35775b == tVar.f35775b) {
                return true;
            }
        }
        return false;
    }

    public static boolean x(t tVar, c0 c0Var, h hVar) {
        if (c0Var.j(tVar.f35775b)) {
            return true;
        }
        t[] e10 = hVar.e(tVar);
        for (int length = e10.length - 1; length >= 0; length--) {
            if (c0Var.j(e10[length].f35775b)) {
                return true;
            }
        }
        return false;
    }

    public static boolean y(c0 c0Var, c0 c0Var2) {
        c0 p10 = c0Var.p(c0Var2, c0Var.f35510b);
        return (p10 != null && p10.f35509a == 3 && p10.f35511c.length == 0) ? false : true;
    }

    private static boolean z(b0 b0Var, h hVar, b0 b0Var2, h hVar2) {
        return A(b0Var, hVar, b0Var2, hVar2, true);
    }
}
