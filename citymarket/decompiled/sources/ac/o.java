package ac;

import com.genexus.android.websockets.WebSocketClient;
import hc.r;
import hc.y;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Stack;
import java.util.Vector;
import wb.a0;
import wb.b0;
import wb.e;
import wb.v;
import wb.w;

/* loaded from: classes3.dex */
public class o {
    private Hashtable A;
    private Hashtable B;
    private Hashtable C;
    private Hashtable D;
    private boolean E;
    private boolean F;
    private boolean G;
    boolean H;
    boolean I;
    private ob.n J;
    private kc.i K;
    private f L;
    private hc.q M;
    private v N;
    private wb.r O;
    private jc.d P;
    j Q;
    k R;
    l S;
    m T;
    n U;
    p V;
    q W;
    r X;
    s Y;
    t Z;

    /* renamed from: a, reason: collision with root package name */
    protected Hashtable f750a;

    /* renamed from: a0, reason: collision with root package name */
    zb.k f751a0;

    /* renamed from: b, reason: collision with root package name */
    private Hashtable f752b;

    /* renamed from: b0, reason: collision with root package name */
    fc.l f753b0;

    /* renamed from: c, reason: collision with root package name */
    private Hashtable f754c;

    /* renamed from: c0, reason: collision with root package name */
    b f755c0;

    /* renamed from: d, reason: collision with root package name */
    private Hashtable f756d;

    /* renamed from: d0, reason: collision with root package name */
    private int f757d0;

    /* renamed from: e, reason: collision with root package name */
    private Hashtable f758e;

    /* renamed from: e0, reason: collision with root package name */
    private b0[] f759e0;

    /* renamed from: f, reason: collision with root package name */
    private Hashtable f760f;

    /* renamed from: f0, reason: collision with root package name */
    private he.j[] f761f0;

    /* renamed from: g, reason: collision with root package name */
    private Hashtable f762g;

    /* renamed from: g0, reason: collision with root package name */
    private u[] f763g0;

    /* renamed from: h, reason: collision with root package name */
    private Hashtable f764h;

    /* renamed from: h0, reason: collision with root package name */
    private int[] f765h0;

    /* renamed from: i, reason: collision with root package name */
    private Hashtable f766i;

    /* renamed from: i0, reason: collision with root package name */
    private lc.p[] f767i0;

    /* renamed from: j, reason: collision with root package name */
    private Hashtable f768j;

    /* renamed from: j0, reason: collision with root package name */
    private String[][] f769j0;

    /* renamed from: k, reason: collision with root package name */
    private Hashtable f770k;

    /* renamed from: k0, reason: collision with root package name */
    private int f771k0;

    /* renamed from: l, reason: collision with root package name */
    private Hashtable f772l;

    /* renamed from: l0, reason: collision with root package name */
    private he.j[] f773l0;

    /* renamed from: m, reason: collision with root package name */
    private Hashtable f774m;

    /* renamed from: m0, reason: collision with root package name */
    private u[] f775m0;

    /* renamed from: n, reason: collision with root package name */
    private Hashtable f776n;

    /* renamed from: n0, reason: collision with root package name */
    private wb.t[] f777n0;

    /* renamed from: o, reason: collision with root package name */
    private Hashtable f778o;

    /* renamed from: o0, reason: collision with root package name */
    private String[][] f779o0;

    /* renamed from: p, reason: collision with root package name */
    private Hashtable[] f780p;

    /* renamed from: p0, reason: collision with root package name */
    hc.p f781p0;

    /* renamed from: q, reason: collision with root package name */
    private Hashtable f782q;

    /* renamed from: q0, reason: collision with root package name */
    hc.p f783q0;

    /* renamed from: r, reason: collision with root package name */
    private Hashtable f784r;

    /* renamed from: r0, reason: collision with root package name */
    hc.p f785r0;

    /* renamed from: s, reason: collision with root package name */
    private Hashtable f786s;

    /* renamed from: s0, reason: collision with root package name */
    hc.p f787s0;

    /* renamed from: t, reason: collision with root package name */
    private Vector f788t;

    /* renamed from: t0, reason: collision with root package name */
    hc.p f789t0;

    /* renamed from: u, reason: collision with root package name */
    private Hashtable f790u;

    /* renamed from: u0, reason: collision with root package name */
    hc.p f791u0;

    /* renamed from: v, reason: collision with root package name */
    Hashtable f792v;

    /* renamed from: v0, reason: collision with root package name */
    hc.p f793v0;

    /* renamed from: w, reason: collision with root package name */
    private Hashtable f794w;

    /* renamed from: w0, reason: collision with root package name */
    private Vector f795w0;

    /* renamed from: x, reason: collision with root package name */
    private Hashtable f796x;

    /* renamed from: x0, reason: collision with root package name */
    private bc.b f797x0;

    /* renamed from: y, reason: collision with root package name */
    private u f798y;

    /* renamed from: z, reason: collision with root package name */
    private Hashtable f799z;

    /* renamed from: y0, reason: collision with root package name */
    private static final Hashtable f748y0 = new Hashtable();

    /* renamed from: z0, reason: collision with root package name */
    private static final String[][] f749z0 = {new String[]{"src-include.2.1", "src-include.2.1"}, new String[]{"src-redefine.3.1", "src-redefine.3.1"}, new String[]{"src-import.3.1", "src-import.3.2"}, null, new String[]{"TargetNamespace.1", "TargetNamespace.2"}, new String[]{"TargetNamespace.1", "TargetNamespace.2"}, new String[]{"TargetNamespace.1", "TargetNamespace.2"}, new String[]{"TargetNamespace.1", "TargetNamespace.2"}};
    private static final String[] A0 = {"src-include.1", "src-redefine.2", "src-import.2", "schema_reference.4", "schema_reference.4", "schema_reference.4", "schema_reference.4", "schema_reference.4"};
    private static final String[] B0 = {null, "attribute declaration", "attribute group", "element declaration", "group", "identity constraint", "notation", "type definition"};
    private static final String[] C0 = {"Internal-Error", "Internal-Error", "src-attribute_group.3", "e-props-correct.6", "mg-props-correct.2", "Internal-Error", "Internal-Error", "st-props-correct.2"};

    private static class b implements jc.d {

        /* renamed from: a, reason: collision with root package name */
        private v f800a;

        /* renamed from: b, reason: collision with root package name */
        private jc.a[] f801b;

        private b() {
        }

        @Override // jc.d
        public jc.a a(jc.c cVar) {
            wb.e a10;
            if (cVar.b() != "http://www.w3.org/2001/XMLSchema") {
                return null;
            }
            String f10 = ((jc.e) cVar).f();
            v vVar = this.f800a;
            if (vVar != null && (a10 = vVar.a(f10)) != null) {
                return a10;
            }
            if (wb.g.f35560f.equals(f10)) {
                return e.b.Q;
            }
            return null;
        }

        @Override // jc.d
        public jc.a[] b(String str) {
            if (str != "http://www.w3.org/2001/XMLSchema") {
                return new jc.a[0];
            }
            if (this.f801b == null) {
                v vVar = this.f800a;
                if (vVar == null) {
                    this.f801b = new jc.a[]{e.b.Q};
                } else {
                    wb.e[] b10 = vVar.b();
                    for (wb.e eVar : b10) {
                        if (wb.g.f35560f.equals(eVar.P())) {
                            this.f801b = b10;
                            return b10;
                        }
                    }
                    int length = b10.length;
                    jc.a[] aVarArr = new jc.a[length + 1];
                    System.arraycopy(b10, 0, aVarArr, 0, b10.length);
                    aVarArr[length] = e.b.Q;
                    this.f801b = aVarArr;
                }
            }
            return this.f801b;
        }

        @Override // jc.d
        public void c(String str, jc.a[] aVarArr) {
        }

        public void d(v vVar) {
            this.f800a = vVar;
            this.f801b = null;
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        String f802a;

        /* renamed from: b, reason: collision with root package name */
        short f803b;

        /* renamed from: c, reason: collision with root package name */
        String f804c;

        c(String str, short s10, String str2) {
            this.f802a = str;
            this.f803b = s10;
            this.f804c = str2;
        }

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f804c == cVar.f804c && (str = this.f802a) != null && str.equals(cVar.f802a);
        }

        public int hashCode() {
            String str = this.f804c;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }
    }

    public o() {
        this.f750a = new Hashtable();
        this.f752b = new Hashtable();
        this.f754c = new Hashtable();
        this.f756d = new Hashtable();
        this.f758e = new Hashtable();
        this.f760f = new Hashtable();
        this.f762g = new Hashtable();
        this.f764h = new Hashtable();
        this.f766i = new Hashtable();
        this.f768j = new Hashtable();
        this.f770k = new Hashtable();
        this.f772l = new Hashtable();
        this.f774m = new Hashtable();
        this.f776n = new Hashtable();
        this.f778o = new Hashtable();
        this.f780p = new Hashtable[]{null, new Hashtable(), new Hashtable(), new Hashtable(), new Hashtable(), new Hashtable(), new Hashtable(), new Hashtable()};
        this.f782q = new Hashtable();
        this.f784r = new Hashtable();
        this.f786s = new Hashtable();
        this.f788t = new Vector();
        this.f790u = null;
        this.f792v = null;
        this.f794w = new Hashtable();
        this.f796x = new Hashtable();
        this.f798y = null;
        this.f799z = new Hashtable();
        this.A = new Hashtable();
        this.B = new Hashtable();
        this.C = new Hashtable();
        this.D = new Hashtable();
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.f757d0 = 0;
        this.f759e0 = new b0[30];
        this.f761f0 = new he.j[30];
        this.f763g0 = new u[30];
        this.f765h0 = new int[30];
        this.f767i0 = new lc.p[30];
        this.f769j0 = (String[][]) Array.newInstance((Class<?>) String.class, 30, 1);
        this.f771k0 = 0;
        this.f773l0 = new he.j[2];
        this.f775m0 = new u[2];
        this.f777n0 = new wb.t[2];
        this.f779o0 = (String[][]) Array.newInstance((Class<?>) String.class, 2, 1);
        this.f781p0 = new hc.p(12);
        this.f783q0 = new hc.p(5);
        this.f785r0 = new hc.p(25);
        this.f787s0 = new hc.p(5);
        this.f789t0 = new hc.p(1);
        this.f791u0 = new hc.p(3);
        this.f793v0 = new hc.p(25);
        this.f795w0 = null;
        this.f797x0 = new bc.b();
        this.f792v = new Hashtable();
        this.f751a0 = new zb.k(new zb.l());
    }

