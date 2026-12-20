package pb;

import hc.u;
import hc.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class k implements kc.a, ic.f, kc.f, ic.e, kc.d {
    private static final Boolean[] A;
    private static final String[] B;
    private static final Object[] C;

    /* renamed from: z, reason: collision with root package name */
    private static final String[] f32758z = {"http://xml.org/sax/features/validation", "http://apache.org/xml/features/validation/warn-on-duplicate-attdef", "http://apache.org/xml/features/validation/warn-on-undeclared-elemdef", "http://apache.org/xml/features/scanner/notify-char-refs"};

    /* renamed from: a, reason: collision with root package name */
    protected boolean f32759a;

    /* renamed from: b, reason: collision with root package name */
    protected boolean f32760b;

    /* renamed from: c, reason: collision with root package name */
    protected boolean f32761c;

    /* renamed from: d, reason: collision with root package name */
    protected boolean f32762d;

    /* renamed from: e, reason: collision with root package name */
    protected hc.q f32763e;

    /* renamed from: f, reason: collision with root package name */
    protected ob.n f32764f;

    /* renamed from: g, reason: collision with root package name */
    protected c f32765g;

    /* renamed from: h, reason: collision with root package name */
    protected l f32766h;

    /* renamed from: i, reason: collision with root package name */
    protected jc.d f32767i;

    /* renamed from: j, reason: collision with root package name */
    protected ic.f f32768j;

    /* renamed from: k, reason: collision with root package name */
    protected kc.f f32769k;

    /* renamed from: l, reason: collision with root package name */
    protected ic.e f32770l;

    /* renamed from: m, reason: collision with root package name */
    protected kc.d f32771m;

    /* renamed from: n, reason: collision with root package name */
    protected b f32772n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f32773o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f32774p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f32775q;

    /* renamed from: r, reason: collision with root package name */
    private final o f32776r = new o();

    /* renamed from: s, reason: collision with root package name */
    private final HashMap f32777s = new HashMap();

    /* renamed from: t, reason: collision with root package name */
    private String f32778t = null;

    /* renamed from: u, reason: collision with root package name */
    private final ArrayList f32779u = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    private final ArrayList f32780v = new ArrayList();

    /* renamed from: w, reason: collision with root package name */
    private HashMap f32781w;

    /* renamed from: x, reason: collision with root package name */
    private HashMap f32782x;

    /* renamed from: y, reason: collision with root package name */
    private HashMap f32783y;

    static {
        Boolean bool = Boolean.FALSE;
        A = new Boolean[]{null, bool, bool, null};
        B = new String[]{"http://apache.org/xml/properties/internal/symbol-table", "http://apache.org/xml/properties/internal/error-reporter", "http://apache.org/xml/properties/internal/grammar-pool", "http://apache.org/xml/properties/internal/validator/dtd"};
        C = new Object[]{null, null, null, null};
    }

    protected static void A(String str, b bVar, o oVar, ob.n nVar) {
        int n02 = bVar.n0(str);
        if (n02 > -1) {
            bVar.m0(n02, oVar);
            if (oVar.f32821g) {
                nVar.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_REFERENCE_TO_EXTERNALLY_DECLARED_ENTITY_WHEN_STANDALONE", new Object[]{str}, (short) 1);
            }
        }
    }

    private boolean I(ic.j jVar) {
        int i10 = jVar.f29473b;
        int i11 = jVar.f29474c + i10;
        int i12 = i10;
        boolean z10 = true;
        while (i10 < i11) {
            char[] cArr = jVar.f29472a;
            char c10 = cArr[i10];
            if (c10 != ' ') {
                if (i12 != i10) {
                    cArr[i12] = c10;
                }
                i12++;
                z10 = false;
            } else if (!z10) {
                cArr[i12] = PolyshapeWriter.KEY_SEPERATOR;
                i12++;
                z10 = true;
            }
            i10++;
        }
        if (i12 == i11) {
            return false;
        }
        if (z10) {
            i12--;
        }
        jVar.f29474c = i12 - jVar.f29473b;
        return true;
    }

    private void j(b bVar) {
        int p02 = bVar.p0();
        h hVar = new h();
        while (p02 >= 0) {
            short f02 = bVar.f0(p02);
            if (f02 == 3 || f02 == 2) {
                y(bVar, p02, bVar.e0(p02), hVar);
            }
            p02 = bVar.s0(p02);
        }
    }

    private void y(b bVar, int i10, int i11, h hVar) {
        bVar.Y(i11, hVar);
        short s10 = hVar.f32753a;
        if (s10 == 0) {
            String str = (String) hVar.f32754b;
            if (str == null || bVar.j0(str) != -1) {
                return;
            }
            this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "UndeclaredElementInContentSpec", new Object[]{bVar.l0(i10).f29470c, str}, (short) 0);
            return;
        }
        if (s10 == 4 || s10 == 5) {
            int i12 = ((int[]) hVar.f32754b)[0];
            int i13 = ((int[]) hVar.f32755c)[0];
            y(bVar, i10, i12, hVar);
            y(bVar, i10, i13, hVar);
            return;
        }
        if (s10 == 2 || s10 == 1 || s10 == 3) {
            y(bVar, i10, ((int[]) hVar.f32754b)[0], hVar);
        }
    }

    protected boolean B(String str) {
        return u.r(str);
    }

    @Override // ic.f
    public void C(ic.a aVar) {
        this.f32774p = false;
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.C(aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.C(aVar);
        }
    }

    protected boolean D(String str) {
        return u.s(str);
    }

    @Override // ic.e
    public void E(short s10, ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.E(s10, aVar);
        }
        ic.e eVar = this.f32770l;
        if (eVar != null) {
            eVar.E(s10, aVar);
        }
    }

    @Override // kc.a
    public Object F(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = B;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return C[i10];
            }
            i10++;
        }
    }

    @Override // ic.f
    public void G(String str, ic.i iVar, ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar == null) {
            bVar = this.f32765g.b();
        }
        if (bVar.n0(str) == -1) {
            b bVar2 = this.f32772n;
            if (bVar2 != null) {
                bVar2.G(str, iVar, aVar);
            }
            ic.f fVar = this.f32768j;
            if (fVar != null) {
                fVar.G(str, iVar, aVar);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0161, code lost:
    
        if (r2 == false) goto L123;
     */
    @Override // ic.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void H(String str, String str2, String str3, String[] strArr, String str4, ic.j jVar, ic.j jVar2, ic.a aVar) {
        boolean z10;
        if (str3 != y.f28840e && jVar != null) {
            I(jVar);
        }
        if (this.f32759a) {
            b bVar = this.f32772n;
            if (bVar == null) {
                bVar = this.f32765g.b();
            }
            if (bVar.Q(bVar.j0(str), str2) != -1) {
                if (this.f32761c) {
                    this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_DUPLICATE_ATTRIBUTE_DEFINITION", new Object[]{str, str2}, (short) 0);
                }
                z10 = true;
            } else {
                z10 = false;
            }
            if (str3 == y.f28841f) {
                if (jVar != null && jVar.f29474c != 0 && (str4 == null || (str4 != y.f28850o && str4 != y.f28851p))) {
                    this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "IDDefaultTypeInvalid", new Object[]{str2}, (short) 1);
                }
                if (!this.f32781w.containsKey(str)) {
                    this.f32781w.put(str, str2);
                } else if (!z10) {
                    this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_MORE_THAN_ONE_ID_ATTRIBUTE", new Object[]{str, (String) this.f32781w.get(str), str2}, (short) 1);
                }
            }
            if (str3 == y.f28848m) {
                for (String str5 : strArr) {
                    this.f32783y.put(str5, str2);
                }
                if (!this.f32782x.containsKey(str)) {
                    this.f32782x.put(str, str2);
                } else if (!z10) {
                    this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_MORE_THAN_ONE_NOTATION_ATTRIBUTE", new Object[]{str, (String) this.f32782x.get(str), str2}, (short) 1);
                }
            }
            if (str3 == y.f28849n || str3 == y.f28848m) {
                int i10 = 0;
                while (true) {
                    if (i10 >= strArr.length) {
                        break;
                    }
                    int i11 = i10 + 1;
                    for (int i12 = i11; i12 < strArr.length; i12++) {
                        if (strArr[i10].equals(strArr[i12])) {
                            this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", str3 == y.f28849n ? "MSG_DISTINCT_TOKENS_IN_ENUMERATION" : "MSG_DISTINCT_NOTATION_IN_ENUMERATION", new Object[]{str, strArr[i10], str2}, (short) 1);
                        }
                    }
                    i10 = i11;
                }
            }
            if (jVar != null && (str4 == null || str4 == y.f28852q)) {
                String jVar3 = jVar.toString();
                if (str3 == y.f28847l || str3 == y.f28845j || str3 == y.f28843h) {
                    StringTokenizer stringTokenizer = new StringTokenizer(jVar3, " ");
                    if (stringTokenizer.hasMoreTokens()) {
                        do {
                            String nextToken = stringTokenizer.nextToken();
                            if (str3 == y.f28847l) {
                                if (!D(nextToken)) {
                                    this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_ATT_DEFAULT_INVALID", new Object[]{str2, jVar3}, (short) 1);
                                    break;
                                }
                            } else if ((str3 == y.f28845j || str3 == y.f28843h) && !B(nextToken)) {
                                this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_ATT_DEFAULT_INVALID", new Object[]{str2, jVar3}, (short) 1);
                                break;
                            }
                        } while (stringTokenizer.hasMoreTokens());
                    }
                } else {
                    boolean z11 = str3 == y.f28844i || str3 == y.f28841f || str3 == y.f28842g || str3 == y.f28848m ? B(jVar3) : !(str3 == y.f28846k || str3 == y.f28849n) || D(jVar3);
                    if (str3 == y.f28848m || str3 == y.f28849n) {
                        z11 = false;
                        for (String str6 : strArr) {
                            if (jVar.b(str6)) {
                                z11 = true;
                            }
                        }
                    }
                }
            }
        }
        b bVar2 = this.f32772n;
        if (bVar2 != null) {
            bVar2.H(str, str2, str3, strArr, str4, jVar, jVar2, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.H(str, str2, str3, strArr, str4, jVar, jVar2, aVar);
        }
    }

    @Override // ic.e
    public void J(String str, ic.a aVar) {
        if (this.f32775q && this.f32759a) {
            if (this.f32779u.contains(str)) {
                this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "DuplicateTypeInMixedContent", new Object[]{this.f32778t, str}, (short) 1);
            } else {
                this.f32779u.add(str);
            }
        }
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.J(str, aVar);
        }
        ic.e eVar = this.f32770l;
        if (eVar != null) {
            eVar.J(str, aVar);
        }
    }

    @Override // ic.e
    public void K(ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.K(aVar);
        }
        ic.e eVar = this.f32770l;
        if (eVar != null) {
            eVar.K(aVar);
        }
    }

    @Override // ic.f
    public void L(ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.L(aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.L(aVar);
        }
    }

    @Override // kc.a
    public String[] M() {
        return (String[]) B.clone();
    }

    @Override // kc.a
    public String[] N() {
        return (String[]) f32758z.clone();
    }

    protected void O() {
        this.f32772n = null;
        this.f32774p = false;
        this.f32777s.clear();
        if (this.f32759a) {
            if (this.f32783y == null) {
                this.f32783y = new HashMap();
            }
            this.f32783y.clear();
            this.f32781w = new HashMap();
            this.f32782x = new HashMap();
        }
    }

    @Override // ic.e
    public void R(ic.a aVar) {
        this.f32775q = true;
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.R(aVar);
        }
        ic.e eVar = this.f32770l;
        if (eVar != null) {
            eVar.R(aVar);
        }
    }

    @Override // ic.f
    public void S(String str, ic.j jVar, ic.j jVar2, ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar == null) {
            bVar = this.f32765g.b();
        }
        if (bVar.n0(str) == -1) {
            b bVar2 = this.f32772n;
            if (bVar2 != null) {
                bVar2.S(str, jVar, jVar2, aVar);
            }
            ic.f fVar = this.f32768j;
            if (fVar != null) {
                fVar.S(str, jVar, jVar2, aVar);
            }
        }
    }

    @Override // ic.f
    public void T(String str, ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.T(str, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.T(str, aVar);
        }
    }

    @Override // ic.e
    public void U(ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.U(aVar);
        }
        ic.e eVar = this.f32770l;
        if (eVar != null) {
            eVar.U(aVar);
        }
    }

    @Override // ic.f
    public void V(short s10, ic.a aVar) {
        this.f32774p = s10 == 1;
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.V(s10, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.V(s10, aVar);
        }
    }

    @Override // ic.f
    public void X(ic.j jVar, ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.X(jVar, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.X(jVar, aVar);
        }
    }

    @Override // ic.f
    public void Z(ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.Z(aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.Z(aVar);
        }
    }

    @Override // ic.f
    public void a(String str, ic.j jVar, ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.a(str, jVar, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.a(str, jVar, aVar);
        }
    }

    @Override // kc.a
    public void b(String str, Object obj) {
    }

    @Override // ic.f
    public void b0(String str, ic.i iVar, String str2, ic.a aVar) {
        if (this.f32759a) {
            this.f32777s.put(str, str2);
        }
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.b0(str, iVar, str2, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.b0(str, iVar, str2, aVar);
        }
    }

    @Override // kc.f
    public void c(ic.f fVar) {
        this.f32768j = fVar;
    }

    @Override // ic.f
    public void c0(String str, ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.c0(str, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.c0(str, aVar);
        }
    }

    @Override // kc.d
    public void d(ic.e eVar) {
        this.f32770l = eVar;
    }

    @Override // ic.e
    public void d0(short s10, ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.d0(s10, aVar);
        }
        ic.e eVar = this.f32770l;
        if (eVar != null) {
            eVar.d0(s10, aVar);
        }
    }

    @Override // ic.f
    public void e(String str, String str2, ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.e(str, str2, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.e(str, str2, aVar);
        }
    }

    @Override // kc.a
    public void f(String str, boolean z10) {
    }

    @Override // ic.f
    public void g(ic.j jVar, ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.g(jVar, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.g(jVar, aVar);
        }
    }

    @Override // ic.e
    public void i(ic.a aVar) {
        this.f32775q = false;
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.i(aVar);
        }
        ic.e eVar = this.f32770l;
        if (eVar != null) {
            eVar.i(aVar);
        }
    }

    @Override // ic.e
    public void k(ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.k(aVar);
        }
        ic.e eVar = this.f32770l;
        if (eVar != null) {
            eVar.k(aVar);
        }
    }

    @Override // ic.f
    public void m(ic.i iVar, ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.m(iVar, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.m(iVar, aVar);
        }
    }

    @Override // kc.a
    public Boolean n(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = f32758z;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return A[i10];
            }
            i10++;
        }
    }

    @Override // ic.f
    public void o(kc.f fVar) {
        this.f32769k = fVar;
    }

    @Override // ic.f
    public void q(String str, String str2, ic.a aVar) {
        if (this.f32759a) {
            if (this.f32780v.contains(str)) {
                this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_ELEMENT_ALREADY_DECLARED", new Object[]{str}, (short) 1);
            } else {
                this.f32780v.add(str);
            }
        }
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.q(str, str2, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.q(str, str2, aVar);
        }
    }

    @Override // kc.a
    public void r(kc.b bVar) {
        try {
            if (!bVar.e("http://apache.org/xml/features/internal/parser-settings")) {
                O();
                return;
            }
        } catch (kc.c unused) {
        }
        try {
            this.f32759a = bVar.e("http://xml.org/sax/features/validation");
        } catch (kc.c unused2) {
            this.f32759a = false;
        }
        try {
            this.f32760b = !bVar.e("http://apache.org/xml/features/validation/schema");
        } catch (kc.c unused3) {
            this.f32760b = true;
        }
        try {
            this.f32761c = bVar.e("http://apache.org/xml/features/validation/warn-on-duplicate-attdef");
        } catch (kc.c unused4) {
            this.f32761c = false;
        }
        try {
            this.f32762d = bVar.e("http://apache.org/xml/features/validation/warn-on-undeclared-elemdef");
        } catch (kc.c unused5) {
            this.f32762d = false;
        }
        this.f32764f = (ob.n) bVar.a("http://apache.org/xml/properties/internal/error-reporter");
        this.f32763e = (hc.q) bVar.a("http://apache.org/xml/properties/internal/symbol-table");
        try {
            this.f32767i = (jc.d) bVar.a("http://apache.org/xml/properties/internal/grammar-pool");
        } catch (kc.c unused6) {
            this.f32767i = null;
        }
        try {
            this.f32766h = (l) bVar.a("http://apache.org/xml/properties/internal/validator/dtd");
        } catch (ClassCastException | kc.c unused7) {
            this.f32766h = null;
        }
        l lVar = this.f32766h;
        if (lVar != null) {
            this.f32765g = lVar.x();
        } else {
            this.f32765g = null;
        }
        O();
    }

    @Override // ic.e
    public void s(kc.d dVar) {
        this.f32771m = dVar;
    }

    @Override // ic.e
    public void t(ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.t(aVar);
        }
        ic.e eVar = this.f32770l;
        if (eVar != null) {
            eVar.t(aVar);
        }
    }

    @Override // ic.f
    public void u(String str, ic.i iVar, ic.a aVar) {
        if (this.f32759a) {
            b bVar = this.f32772n;
            if (bVar == null) {
                bVar = this.f32765g.b();
            }
            if (bVar.t0(str) != -1) {
                this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "UniqueNotationName", new Object[]{str}, (short) 1);
            }
        }
        b bVar2 = this.f32772n;
        if (bVar2 != null) {
            bVar2.u(str, iVar, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.u(str, iVar, aVar);
        }
    }

    @Override // ic.f
    public void v(ic.h hVar, ic.a aVar) {
        this.f32777s.clear();
        this.f32780v.clear();
        if (!this.f32765g.b().v0()) {
            this.f32772n = this.f32765g.b();
        }
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.v(hVar, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.v(hVar, aVar);
        }
    }

    @Override // ic.f
    public void w(String str, ic.i iVar, String str2, ic.a aVar) {
        if (this.f32773o && this.f32772n != null && this.f32765g.d()) {
            A(str, this.f32772n, this.f32776r, this.f32764f);
        }
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.w(str, iVar, str2, aVar);
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.w(str, iVar, str2, aVar);
        }
    }

    @Override // ic.e
    public void x(String str, ic.a aVar) {
        if (this.f32759a) {
            this.f32778t = str;
            this.f32779u.clear();
        }
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.x(str, aVar);
        }
        ic.e eVar = this.f32770l;
        if (eVar != null) {
            eVar.x(str, aVar);
        }
    }

    @Override // ic.f
    public void z(ic.a aVar) {
        b bVar = this.f32772n;
        if (bVar != null) {
            bVar.z(aVar);
            jc.d dVar = this.f32767i;
            if (dVar != null) {
                dVar.c("http://www.w3.org/TR/REC-xml", new jc.a[]{this.f32772n});
            }
        }
        if (this.f32759a) {
            b bVar2 = this.f32772n;
            if (bVar2 == null) {
                bVar2 = this.f32765g.b();
            }
            for (Map.Entry entry : this.f32777s.entrySet()) {
                String str = (String) entry.getValue();
                if (bVar2.t0(str) == -1) {
                    this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_NOTATION_NOT_DECLARED_FOR_UNPARSED_ENTITYDECL", new Object[]{(String) entry.getKey(), str}, (short) 1);
                }
            }
            for (Map.Entry entry2 : this.f32783y.entrySet()) {
                String str2 = (String) entry2.getKey();
                if (bVar2.t0(str2) == -1) {
                    this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_NOTATION_NOT_DECLARED_FOR_NOTATIONTYPE_ATTRIBUTE", new Object[]{(String) entry2.getValue(), str2}, (short) 1);
                }
            }
            for (Map.Entry entry3 : this.f32782x.entrySet()) {
                String str3 = (String) entry3.getKey();
                if (bVar2.f0(bVar2.j0(str3)) == 1) {
                    this.f32764f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "NoNotationOnEmptyElement", new Object[]{str3, (String) entry3.getValue()}, (short) 1);
                }
            }
            this.f32781w = null;
            this.f32782x = null;
            if (this.f32762d) {
                j(bVar2);
            }
        }
        ic.f fVar = this.f32768j;
        if (fVar != null) {
            fVar.z(aVar);
        }
    }
}
