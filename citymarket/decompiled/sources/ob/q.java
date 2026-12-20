package ob;

import com.fasterxml.jackson.core.JsonFactory;
import hc.u;
import hc.w;
import hc.x;
import ob.l;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public abstract class q implements kc.a {

    /* renamed from: r, reason: collision with root package name */
    protected static final String f32354r = "version".intern();

    /* renamed from: s, reason: collision with root package name */
    protected static final String f32355s = "encoding".intern();

    /* renamed from: t, reason: collision with root package name */
    protected static final String f32356t = "standalone".intern();

    /* renamed from: u, reason: collision with root package name */
    protected static final String f32357u = "amp".intern();

    /* renamed from: v, reason: collision with root package name */
    protected static final String f32358v = "lt".intern();

    /* renamed from: w, reason: collision with root package name */
    protected static final String f32359w = "gt".intern();

    /* renamed from: x, reason: collision with root package name */
    protected static final String f32360x = "quot".intern();

    /* renamed from: y, reason: collision with root package name */
    protected static final String f32361y = "apos".intern();

    /* renamed from: b, reason: collision with root package name */
    protected boolean f32363b;

    /* renamed from: e, reason: collision with root package name */
    protected hc.q f32366e;

    /* renamed from: f, reason: collision with root package name */
    protected n f32367f;

    /* renamed from: g, reason: collision with root package name */
    protected l f32368g;

    /* renamed from: h, reason: collision with root package name */
    protected m f32369h;

    /* renamed from: i, reason: collision with root package name */
    protected int f32370i;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f32372k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f32373l;

    /* renamed from: a, reason: collision with root package name */
    protected boolean f32362a = false;

    /* renamed from: c, reason: collision with root package name */
    protected boolean f32364c = false;

    /* renamed from: d, reason: collision with root package name */
    protected boolean f32365d = true;

    /* renamed from: j, reason: collision with root package name */
    protected String f32371j = null;

    /* renamed from: m, reason: collision with root package name */
    private final ic.j f32374m = new ic.j();

    /* renamed from: n, reason: collision with root package name */
    private final x f32375n = new x();

    /* renamed from: o, reason: collision with root package name */
    private final x f32376o = new x();

    /* renamed from: p, reason: collision with root package name */
    private final x f32377p = new x();

    /* renamed from: q, reason: collision with root package name */
    protected final w f32378q = new w();

    private String K() {
        int k10 = this.f32369h.k();
        if (k10 == 101) {
            m mVar = this.f32369h;
            String str = f32355s;
            if (mVar.C(str)) {
                return str;
            }
            return null;
        }
        if (k10 == 115) {
            m mVar2 = this.f32369h;
            String str2 = f32356t;
            if (mVar2.C(str2)) {
                return str2;
            }
            return null;
        }
        if (k10 != 118) {
            return null;
        }
        m mVar3 = this.f32369h;
        String str3 = f32354r;
        if (mVar3.C(str3)) {
            return str3;
        }
        return null;
    }

    private void k() {
        this.f32369h = null;
        this.f32370i = 0;
        this.f32373l = true;
        this.f32378q.j();
    }

    protected void A(String str, Object[] objArr) {
        this.f32367f.j("http://www.w3.org/TR/1998/REC-xml-19980210", str, objArr, (short) 2);
    }

    protected void B() {
        k();
        this.f32362a = true;
        this.f32364c = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0218 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected boolean C(ic.j jVar, ic.j jVar2, String str, boolean z10, String str2) {
        int i10;
        char c10;
        x xVar;
        int k10 = this.f32369h.k();
        if (k10 != 39 && k10 != 34) {
            A("OpenQuoteExpected", new Object[]{str2, str});
        }
        this.f32369h.n();
        int i11 = this.f32370i;
        int q10 = this.f32369h.q(k10, jVar);
        if (q10 == k10) {
            i10 = t(jVar);
            if (i10 == -1) {
                jVar2.d(jVar);
                if (this.f32369h.n() != k10) {
                    A("CloseQuoteExpected", new Object[]{str2, str});
                }
                return true;
            }
        } else {
            i10 = 0;
        }
        this.f32376o.a();
        this.f32376o.g(jVar);
        z(jVar, i10);
        if (q10 != k10) {
            this.f32372k = true;
            this.f32375n.a();
            while (true) {
                this.f32375n.g(jVar);
                if (q10 == 38) {
                    this.f32369h.z(38);
                    if (i11 == this.f32370i) {
                        this.f32376o.f('&');
                    }
                    if (this.f32369h.z(35)) {
                        if (i11 == this.f32370i) {
                            this.f32376o.f('#');
                        }
                        D(this.f32375n, this.f32376o);
                    } else {
                        String s10 = this.f32369h.s();
                        if (s10 == null) {
                            A("NameRequiredInReference", null);
                        } else if (i11 == this.f32370i) {
                            this.f32376o.h(s10);
                        }
                        if (!this.f32369h.z(59)) {
                            A("SemicolonRequiredInReference", new Object[]{s10});
                        } else if (i11 == this.f32370i) {
                            this.f32376o.f(';');
                        }
                        if (s10 == f32357u) {
                            this.f32375n.f('&');
                        } else if (s10 == f32361y) {
                            this.f32375n.f('\'');
                        } else if (s10 == f32358v) {
                            this.f32375n.f('<');
                        } else if (s10 == f32359w) {
                            this.f32375n.f('>');
                        } else if (s10 == f32360x) {
                            this.f32375n.f(JsonFactory.DEFAULT_QUOTE_CHAR);
                        } else if (this.f32368g.J(s10)) {
                            A("ReferenceToExternalEntity", new Object[]{s10});
                        } else {
                            if (!this.f32368g.H(s10)) {
                                if (!z10) {
                                    A("EntityNotDeclared", new Object[]{s10});
                                } else if (this.f32362a) {
                                    this.f32367f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "EntityNotDeclared", new Object[]{s10}, (short) 1);
                                }
                            }
                            this.f32368g.X(s10, true);
                        }
                    }
                } else if (q10 == 60) {
                    A("LessthanInAttValue", new Object[]{str2, str});
                    this.f32369h.n();
                    if (i11 == this.f32370i) {
                        this.f32376o.f((char) q10);
                    }
                } else if (q10 == 37 || q10 == 93) {
                    this.f32369h.n();
                    c10 = (char) q10;
                    this.f32375n.f(c10);
                    if (i11 == this.f32370i) {
                        xVar = this.f32376o;
                        xVar.f(c10);
                    }
                    q10 = this.f32369h.q(k10, jVar);
                    if (i11 == this.f32370i) {
                        this.f32376o.g(jVar);
                    }
                    y(jVar);
                    if (q10 == k10 && i11 == this.f32370i) {
                        break;
                    }
                } else {
                    if (q10 == 10 || q10 == 13) {
                        this.f32369h.n();
                        this.f32375n.f(PolyshapeWriter.KEY_SEPERATOR);
                        if (i11 == this.f32370i) {
                            this.f32376o.f('\n');
                        }
                    } else {
                        int i12 = -1;
                        if (q10 != -1) {
                            if (u.c(q10)) {
                                this.f32377p.a();
                                if (O(this.f32377p)) {
                                    this.f32375n.g(this.f32377p);
                                    if (i11 == this.f32370i) {
                                        this.f32376o.g(this.f32377p);
                                    }
                                }
                            } else {
                                i12 = -1;
                            }
                        }
                        if (q10 != i12 && s(q10)) {
                            A("InvalidCharInAttValue", new Object[]{str2, str, Integer.toString(q10, 16)});
                            this.f32369h.n();
                            if (i11 == this.f32370i) {
                                xVar = this.f32376o;
                                c10 = (char) q10;
                                xVar.f(c10);
                            }
                        }
                    }
                    q10 = this.f32369h.q(k10, jVar);
                    if (i11 == this.f32370i) {
                    }
                    y(jVar);
                    if (q10 == k10) {
                    }
                }
                q10 = this.f32369h.q(k10, jVar);
                if (i11 == this.f32370i) {
                }
                y(jVar);
                if (q10 == k10) {
                }
            }
            this.f32375n.g(jVar);
            jVar.d(this.f32375n);
            this.f32372k = false;
        }
        jVar2.d(this.f32376o);
        if (this.f32369h.n() != k10) {
            A("CloseQuoteExpected", new Object[]{str2, str});
        }
        return jVar2.c(jVar.f29472a, jVar.f29473b, jVar.f29474c);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected int D(x xVar, x xVar2) {
        boolean z10;
        boolean z11;
        int i10;
        char t10;
        if (this.f32369h.z(120)) {
            if (xVar2 != null) {
                xVar2.f('x');
            }
            this.f32377p.a();
            int k10 = this.f32369h.k();
            int i11 = 70;
            if ((k10 < 48 || k10 > 57) && ((k10 < 97 || k10 > 102) && (k10 < 65 || k10 > 70))) {
                A("HexdigitRequiredInCharRef", null);
            } else {
                if (xVar2 != null) {
                    xVar2.f((char) k10);
                }
                this.f32369h.n();
                this.f32377p.f((char) k10);
                while (true) {
                    int k11 = this.f32369h.k();
                    boolean z12 = (k11 >= 48 && k11 <= 57) || (k11 >= 97 && k11 <= 102) || (k11 >= 65 && k11 <= i11);
                    if (z12) {
                        if (xVar2 != null) {
                            xVar2.f((char) k11);
                        }
                        this.f32369h.n();
                        this.f32377p.f((char) k11);
                    }
                    if (!z12) {
                        break;
                    }
                    i11 = 70;
                }
            }
            z10 = true;
        } else {
            this.f32377p.a();
            int k12 = this.f32369h.k();
            if (k12 < 48 || k12 > 57) {
                A("DigitRequiredInCharRef", null);
            } else {
                if (xVar2 != null) {
                    xVar2.f((char) k12);
                }
                this.f32369h.n();
                this.f32377p.f((char) k12);
                do {
                    int k13 = this.f32369h.k();
                    z11 = k13 >= 48 && k13 <= 57;
                    if (z11) {
                        if (xVar2 != null) {
                            xVar2.f((char) k13);
                        }
                        this.f32369h.n();
                        this.f32377p.f((char) k13);
                    }
                } while (z11);
            }
            z10 = false;
        }
        if (!this.f32369h.z(59)) {
            A("SemicolonRequiredInCharRef", null);
        }
        if (xVar2 != null) {
            xVar2.f(';');
        }
        try {
            i10 = Integer.parseInt(this.f32377p.toString(), z10 ? 16 : 10);
            try {
                if (o(i10)) {
                    StringBuffer stringBuffer = new StringBuffer(this.f32377p.f29474c + 1);
                    if (z10) {
                        stringBuffer.append('x');
                    }
                    x xVar3 = this.f32377p;
                    stringBuffer.append(xVar3.f29472a, xVar3.f29473b, xVar3.f29474c);
                    A("InvalidCharRef", new Object[]{stringBuffer.toString()});
                }
            } catch (NumberFormatException unused) {
                StringBuffer stringBuffer2 = new StringBuffer(this.f32377p.f29474c + 1);
                if (z10) {
                    stringBuffer2.append('x');
                }
                x xVar4 = this.f32377p;
                stringBuffer2.append(xVar4.f29472a, xVar4.f29473b, xVar4.f29474c);
                A("InvalidCharRef", new Object[]{stringBuffer2.toString()});
                if (u.m(i10)) {
                }
                xVar.f(t10);
                if (this.f32364c) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("#");
                    sb2.append(!z10 ? "x" : "");
                    sb2.append(this.f32377p.toString());
                    String sb3 = sb2.toString();
                    if (!this.f32372k) {
                    }
                }
                return i10;
            }
        } catch (NumberFormatException unused2) {
            i10 = -1;
        }
        if (u.m(i10)) {
            t10 = (char) i10;
        } else {
            xVar.f(u.a(i10));
            t10 = u.t(i10);
        }
        xVar.f(t10);
        if (this.f32364c && i10 != -1) {
            StringBuilder sb22 = new StringBuilder();
            sb22.append("#");
            sb22.append(!z10 ? "x" : "");
            sb22.append(this.f32377p.toString());
            String sb32 = sb22.toString();
            if (!this.f32372k) {
                this.f32371j = sb32;
            }
        }
        return i10;
    }

    protected void E(x xVar) {
        xVar.a();
        while (this.f32369h.p("--", xVar)) {
            int k10 = this.f32369h.k();
            if (k10 != -1) {
                if (u.c(k10)) {
                    O(xVar);
                } else if (s(k10)) {
                    A("InvalidCharInComment", new Object[]{Integer.toHexString(k10)});
                    this.f32369h.n();
                }
            }
        }
        if (this.f32369h.z(62)) {
            return;
        }
        A("DashDashInComment", null);
    }

    protected void G(String[] strArr, boolean z10) {
        String str;
        String str2 = null;
        if (this.f32369h.C("PUBLIC")) {
            if (!this.f32369h.B()) {
                A("SpaceRequiredAfterPUBLIC", null);
            }
            L(this.f32374m);
            str = this.f32374m.toString();
            if (!this.f32369h.B() && !z10) {
                A("SpaceRequiredBetweenPublicAndSystem", null);
            }
        } else {
            str = null;
        }
        if (str != null || this.f32369h.C("SYSTEM")) {
            if (str == null && !this.f32369h.B()) {
                A("SpaceRequiredAfterSYSTEM", null);
            }
            int k10 = this.f32369h.k();
            if (k10 != 39 && k10 != 34) {
                if (str != null && z10) {
                    strArr[0] = null;
                    strArr[1] = str;
                    return;
                }
                A("QuoteRequiredInSystemID", null);
            }
            this.f32369h.n();
            ic.j jVar = this.f32374m;
            if (this.f32369h.q(k10, jVar) != k10) {
                this.f32375n.a();
                do {
                    this.f32375n.g(jVar);
                    int k11 = this.f32369h.k();
                    if (u.f(k11) || k11 == 93) {
                        this.f32375n.f((char) this.f32369h.n());
                    } else if (u.c(k11)) {
                        O(this.f32375n);
                    } else if (s(k11)) {
                        A("InvalidCharInSystemID", new Object[]{Integer.toHexString(k11)});
                        this.f32369h.n();
                    }
                } while (this.f32369h.q(k10, jVar) != k10);
                this.f32375n.g(jVar);
                jVar = this.f32375n;
            }
            String jVar2 = jVar.toString();
            if (!this.f32369h.z(k10)) {
                A("SystemIDUnterminated", null);
            }
            str2 = jVar2;
        }
        strArr[0] = str2;
        strArr[1] = str;
    }

    protected void H() {
        this.f32373l = false;
        String r10 = this.f32363b ? this.f32369h.r() : this.f32369h.s();
        if (r10 == null) {
            A("PITargetRequired", null);
        }
        I(r10, this.f32374m);
        this.f32373l = true;
    }

    protected void I(String str, ic.j jVar) {
        if (str.length() == 3) {
            char lowerCase = Character.toLowerCase(str.charAt(0));
            char lowerCase2 = Character.toLowerCase(str.charAt(1));
            char lowerCase3 = Character.toLowerCase(str.charAt(2));
            if (lowerCase == 'x' && lowerCase2 == 'm' && lowerCase3 == 'l') {
                A("ReservedPITarget", null);
            }
        }
        if (!this.f32369h.B()) {
            if (this.f32369h.C("?>")) {
                jVar.a();
                return;
            }
            if (this.f32363b && this.f32369h.k() == 58) {
                this.f32369h.n();
                x xVar = new x(str);
                xVar.f(':');
                String s10 = this.f32369h.s();
                if (s10 != null) {
                    xVar.h(s10);
                }
                A("ColonNotLegalWithNS", new Object[]{xVar.toString()});
                this.f32369h.B();
            } else {
                A("SpaceRequiredInPI", null);
            }
        }
        this.f32375n.a();
        if (this.f32369h.p("?>", this.f32375n)) {
            do {
                int k10 = this.f32369h.k();
                if (k10 != -1) {
                    if (u.c(k10)) {
                        O(this.f32375n);
                    } else if (s(k10)) {
                        A("InvalidCharInPI", new Object[]{Integer.toHexString(k10)});
                        this.f32369h.n();
                    }
                }
            } while (this.f32369h.p("?>", this.f32375n));
        }
        jVar.d(this.f32375n);
    }

    public String J(boolean z10, ic.j jVar) {
        String K = K();
        l.O(this.f32368g.y());
        if (K == null) {
            A("PseudoAttrNameExpected", null);
        }
        this.f32369h.A();
        if (!this.f32369h.z(61)) {
            A(z10 ? "EqRequiredInTextDecl" : "EqRequiredInXMLDecl", new Object[]{K});
        }
        this.f32369h.A();
        int k10 = this.f32369h.k();
        if (k10 != 39 && k10 != 34) {
            A(z10 ? "QuoteRequiredInTextDecl" : "QuoteRequiredInXMLDecl", new Object[]{K});
        }
        this.f32369h.n();
        int q10 = this.f32369h.q(k10, jVar);
        if (q10 != k10) {
            this.f32376o.a();
            do {
                this.f32376o.g(jVar);
                if (q10 != -1) {
                    if (q10 == 38 || q10 == 37 || q10 == 60 || q10 == 93) {
                        this.f32376o.f((char) this.f32369h.n());
                    } else if (u.c(q10)) {
                        O(this.f32376o);
                    } else if (s(q10)) {
                        A(z10 ? "InvalidCharInTextDecl" : "InvalidCharInXMLDecl", new Object[]{Integer.toString(q10, 16)});
                        this.f32369h.n();
                    }
                }
                q10 = this.f32369h.q(k10, jVar);
            } while (q10 != k10);
            this.f32376o.g(jVar);
            jVar.d(this.f32376o);
        }
        if (!this.f32369h.z(k10)) {
            A(z10 ? "CloseQuoteMissingInTextDecl" : "CloseQuoteMissingInXMLDecl", new Object[]{K});
        }
        return K;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
    
        r9.f32375n.f(org.locationtech.spatial4j.io.PolyshapeWriter.KEY_SEPERATOR);
        r4 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected boolean L(ic.j jVar) {
        String str;
        int n10 = this.f32369h.n();
        if (n10 == 39 || n10 == 34) {
            this.f32375n.a();
            boolean z10 = true;
            boolean z11 = true;
            while (true) {
                int n11 = this.f32369h.n();
                if (n11 != 32 && n11 != 10 && n11 != 13) {
                    if (n11 == n10) {
                        if (z10) {
                            this.f32375n.f29474c--;
                        }
                        jVar.d(this.f32375n);
                        return z11;
                    }
                    if (u.k(n11)) {
                        this.f32375n.f((char) n11);
                        z10 = false;
                    } else {
                        if (n11 == -1) {
                            str = "PublicIDUnterminated";
                            break;
                        }
                        A("InvalidCharInPublicID", new Object[]{Integer.toHexString(n11)});
                        z11 = false;
                    }
                }
            }
        } else {
            str = "QuoteRequiredInPublicID";
        }
        A(str, null);
        return false;
    }

    protected boolean O(x xVar) {
        int n10 = this.f32369h.n();
        int k10 = this.f32369h.k();
        if (!u.e(k10)) {
            A("InvalidCharInContent", new Object[]{Integer.toString(n10, 16)});
            return false;
        }
        this.f32369h.n();
        char c10 = (char) n10;
        char c11 = (char) k10;
        int u10 = u.u(c10, c11);
        if (o(u10)) {
            A("InvalidCharInContent", new Object[]{Integer.toString(u10, 16)});
            return false;
        }
        xVar.f(c10);
        xVar.f(c11);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0094, code lost:
    
        if (r19 != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0097, code lost:
    
        r7 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0113, code lost:
    
        if (r19 != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void P(boolean z10, String[] strArr) {
        Object[] objArr;
        Object[] objArr2;
        boolean A = this.f32369h.A();
        l.j y10 = this.f32368g.y();
        boolean z11 = y10.f32313k;
        y10.f32313k = false;
        char c10 = 0;
        boolean z12 = false;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (this.f32369h.k() != 63) {
            String J = J(z10, this.f32374m);
            if (c10 != 0) {
                if (c10 != 1) {
                    if (c10 != 2) {
                        A("NoMorePseudoAttributes", null);
                    } else if (J == f32356t) {
                        if (!A) {
                            A("SpaceRequiredBeforeStandalone", null);
                        }
                        str3 = this.f32374m.toString();
                        if (!str3.equals("yes") && !str3.equals("no")) {
                            A("SDDeclInvalid", new Object[]{str3});
                        }
                    } else {
                        A("EncodingDeclRequired", null);
                    }
                } else if (J == f32355s) {
                    if (!A) {
                        A(z10 ? "SpaceRequiredBeforeEncodingInTextDecl" : "SpaceRequiredBeforeEncodingInXMLDecl", null);
                    }
                    str2 = this.f32374m.toString();
                } else if (z10 || J != f32356t) {
                    objArr2 = null;
                    A("EncodingDeclRequired", objArr2);
                } else {
                    if (!A) {
                        A("SpaceRequiredBeforeStandalone", null);
                    }
                    str3 = this.f32374m.toString();
                    if (!str3.equals("yes") && !str3.equals("no")) {
                        A("SDDeclInvalid", new Object[]{str3});
                    }
                }
                c10 = 3;
            } else if (J == f32354r) {
                if (!A) {
                    A(z10 ? "SpaceRequiredBeforeVersionInTextDecl" : "SpaceRequiredBeforeVersionInXMLDecl", null);
                }
                str = this.f32374m.toString();
                if (!Q(str)) {
                    A(g(), new Object[]{str});
                }
                c10 = 1;
            } else if (J == f32355s) {
                if (!z10) {
                    A("VersionInfoRequired", null);
                }
                if (!A) {
                    A(z10 ? "SpaceRequiredBeforeEncodingInTextDecl" : "SpaceRequiredBeforeEncodingInXMLDecl", null);
                }
                str2 = this.f32374m.toString();
            } else {
                objArr2 = null;
                if (!z10) {
                    A("VersionInfoRequired", null);
                }
                A("EncodingDeclRequired", objArr2);
            }
            A = this.f32369h.A();
            z12 = true;
        }
        if (z11) {
            y10.f32313k = true;
        }
        if (!z10 || c10 == 3) {
            objArr = null;
        } else {
            objArr = null;
            A("MorePseudoAttributes", null);
        }
        if (z10) {
            if (!z12 && str2 == null) {
                A("EncodingDeclRequired", objArr);
            }
        } else if (!z12 && str == null) {
            A("VersionInfoRequired", objArr);
        }
        if (!this.f32369h.z(63)) {
            A("XMLDeclUnterminated", objArr);
        }
        if (!this.f32369h.z(62)) {
            A("XMLDeclUnterminated", objArr);
        }
        strArr[0] = str;
        strArr[1] = str2;
        strArr[2] = str3;
    }

    protected boolean Q(String str) {
        return str.equals("1.0");
    }

    public void a(String str, ic.a aVar) {
        this.f32370i--;
    }

    @Override // kc.a
    public void b(String str, Object obj) {
        if (str.startsWith("http://apache.org/xml/properties/")) {
            int length = str.length() - 33;
            if (length == 21 && str.endsWith("internal/symbol-table")) {
                this.f32366e = (hc.q) obj;
                return;
            }
            if (length == 23 && str.endsWith("internal/error-reporter")) {
                this.f32367f = (n) obj;
            } else if (length == 23 && str.endsWith("internal/entity-manager")) {
                this.f32368g = (l) obj;
            }
        }
    }

    public void e(String str, ic.i iVar, String str2, ic.a aVar) {
        this.f32370i++;
        this.f32369h = this.f32368g.C();
    }

    @Override // kc.a
    public void f(String str, boolean z10) {
        if ("http://xml.org/sax/features/validation".equals(str)) {
            this.f32362a = z10;
        } else if ("http://apache.org/xml/features/scanner/notify-char-refs".equals(str)) {
            this.f32364c = z10;
        }
    }

    protected String g() {
        return "VersionNotSupported";
    }

    protected boolean o(int i10) {
        return u.d(i10);
    }

    @Override // kc.a
    public void r(kc.b bVar) {
        try {
            this.f32365d = bVar.e("http://apache.org/xml/features/internal/parser-settings");
        } catch (kc.c unused) {
            this.f32365d = true;
        }
        if (!this.f32365d) {
            k();
            return;
        }
        this.f32366e = (hc.q) bVar.a("http://apache.org/xml/properties/internal/symbol-table");
        this.f32367f = (n) bVar.a("http://apache.org/xml/properties/internal/error-reporter");
        this.f32368g = (l) bVar.a("http://apache.org/xml/properties/internal/entity-manager");
        try {
            this.f32362a = bVar.e("http://xml.org/sax/features/validation");
        } catch (kc.c unused2) {
            this.f32362a = false;
        }
        try {
            this.f32363b = bVar.e("http://xml.org/sax/features/namespaces");
        } catch (kc.c unused3) {
            this.f32363b = true;
        }
        try {
            this.f32364c = bVar.e("http://apache.org/xml/features/scanner/notify-char-refs");
        } catch (kc.c unused4) {
            this.f32364c = false;
        }
        k();
    }

    protected boolean s(int i10) {
        return u.d(i10);
    }

    protected int t(ic.j jVar) {
        int i10 = jVar.f29473b;
        int i11 = jVar.f29474c + i10;
        while (i10 < i11) {
            if (jVar.f29472a[i10] < ' ') {
                return i10 - jVar.f29473b;
            }
            i10++;
        }
        return -1;
    }

    protected boolean u(int i10) {
        return u.g(i10);
    }

    protected boolean v(int i10) {
        return u.i(i10);
    }

    protected boolean w(int i10) {
        return u.j(i10);
    }

    protected boolean x(int i10) {
        return false;
    }

    protected void y(ic.j jVar) {
        int i10 = jVar.f29473b;
        int i11 = jVar.f29474c + i10;
        while (i10 < i11) {
            char[] cArr = jVar.f29472a;
            if (cArr[i10] < ' ') {
                cArr[i10] = PolyshapeWriter.KEY_SEPERATOR;
            }
            i10++;
        }
    }

    protected void z(ic.j jVar, int i10) {
        int i11 = jVar.f29473b;
        int i12 = jVar.f29474c + i11;
        for (int i13 = i11 + i10; i13 < i12; i13++) {
            char[] cArr = jVar.f29472a;
            if (cArr[i13] < ' ') {
                cArr[i13] = PolyshapeWriter.KEY_SEPERATOR;
            }
        }
    }
}