    private wb.t B(String str) {
        return (wb.t) this.f785r0.b(str);
    }

    private w C(String str) {
        return (w) this.f787s0.b(str);
    }

    private a0 D(String str) {
        return (a0) this.f789t0.b(str);
    }

    private lc.u E(String str) {
        return (lc.u) this.f793v0.b(str);
    }

    private xb.c H(String str) {
        return (xb.c) this.f791u0.b(str);
    }

    private he.j K(String str, kc.k kVar, boolean z10, short s10, he.j jVar) {
        IOException iOException;
        boolean z11;
        String str2;
        c cVar;
        if (kVar != null) {
            try {
                if (kVar.f() == null) {
                    if (kVar.b() == null) {
                        if (kVar.c() != null) {
                        }
                    }
                }
                if (s10 != 3) {
                    str2 = ob.l.u(kVar.f(), kVar.a(), false);
                    cVar = new c(str2, s10, str);
                    he.j jVar2 = (he.j) this.f794w.get(cVar);
                    if (jVar2 != null) {
                        this.E = true;
                        return jVar2;
                    }
                } else {
                    str2 = null;
                    cVar = null;
                }
                this.f751a0.n(kVar);
                he.g b10 = this.f751a0.b();
                return L(cVar, str2, b10 != null ? hc.c.o(b10) : null);
            } catch (IOException e10) {
                iOException = e10;
                z11 = true;
            }
        }
        iOException = null;
        z11 = false;
        return M(z10, z11, kVar, jVar, iOException);
    }

    private he.j L(c cVar, String str, he.j jVar) {
        if (cVar != null) {
            this.f794w.put(cVar, jVar);
        }
        if (str != null) {
            this.f796x.put(jVar, str);
        }
        this.E = false;
        return jVar;
    }

    private he.j M(boolean z10, boolean z11, kc.k kVar, he.j jVar, IOException iOException) {
        if (z10) {
            Object[] objArr = new Object[1];
            if (z11) {
                objArr[0] = kVar.f();
                X("schema_reference.4", objArr, jVar, iOException);
            } else {
                objArr[0] = kVar == null ? "" : kVar.f();
                X("schema_reference.4", objArr, jVar, iOException);
            }
        } else if (z11) {
            Z("schema_reference.4", new Object[]{kVar.f()}, jVar, iOException);
        }
        this.E = false;
        return null;
    }

    private boolean N(wb.r rVar, boolean z10) {
        wb.e a10 = this.N.a(rVar.f());
        if (a10 == null) {
            return t(rVar, z10) != null;
        }
        if (a10.U()) {
            return true;
        }
        try {
            return a10.u().Y(ob.l.u(rVar.c(), rVar.d(), false));
        } catch (r.a unused) {
            return false;
        }
    }

    private final boolean O(String str) {
        Vector vector = this.f795w0;
        if (vector == null) {
            this.f795w0 = new Vector();
        } else if (vector.contains(str)) {
            return false;
        }
        this.f795w0.addElement(str);
        return true;
    }

    private boolean P(he.j jVar) {
        for (he.j f10 = hc.c.f(jVar); f10 != null; f10 = hc.c.k(f10)) {
            if (!hc.c.h(f10).equals(wb.g.f35564h)) {
                return true;
            }
        }
        return false;
    }

    private String Q(String str) {
        return str == null ? y.f28836a : str;
    }

    private boolean U(wb.y yVar, b0 b0Var) {
        int i10 = 0;
        while (i10 < yVar.f35801c) {
            b0 b0Var2 = yVar.f35800b[i10];
            if (b0Var2 == b0Var) {
                while (true) {
                    int i11 = yVar.f35801c;
                    if (i10 >= i11 - 1) {
                        yVar.f35801c = i11 - 1;
                        return true;
                    }
                    b0[] b0VarArr = yVar.f35800b;
                    int i12 = i10 + 1;
                    b0VarArr[i10] = b0VarArr[i12];
                    i10 = i12;
                }
            } else {
                if (b0Var2.f35498a == 3 && U((wb.y) b0Var2.f35499b, b0Var)) {
                    return true;
                }
                i10++;
            }
        }
        return false;
    }

    private void V(u uVar, he.j jVar, String str, String str2, String str3) {
        StringBuilder sb2;
        String sb3;
        Hashtable hashtable;
        StringBuilder sb4;
        StringBuilder sb5;
        String str4;
        if (str.equals(wb.g.R)) {
            he.j f10 = hc.c.f(jVar);
            str4 = "src-redefine.5.a.a";
            if (f10 != null) {
                if (hc.c.h(f10).equals(wb.g.f35564h)) {
                    f10 = hc.c.k(f10);
                }
                if (f10 != null) {
                    String h10 = hc.c.h(f10);
                    if (!h10.equals(wb.g.M)) {
                        W("src-redefine.5.a.b", new Object[]{h10}, jVar);
                        return;
                    }
                    Object[] a10 = this.L.a(f10, false, uVar);
                    ic.c cVar = (ic.c) a10[f.f682k];
                    if (cVar != null && cVar.f29471d == uVar.f813h && cVar.f29469b.equals(str2)) {
                        String str5 = cVar.f29468a;
                        if (str5 == null || str5.length() <= 0) {
                            f10.p0(wb.g.Y, str3);
                        } else {
                            f10.p0(wb.g.Y, cVar.f29468a + ":" + str3);
                        }
                    } else {
                        Object[] objArr = new Object[2];
                        objArr[0] = h10;
                        StringBuilder sb6 = new StringBuilder();
                        String str6 = uVar.f813h;
                        sb6.append(str6 != null ? str6 : "");
                        sb6.append(",");
                        sb6.append(str2);
                        objArr[1] = sb6.toString();
                        W("src-redefine.5.a.c", objArr, jVar);
                    }
                    this.L.g(a10, uVar);
                    return;
                }
            }
        } else {
            if (!str.equals(wb.g.f35580p)) {
                if (str.equals(wb.g.f35574m)) {
                    if (uVar.f813h == null) {
                        sb5 = new StringBuilder();
                    } else {
                        sb5 = new StringBuilder();
                        sb5.append(uVar.f813h);
                    }
                    sb5.append(",");
                    sb5.append(str2);
                    sb3 = sb5.toString();
                    int i10 = i(sb3, str, str3, jVar, uVar);
                    if (i10 > 1) {
                        W("src-redefine.7.1", new Object[]{new Integer(i10)}, jVar);
                        return;
                    }
                    if (i10 == 1) {
                        return;
                    }
                    if (uVar.f813h == null) {
                        hashtable = this.C;
                        sb4 = new StringBuilder();
                    } else {
                        hashtable = this.C;
                        sb4 = new StringBuilder();
                        sb4.append(uVar.f813h);
                    }
                } else {
                    if (!str.equals(wb.g.f35594w)) {
                        W("Internal-Error", new Object[]{"could not handle this particular <redefine>; please submit your schemas and instance document in a bug report!"}, jVar);
                        return;
                    }
                    if (uVar.f813h == null) {
                        sb2 = new StringBuilder();
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append(uVar.f813h);
                    }
                    sb2.append(",");
                    sb2.append(str2);
                    sb3 = sb2.toString();
                    int i11 = i(sb3, str, str3, jVar, uVar);
                    if (i11 > 1) {
                        W("src-redefine.6.1.1", new Object[]{new Integer(i11)}, jVar);
                        return;
                    }
                    if (i11 == 1) {
                        return;
                    }
                    if (uVar.f813h == null) {
                        hashtable = this.D;
                        sb4 = new StringBuilder();
                    } else {
                        hashtable = this.D;
                        sb4 = new StringBuilder();
                        sb4.append(uVar.f813h);
                    }
                }
                sb4.append(",");
                sb4.append(str3);
                hashtable.put(sb3, sb4.toString());
                return;
            }
            he.j f11 = hc.c.f(jVar);
            str4 = "src-redefine.5.b.a";
            if (f11 != null) {
                String h11 = hc.c.h(f11);
                String str7 = wb.g.f35564h;
                if (h11.equals(str7)) {
                    f11 = hc.c.k(f11);
                }
                if (f11 != null) {
                    he.j f12 = hc.c.f(f11);
                    if (f12 != null) {
                        if (hc.c.h(f12).equals(str7)) {
                            f12 = hc.c.k(f12);
                        }
                        if (f12 != null) {
                            String h12 = hc.c.h(f12);
                            if (!h12.equals(wb.g.M) && !h12.equals(wb.g.f35588t)) {
                                W("src-redefine.5.b.c", new Object[]{h12}, f12);
                                return;
                            }
                            ic.c cVar2 = (ic.c) this.L.a(f12, false, uVar)[f.f682k];
                            if (cVar2 == null || cVar2.f29471d != uVar.f813h || !cVar2.f29469b.equals(str2)) {
                                Object[] objArr2 = new Object[2];
                                objArr2[0] = h12;
                                StringBuilder sb7 = new StringBuilder();
                                String str8 = uVar.f813h;
                                sb7.append(str8 != null ? str8 : "");
                                sb7.append(",");
                                sb7.append(str2);
                                objArr2[1] = sb7.toString();
                                W("src-redefine.5.b.d", objArr2, f12);
                                return;
                            }
                            String str9 = cVar2.f29468a;
                            if (str9 == null || str9.length() <= 0) {
                                f12.p0(wb.g.Y, str3);
                                return;
                            }
                            f12.p0(wb.g.Y, cVar2.f29468a + ":" + str3);
                            return;
                        }
                    }
                    W("src-redefine.5.b.b", null, f11);
                    return;
                }
            }
        }
        W(str4, null, jVar);
    }

