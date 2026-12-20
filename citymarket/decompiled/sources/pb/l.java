package pb;

import hc.u;
import hc.y;
import java.io.IOException;
import java.util.Iterator;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class l implements kc.a, ic.g, kc.h, m {
    private static final String[] W = {"http://xml.org/sax/features/namespaces", "http://xml.org/sax/features/validation", "http://apache.org/xml/features/validation/dynamic", "http://apache.org/xml/features/validation/balance-syntax-trees"};
    private static final Boolean[] X;
    private static final String[] Y;
    private static final Object[] Z;
    protected org.apache.xerces.impl.dv.d O;
    protected org.apache.xerces.impl.dv.d P;
    protected org.apache.xerces.impl.dv.d Q;
    protected org.apache.xerces.impl.dv.d R;
    protected org.apache.xerces.impl.dv.d S;
    protected org.apache.xerces.impl.dv.d T;
    protected org.apache.xerces.impl.dv.d U;
    protected org.apache.xerces.impl.dv.d V;

    /* renamed from: c, reason: collision with root package name */
    protected boolean f32786c;

    /* renamed from: d, reason: collision with root package name */
    protected boolean f32787d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f32788e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f32789f;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f32790g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f32791h;

    /* renamed from: i, reason: collision with root package name */
    protected hc.q f32792i;

    /* renamed from: j, reason: collision with root package name */
    protected ob.n f32793j;

    /* renamed from: k, reason: collision with root package name */
    protected jc.d f32794k;

    /* renamed from: l, reason: collision with root package name */
    protected c f32795l;

    /* renamed from: m, reason: collision with root package name */
    protected ic.h f32796m;

    /* renamed from: o, reason: collision with root package name */
    protected org.apache.xerces.impl.dv.a f32798o;

    /* renamed from: p, reason: collision with root package name */
    protected ic.g f32799p;

    /* renamed from: q, reason: collision with root package name */
    protected kc.h f32800q;

    /* renamed from: r, reason: collision with root package name */
    protected b f32801r;

    /* renamed from: t, reason: collision with root package name */
    private boolean f32803t;

    /* renamed from: u, reason: collision with root package name */
    private String f32804u;

    /* renamed from: a, reason: collision with root package name */
    protected ub.c f32784a = null;

    /* renamed from: b, reason: collision with root package name */
    protected final ub.d f32785b = new ub.d();

    /* renamed from: n, reason: collision with root package name */
    protected ic.b f32797n = null;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f32802s = false;

    /* renamed from: v, reason: collision with root package name */
    private final ic.c f32805v = new ic.c();

    /* renamed from: w, reason: collision with root package name */
    private int f32806w = -1;

    /* renamed from: x, reason: collision with root package name */
    private int f32807x = -1;

    /* renamed from: y, reason: collision with root package name */
    private final ic.c f32808y = new ic.c();

    /* renamed from: z, reason: collision with root package name */
    private boolean f32809z = false;
    private int[] A = new int[8];
    private int[] B = new int[8];
    private ic.c[] C = new ic.c[8];
    private ic.c[] D = new ic.c[32];
    private int E = 0;
    private int[] F = new int[32];
    private int G = -1;
    private boolean H = false;
    private boolean I = false;
    private final n J = new n();
    private final g K = new g();
    private final o L = new o();
    private final ic.c M = new ic.c();
    private final StringBuffer N = new StringBuffer();

    static {
        Boolean bool = Boolean.FALSE;
        X = new Boolean[]{null, null, bool, bool};
        Y = new String[]{"http://apache.org/xml/properties/internal/symbol-table", "http://apache.org/xml/properties/internal/error-reporter", "http://apache.org/xml/properties/internal/grammar-pool", "http://apache.org/xml/properties/internal/datatype-validator-factory", "http://apache.org/xml/properties/internal/validation-manager"};
        Z = new Object[]{null, null, null, null, null};
    }

    public l() {
        int i10 = 0;
        while (true) {
            ic.c[] cVarArr = this.C;
            if (i10 >= cVarArr.length) {
                this.f32795l = new c();
                return;
            } else {
                cVarArr[i10] = new ic.c();
                i10++;
            }
        }
    }

    private boolean H(ic.d dVar, int i10) {
        String e10 = dVar.e(i10);
        int length = e10.length();
        char[] cArr = new char[length];
        this.N.setLength(0);
        e10.getChars(0, e10.length(), cArr, 0);
        int i11 = 0;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = true;
        for (int i12 = 0; i12 < length; i12++) {
            char c10 = cArr[i12];
            if (c10 == ' ') {
                if (z10) {
                    z10 = false;
                    z11 = true;
                }
                if (z11 && !z12) {
                    this.N.append(c10);
                    i11++;
                    z11 = false;
                }
            } else {
                this.N.append(c10);
                i11++;
                z10 = true;
                z11 = false;
                z12 = false;
            }
        }
        if (i11 > 0) {
            int i13 = i11 - 1;
            if (this.N.charAt(i13) == ' ') {
                this.N.setLength(i13);
            }
        }
        dVar.h(i10, this.N.toString());
        return !e10.equals(r1);
    }

    private final void J(ic.c cVar) {
        if (this.f32803t) {
            String str = this.f32808y.f29470c;
            String str2 = cVar.f29470c;
            if (str == null || !str.equals(str2)) {
                this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "RootElementTypeMustMatchDoctypedecl", new Object[]{str, str2}, (short) 1);
            }
        }
    }

    private void o() {
        ic.c[] cVarArr;
        ic.c[] cVarArr2 = this.D;
        if (cVarArr2.length <= this.E) {
            ic.c[] cVarArr3 = new ic.c[cVarArr2.length * 2];
            System.arraycopy(cVarArr2, 0, cVarArr3, 0, cVarArr2.length);
            this.D = cVarArr3;
        }
        ic.c[] cVarArr4 = this.D;
        int i10 = this.E;
        ic.c cVar = cVarArr4[i10];
        if (cVar == null) {
            while (true) {
                cVarArr = this.D;
                if (i10 >= cVarArr.length) {
                    break;
                }
                cVarArr[i10] = new ic.c();
                i10++;
            }
            cVar = cVarArr[this.E];
        }
        cVar.a();
        this.E++;
    }

    private int s(int i10, ic.c[] cVarArr, int i11, int i12) {
        this.f32801r.h0(i10, this.J);
        String str = this.f32805v.f29470c;
        int i13 = this.f32807x;
        if (i13 == 1) {
            return i12 != 0 ? 0 : -1;
        }
        if (i13 == 0) {
            return -1;
        }
        if (i13 == 2 || i13 == 3) {
            return this.J.f32813d.a(cVarArr, i11, i12);
        }
        return -1;
    }

    private void u(int i10) {
        ic.c[] cVarArr = this.C;
        if (i10 == cVarArr.length) {
            int i11 = i10 * 2;
            ic.c[] cVarArr2 = new ic.c[i11];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, i10);
            this.C = cVarArr2;
            if (cVarArr2[i10] == null) {
                int i12 = i10;
                while (true) {
                    ic.c[] cVarArr3 = this.C;
                    if (i12 >= cVarArr3.length) {
                        break;
                    }
                    cVarArr3[i12] = new ic.c();
                    i12++;
                }
            }
            int[] iArr = new int[i11];
            System.arraycopy(this.A, 0, iArr, 0, i10);
            this.A = iArr;
            int[] iArr2 = new int[i11];
            System.arraycopy(this.B, 0, iArr2, 0, i10);
            this.B = iArr2;
        }
    }

    private String v(g gVar) {
        r rVar = gVar.f32751b;
        switch (rVar.f32828a) {
            case 1:
                return rVar.f32831d ? y.f28845j : y.f28844i;
            case 2:
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(PolyshapeWriter.KEY_ARG_START);
                for (int i10 = 0; i10 < gVar.f32751b.f32830c.length; i10++) {
                    if (i10 > 0) {
                        stringBuffer.append('|');
                    }
                    stringBuffer.append(gVar.f32751b.f32830c[i10]);
                }
                stringBuffer.append(PolyshapeWriter.KEY_ARG_END);
                return this.f32792i.a(stringBuffer.toString());
            case 3:
                return y.f28841f;
            case 4:
                return rVar.f32831d ? y.f28843h : y.f28842g;
            case 5:
                return rVar.f32831d ? y.f28847l : y.f28846k;
            case 6:
                return y.f28848m;
            default:
                return y.f28840e;
        }
    }

    @Override // ic.g
    public void A(String str, ic.i iVar, String str2, ic.a aVar) {
        b bVar;
        if (this.f32803t && this.G >= 0 && (bVar = this.f32801r) != null) {
            bVar.h0(this.f32806w, this.J);
            if (this.J.f32812c == 1) {
                this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_CONTENT_INVALID_SPECIFIED", new Object[]{this.f32805v.f29470c, "EMPTY", "ENTITY"}, (short) 1);
            }
            if (this.f32795l.d()) {
                k.A(str, this.f32801r, this.L, this.f32793j);
            }
        }
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.A(str, iVar, str2, aVar);
        }
    }

    @Override // ic.g
    public void B(kc.h hVar) {
        this.f32800q = hVar;
    }

    protected boolean C(ic.c cVar, ic.d dVar, ic.a aVar) {
        ic.c[] cVarArr;
        if (!this.H) {
            this.f32803t = validate();
            this.H = true;
            this.f32784a.f(this.f32801r);
            this.f32784a.g(this.f32802s);
            J(cVar);
        }
        b bVar = this.f32801r;
        if (bVar == null) {
            boolean z10 = this.f32803t;
            if (!z10) {
                this.f32806w = -1;
                this.f32807x = -1;
                this.I = false;
            }
            if (z10) {
                this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_GRAMMAR_NOT_FOUND", new Object[]{cVar.f29470c}, (short) 1);
            }
            kc.h hVar = this.f32800q;
            if (hVar != null) {
                hVar.i(this.f32799p);
                ic.g gVar = this.f32799p;
                if (gVar != null) {
                    gVar.B(this.f32800q);
                }
                return true;
            }
        } else {
            int i02 = bVar.i0(cVar);
            this.f32806w = i02;
            short f02 = this.f32801r.f0(i02);
            this.f32807x = f02;
            if (f02 == -1 && this.f32803t) {
                this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_ELEMENT_NOT_DECLARED", new Object[]{cVar.f29470c}, (short) 1);
            }
            k(cVar, this.f32806w, dVar);
        }
        this.I = this.f32807x == 3;
        int i10 = this.G + 1;
        this.G = i10;
        if (this.f32803t) {
            int[] iArr = this.F;
            if (iArr.length <= i10) {
                int[] iArr2 = new int[iArr.length * 2];
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                this.F = iArr2;
            }
            int[] iArr3 = this.F;
            int i11 = this.G;
            int i12 = this.E;
            iArr3[i11] = i12;
            ic.c[] cVarArr2 = this.D;
            if (cVarArr2.length <= i12) {
                ic.c[] cVarArr3 = new ic.c[i12 * 2];
                System.arraycopy(cVarArr2, 0, cVarArr3, 0, cVarArr2.length);
                this.D = cVarArr3;
            }
            ic.c[] cVarArr4 = this.D;
            int i13 = this.E;
            ic.c cVar2 = cVarArr4[i13];
            if (cVar2 == null) {
                while (true) {
                    cVarArr = this.D;
                    if (i13 >= cVarArr.length) {
                        break;
                    }
                    cVarArr[i13] = new ic.c();
                    i13++;
                }
                cVar2 = cVarArr[this.E];
            }
            cVar2.b(cVar);
            this.E++;
        }
        this.f32805v.b(cVar);
        u(this.G);
        this.C[this.G].b(this.f32805v);
        int[] iArr4 = this.A;
        int i14 = this.G;
        iArr4[i14] = this.f32806w;
        this.B[i14] = this.f32807x;
        K(cVar, dVar, aVar);
        return false;
    }

    @Override // ic.g
    public void D(String str, String str2, String str3, ic.a aVar) {
        jc.d dVar;
        this.f32802s = true;
        String str4 = null;
        this.f32808y.c(null, str, str, null);
        try {
            str4 = ob.l.u(str3, this.f32796m.e(), false);
        } catch (IOException unused) {
        }
        i iVar = new i(str2, str3, this.f32796m.e(), str4, str);
        b c10 = this.f32795l.c(iVar);
        this.f32801r = c10;
        if (c10 == null && (dVar = this.f32794k) != null && (str3 != null || str2 != null)) {
            this.f32801r = (b) dVar.a(iVar);
        }
        if (this.f32801r == null) {
            this.f32801r = !this.f32790g ? new b(this.f32792i, iVar) : new a(this.f32792i, iVar);
        } else {
            this.f32784a.e(true);
        }
        this.f32795l.f(this.f32801r);
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.D(str, str2, str3, aVar);
        }
    }

    protected void E() {
        if (this.f32787d || this.f32789f) {
            try {
                this.O = this.f32798o.getBuiltInDV(y.f28841f);
                this.P = this.f32798o.getBuiltInDV(y.f28842g);
                this.Q = this.f32798o.getBuiltInDV(y.f28843h);
                this.R = this.f32798o.getBuiltInDV(y.f28844i);
                this.S = this.f32798o.getBuiltInDV(y.f28845j);
                this.T = this.f32798o.getBuiltInDV(y.f28846k);
                this.U = this.f32798o.getBuiltInDV(y.f28847l);
                this.V = this.f32798o.getBuiltInDV(y.f28848m);
            } catch (Exception e10) {
                e10.printStackTrace(System.err);
            }
        }
    }

    @Override // kc.a
    public Object F(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = Y;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return Z[i10];
            }
            i10++;
        }
    }

    protected boolean G(int i10) {
        return u.l(i10);
    }

    @Override // ic.g
    public void I(ic.c cVar, ic.d dVar, ic.a aVar) {
        C(cVar, dVar, aVar);
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.I(cVar, dVar, aVar);
        }
    }

    protected void K(ic.c cVar, ic.d dVar, ic.a aVar) {
    }

    protected void L(ic.c cVar, String str, g gVar) {
        org.apache.xerces.impl.dv.d dVar;
        ub.d dVar2;
        org.apache.xerces.impl.dv.d dVar3;
        ub.d dVar4;
        org.apache.xerces.impl.dv.d dVar5;
        ub.d dVar6;
        r rVar = gVar.f32751b;
        switch (rVar.f32828a) {
            case 1:
                try {
                    if (rVar.f32831d) {
                        dVar = this.S;
                        dVar2 = this.f32785b;
                    } else {
                        dVar = this.R;
                        dVar2 = this.f32785b;
                    }
                    dVar.a(str, dVar2);
                    break;
                } catch (org.apache.xerces.impl.dv.e e10) {
                    this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", e10.b(), e10.a(), (short) 1);
                }
            case 2:
            case 6:
                String[] strArr = rVar.f32830c;
                if (strArr != null) {
                    for (String str2 : strArr) {
                        if (str != str2 && !str.equals(str2)) {
                        }
                    }
                }
                StringBuffer stringBuffer = new StringBuffer();
                if (strArr != null) {
                    for (String str3 : strArr) {
                        stringBuffer.append(str3 + " ");
                    }
                }
                this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_ATTRIBUTE_VALUE_NOT_IN_LIST", new Object[]{gVar.f32750a.f29470c, str, stringBuffer}, (short) 1);
                break;
            case 3:
                try {
                    this.O.a(str, this.f32785b);
                    break;
                } catch (org.apache.xerces.impl.dv.e e11) {
                    this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", e11.b(), e11.a(), (short) 1);
                    return;
                }
            case 4:
                boolean z10 = rVar.f32831d;
                try {
                    if (z10) {
                        dVar3 = this.Q;
                        dVar4 = this.f32785b;
                    } else {
                        dVar3 = this.P;
                        dVar4 = this.f32785b;
                    }
                    dVar3.a(str, dVar4);
                    break;
                } catch (org.apache.xerces.impl.dv.e e12) {
                    if (z10) {
                        this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "IDREFSInvalid", new Object[]{str}, (short) 1);
                        return;
                    } else {
                        this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", e12.b(), e12.a(), (short) 1);
                        return;
                    }
                }
            case 5:
                boolean z11 = rVar.f32831d;
                try {
                    if (z11) {
                        dVar5 = this.U;
                        dVar6 = this.f32785b;
                    } else {
                        dVar5 = this.T;
                        dVar6 = this.f32785b;
                    }
                    dVar5.a(str, dVar6);
                    break;
                } catch (org.apache.xerces.impl.dv.e unused) {
                    if (z11) {
                        this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "NMTOKENSInvalid", new Object[]{str}, (short) 1);
                        return;
                    } else {
                        this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "NMTOKENInvalid", new Object[]{str}, (short) 1);
                        return;
                    }
                }
        }
    }

    @Override // kc.a
    public String[] M() {
        return (String[]) Y.clone();
    }

    @Override // kc.a
    public String[] N() {
        return (String[]) W.clone();
    }

    @Override // ic.g
    public void O(String str, String str2, String str3, ic.a aVar) {
        this.f32795l.g(str3 != null && str3.equals("yes"));
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.O(str, str2, str3, aVar);
        }
    }

    @Override // ic.g
    public kc.h P() {
        return this.f32800q;
    }

    @Override // ic.g
    public void Q(ic.j jVar, ic.a aVar) {
        boolean z10;
        boolean z11;
        ic.g gVar;
        ic.g gVar2;
        int i10 = jVar.f29473b;
        while (true) {
            if (i10 >= jVar.f29473b + jVar.f29474c) {
                z10 = true;
                break;
            } else {
                if (!G(jVar.f29472a[i10])) {
                    z10 = false;
                    break;
                }
                i10++;
            }
        }
        if (!this.I || !z10 || this.f32809z || (gVar2 = this.f32799p) == null) {
            z11 = true;
        } else {
            gVar2.l(jVar, aVar);
            z11 = false;
        }
        if (this.f32803t) {
            if (this.I) {
                if (this.f32795l.d() && this.f32801r.k0(this.f32806w) && z10) {
                    this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_WHITE_SPACE_IN_ELEMENT_CONTENT_WHEN_STANDALONE", null, (short) 1);
                }
                if (!z10) {
                    o();
                }
                if (aVar != null && aVar.h("CHAR_REF_PROBABLE_WS") == Boolean.TRUE) {
                    this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_CONTENT_INVALID_SPECIFIED", new Object[]{this.f32805v.f29470c, this.f32801r.a0(this.G), "character reference"}, (short) 1);
                }
            }
            if (this.f32807x == 1) {
                o();
            }
        }
        if (!z11 || (gVar = this.f32799p) == null) {
            return;
        }
        gVar.Q(jVar, aVar);
    }

    @Override // ic.g
    public void W(ic.h hVar, String str, ic.b bVar, ic.a aVar) {
        jc.d dVar = this.f32794k;
        if (dVar != null) {
            jc.a[] b10 = dVar.b("http://www.w3.org/TR/REC-xml");
            int length = b10 != null ? b10.length : 0;
            for (int i10 = 0; i10 < length; i10++) {
                this.f32795l.e((b) b10[i10]);
            }
        }
        this.f32796m = hVar;
        this.f32797n = bVar;
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.W(hVar, str, bVar, aVar);
        }
    }

    @Override // ic.g
    public void Y(ic.c cVar, ic.d dVar, ic.a aVar) {
        boolean C = C(cVar, dVar, aVar);
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.Y(cVar, dVar, aVar);
        }
        if (C) {
            return;
        }
        z(cVar, aVar, true);
    }

    @Override // ic.g, ic.f
    public void a(String str, ic.j jVar, ic.a aVar) {
        b bVar;
        if (this.f32803t && this.G >= 0 && (bVar = this.f32801r) != null) {
            bVar.h0(this.f32806w, this.J);
            if (this.J.f32812c == 1) {
                this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_CONTENT_INVALID_SPECIFIED", new Object[]{this.f32805v.f29470c, "EMPTY", "processing instruction"}, (short) 1);
            }
        }
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.a(str, jVar, aVar);
        }
    }

    @Override // ic.g
    public void a0(ic.a aVar) {
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.a0(aVar);
        }
    }

    @Override // kc.a
    public void b(String str, Object obj) {
    }

    @Override // ic.g
    public void c(ic.a aVar) {
        this.f32809z = false;
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.c(aVar);
        }
    }

    @Override // ic.g
    public void d(ic.a aVar) {
        if (this.f32803t && this.I) {
            o();
        }
        this.f32809z = true;
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.d(aVar);
        }
    }

    @Override // ic.g, ic.f
    public void e(String str, String str2, ic.a aVar) {
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.e(str, str2, aVar);
        }
    }

    @Override // kc.a
    public void f(String str, boolean z10) {
    }

    @Override // ic.g, ic.f
    public void g(ic.j jVar, ic.a aVar) {
        b bVar;
        if (this.f32803t && this.G >= 0 && (bVar = this.f32801r) != null) {
            bVar.h0(this.f32806w, this.J);
            if (this.J.f32812c == 1) {
                this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_CONTENT_INVALID_SPECIFIED", new Object[]{this.f32805v.f29470c, "EMPTY", "comment"}, (short) 1);
            }
        }
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.g(jVar, aVar);
        }
    }

    @Override // kc.h
    public void i(ic.g gVar) {
        this.f32799p = gVar;
    }

    @Override // pb.m
    public final boolean j() {
        return this.f32801r != null;
    }

    protected void k(ic.c cVar, int i10, ic.d dVar) {
        b bVar;
        String k10;
        String w10;
        int indexOf;
        if (i10 == -1 || (bVar = this.f32801r) == null) {
            return;
        }
        int o02 = bVar.o0(i10);
        for (int i11 = -1; o02 != i11; i11 = -1) {
            this.f32801r.P(o02, this.K);
            g gVar = this.K;
            ic.c cVar2 = gVar.f32750a;
            String str = cVar2.f29468a;
            String str2 = cVar2.f29469b;
            String str3 = cVar2.f29470c;
            String v10 = v(gVar);
            r rVar = this.K.f32751b;
            short s10 = rVar.f32832e;
            String str4 = rVar.f32833f;
            if (str4 == null) {
                str4 = null;
            }
            boolean z10 = s10 == 2;
            if (v10 != y.f28840e || z10 || str4 != null) {
                int length = dVar.getLength();
                for (int i12 = 0; i12 < length; i12++) {
                    if (dVar.c(i12) == str3) {
                        break;
                    }
                }
            }
            if (z10) {
                if (this.f32803t) {
                    this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_REQUIRED_ATTRIBUTE_NOT_SPECIFIED", new Object[]{cVar.f29469b, str3}, (short) 1);
                }
            } else if (str4 != null) {
                if (this.f32803t && this.f32795l.d() && this.f32801r.W(o02)) {
                    this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_DEFAULTED_ATTRIBUTE_NOT_SPECIFIED", new Object[]{cVar.f29469b, str3}, (short) 1);
                }
                if (this.f32786c && (indexOf = str3.indexOf(58)) != -1) {
                    str = this.f32792i.a(str3.substring(0, indexOf));
                    str2 = this.f32792i.a(str3.substring(indexOf + 1));
                }
                this.M.c(str, str2, str3, this.K.f32750a.f29471d);
                dVar.o(this.M, v10, str4);
            }
            o02 = this.f32801r.r0(o02);
        }
        int length2 = dVar.getLength();
        for (int i13 = 0; i13 < length2; i13++) {
            String c10 = dVar.c(i13);
            if (this.f32803t && this.f32795l.d() && (k10 = dVar.k(i13)) != null && (w10 = w(k10)) != null) {
                this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_REFERENCE_TO_EXTERNALLY_DECLARED_ENTITY_WHEN_STANDALONE", new Object[]{w10}, (short) 1);
            }
            int o03 = this.f32801r.o0(i10);
            while (true) {
                if (o03 != -1) {
                    this.f32801r.P(o03, this.K);
                    g gVar2 = this.K;
                    if (gVar2.f32750a.f29470c == c10) {
                        String v11 = v(gVar2);
                        dVar.p(i13, v11);
                        dVar.j(i13).j("ATTRIBUTE_DECLARED", Boolean.TRUE);
                        String e10 = dVar.e(i13);
                        if (dVar.m(i13) && v11 != y.f28840e) {
                            boolean H = H(dVar, i13);
                            String e11 = dVar.e(i13);
                            if (this.f32803t && this.f32795l.d() && H && this.f32801r.W(o03)) {
                                this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_ATTVALUE_CHANGED_DURING_NORMALIZATION_WHEN_STANDALONE", new Object[]{c10, e10, e11}, (short) 1);
                            }
                            e10 = e11;
                        }
                        if (this.f32803t) {
                            r rVar2 = this.K.f32751b;
                            if (rVar2.f32832e == 1) {
                                String str5 = rVar2.f32833f;
                                if (!e10.equals(str5)) {
                                    this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_FIXED_ATTVALUE_INVALID", new Object[]{cVar.f29469b, c10, e10, str5}, (short) 1);
                                }
                            }
                            g gVar3 = this.K;
                            short s11 = gVar3.f32751b.f32828a;
                            if (s11 == 1 || s11 == 2 || s11 == 3 || s11 == 4 || s11 == 5 || s11 == 6) {
                                L(cVar, e10, gVar3);
                            }
                        }
                    } else {
                        o03 = this.f32801r.r0(o03);
                    }
                } else if (this.f32803t) {
                    this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_ATTRIBUTE_NOT_DECLARED", new Object[]{cVar.f29470c, c10}, (short) 1);
                }
            }
        }
    }

    @Override // ic.g
    public void l(ic.j jVar, ic.a aVar) {
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.l(jVar, aVar);
        }
    }

    @Override // kc.a
    public Boolean n(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = W;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return X[i10];
            }
            i10++;
        }
    }

    @Override // ic.g
    public void p(String str, ic.a aVar) {
        ic.g gVar = this.f32799p;
        if (gVar != null) {
            gVar.p(str, aVar);
        }
    }

    @Override // kc.h
    public ic.g q() {
        return this.f32799p;
    }

    @Override // kc.a
    public void r(kc.b bVar) {
        this.f32801r = null;
        this.f32802s = false;
        this.f32809z = false;
        this.H = false;
        this.I = false;
        this.f32806w = -1;
        this.f32807x = -1;
        this.f32808y.a();
        this.f32785b.h();
        this.f32795l.a();
        this.G = -1;
        this.E = 0;
        try {
            if (!bVar.e("http://apache.org/xml/features/internal/parser-settings")) {
                this.f32784a.a(this.f32785b);
                return;
            }
        } catch (kc.c unused) {
        }
        try {
            this.f32786c = bVar.e("http://xml.org/sax/features/namespaces");
        } catch (kc.c unused2) {
            this.f32786c = true;
        }
        try {
            this.f32787d = bVar.e("http://xml.org/sax/features/validation");
        } catch (kc.c unused3) {
            this.f32787d = false;
        }
        try {
            this.f32788e = !bVar.e("http://apache.org/xml/features/validation/schema");
        } catch (kc.c unused4) {
            this.f32788e = true;
        }
        try {
            this.f32789f = bVar.e("http://apache.org/xml/features/validation/dynamic");
        } catch (kc.c unused5) {
            this.f32789f = false;
        }
        try {
            this.f32790g = bVar.e("http://apache.org/xml/features/validation/balance-syntax-trees");
        } catch (kc.c unused6) {
            this.f32790g = false;
        }
        try {
            this.f32791h = bVar.e("http://apache.org/xml/features/validation/warn-on-duplicate-attdef");
        } catch (kc.c unused7) {
            this.f32791h = false;
        }
        try {
            this.f32804u = (String) bVar.a("http://java.sun.com/xml/jaxp/properties/schemaLanguage");
        } catch (kc.c unused8) {
            this.f32804u = null;
        }
        ub.c cVar = (ub.c) bVar.a("http://apache.org/xml/properties/internal/validation-manager");
        this.f32784a = cVar;
        cVar.a(this.f32785b);
        this.f32785b.p(this.f32786c);
        this.f32793j = (ob.n) bVar.a("http://apache.org/xml/properties/internal/error-reporter");
        this.f32792i = (hc.q) bVar.a("http://apache.org/xml/properties/internal/symbol-table");
        try {
            this.f32794k = (jc.d) bVar.a("http://apache.org/xml/properties/internal/grammar-pool");
        } catch (kc.c unused9) {
            this.f32794k = null;
        }
        this.f32798o = (org.apache.xerces.impl.dv.a) bVar.a("http://apache.org/xml/properties/internal/datatype-validator-factory");
        E();
    }

    protected void t(ic.c cVar, ic.a aVar, boolean z10) {
        ic.g gVar = this.f32799p;
        if (gVar == null || z10) {
            return;
        }
        gVar.y(this.f32805v, aVar);
    }

    @Override // pb.m
    public final boolean validate() {
        boolean z10;
        return this.f32804u != ob.a.f32189a && ((!(z10 = this.f32789f) && this.f32787d) || (z10 && this.f32802s)) && (this.f32788e || this.f32802s);
    }

    protected String w(String str) {
        int length = str.length();
        int indexOf = str.indexOf(38);
        while (indexOf != -1) {
            int i10 = indexOf + 1;
            if (i10 < length && str.charAt(i10) != '#') {
                String a10 = this.f32792i.a(str.substring(i10, str.indexOf(59, i10)));
                int n02 = this.f32801r.n0(a10);
                if (n02 > -1) {
                    this.f32801r.m0(n02, this.L);
                    o oVar = this.L;
                    if (oVar.f32821g || (a10 = w(oVar.f32822h)) != null) {
                        return a10;
                    }
                } else {
                    continue;
                }
            }
            indexOf = str.indexOf(38, i10);
        }
        return null;
    }

    c x() {
        return this.f32795l;
    }

    @Override // ic.g
    public void y(ic.c cVar, ic.a aVar) {
        z(cVar, aVar, false);
    }

    protected void z(ic.c cVar, ic.a aVar, boolean z10) {
        Iterator a10;
        int i10 = this.G;
        this.G = i10 - 1;
        if (this.f32803t) {
            int i11 = this.f32806w;
            if (i11 != -1 && this.f32807x != -1) {
                ic.c[] cVarArr = this.D;
                int i12 = this.F[i10] + 1;
                int i13 = this.E - i12;
                int s10 = s(i11, cVarArr, i12, i13);
                if (s10 != -1) {
                    this.f32801r.h0(i11, this.J);
                    if (this.J.f32812c == 1) {
                        this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_CONTENT_INVALID", new Object[]{cVar.f29470c, "EMPTY"}, (short) 1);
                    } else {
                        this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", s10 == i13 ? "MSG_CONTENT_INCOMPLETE" : "MSG_CONTENT_INVALID", new Object[]{cVar.f29470c, this.f32801r.a0(i11)}, (short) 1);
                    }
                }
            }
            this.E = this.F[this.G + 1] + 1;
        }
        t(this.f32805v, aVar, z10);
        int i14 = this.G;
        if (i14 < -1) {
            throw new RuntimeException("FWK008 Element stack underflow");
        }
        if (i14 >= 0) {
            this.f32805v.b(this.C[i14]);
            int[] iArr = this.A;
            int i15 = this.G;
            this.f32806w = iArr[i15];
            int i16 = this.B[i15];
            this.f32807x = i16;
            this.I = i16 == 3;
            return;
        }
        this.f32805v.a();
        this.f32806w = -1;
        this.f32807x = -1;
        this.I = false;
        if (!this.f32803t || (a10 = this.f32785b.a()) == null) {
            return;
        }
        while (a10.hasNext()) {
            this.f32793j.j("http://www.w3.org/TR/1998/REC-xml-19980210", "MSG_ELEMENT_WITH_ID_REQUIRED", new Object[]{a10.next()}, (short) 1);
        }
    }
}