    private he.j c0(kc.k kVar, wb.r rVar, boolean z10, he.j jVar) {
        return K(rVar.f(), kVar, z10, rVar.p(), jVar);
    }

    private he.j d0(wb.r rVar, boolean z10, he.j jVar, boolean z11) {
        kc.k kVar;
        try {
            kVar = wb.j.h(rVar, z11 ? this.f790u : f748y0, this.K);
        } catch (IOException unused) {
            Object[] objArr = new Object[1];
            String[] q10 = rVar.q();
            if (z10) {
                objArr[0] = q10[0];
                W("schema_reference.4", objArr, jVar);
            } else {
                objArr[0] = q10[0];
                Y("schema_reference.4", objArr, jVar);
            }
            kVar = null;
        }
        return K(rVar.f(), kVar, z10, rVar.p(), jVar);
    }

    private kc.k e0(wb.r rVar, boolean z10, he.j jVar, boolean z11) {
        try {
            return wb.j.h(rVar, z11 ? this.f790u : f748y0, this.K);
        } catch (IOException unused) {
            if (z10) {
                W("schema_reference.4", new Object[]{rVar.q()[0]}, jVar);
            } else {
                Y("schema_reference.4", new Object[]{rVar.q()[0]}, jVar);
            }
            return null;
        }
    }

    private int i(String str, String str2, String str3, he.j jVar, u uVar) {
        int i10 = 0;
        for (he.j f10 = hc.c.f(jVar); f10 != null; f10 = hc.c.k(f10)) {
            if (hc.c.h(f10).equals(str2)) {
                String str4 = wb.g.f35585r0;
                String b10 = f10.b(str4);
                if (b10.length() != 0 && str.equals(u(b10, uVar))) {
                    String str5 = y.f28836a;
                    int indexOf = b10.indexOf(":");
                    if (indexOf > 0) {
                        f10.p0(str4, b10.substring(0, indexOf) + ":" + str3);
                    } else {
                        f10.p0(str4, str3);
                    }
                    i10++;
                    if (str2.equals(wb.g.f35594w)) {
                        String b11 = f10.b(wb.g.f35573l0);
                        String b12 = f10.b(wb.g.f35569j0);
                        if ((b12.length() != 0 && !b12.equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED)) || (b11.length() != 0 && !b11.equals(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED))) {
                            W("src-redefine.6.1.2", new Object[]{b10}, f10);
                        }
                    }
                }
            } else {
                i10 += i(str, str2, str3, f10, uVar);
            }
        }
        return i10;
    }

    private void j0(u uVar) {
        if (hc.c.r(uVar.f815j, this.f792v)) {
            hc.c.t(uVar.f815j, this.f792v);
            Vector vector = (Vector) this.f784r.get(uVar);
            for (int i10 = 0; i10 < vector.size(); i10++) {
                j0((u) vector.elementAt(i10));
            }
        }
    }

    private void m() {
        this.f753b0 = new fc.l();
        this.f755c0 = new b();
        this.f753b0.f("http://xml.org/sax/features/validation", true);
        this.f753b0.f("http://apache.org/xml/features/validation/schema", true);
        this.f753b0.b("http://apache.org/xml/properties/internal/grammar-pool", this.f755c0);
        kc.j a10 = this.J.a();
        fc.l lVar = this.f753b0;
        if (a10 == null) {
            a10 = new hc.d();
        }
        lVar.b("http://apache.org/xml/properties/internal/error-handler", a10);
        this.f753b0.b("http://apache.org/xml/properties/locale", this.J.d());
    }

    private void n() {
        this.L = new f(this);
        this.Q = new j(this, this.L);
        this.R = new k(this, this.L);
        this.S = new l(this, this.L);
        this.T = new m(this, this.L);
        this.U = new n(this, this.L);
        this.V = new p(this, this.L);
        this.W = new q(this, this.L);
        this.X = new r(this, this.L);
        this.Y = new s(this, this.L);
        this.Z = new t(this, this.L);
    }

    private String o(he.j jVar) {
        String x02 = jVar.r0() instanceof zb.i ? ((zb.i) jVar.r0()).x0() : null;
        return x02 != null ? x02 : (String) this.f796x.get(jVar);
    }

    private void o0(wb.e eVar) {
        Vector K = eVar.K();
        if (K != null) {
            for (int i10 = 0; i10 < K.size(); i10++) {
                wb.e eVar2 = (wb.e) K.elementAt(i10);
                wb.e a10 = this.N.a(eVar2.P());
                if (a10 != null && eVar2 != a10) {
                    K.set(i10, a10);
                }
            }
        }
    }

    private void p0(wb.e eVar) {
        Vector K;
        for (wb.e eVar2 : this.N.b()) {
            if (eVar2 != eVar && (K = eVar2.K()) != null) {
                int i10 = 0;
                while (true) {
                    if (i10 < K.size()) {
                        wb.e eVar3 = (wb.e) K.elementAt(i10);
                        if (!Q(eVar3.P()).equals(Q(eVar.P()))) {
                            i10++;
                        } else if (eVar3 != eVar) {
                            K.set(i10, eVar);
                        }
                    }
                }
            }
        }
    }

    private void q0(ArrayList arrayList) {
        if (this.f753b0 == null) {
            m();
        }
        int size = arrayList.size();
        kc.k kVar = new kc.k(null, null, null);
        this.f755c0.d(this.N);
        for (int i10 = 0; i10 < size; i10 += 2) {
            kVar.j((String) arrayList.get(i10));
            for (e eVar = (e) arrayList.get(i10 + 1); eVar != null; eVar = eVar.f668e) {
                kVar.h(new StringReader(eVar.f664a));
                try {
                    this.f753b0.h(kVar);
                } catch (IOException unused) {
                }
            }
        }
    }

    private String r(String str) {
        if (str == y.f28836a) {
            return null;
        }
        return str;
    }

    private String u(String str, u uVar) {
        wb.f fVar = uVar.f806a;
        int indexOf = str.indexOf(58);
        String str2 = y.f28836a;
        String substring = indexOf > 0 ? str.substring(0, indexOf) : str2;
        String e10 = fVar.e(this.M.a(substring));
        if (indexOf != 0) {
            str = str.substring(indexOf + 1);
        }
        if (substring == str2 && e10 == null && uVar.f814i) {
            e10 = uVar.f813h;
        }
        if (e10 == null) {
            return "," + str;
        }
        return e10 + "," + str;
    }

    private u v(u uVar, he.j jVar, u uVar2) {
        if (uVar2 == null) {
            return null;
        }
        return uVar2;
    }

    private wb.m w(String str) {
        return (wb.m) this.f781p0.b(str);
    }

    private wb.n x(String str) {
        return (wb.n) this.f783q0.b(str);
    }

    protected Object A(wb.e eVar, int i10, String str) {
        switch (i10) {
            case 1:
                return eVar.w(str);
            case 2:
                return eVar.y(str);
            case 3:
                return eVar.A(str);
            case 4:
                return eVar.C(str);
            case 5:
                return eVar.I(str);
            case 6:
                return eVar.E(str);
            case 7:
                return eVar.G(str);
            default:
                return null;
        }
    }

    wb.e F(String str) {
        return this.N.a(str);
    }

    Object G(int i10, ic.c cVar, u uVar, he.j jVar) {
        StringBuilder sb2;
        Hashtable hashtable;
        if (cVar.f29471d != null) {
            sb2 = new StringBuilder();
            sb2.append(cVar.f29471d);
        } else {
            sb2 = new StringBuilder();
        }
        sb2.append(",");
        sb2.append(cVar.f29469b);
        String sb3 = sb2.toString();
        if (i10 == 2) {
            hashtable = this.C;
        } else {
            if (i10 != 4) {
                return null;
            }
            hashtable = this.D;
        }
        String str = (String) hashtable.get(sb3);
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(",");
        Object y10 = y(uVar, i10, new ic.c(y.f28836a, str.substring(indexOf + 1), str.substring(indexOf), indexOf == 0 ? null : str.substring(0, indexOf)), jVar);
        if (y10 != null) {
            return y10;
        }
        if (i10 == 2) {
            W("src-redefine.7.2.1", new Object[]{cVar.f29469b}, jVar);
        } else if (i10 == 4) {
            W("src-redefine.6.2.1", new Object[]{cVar.f29469b}, jVar);
        }
        return null;
    }

    protected Hashtable I() {
        return this.f760f;
    }

    protected Hashtable J() {
        return this.f774m;
    }

    public wb.e R(kc.k kVar, wb.r rVar, Hashtable hashtable) {
        String str;
        wb.e eVar;
        String str2;
        this.f790u = hashtable;
        this.f751a0.r();
        short p10 = rVar.p();
        if (p10 != 3) {
            wb.e a10 = (this.G && p10 == 2 && N(rVar, this.H)) ? this.N.a(rVar.f()) : t(rVar, this.H);
            if (a10 != null) {
                if (!this.H) {
                    return a10;
                }
                try {
                    if (a10.u().Y(ob.l.u(kVar.f(), kVar.a(), false))) {
                        return a10;
                    }
                } catch (r.a unused) {
                }
            }
            str = rVar.f();
            if (str != null) {
                str = this.M.a(str);
            }
            eVar = a10;
        } else {
            str = null;
            eVar = null;
        }
        S();
        he.j K = K(str, kVar, p10 == 3, p10, null);
        if (K == null) {
            return eVar;
        }
        if (p10 == 3) {
            String c10 = hc.c.c(K, wb.g.f35599y0);
            if (c10 == null || c10.length() <= 0) {
                str2 = null;
            } else {
                str2 = this.M.a(c10);
                rVar.w(str2);
            }
            eVar = t(rVar, this.H);
            String u10 = ob.l.u(kVar.f(), kVar.a(), false);
            if (eVar != null && (!this.H || (u10 != null && eVar.u().Y(u10)))) {
                return eVar;
            }
            this.f794w.put(new c(u10, p10, str2), K);
            if (u10 != null) {
                this.f796x.put(K, u10);
            }
        }
        T();
        u l10 = l(K, kVar.f(), rVar, eVar != null);
        this.f798y = l10;
        if (l10 == null) {
            return null;
        }
        h();
        ArrayList arrayList = this.F ? new ArrayList() : null;
        n0(arrayList);
        m0();
        b0();
        for (int size = this.f788t.size() - 1; size >= 0; size--) {
            String str3 = (String) this.f788t.elementAt(size);
            Vector vector = (Vector) this.f786s.get(str3);
            wb.e a11 = this.N.a(r(str3));
            if (a11 != null) {
                int i10 = 0;
                for (int i11 = 0; i11 < vector.size(); i11++) {
                    wb.e a12 = this.N.a((String) vector.elementAt(i11));
                    if (a12 != null) {
                        vector.setElementAt(a12, i10);
                        i10++;
                    }
                }
                vector.setSize(i10);
                a11.a0(vector);
            }
        }
        if (this.F && arrayList.size() > 0) {
            q0(arrayList);
        }
        return this.N.a(this.f798y.f813h);
    }

    void S() {
        this.f794w.clear();
        this.f796x.clear();
        this.f792v.clear();
        this.E = false;
    }

    void T() {
        this.f752b.clear();
        this.f754c.clear();
        this.f756d.clear();
        this.f758e.clear();
        this.f760f.clear();
        this.f762g.clear();
        this.f764h.clear();
        this.f766i.clear();
        this.f768j.clear();
        this.f770k.clear();
        this.f772l.clear();
        this.f774m.clear();
        this.f776n.clear();
        this.f778o.clear();
        for (int i10 = 1; i10 <= 7; i10++) {
            this.f780p[i10].clear();
        }
        this.f782q.clear();
        this.f784r.clear();
        this.f799z.clear();
        this.A.clear();
        this.B.clear();
        this.f788t.removeAllElements();
        this.f786s.clear();
        this.f798y = null;
        for (int i11 = 0; i11 < this.f757d0; i11++) {
            this.f759e0[i11] = null;
            this.f761f0[i11] = null;
            this.f763g0[i11] = null;
            this.f769j0[i11] = null;
        }
        this.f757d0 = 0;
        for (int i12 = 0; i12 < this.f771k0; i12++) {
            this.f773l0[i12] = null;
            this.f777n0[i12] = null;
            this.f779o0[i12] = null;
            this.f775m0[i12] = null;
        }
        this.f771k0 = 0;
        if (this.L == null) {
            n();
        }
        Locale d10 = this.J.d();
        this.L.e(this.M);
        this.Q.l(this.M, this.F, d10);
        this.R.l(this.M, this.F, d10);
        this.S.l(this.M, this.F, d10);
        this.T.l(this.M, this.F, d10);
        this.U.l(this.M, this.F, d10);
        this.V.l(this.M, this.F, d10);
        this.W.l(this.M, this.F, d10);
        this.X.l(this.M, this.F, d10);
        this.Y.l(this.M, this.F, d10);
        this.Z.l(this.M, this.F, d10);
        this.C.clear();
        this.D.clear();
        this.f781p0.a();
        this.f783q0.a();
        this.f785r0.a();
        this.f787s0.a();
        this.f789t0.a();
        this.f791u0.a();
        this.f793v0.a();
    }

    void W(String str, Object[] objArr, he.j jVar) {
        X(str, objArr, jVar, null);
    }

    void X(String str, Object[] objArr, he.j jVar, Exception exc) {
        if (q(jVar, this.f797x0)) {
            this.J.i(this.f797x0, "http://www.w3.org/TR/xml-schema-1", str, objArr, (short) 1, exc);
        } else {
            this.J.k("http://www.w3.org/TR/xml-schema-1", str, objArr, (short) 1, exc);
        }
    }

    void Y(String str, Object[] objArr, he.j jVar) {
        Z(str, objArr, jVar, null);
    }

    void Z(String str, Object[] objArr, he.j jVar, Exception exc) {
        if (q(jVar, this.f797x0)) {
            this.J.i(this.f797x0, "http://www.w3.org/TR/xml-schema-1", str, objArr, (short) 0, exc);
        } else {
            this.J.k("http://www.w3.org/TR/xml-schema-1", str, objArr, (short) 0, exc);
        }
    }

    void a(wb.m mVar) {
        String str;
        String i10 = mVar.i();
        if (i10 == null || i10.length() == 0) {
            str = "," + mVar.getName();
        } else {
            str = i10 + "," + mVar.getName();
        }
        if (this.f781p0.b(str) == null) {
            this.f781p0.h(str, mVar);
        }
    }

    public void a0(kc.b bVar) {
        this.M = (hc.q) bVar.a("http://apache.org/xml/properties/internal/symbol-table");
        this.K = (kc.i) bVar.a("http://apache.org/xml/properties/internal/entity-manager");
        kc.i iVar = (kc.i) bVar.a("http://apache.org/xml/properties/internal/entity-resolver");
        if (iVar != null) {
            this.f751a0.F(iVar);
        }
        ob.n nVar = (ob.n) bVar.a("http://apache.org/xml/properties/internal/error-reporter");
        this.J = nVar;
        try {
            kc.j a10 = nVar.a();
            if (a10 != this.f751a0.f("http://apache.org/xml/properties/internal/error-handler")) {
                this.f751a0.N("http://apache.org/xml/properties/internal/error-handler", a10 != null ? a10 : new hc.d());
                fc.l lVar = this.f753b0;
                if (lVar != null) {
                    if (a10 == null) {
                        a10 = new hc.d();
                    }
                    lVar.b("http://apache.org/xml/properties/internal/error-handler", a10);
                }
            }
            Locale d10 = this.J.d();
            if (d10 != this.f751a0.f("http://apache.org/xml/properties/locale")) {
                this.f751a0.N("http://apache.org/xml/properties/locale", d10);
                fc.l lVar2 = this.f753b0;
                if (lVar2 != null) {
                    lVar2.b("http://apache.org/xml/properties/locale", d10);
                }
            }
        } catch (kc.c unused) {
        }
        try {
            this.F = bVar.e("http://apache.org/xml/features/validate-annotations");
        } catch (kc.c unused2) {
            this.F = false;
        }
        try {
            this.G = bVar.e("http://apache.org/xml/features/honour-all-schemaLocations");
        } catch (kc.c unused3) {
            this.G = false;
        }
        try {
            this.H = bVar.e("http://apache.org/xml/features/namespace-growth");
        } catch (kc.c unused4) {
            this.H = false;
        }
        try {
            this.I = bVar.e("http://apache.org/xml/features/internal/tolerate-duplicates");
        } catch (kc.c unused5) {
            this.I = false;
        }
        try {
            this.f751a0.M("http://apache.org/xml/features/continue-after-fatal-error", this.J.c("http://apache.org/xml/features/continue-after-fatal-error"));
        } catch (kc.c unused6) {
        }
        try {
            this.f751a0.M("http://apache.org/xml/features/allow-java-encodings", bVar.e("http://apache.org/xml/features/allow-java-encodings"));
        } catch (kc.c unused7) {
        }
        try {
            this.f751a0.M("http://apache.org/xml/features/standard-uri-conformant", bVar.e("http://apache.org/xml/features/standard-uri-conformant"));
        } catch (kc.c unused8) {
        }
        try {
            this.P = (jc.d) bVar.a("http://apache.org/xml/properties/internal/grammar-pool");
        } catch (kc.c unused9) {
            this.P = null;
        }
        try {
            this.f751a0.M("http://apache.org/xml/features/disallow-doctype-decl", bVar.e("http://apache.org/xml/features/disallow-doctype-decl"));
        } catch (kc.c unused10) {
        }
        try {
            Object a11 = bVar.a("http://apache.org/xml/properties/security-manager");
            if (a11 != null) {
                this.f751a0.N("http://apache.org/xml/properties/security-manager", a11);
            }
        } catch (kc.c unused11) {
        }
    }

    void b(wb.n nVar) {
        String str;
        String i10 = nVar.i();
        if (i10 == null || i10.length() == 0) {
            str = "," + nVar.getName();
        } else {
            str = i10 + "," + nVar.getName();
        }
        if (this.f783q0.b(str) == null) {
            this.f783q0.h(str, nVar);
        }
    }

    protected void b0() {
        for (int i10 = 0; i10 < this.f771k0; i10++) {
            u uVar = this.f775m0[i10];
            uVar.f806a.k();
            uVar.f806a.l(this.f779o0[i10]);
            wb.e a10 = this.N.a(uVar.f813h);
            hc.c.s(this.f773l0[i10], this.f792v);
            this.V.r(this.f773l0[i10], this.f777n0[i10], uVar, a10);
        }
    }

    void c(wb.t tVar) {
        String str;
        String i10 = tVar.i();
        if (i10 == null || i10.length() == 0) {
            str = "," + tVar.getName();
        } else {
            str = i10 + "," + tVar.getName();
        }
        if (this.f785r0.b(str) == null) {
            this.f785r0.h(str, tVar);
        }
    }

    void d(w wVar) {
        String str;
        String i10 = wVar.i();
        if (i10 == null || i10.length() == 0) {
            str = "," + wVar.getName();
        } else {
            str = i10 + "," + wVar.getName();
        }
        if (this.f787s0.b(str) == null) {
            this.f787s0.h(str, wVar);
        }
    }

    void e(a0 a0Var) {
        String str;
        String i10 = a0Var.i();
        if (i10 == null || i10.length() == 0) {
            str = "," + a0Var.getName();
        } else {
            str = i10 + "," + a0Var.getName();
        }
        if (this.f789t0.b(str) == null) {
            this.f789t0.h(str, a0Var);
        }
    }

    void f(lc.u uVar) {
        String str;
        String i10 = uVar.i();
        if (i10 == null || i10.length() == 0) {
            str = "," + uVar.getName();
        } else {
            str = i10 + "," + uVar.getName();
        }
        if (this.f793v0.b(str) == null) {
            this.f793v0.h(str, uVar);
        }
    }

    public String f0(u uVar) {
        return (String) this.f796x.get(uVar.f815j);
    }

    void g(xb.c cVar) {
        String str;
        String i10 = cVar.i();
        if (i10 == null || i10.length() == 0) {
            str = "," + cVar.p();
        } else {
            str = i10 + "," + cVar.p();
        }
        if (this.f791u0.b(str) == null) {
            this.f791u0.h(str, cVar);
        }
    }

    public void g0(org.apache.xerces.impl.dv.f fVar) {
    }

    protected void h() {
        int i10;
        Stack stack;
        he.j jVar;
        boolean z10;
        StringBuilder sb2;
        int i11;
        Hashtable hashtable;
        Hashtable hashtable2;
        StringBuilder sb3;
        String str;
        Stack stack2;
        he.j jVar2;
        String str2;
        String str3;
        boolean z11;
        String str4;
        o oVar;
        u uVar;
        he.j jVar3;
        String str5;
        StringBuilder sb4;
        Stack stack3 = new Stack();
        stack3.push(this.f798y);
        while (!stack3.empty()) {
            u uVar2 = (u) stack3.pop();
            he.j jVar4 = uVar2.f815j;
            if (!hc.c.r(jVar4, this.f792v)) {
                int i12 = 1;
                he.j f10 = hc.c.f(jVar4);
                boolean z12 = true;
                while (true) {
                    if (f10 == null) {
                        break;
                    }
                    if (!hc.c.h(f10).equals(wb.g.f35564h)) {
                        if (hc.c.h(f10).equals(wb.g.f35598y) || hc.c.h(f10).equals(wb.g.f35596x)) {
                            stack = stack3;
                            jVar = jVar4;
                            z10 = z12;
                            if (!z10) {
                                W("s4s-elt-invalid-content.3", new Object[]{hc.c.h(f10)}, f10);
                            }
                            hc.c.s(f10, this.f792v);
                            z12 = z10;
                            f10 = hc.c.k(f10);
                            jVar4 = jVar;
                            stack3 = stack;
                            i12 = 1;
                        } else if (hc.c.h(f10).equals(wb.g.L)) {
                            if (!z12) {
                                Object[] objArr = new Object[i12];
                                objArr[0] = hc.c.h(f10);
                                W("s4s-elt-invalid-content.3", objArr, f10);
                            }
                            he.j f11 = hc.c.f(f10);
                            while (f11 != null) {
                                String str6 = wb.g.f35577n0;
                                String c10 = hc.c.c(f11, str6);
                                if (c10.length() == 0) {
                                    stack2 = stack3;
                                    jVar2 = jVar4;
                                } else {
                                    if (uVar2.f813h == null) {
                                        sb3 = new StringBuilder();
                                    } else {
                                        sb3 = new StringBuilder();
                                        sb3.append(uVar2.f813h);
                                    }
                                    sb3.append(",");
                                    sb3.append(c10);
                                    String v10 = hc.u.v(sb3.toString());
                                    String h10 = hc.c.h(f11);
                                    String str7 = wb.g.f35574m;
                                    if (h10.equals(str7)) {
                                        stack2 = stack3;
                                        str2 = "_fn3dktizrknc9pi";
                                        str5 = str7;
                                        str = c10;
                                        jVar2 = jVar4;
                                        str3 = str6;
                                        k(v10, 2, this.f754c, this.f768j, f11, uVar2);
                                        sb4 = new StringBuilder();
                                    } else {
                                        str = c10;
                                        stack2 = stack3;
                                        jVar2 = jVar4;
                                        str2 = "_fn3dktizrknc9pi";
                                        str3 = str6;
                                        String str8 = wb.g.f35580p;
                                        if (h10.equals(str8) || h10.equals(wb.g.R)) {
                                            z11 = z12;
                                            k(v10, 7, this.f764h, this.f778o, f11, uVar2);
                                            String str9 = hc.c.c(f11, str3) + str2;
                                            if (h10.equals(str8)) {
                                                oVar = this;
                                                uVar = uVar2;
                                                jVar3 = f11;
                                                str4 = str8;
                                            } else {
                                                str4 = wb.g.R;
                                                oVar = this;
                                                uVar = uVar2;
                                                jVar3 = f11;
                                            }
                                            oVar.V(uVar, jVar3, str4, str, str9);
                                            f11 = hc.c.k(f11);
                                            jVar4 = jVar2;
                                            stack3 = stack2;
                                            z12 = z11;
                                        } else {
                                            String str10 = wb.g.f35594w;
                                            if (h10.equals(str10)) {
                                                str5 = str10;
                                                k(v10, 4, this.f758e, this.f772l, f11, uVar2);
                                                sb4 = new StringBuilder();
                                            }
                                        }
                                    }
                                    sb4.append(hc.c.c(f11, str3));
                                    sb4.append(str2);
                                    V(uVar2, f11, str5, str, sb4.toString());
                                }
                                z11 = z12;
                                f11 = hc.c.k(f11);
                                jVar4 = jVar2;
                                stack3 = stack2;
                                z12 = z11;
                            }
                        } else {
                            stack = stack3;
                            jVar = jVar4;
                            String c11 = hc.c.c(f10, wb.g.f35577n0);
                            if (c11.length() != 0) {
                                if (uVar2.f813h == null) {
                                    sb2 = new StringBuilder();
                                } else {
                                    sb2 = new StringBuilder();
                                    sb2.append(uVar2.f813h);
                                }
                                sb2.append(",");
                                sb2.append(c11);
                                String v11 = hc.u.v(sb2.toString());
                                String h11 = hc.c.h(f10);
                                if (h11.equals(wb.g.f35572l)) {
                                    i11 = 1;
                                    hashtable = this.f752b;
                                    hashtable2 = this.f766i;
                                } else if (h11.equals(wb.g.f35574m)) {
                                    i11 = 2;
                                    hashtable = this.f754c;
                                    hashtable2 = this.f768j;
                                } else if (h11.equals(wb.g.f35580p) || h11.equals(wb.g.R)) {
                                    i11 = 7;
                                    hashtable = this.f764h;
                                    hashtable2 = this.f778o;
                                } else if (h11.equals(wb.g.f35584r)) {
                                    i11 = 3;
                                    hashtable = this.f756d;
                                    hashtable2 = this.f770k;
                                } else if (h11.equals(wb.g.f35594w)) {
                                    i11 = 4;
                                    hashtable = this.f758e;
                                    hashtable2 = this.f772l;
                                } else if (h11.equals(wb.g.J)) {
                                    i11 = 6;
                                    hashtable = this.f762g;
                                    hashtable2 = this.f776n;
                                }
                                k(v11, i11, hashtable, hashtable2, f10, uVar2);
                            }
                            z12 = false;
                            f10 = hc.c.k(f10);
                            jVar4 = jVar;
                            stack3 = stack;
                            i12 = 1;
                        }
                    }
                    stack = stack3;
                    jVar = jVar4;
                    z10 = z12;
                    z12 = z10;
                    f10 = hc.c.k(f10);
                    jVar4 = jVar;
                    stack3 = stack;
                    i12 = 1;
                }
                Stack stack4 = stack3;
                hc.c.s(jVar4, this.f792v);
                Vector vector = (Vector) this.f784r.get(uVar2);
                for (i10 = 0; i10 < vector.size(); i10++) {
                    stack4.push(vector.elementAt(i10));
                }
                stack3 = stack4;
            }
        }
    }

    public void h0(wb.s sVar) {
    }

    public void i0(boolean z10) {
        this.f751a0.M("http://apache.org/xml/features/generate-synthetic-annotations", z10);
    }

    void j(String str, int i10, he.j jVar) {
        int indexOf = str.indexOf(44);
        wb.e a10 = this.N.a(r(str.substring(0, indexOf)));
        if (a10 == null || A(a10, i10, str.substring(indexOf + 1)) == null) {
            return;
        }
        W("sch-props-correct.2", new Object[]{str}, jVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void k(String str, int i10, Hashtable hashtable, Hashtable hashtable2, he.j jVar, u uVar) {
        u uVar2;
        boolean z10;
        StringBuilder sb2;
        StringBuilder sb3;
        Object obj = hashtable.get(str);
        if (obj == null) {
            if (this.H && !this.I) {
                j(str, i10, jVar);
            }
            hashtable.put(str, jVar);
            hashtable2.put(str, uVar);
        } else {
            he.j jVar2 = (he.j) obj;
            u uVar3 = (u) hashtable2.get(str);
            if (jVar2 == jVar) {
                return;
            }
            he.j m10 = hc.c.m(jVar2);
            String h10 = hc.c.h(m10);
            String str2 = wb.g.L;
            if (h10.equals(str2)) {
                uVar2 = (u) this.A.get(m10);
            } else if (hc.c.h(hc.c.m(jVar)).equals(str2)) {
                uVar2 = uVar3;
                z10 = false;
                if (uVar2 == null) {
                    if (uVar3 == uVar) {
                        W("sch-props-correct.2", new Object[]{str}, jVar);
                        return;
                    }
                    String str3 = str.substring(str.lastIndexOf(44) + 1) + "_fn3dktizrknc9pi";
                    if (uVar2 == uVar) {
                        jVar.p0(wb.g.f35577n0, str3);
                        if (uVar.f813h == null) {
                            hashtable.put("," + str3, jVar);
                            sb3 = new StringBuilder();
                        } else {
                            hashtable.put(uVar.f813h + "," + str3, jVar);
                            sb3 = new StringBuilder();
                            sb3.append(uVar.f813h);
                        }
                        sb3.append(",");
                        sb3.append(str3);
                        hashtable2.put(sb3.toString(), uVar);
                        if (uVar.f813h == null) {
                            sb2 = new StringBuilder();
                            sb2.append(",");
                            sb2.append(str3);
                            k(sb2.toString(), i10, hashtable, hashtable2, jVar, uVar);
                        } else {
                            sb2 = new StringBuilder();
                            sb2.append(uVar.f813h);
                            sb2.append(",");
                            sb2.append(str3);
                            k(sb2.toString(), i10, hashtable, hashtable2, jVar, uVar);
                        }
                    } else if (!z10) {
                        W("sch-props-correct.2", new Object[]{str}, jVar);
                    } else if (uVar.f813h == null) {
                        sb2 = new StringBuilder();
                        sb2.append(",");
                        sb2.append(str3);
                        k(sb2.toString(), i10, hashtable, hashtable2, jVar, uVar);
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append(uVar.f813h);
                        sb2.append(",");
                        sb2.append(str3);
                        k(sb2.toString(), i10, hashtable, hashtable2, jVar, uVar);
                    }
                } else if (!this.I || this.f780p[i10].get(str) == uVar) {
                    W("sch-props-correct.2", new Object[]{str}, jVar);
                }
            } else {
                uVar2 = null;
            }
            z10 = true;
            if (uVar2 == null) {
            }
        }
        if (this.I) {
            this.f780p[i10].put(str, uVar);
        }
    }

    protected void k0(he.j jVar, u uVar, wb.t tVar) {
        StringBuilder sb2;
        String c10 = hc.c.c(jVar, wb.g.f35577n0);
        if (c10.length() != 0) {
            if (uVar.f813h == null) {
                sb2 = new StringBuilder();
            } else {
                sb2 = new StringBuilder();
                sb2.append(uVar.f813h);
            }
            sb2.append(",");
            sb2.append(c10);
            k(sb2.toString(), 5, this.f760f, this.f774m, jVar, uVar);
        }
        int i10 = this.f771k0;
        he.j[] jVarArr = this.f773l0;
        if (i10 == jVarArr.length) {
            he.j[] jVarArr2 = new he.j[i10 + 2];
            System.arraycopy(jVarArr, 0, jVarArr2, 0, i10);
            this.f773l0 = jVarArr2;
            int i11 = this.f771k0;
            wb.t[] tVarArr = new wb.t[i11 + 2];
            System.arraycopy(this.f777n0, 0, tVarArr, 0, i11);
            this.f777n0 = tVarArr;
            int i12 = this.f771k0;
            String[][] strArr = new String[i12 + 2][];
            System.arraycopy(this.f779o0, 0, strArr, 0, i12);
            this.f779o0 = strArr;
            int i13 = this.f771k0;
            u[] uVarArr = new u[i13 + 2];
            System.arraycopy(this.f775m0, 0, uVarArr, 0, i13);
            this.f775m0 = uVarArr;
        }
        he.j[] jVarArr3 = this.f773l0;
        int i14 = this.f771k0;
        jVarArr3[i14] = jVar;
        this.f777n0[i14] = tVar;
        this.f779o0[i14] = uVar.f806a.j();
        u[] uVarArr2 = this.f775m0;
        int i15 = this.f771k0;
        this.f771k0 = i15 + 1;
        uVarArr2[i15] = uVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0216, code lost:
    
        if (r8.contains(r6) == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01e8, code lost:
    
        if (r21.H == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0272, code lost:
    
        if (N(r21.O, false) == false) goto L112;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x027e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected u l(he.j jVar, String str, wb.r rVar, boolean z10) {
        wb.e a10;
        wb.e eVar;
        Vector vector;
        Vector vector2;
        String str2;
        he.j jVar2;
        short s10;
        boolean z11;
        he.j jVar3;
        String str3;
        boolean z12;
        char c10;
        int i10;
        char c11;
        Vector vector3;
        Object[] objArr;
        Object[] objArr2;
        String str4;
        short s11;
        int i11;
        char c12;
        char c13;
        char c14;
        Object obj;
        if (jVar == null) {
            return null;
        }
        String f10 = rVar.f();
        short p10 = rVar.p();
        boolean z13 = true;
        try {
            u uVar = new u(jVar, this.L, this.M);
            String str5 = uVar.f813h;
            if (str5 != null && str5.length() == 0) {
                Y("EmptyTargetNamespace", new Object[]{str}, jVar);
                uVar.f813h = null;
            }
            if (f10 == null) {
                String str6 = uVar.f813h;
                if (str6 != null) {
                    if (p10 != 3) {
                        W(f749z0[p10][1], new Object[]{f10, str6}, jVar);
                        return null;
                    }
                    rVar.w(str6);
                    f10 = uVar.f813h;
                }
            } else if (p10 == 0 || p10 == 1) {
                Object obj2 = uVar.f813h;
                if (obj2 == null) {
                    uVar.f813h = f10;
                    uVar.f814i = true;
                } else if (f10 != obj2) {
                    W(f749z0[p10][0], new Object[]{f10, obj2}, jVar);
                    return null;
                }
            } else if (p10 != 3 && f10 != (obj = uVar.f813h)) {
                W(f749z0[p10][0], new Object[]{f10, obj}, jVar);
                return null;
            }
            uVar.a(uVar.f813h);
            if (z10) {
                a10 = this.N.a(uVar.f813h);
                if (a10.U()) {
                    wb.e eVar2 = new wb.e(a10);
                    this.N.c(eVar2);
                    p0(eVar2);
                    a10 = eVar2;
                }
                o0(a10);
            } else if (p10 == 0 || p10 == 1) {
                a10 = this.N.a(uVar.f813h);
            } else {
                if (this.G && p10 == 2) {
                    eVar = t(rVar, false);
                    if (eVar == null) {
                        eVar = new wb.e(uVar.f813h, rVar.r(), this.M);
                    }
                    a10 = eVar;
                } else {
                    eVar = new wb.e(uVar.f813h, rVar.r(), this.M);
                }
                this.N.c(eVar);
                a10 = eVar;
            }
            a10.c(null, (String) this.f796x.get(uVar.f815j));
            this.f799z.put(jVar, uVar);
            Vector vector4 = new Vector();
            he.j jVar4 = null;
            he.j f11 = hc.c.f(jVar);
            while (true) {
                if (f11 == null) {
                    vector = vector4;
                    break;
                }
                String h10 = hc.c.h(f11);
                String str7 = wb.g.f35564h;
                if (h10.equals(str7)) {
                    vector2 = vector4;
                    jVar2 = f11;
                } else {
                    if (!h10.equals(wb.g.f35596x)) {
                        vector2 = vector4;
                        str2 = h10;
                        jVar2 = f11;
                        String str8 = wb.g.f35598y;
                        if (!str2.equals(str8) && !str2.equals(wb.g.L)) {
                            vector = vector2;
                            break;
                        }
                        Object[] a11 = this.L.a(jVar2, true, uVar);
                        String str9 = (String) a11[f.I];
                        if (str2.equals(wb.g.L)) {
                            this.B.put(jVar2, new wb.f(uVar.f806a));
                        }
                        if (str2.equals(str8)) {
                            he.j f12 = hc.c.f(jVar2);
                            if (f12 != null) {
                                String h11 = hc.c.h(f12);
                                if (h11.equals(str7)) {
                                    c10 = 1;
                                    a10.a(this.T.m(f12, a11, true, uVar));
                                    c11 = 0;
                                    i10 = 3;
                                } else {
                                    c10 = 1;
                                    i10 = 3;
                                    c11 = 0;
                                    W("s4s-elt-must-match.1", new Object[]{str2, "annotation?", h11}, jVar2);
                                }
                                if (hc.c.k(f12) != null) {
                                    Object[] objArr3 = new Object[i10];
                                    objArr3[c11] = str2;
                                    objArr3[c10] = "annotation?";
                                    objArr3[2] = hc.c.h(hc.c.k(f12));
                                    W("s4s-elt-must-match.1", objArr3, jVar2);
                                }
                            } else {
                                String p11 = hc.c.p(jVar2);
                                if (p11 != null) {
                                    a10.a(this.T.p(jVar2, p11, a11, true, uVar));
                                }
                            }
                        } else {
                            for (he.j f13 = hc.c.f(jVar2); f13 != null; f13 = hc.c.k(f13)) {
                                if (hc.c.h(f13).equals(wb.g.f35564h)) {
                                    a10.a(this.T.m(f13, a11, true, uVar));
                                    hc.c.s(f13, this.f792v);
                                } else {
                                    String p12 = hc.c.p(jVar2);
                                    if (p12 != null) {
                                        a10.a(this.T.p(jVar2, p12, a11, true, uVar));
                                    }
                                }
                            }
                        }
                        this.L.g(a11, uVar);
                        if (str9 == null) {
                            W("s4s-att-must-appear", new Object[]{"<include> or <redefine>", "schemaLocation"}, jVar2);
                        }
                        if (str2.equals(wb.g.L)) {
                            z11 = P(jVar2);
                            s10 = 1;
                        } else {
                            s10 = 0;
                            z11 = false;
                        }
                        this.O.s();
                        this.O.t(s10);
                        this.O.g(o(jVar));
                        this.O.u(new String[]{str9});
                        this.O.w(f10);
                        kc.k e02 = e0(this.O, z11, jVar2, true);
                        if (this.H && s10 == 0) {
                            if (a10.u().Y(ob.l.u(e02.f(), e02.a(), false))) {
                                this.E = true;
                                jVar3 = jVar4;
                                str3 = str9;
                                z12 = false;
                            }
                        }
                        jVar4 = c0(e02, this.O, z11, jVar2);
                        jVar3 = jVar4;
                        str3 = str9;
                        z12 = false;
                    } else {
                        Object[] a12 = this.L.a(f11, z13, uVar);
                        String str10 = (String) a12[f.I];
                        String str11 = (String) a12[f.A];
                        if (str11 != null) {
                            str11 = this.M.a(str11);
                        }
                        he.j f14 = hc.c.f(f11);
                        if (f14 != null) {
                            String h12 = hc.c.h(f14);
                            if (h12.equals(str7)) {
                                a10.a(this.T.m(f14, a12, true, uVar));
                                objArr = a12;
                                i11 = 3;
                                c12 = 0;
                                c13 = 1;
                                c14 = 2;
                            } else {
                                objArr = a12;
                                i11 = 3;
                                c12 = 0;
                                c13 = 1;
                                c14 = 2;
                                W("s4s-elt-must-match.1", new Object[]{h10, "annotation?", h12}, f11);
                            }
                            if (hc.c.k(f14) != null) {
                                Object[] objArr4 = new Object[i11];
                                objArr4[c12] = h10;
                                objArr4[c13] = "annotation?";
                                objArr4[c14] = hc.c.h(hc.c.k(f14));
                                W("s4s-elt-must-match.1", objArr4, f11);
                            }
                        } else {
                            objArr = a12;
                            String p13 = hc.c.p(f11);
                            if (p13 != null) {
                                objArr2 = objArr;
                                str2 = h10;
                                jVar2 = f11;
                                vector2 = vector4;
                                str4 = str10;
                                s11 = 2;
                                a10.a(this.T.p(f11, p13, objArr2, true, uVar));
                                this.L.g(objArr2, uVar);
                                if (str11 != uVar.f813h) {
                                    W(str11 != null ? "src-import.1.1" : "src-import.1.2", new Object[]{str11}, jVar2);
                                } else {
                                    if (!uVar.f(str11)) {
                                        uVar.a(str11);
                                    } else if (!this.G) {
                                    }
                                    String Q = Q(uVar.f813h);
                                    Vector vector5 = (Vector) this.f786s.get(Q);
                                    if (vector5 == null) {
                                        this.f788t.addElement(Q);
                                        vector5 = new Vector();
                                        this.f786s.put(Q, vector5);
                                    }
                                    vector5.addElement(str11);
                                    this.O.s();
                                    this.O.t(s11);
                                    this.O.g(o(jVar));
                                    this.O.k(str4);
                                    this.O.u(new String[]{str4});
                                    this.O.w(str11);
                                    wb.e t10 = t(this.O, this.H);
                                    if (t10 != null) {
                                        if (this.H) {
                                            if (!t10.u().Y(ob.l.u(str4, this.O.d(), false))) {
                                                z12 = true;
                                                str3 = str4;
                                                jVar3 = d0(this.O, false, jVar2, t10 != null);
                                            }
                                        } else if (this.G) {
                                        }
                                    }
                                    z12 = false;
                                    str3 = str4;
                                    jVar3 = d0(this.O, false, jVar2, t10 != null);
                                }
                            }
                        }
                        objArr2 = objArr;
                        vector2 = vector4;
                        str2 = h10;
                        jVar2 = f11;
                        str4 = str10;
                        s11 = 2;
                        this.L.g(objArr2, uVar);
                        if (str11 != uVar.f813h) {
                        }
                    }
                    u l10 = this.E ? jVar3 == null ? null : (u) this.f799z.get(jVar3) : l(jVar3, str3, this.O, z12);
                    if (str2.equals(wb.g.L) && l10 != null) {
                        this.A.put(jVar2, l10);
                    }
                    vector3 = vector2;
                    if (jVar3 != null) {
                        if (l10 != null) {
                            vector3.addElement(l10);
                        }
                        jVar4 = null;
                    } else {
                        jVar4 = jVar3;
                    }
                    f11 = hc.c.k(jVar2);
                    vector4 = vector3;
                    z13 = true;
                }
                vector3 = vector2;
                f11 = hc.c.k(jVar2);
                vector4 = vector3;
                z13 = true;
            }
            this.f784r.put(uVar, vector);
            return uVar;
        } catch (wb.i unused) {
            W(A0[p10], new Object[]{str}, jVar);
            return null;
        }
    }

    protected Object l0(int i10, he.j jVar, u uVar, wb.e eVar) {
        hc.c.s(jVar, this.f792v);
        he.j m10 = hc.c.m(jVar);
        Object obj = null;
        uVar.c(hc.c.h(m10).equals(wb.g.L) ? (wb.f) this.B.get(m10) : null);
        if (i10 == 1) {
            obj = this.R.s(jVar, uVar, eVar);
        } else if (i10 == 2) {
            obj = this.Q.q(jVar, uVar, eVar);
        } else if (i10 == 3) {
            obj = this.T.q(jVar, uVar, eVar);
        } else if (i10 == 4) {
            obj = this.U.v(jVar, uVar, eVar);
        } else if (i10 == 6) {
            obj = this.W.q(jVar, uVar, eVar);
        } else if (i10 == 7) {
            if (hc.c.h(jVar).equals(wb.g.f35580p)) {
                obj = this.S.H(jVar, uVar, eVar);
            } else {
                this.X.v(jVar, uVar, eVar);
            }
        }
        uVar.h();
        return obj;
    }

    void m0() {
        wb.y yVar;
        this.T.f747i = false;
        for (int i10 = 0; i10 < this.f757d0; i10++) {
            he.j jVar = this.f761f0[i10];
            u uVar = this.f763g0[i10];
            this.T.s(this.f759e0[i10], jVar, uVar, this.N.a(uVar.f813h), this.f765h0[i10], this.f767i0[i10], this.f769j0[i10]);
            if (this.f759e0[i10].f35498a == 0) {
                lc.p pVar = this.f767i0[i10];
                if (pVar instanceof wb.p) {
                    lc.r r10 = ((wb.p) pVar).r();
                    yVar = r10 != null ? (wb.y) r10.f() : null;
                } else {
                    yVar = ((w) pVar).f35794c;
                }
                if (yVar != null) {
                    U(yVar, this.f759e0[i10]);
                }
            }
        }
    }

    protected void n0(ArrayList arrayList) {
        e d10;
        String p10;
        j0(this.f798y);
        Stack stack = new Stack();
        stack.push(this.f798y);
        while (!stack.empty()) {
            u uVar = (u) stack.pop();
            he.j jVar = uVar.f815j;
            wb.e a10 = this.N.a(uVar.f813h);
            if (!hc.c.r(jVar, this.f792v)) {
                he.j g10 = hc.c.g(jVar, this.f792v);
                boolean z10 = false;
                while (g10 != null) {
                    hc.c.s(g10, this.f792v);
                    String h10 = hc.c.h(g10);
                    if (hc.c.h(g10).equals(wb.g.L)) {
                        uVar.c((wb.f) this.B.get(g10));
                        he.j g11 = hc.c.g(g10, this.f792v);
                        while (g11 != null) {
                            String h11 = hc.c.h(g11);
                            hc.c.s(g11, this.f792v);
                            if (h11.equals(wb.g.f35574m)) {
                                this.Q.q(g11, uVar, a10);
                            } else if (h11.equals(wb.g.f35580p)) {
                                this.S.H(g11, uVar, a10);
                            } else if (h11.equals(wb.g.f35594w)) {
                                this.U.v(g11, uVar, a10);
                            } else if (h11.equals(wb.g.R)) {
                                this.X.v(g11, uVar, a10);
                            } else {
                                W("s4s-elt-must-match.1", new Object[]{hc.c.h(g10), "(annotation | (simpleType | complexType | group | attributeGroup))*", h11}, g11);
                            }
                            g11 = hc.c.l(g11, this.f792v);
                        }
                        uVar.h();
                    } else if (h10.equals(wb.g.f35572l)) {
                        this.R.s(g10, uVar, a10);
                    } else if (h10.equals(wb.g.f35574m)) {
                        this.Q.q(g10, uVar, a10);
                    } else if (h10.equals(wb.g.f35580p)) {
                        this.S.H(g10, uVar, a10);
                    } else if (h10.equals(wb.g.f35584r)) {
                        this.T.q(g10, uVar, a10);
                    } else if (h10.equals(wb.g.f35594w)) {
                        this.U.v(g10, uVar, a10);
                    } else if (h10.equals(wb.g.J)) {
                        this.W.q(g10, uVar, a10);
                    } else if (h10.equals(wb.g.R)) {
                        this.X.v(g10, uVar, a10);
                    } else if (h10.equals(wb.g.f35564h)) {
                        a10.a(this.T.m(g10, uVar.e(), true, uVar));
                        z10 = true;
                    } else {
                        W("s4s-elt-invalid-content.1", new Object[]{wb.g.N, hc.c.h(g10)}, g10);
                    }
                    g10 = hc.c.l(g10, this.f792v);
                }
                if (!z10 && (p10 = hc.c.p(jVar)) != null) {
                    a10.a(this.T.p(jVar, p10, uVar.e(), true, uVar));
                }
                if (arrayList != null && (d10 = uVar.d()) != null) {
                    arrayList.add(o(jVar));
                    arrayList.add(d10);
                }
                uVar.i();
                hc.c.s(jVar, this.f792v);
                Vector vector = (Vector) this.f784r.get(uVar);
                for (int i10 = 0; i10 < vector.size(); i10++) {
                    stack.push(vector.elementAt(i10));
                }
            }
        }
    }

    public bc.b p(he.j jVar) {
        if (!(jVar instanceof zb.f)) {
            return null;
        }
        bc.b bVar = new bc.b();
        if (q(jVar, bVar)) {
            return bVar;
        }
        return null;
    }

    public boolean q(he.j jVar, bc.b bVar) {
        if (bVar == null || !(jVar instanceof zb.f)) {
            return false;
        }
        zb.f fVar = (zb.f) jVar;
        String str = (String) this.f796x.get(hc.c.o(fVar.r0()));
        bVar.i(str, str, fVar.p(), fVar.o(), fVar.i());
        return true;
    }

    void s(he.j jVar, u uVar, int i10, lc.p pVar, b0 b0Var) {
        b0[] b0VarArr = this.f759e0;
        int length = b0VarArr.length;
        int i11 = this.f757d0;
        if (length == i11) {
            b0[] b0VarArr2 = new b0[i11 + 10];
            System.arraycopy(b0VarArr, 0, b0VarArr2, 0, i11);
            this.f759e0 = b0VarArr2;
            int i12 = this.f757d0;
            he.j[] jVarArr = new he.j[i12 + 10];
            System.arraycopy(this.f761f0, 0, jVarArr, 0, i12);
            this.f761f0 = jVarArr;
            int i13 = this.f757d0;
            u[] uVarArr = new u[i13 + 10];
            System.arraycopy(this.f763g0, 0, uVarArr, 0, i13);
            this.f763g0 = uVarArr;
            int i14 = this.f757d0;
            int[] iArr = new int[i14 + 10];
            System.arraycopy(this.f765h0, 0, iArr, 0, i14);
            this.f765h0 = iArr;
            int i15 = this.f757d0;
            lc.p[] pVarArr = new lc.p[i15 + 10];
            System.arraycopy(this.f767i0, 0, pVarArr, 0, i15);
            this.f767i0 = pVarArr;
            int i16 = this.f757d0;
            String[][] strArr = new String[i16 + 10][];
            System.arraycopy(this.f769j0, 0, strArr, 0, i16);
            this.f769j0 = strArr;
        }
        b0[] b0VarArr3 = this.f759e0;
        int i17 = this.f757d0;
        b0VarArr3[i17] = b0Var;
        this.f761f0[i17] = jVar;
        this.f763g0[i17] = uVar;
        this.f765h0[i17] = i10;
        this.f767i0[i17] = pVar;
        String[][] strArr2 = this.f769j0;
        this.f757d0 = i17 + 1;
        strArr2[i17] = uVar.f806a.j();
    }

    protected wb.e t(wb.r rVar, boolean z10) {
        jc.d dVar;
        wb.e a10 = this.N.a(rVar.f());
        if (a10 != null || (dVar = this.P) == null) {
            return a10;
        }
        wb.e eVar = (wb.e) dVar.a(rVar);
        if (eVar == null || this.N.e(eVar, true, z10)) {
            return eVar;
        }
        Y("GrammarConflict", null, null);
        return null;
    }

    protected Object y(u uVar, int i10, ic.c cVar, he.j jVar) {
        StringBuilder sb2;
        he.j jVar2;
        Hashtable hashtable;
        u uVar2;
        lc.u G;
        String str = cVar.f29471d;
        if (str != null && str == wb.g.f35560f && i10 == 7 && (G = wb.e.M.G(cVar.f29469b)) != null) {
            return G;
        }
        if (!uVar.f(cVar.f29471d) && uVar.g(cVar.f29471d)) {
            W(cVar.f29471d == null ? "src-resolve.4.1" : "src-resolve.4.2", new Object[]{this.f796x.get(uVar.f815j), cVar.f29471d, cVar.f29470c}, jVar);
        }
        wb.e a10 = this.N.a(cVar.f29471d);
        if (a10 == null) {
            if (O(cVar.f29471d)) {
                W("src-resolve", new Object[]{cVar.f29470c, B0[i10]}, jVar);
            }
            return null;
        }
        Object A = A(a10, i10, cVar.f29469b);
        if (cVar.f29471d == null) {
            sb2 = new StringBuilder();
        } else {
            sb2 = new StringBuilder();
            sb2.append(cVar.f29471d);
        }
        sb2.append(",");
        sb2.append(cVar.f29469b);
        String sb3 = sb2.toString();
        if (this.I) {
            Object z10 = z(sb3, i10);
            if (z10 != null) {
                return z10;
            }
        } else if (A != null) {
            return A;
        }
        switch (i10) {
            case 1:
                jVar2 = (he.j) this.f752b.get(sb3);
                hashtable = this.f766i;
                uVar2 = (u) hashtable.get(sb3);
                break;
            case 2:
                jVar2 = (he.j) this.f754c.get(sb3);
                hashtable = this.f768j;
                uVar2 = (u) hashtable.get(sb3);
                break;
            case 3:
                jVar2 = (he.j) this.f756d.get(sb3);
                hashtable = this.f770k;
                uVar2 = (u) hashtable.get(sb3);
                break;
            case 4:
                jVar2 = (he.j) this.f758e.get(sb3);
                hashtable = this.f772l;
                uVar2 = (u) hashtable.get(sb3);
                break;
            case 5:
                jVar2 = (he.j) this.f760f.get(sb3);
                hashtable = this.f774m;
                uVar2 = (u) hashtable.get(sb3);
                break;
            case 6:
                jVar2 = (he.j) this.f762g.get(sb3);
                hashtable = this.f776n;
                uVar2 = (u) hashtable.get(sb3);
                break;
            case 7:
                jVar2 = (he.j) this.f764h.get(sb3);
                hashtable = this.f778o;
                uVar2 = (u) hashtable.get(sb3);
                break;
            default:
                W("Internal-Error", new Object[]{"XSDHandler asked to locate component of type " + i10 + "; it does not recognize this type!"}, jVar);
                uVar2 = null;
                jVar2 = null;
                break;
        }
        if (jVar2 == null) {
            if (A == null) {
                W("src-resolve", new Object[]{cVar.f29470c, B0[i10]}, jVar);
            }
            return A;
        }
        u v10 = v(uVar, jVar2, uVar2);
        if (v10 == null) {
            if (A == null) {
                W(cVar.f29471d == null ? "src-resolve.4.1" : "src-resolve.4.2", new Object[]{this.f796x.get(uVar.f815j), cVar.f29471d, cVar.f29470c}, jVar);
            }
            return A;
        }
        if (!hc.c.r(jVar2, this.f792v)) {
            return l0(i10, jVar2, v10, a10);
        }
        if (A == null) {
            String str2 = C0[i10];
            if (i10 == 7 && wb.g.f35580p.equals(hc.c.h(jVar2))) {
                str2 = "ct-props-correct.3";
            }
            W(str2, new Object[]{cVar.f29468a + ":" + cVar.f29469b}, jVar);
        }
        return A;
    }

    protected Object z(String str, int i10) {
        switch (i10) {
            case 1:
                return w(str);
            case 2:
                return x(str);
            case 3:
                return B(str);
            case 4:
                return C(str);
            case 5:
                return H(str);
            case 6:
                return D(str);
            case 7:
                return E(str);
            default:
                return null;
        }
    }

    public o(v vVar) {
        this();
        this.N = vVar;
        this.O = new wb.r();
    }
}
