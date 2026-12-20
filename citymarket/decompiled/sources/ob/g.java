package ob;

import hc.u;
import hc.w;
import hc.x;
import hc.y;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class g extends q implements kc.e, k {
    private static final String[] X = {"http://xml.org/sax/features/validation", "http://apache.org/xml/features/scanner/notify-char-refs"};
    private static final Boolean[] Y = {null, Boolean.FALSE};
    private static final String[] Z = {"http://apache.org/xml/properties/internal/symbol-table", "http://apache.org/xml/properties/internal/error-reporter", "http://apache.org/xml/properties/internal/entity-manager"};

    /* renamed from: a0, reason: collision with root package name */
    private static final Object[] f32201a0 = {null, null, null};
    protected ic.e A;
    protected int B;
    protected boolean C;
    protected boolean D;
    protected boolean E;
    private boolean F;
    private int[] G;
    private int H;
    private int[] I;
    private boolean[] J;
    private int K;
    private int L;
    private int M;
    private int N;
    private final String[] O;
    private final ic.j P;
    private final x Q;
    private final x R;
    private final ic.j S;
    private final ic.j T;
    private String[] U;
    private int V;
    private final x W;

    /* renamed from: z, reason: collision with root package name */
    protected ic.f f32202z;

    public g() {
        this.G = new int[5];
        this.I = new int[5];
        this.J = new boolean[5];
        this.O = new String[3];
        this.P = new ic.j();
        this.Q = new x();
        this.R = new x();
        this.S = new ic.j();
        this.T = new ic.j();
        this.U = new String[5];
        this.W = new x(128);
    }

    private final void R(int i10) {
        String[] strArr = this.U;
        if (strArr.length == i10) {
            String[] strArr2 = new String[i10 * 2];
            System.arraycopy(strArr, 0, strArr2, 0, i10);
            this.U = strArr2;
        }
    }

    private final boolean S() {
        return this.J[this.K - 1];
    }

    private final int T() {
        int[] iArr = this.G;
        int i10 = this.H - 1;
        this.H = i10;
        return iArr[i10];
    }

    private final int U() {
        int[] iArr = this.I;
        int i10 = this.K - 1;
        this.K = i10;
        return iArr[i10];
    }

    private final void V(int i10) {
        int[] iArr = this.G;
        int length = iArr.length;
        int i11 = this.H;
        if (length == i11) {
            int[] iArr2 = new int[i11 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.G = iArr2;
        }
        int[] iArr3 = this.G;
        int i12 = this.H;
        this.H = i12 + 1;
        iArr3[i12] = i10;
    }

    private final void W(int i10, boolean z10) {
        int[] iArr = this.I;
        int length = iArr.length;
        int i11 = this.K;
        if (length == i11) {
            int[] iArr2 = new int[i11 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.I = iArr2;
            int i12 = this.K;
            boolean[] zArr = new boolean[i12 * 2];
            System.arraycopy(this.J, 0, zArr, 0, i12);
            this.J = zArr;
        }
        boolean[] zArr2 = this.J;
        int i13 = this.K;
        zArr2[i13] = z10;
        int[] iArr3 = this.I;
        this.K = i13 + 1;
        iArr3[i13] = i10;
    }

    private final String Y(String str, String str2) {
        int n10;
        int n11;
        this.V = 0;
        if (this.f32369h.C("CDATA")) {
            return "CDATA";
        }
        if (this.f32369h.C("IDREFS")) {
            return "IDREFS";
        }
        if (this.f32369h.C("IDREF")) {
            return "IDREF";
        }
        if (this.f32369h.C("ID")) {
            return "ID";
        }
        if (this.f32369h.C("ENTITY")) {
            return "ENTITY";
        }
        if (this.f32369h.C("ENTITIES")) {
            return "ENTITIES";
        }
        if (this.f32369h.C("NMTOKENS")) {
            return "NMTOKENS";
        }
        if (this.f32369h.C("NMTOKEN")) {
            return "NMTOKEN";
        }
        if (!this.f32369h.C("NOTATION")) {
            if (this.f32369h.n() != 40) {
                A("AttTypeRequiredInAttDef", new Object[]{str, str2});
            }
            this.L++;
            do {
                n0(false, !k0());
                String t10 = this.f32369h.t();
                if (t10 == null) {
                    A("MSG_NMTOKEN_REQUIRED_IN_ENUMERATION", new Object[]{str, str2});
                    n10 = m0();
                    if (n10 != 124) {
                        break;
                    }
                } else {
                    R(this.V + 1);
                    String[] strArr = this.U;
                    int i10 = this.V;
                    this.V = i10 + 1;
                    strArr[i10] = t10;
                    n0(false, !k0());
                    n10 = this.f32369h.n();
                }
            } while (n10 == 124);
            if (n10 != 41) {
                A("EnumerationUnterminated", new Object[]{str, str2});
            }
            this.L--;
            return "ENUMERATION";
        }
        if (!n0(true, !k0())) {
            A("MSG_SPACE_REQUIRED_AFTER_NOTATION_IN_NOTATIONTYPE", new Object[]{str, str2});
        }
        if (this.f32369h.n() != 40) {
            A("MSG_OPEN_PAREN_REQUIRED_IN_NOTATIONTYPE", new Object[]{str, str2});
        }
        this.L++;
        do {
            n0(false, !k0());
            String s10 = this.f32369h.s();
            if (s10 == null) {
                A("MSG_NAME_REQUIRED_IN_NOTATIONTYPE", new Object[]{str, str2});
                n11 = m0();
                if (n11 != 124) {
                    break;
                }
            } else {
                R(this.V + 1);
                String[] strArr2 = this.U;
                int i11 = this.V;
                this.V = i11 + 1;
                strArr2[i11] = s10;
                n0(false, !k0());
                n11 = this.f32369h.n();
            }
        } while (n11 == 124);
        if (n11 != 41) {
            A("NotationTypeUnterminated", new Object[]{str, str2});
        }
        this.L--;
        return "NOTATION";
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c3, code lost:
    
        n0(false, !k0());
        r1 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a0(String str) {
        this.H = 0;
        V(0);
        while (true) {
            int i10 = 0;
            while (!this.f32369h.z(40)) {
                n0(false, !k0());
                String s10 = this.f32369h.s();
                if (s10 == null) {
                    A("MSG_OPEN_PAREN_OR_ELEMENT_TYPE_REQUIRED_IN_CHILDREN", new Object[]{str});
                    return;
                }
                ic.e eVar = this.A;
                if (eVar != null) {
                    eVar.J(s10, null);
                }
                this.Q.h(s10);
                int k10 = this.f32369h.k();
                if (k10 == 63 || k10 == 42 || k10 == 43) {
                    ic.e eVar2 = this.A;
                    if (eVar2 != null) {
                        eVar2.d0(k10 == 63 ? (short) 2 : k10 == 42 ? (short) 3 : (short) 4, null);
                    }
                    this.f32369h.n();
                    this.Q.f((char) k10);
                }
                while (true) {
                    n0(false, !k0());
                    int k11 = this.f32369h.k();
                    if (k11 == 44 && i10 != 124) {
                        ic.e eVar3 = this.A;
                        if (eVar3 != null) {
                            eVar3.E((short) 1, null);
                        }
                        this.f32369h.n();
                        this.Q.f(',');
                    } else if (k11 != 124 || i10 == 44) {
                        if (k11 != 41) {
                            A("MSG_CLOSE_PAREN_REQUIRED_IN_CHILDREN", new Object[]{str});
                        }
                        ic.e eVar4 = this.A;
                        if (eVar4 != null) {
                            eVar4.k(null);
                        }
                        int T = T();
                        if (this.f32369h.C(")?")) {
                            this.Q.h(")?");
                            ic.e eVar5 = this.A;
                            if (eVar5 != null) {
                                eVar5.d0((short) 2, null);
                            }
                        } else if (this.f32369h.C(")+")) {
                            this.Q.h(")+");
                            ic.e eVar6 = this.A;
                            if (eVar6 != null) {
                                eVar6.d0((short) 4, null);
                            }
                        } else if (this.f32369h.C(")*")) {
                            this.Q.h(")*");
                            ic.e eVar7 = this.A;
                            if (eVar7 != null) {
                                eVar7.d0((short) 3, null);
                            }
                        } else {
                            this.f32369h.n();
                            this.Q.f(PolyshapeWriter.KEY_ARG_END);
                        }
                        this.L--;
                        if (this.H == 0) {
                            return;
                        } else {
                            i10 = T;
                        }
                    } else {
                        ic.e eVar8 = this.A;
                        if (eVar8 != null) {
                            eVar8.E((short) 0, null);
                        }
                        this.f32369h.n();
                        this.Q.f('|');
                    }
                }
            }
            this.L++;
            this.Q.f(PolyshapeWriter.KEY_ARG_START);
            ic.e eVar9 = this.A;
            if (eVar9 != null) {
                eVar9.i(null);
            }
            V(i10);
            n0(false, !k0());
        }
    }

    private final void c0(int i10) {
        this.f32373l = false;
        n0(false, !k0());
        if (this.f32369h.C("INCLUDE")) {
            n0(false, !k0());
            if (i10 != this.K && this.f32362a) {
                this.f32367f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "INVALID_PE_IN_CONDITIONAL", new Object[]{this.f32368g.f32261x.f32291a}, (short) 1);
            }
            if (!this.f32369h.z(91)) {
                A("MSG_MARKUP_NOT_RECOGNIZED_IN_DTD", null);
            }
            ic.f fVar = this.f32202z;
            if (fVar != null) {
                fVar.V((short) 0, null);
            }
            this.N++;
            this.f32373l = true;
            return;
        }
        if (!this.f32369h.C("IGNORE")) {
            A("MSG_MARKUP_NOT_RECOGNIZED_IN_DTD", null);
            return;
        }
        n0(false, !k0());
        if (i10 != this.K && this.f32362a) {
            this.f32367f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "INVALID_PE_IN_CONDITIONAL", new Object[]{this.f32368g.f32261x.f32291a}, (short) 1);
        }
        ic.f fVar2 = this.f32202z;
        if (fVar2 != null) {
            fVar2.V((short) 1, null);
        }
        if (!this.f32369h.z(91)) {
            A("MSG_MARKUP_NOT_RECOGNIZED_IN_DTD", null);
        }
        this.f32373l = true;
        int i11 = this.N + 1;
        this.N = i11;
        if (this.f32202z != null) {
            this.W.a();
        }
        while (true) {
            if (this.f32369h.z(60)) {
                if (this.f32202z != null) {
                    this.W.f('<');
                }
                if (this.f32369h.z(33)) {
                    if (this.f32369h.z(91)) {
                        if (this.f32202z != null) {
                            this.W.h("![");
                        }
                        this.N++;
                    } else if (this.f32202z != null) {
                        this.W.h("!");
                    }
                }
            } else if (this.f32369h.z(93)) {
                if (this.f32202z != null) {
                    this.W.f(']');
                }
                if (this.f32369h.z(93)) {
                    if (this.f32202z != null) {
                        this.W.f(']');
                    }
                    while (this.f32369h.z(93)) {
                        if (this.f32202z != null) {
                            this.W.f(']');
                        }
                    }
                    if (this.f32369h.z(62)) {
                        int i12 = this.N;
                        this.N = i12 - 1;
                        if (i12 == i11) {
                            this.L--;
                            if (this.f32202z != null) {
                                this.S.e(this.W.f29472a, 0, r1.f29474c - 2);
                                this.f32202z.X(this.S, null);
                                this.f32202z.C(null);
                                return;
                            }
                            return;
                        }
                        if (this.f32202z != null) {
                            this.W.f('>');
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            } else {
                int n10 = this.f32369h.n();
                if (this.B == 0) {
                    A("IgnoreSectUnterminated", null);
                    return;
                } else if (this.f32202z != null) {
                    this.W.f((char) n10);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0069 A[LOOP:0: B:8:0x0069->B:19:0x0069, LOOP_START, PHI: r5
      0x0069: PHI (r5v6 boolean) = (r5v0 boolean), (r5v7 boolean) binds: [B:7:0x0067, B:19:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f0() {
        String str;
        boolean z10;
        boolean z11;
        String r10;
        String str2;
        String str3;
        int i10;
        this.f32373l = false;
        if (this.f32369h.B()) {
            if (this.f32369h.z(37)) {
                if (!n0(true, !k0())) {
                    if (k0()) {
                        A("MSG_SPACE_REQUIRED_BEFORE_ENTITY_NAME_IN_PEDECL", null);
                    } else {
                        if (this.f32369h.k() == 37) {
                            n0(false, !k0());
                        }
                        z10 = true;
                    }
                }
                z10 = false;
                z11 = true;
                if (z10) {
                    while (true) {
                        String s10 = this.f32369h.s();
                        if (s10 == null) {
                            A("NameRequiredInPEReference", null);
                        } else if (this.f32369h.z(59)) {
                            o0(s10, false);
                        } else {
                            A("SemicolonRequiredInPEReference", new Object[]{s10});
                        }
                        this.f32369h.B();
                        if (!this.f32369h.z(37)) {
                            break;
                        }
                        if (!z11) {
                            if (n0(true, !k0())) {
                                z11 = true;
                                break;
                            }
                            z11 = this.f32369h.z(37);
                        }
                    }
                }
                r10 = !this.f32363b ? this.f32369h.r() : this.f32369h.s();
                if (r10 == null) {
                    A("MSG_ENTITY_NAME_REQUIRED_IN_ENTITYDECL", null);
                }
                if (!n0(true, !k0())) {
                    if (this.f32363b && this.f32369h.k() == 58) {
                        this.f32369h.n();
                        x xVar = new x(r10);
                        xVar.f(':');
                        String s11 = this.f32369h.s();
                        if (s11 != null) {
                            xVar.h(s11);
                        }
                        A("ColonNotLegalWithNS", new Object[]{xVar.toString()});
                        if (!n0(true, !k0())) {
                            A("MSG_SPACE_REQUIRED_AFTER_ENTITY_NAME_IN_ENTITYDECL", new Object[]{r10});
                        }
                    } else {
                        A("MSG_SPACE_REQUIRED_AFTER_ENTITY_NAME_IN_ENTITYDECL", new Object[]{r10});
                    }
                }
                G(this.O, false);
                String[] strArr = this.O;
                str2 = strArr[0];
                String str4 = strArr[1];
                boolean n02 = n0(true, !k0());
                if (z11 && this.f32369h.C("NDATA")) {
                    if (!n02) {
                        A("MSG_SPACE_REQUIRED_BEFORE_NDATA_IN_UNPARSED_ENTITYDECL", new Object[]{r10});
                    }
                    if (!n0(true, !k0())) {
                        A("MSG_SPACE_REQUIRED_BEFORE_NOTATION_NAME_IN_UNPARSED_ENTITYDECL", new Object[]{r10});
                    }
                    String s12 = this.f32369h.s();
                    if (s12 == null) {
                        A("MSG_NOTATION_NAME_REQUIRED_FOR_UNPARSED_ENTITYDECL", new Object[]{r10});
                    }
                    str3 = s12;
                } else {
                    str3 = null;
                }
                if (str2 != null) {
                    i10 = g0(this.S, this.T);
                    this.Q.a();
                    this.R.a();
                    x xVar2 = this.Q;
                    ic.j jVar = this.S;
                    xVar2.i(jVar.f29472a, jVar.f29473b, jVar.f29474c);
                    x xVar3 = this.R;
                    ic.j jVar2 = this.T;
                    xVar3.i(jVar2.f29472a, jVar2.f29473b, jVar2.f29474c);
                } else {
                    i10 = 0;
                }
                n0(false, !k0());
                if (!this.f32369h.z(62)) {
                    A("EntityDeclUnterminated", new Object[]{r10});
                }
                this.L--;
                if (z11) {
                    r10 = "%" + r10;
                }
                if (str2 == null) {
                    String d10 = this.f32369h.d();
                    l lVar = this.f32368g;
                    if (str3 != null) {
                        lVar.j(r10, str4, str2, d10, str3);
                    } else {
                        lVar.h(r10, str4, str2, d10);
                    }
                    if (this.f32202z != null) {
                        this.f32378q.m(str4, str2, d10, l.u(str2, d10, false));
                        ic.f fVar = this.f32202z;
                        w wVar = this.f32378q;
                        if (str3 != null) {
                            fVar.b0(r10, wVar, str3, null);
                        } else {
                            fVar.G(r10, wVar, null);
                        }
                    }
                } else {
                    this.f32368g.i(r10, this.Q.toString(), i10);
                    ic.f fVar2 = this.f32202z;
                    if (fVar2 != null) {
                        fVar2.S(r10, this.Q, this.R, null);
                    }
                }
                this.f32373l = true;
            }
            z10 = false;
        } else {
            if (!k0() && this.f32369h.z(37)) {
                str = this.f32369h.B() ? "MSG_SPACE_REQUIRED_BEFORE_PERCENT_IN_PEDECL" : "MSG_SPACE_REQUIRED_BEFORE_ENTITY_NAME_IN_ENTITYDECL";
                z10 = true;
            }
            A(str, null);
            z10 = false;
        }
        z11 = false;
        if (z10) {
        }
        if (!this.f32363b) {
        }
        if (r10 == null) {
        }
        if (!n0(true, !k0())) {
        }
        G(this.O, false);
        String[] strArr2 = this.O;
        str2 = strArr2[0];
        String str42 = strArr2[1];
        boolean n022 = n0(true, !k0());
        if (z11) {
        }
        str3 = null;
        if (str2 != null) {
        }
        n0(false, !k0());
        if (!this.f32369h.z(62)) {
        }
        this.L--;
        if (z11) {
        }
        if (str2 == null) {
        }
        this.f32373l = true;
    }

    private final void h0(String str) {
        this.Q.h("#PCDATA");
        ic.e eVar = this.A;
        if (eVar != null) {
            eVar.R(null);
        }
        n0(false, !k0());
        String str2 = null;
        while (this.f32369h.z(124)) {
            this.Q.f('|');
            ic.e eVar2 = this.A;
            if (eVar2 != null) {
                eVar2.E((short) 0, null);
            }
            n0(false, !k0());
            str2 = this.f32369h.s();
            if (str2 == null) {
                A("MSG_ELEMENT_TYPE_REQUIRED_IN_MIXED_CONTENT", new Object[]{str});
            }
            this.Q.h(str2);
            ic.e eVar3 = this.A;
            if (eVar3 != null) {
                eVar3.J(str2, null);
            }
            n0(false, !k0());
        }
        if (this.f32369h.C(")*")) {
            this.Q.h(")*");
            ic.e eVar4 = this.A;
            if (eVar4 != null) {
                eVar4.k(null);
                this.A.d0((short) 3, null);
            }
        } else if (str2 != null) {
            A("MixedContentUnterminated", new Object[]{str});
        } else if (this.f32369h.z(41)) {
            this.Q.f(PolyshapeWriter.KEY_ARG_END);
            ic.e eVar5 = this.A;
            if (eVar5 != null) {
                eVar5.k(null);
            }
        } else {
            A("MSG_CLOSE_PAREN_REQUIRED_IN_CHILDREN", new Object[]{str});
        }
        this.L--;
    }

    private final void i0() {
        this.f32373l = false;
        if (!n0(true, !k0())) {
            A("MSG_SPACE_REQUIRED_BEFORE_NOTATION_NAME_IN_NOTATIONDECL", null);
        }
        String r10 = this.f32363b ? this.f32369h.r() : this.f32369h.s();
        if (r10 == null) {
            A("MSG_NOTATION_NAME_REQUIRED_IN_NOTATIONDECL", null);
        }
        if (!n0(true, !k0())) {
            if (this.f32363b && this.f32369h.k() == 58) {
                this.f32369h.n();
                x xVar = new x(r10);
                xVar.f(':');
                xVar.h(this.f32369h.s());
                A("ColonNotLegalWithNS", new Object[]{xVar.toString()});
                n0(true, !k0());
            } else {
                A("MSG_SPACE_REQUIRED_AFTER_NOTATION_NAME_IN_NOTATIONDECL", new Object[]{r10});
            }
        }
        G(this.O, true);
        String[] strArr = this.O;
        String str = strArr[0];
        String str2 = strArr[1];
        String d10 = this.f32369h.d();
        if (str == null && str2 == null) {
            A("ExternalIDorPublicIDRequired", new Object[]{r10});
        }
        n0(false, !k0());
        if (!this.f32369h.z(62)) {
            A("NotationDeclUnterminated", new Object[]{r10});
        }
        this.L--;
        if (this.f32202z != null) {
            this.f32378q.m(str2, str, d10, l.u(str, d10, false));
            this.f32202z.u(r10, this.f32378q, null);
        }
        this.f32373l = true;
    }

    private void k() {
        this.F = false;
        this.M = 0;
        this.N = 0;
        this.L = 0;
        this.K = 0;
        this.C = false;
        this.D = false;
        this.E = false;
        l0(1);
    }

    private int m0() {
        int n10;
        do {
            n10 = this.f32369h.n();
            if (n10 == 124) {
                break;
            }
        } while (n10 != 41);
        R(this.V + 1);
        String[] strArr = this.U;
        int i10 = this.V;
        this.V = i10 + 1;
        strArr[i10] = y.f28836a;
        return n10;
    }

    private boolean n0(boolean z10, boolean z11) {
        int i10 = this.K;
        boolean B = this.f32369h.B();
        if (!z11 || !this.f32369h.z(37)) {
            return (z10 && !B && i10 == this.K) ? false : true;
        }
        do {
            String s10 = this.f32369h.s();
            if (s10 == null) {
                A("NameRequiredInPEReference", null);
            } else if (!this.f32369h.z(59)) {
                A("SemicolonRequiredInPEReference", new Object[]{s10});
            }
            o0(s10, false);
            this.f32369h.B();
        } while (this.f32369h.z(37));
        return true;
    }

    @Override // ob.q
    public void B() {
        super.B();
        k();
    }

    @Override // kc.a
    public Object F(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = Z;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return f32201a0[i10];
            }
            i10++;
        }
    }

    @Override // ob.q
    protected final void I(String str, ic.j jVar) {
        super.I(str, jVar);
        this.L--;
        ic.f fVar = this.f32202z;
        if (fVar != null) {
            fVar.a(str, jVar, null);
        }
    }

    @Override // kc.a
    public String[] M() {
        return (String[]) Z.clone();
    }

    @Override // kc.a
    public String[] N() {
        return (String[]) X.clone();
    }

    protected final String X(String str, String str2, String str3, ic.j jVar, ic.j jVar2) {
        this.P.a();
        jVar.a();
        String str4 = "#REQUIRED";
        if (!this.f32369h.C("#REQUIRED")) {
            str4 = "#IMPLIED";
            if (!this.f32369h.C("#IMPLIED")) {
                str4 = "#FIXED";
                if (!this.f32369h.C("#FIXED")) {
                    str4 = null;
                } else if (!n0(true, !k0())) {
                    A("MSG_SPACE_REQUIRED_AFTER_FIXED_IN_DEFAULTDECL", new Object[]{str, str2});
                }
                C(jVar, jVar2, str2, !this.C && (this.D || this.E), str);
            }
        }
        return str4;
    }

    protected final void Z() {
        String str;
        String[] strArr;
        this.f32373l = false;
        if (!n0(true, !k0())) {
            A("MSG_SPACE_REQUIRED_BEFORE_ELEMENT_TYPE_IN_ATTLISTDECL", null);
        }
        String s10 = this.f32369h.s();
        if (s10 == null) {
            A("MSG_ELEMENT_TYPE_REQUIRED_IN_ATTLISTDECL", null);
        }
        ic.f fVar = this.f32202z;
        if (fVar != null) {
            fVar.c0(s10, null);
        }
        if (!n0(true, !k0())) {
            if (this.f32369h.z(62)) {
                ic.f fVar2 = this.f32202z;
                if (fVar2 != null) {
                    fVar2.L(null);
                }
                this.L--;
                return;
            }
            A("MSG_SPACE_REQUIRED_BEFORE_ATTRIBUTE_NAME_IN_ATTDEF", new Object[]{s10});
        }
        for (int i10 = 62; !this.f32369h.z(i10); i10 = 62) {
            String s11 = this.f32369h.s();
            if (s11 == null) {
                A("AttNameRequiredInAttDef", new Object[]{s10});
            }
            if (!n0(true, !k0())) {
                A("MSG_SPACE_REQUIRED_BEFORE_ATTTYPE_IN_ATTDEF", new Object[]{s10, s11});
            }
            String Y2 = Y(s10, s11);
            if (!n0(true, !k0())) {
                A("MSG_SPACE_REQUIRED_BEFORE_DEFAULTDECL_IN_ATTDEF", new Object[]{s10, s11});
            }
            String X2 = X(s10, s11, Y2, this.S, this.T);
            if (this.f32202z != null) {
                int i11 = this.V;
                if (i11 != 0) {
                    strArr = new String[i11];
                    System.arraycopy(this.U, 0, strArr, 0, i11);
                } else {
                    strArr = null;
                }
                if (X2 == null || !(X2.equals("#REQUIRED") || X2.equals("#IMPLIED"))) {
                    str = s10;
                    this.f32202z.H(str, s11, Y2, strArr, X2, this.S, this.T, null);
                } else {
                    str = s10;
                    this.f32202z.H(s10, s11, Y2, strArr, X2, null, null, null);
                }
            } else {
                str = s10;
            }
            n0(false, !k0());
            s10 = str;
        }
        ic.f fVar3 = this.f32202z;
        if (fVar3 != null) {
            fVar3.L(null);
        }
        this.L--;
        this.f32373l = true;
    }

    @Override // ob.q, ob.k
    public void a(String str, ic.a aVar) {
        super.a(str, aVar);
        if (this.B == 0) {
            return;
        }
        boolean z10 = false;
        if (!str.startsWith("%")) {
            if (str.equals("[dtd]")) {
                if (this.N != 0) {
                    A("IncludeSectUnterminated", null);
                }
                this.B = 0;
                this.f32368g.t();
                ic.f fVar = this.f32202z;
                if (fVar != null) {
                    fVar.Z(null);
                    this.f32202z.z(null);
                }
                this.M--;
                return;
            }
            return;
        }
        boolean S = S();
        int U = U();
        if (U == 0 && U < this.L) {
            this.f32367f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "ILL_FORMED_PARAMETER_ENTITY_WHEN_USED_IN_DECL", new Object[]{this.f32368g.f32261x.f32291a}, (short) 2);
        }
        if (U == this.L) {
            z10 = S;
        } else if (this.f32362a) {
            this.f32367f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "ImproperDeclarationNesting", new Object[]{str}, (short) 1);
        }
        if (this.f32369h.i()) {
            this.M--;
        }
        ic.f fVar2 = this.f32202z;
        if (fVar2 == null || !z10) {
            return;
        }
        fVar2.T(str, aVar);
    }

    protected final void b0() {
        this.f32373l = false;
        E(this.Q);
        this.L--;
        ic.f fVar = this.f32202z;
        if (fVar != null) {
            fVar.g(this.Q, null);
        }
        this.f32373l = true;
    }

    @Override // kc.f
    public void c(ic.f fVar) {
        this.f32202z = fVar;
    }

    @Override // kc.d
    public void d(ic.e eVar) {
        this.A = eVar;
    }

    protected final boolean d0(boolean z10) {
        int k10;
        n0(false, true);
        while (this.B == 2) {
            if (this.f32369h.z(60)) {
                this.L++;
                if (this.f32369h.z(63)) {
                    H();
                } else {
                    if (this.f32369h.z(33)) {
                        if (this.f32369h.z(45)) {
                            if (this.f32369h.z(45)) {
                                b0();
                            }
                            A("MSG_MARKUP_NOT_RECOGNIZED_IN_DTD", null);
                        } else if (this.f32369h.C("ELEMENT")) {
                            e0();
                        } else if (this.f32369h.C("ATTLIST")) {
                            Z();
                        } else if (this.f32369h.C("ENTITY")) {
                            f0();
                        } else if (this.f32369h.C("NOTATION")) {
                            i0();
                        } else if (this.f32369h.z(91) && !k0()) {
                            c0(this.K);
                        }
                    }
                    this.L--;
                    A("MSG_MARKUP_NOT_RECOGNIZED_IN_DTD", null);
                }
            } else if (this.N > 0 && this.f32369h.z(93)) {
                if (!this.f32369h.z(93) || !this.f32369h.z(62)) {
                    A("IncludeSectUnterminated", null);
                }
                ic.f fVar = this.f32202z;
                if (fVar != null) {
                    fVar.C(null);
                }
                this.N--;
                this.L--;
            } else {
                if (k0() && this.f32369h.k() == 93) {
                    return false;
                }
                if (!this.f32369h.B()) {
                    A("MSG_MARKUP_NOT_RECOGNIZED_IN_DTD", null);
                    do {
                        this.f32369h.n();
                        n0(false, true);
                        k10 = this.f32369h.k();
                        if (k10 == 60 || k10 == 93) {
                            break;
                        }
                    } while (!u.l(k10));
                }
            }
            n0(false, true);
            if (!z10) {
                break;
            }
        }
        return this.B != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0042, code lost:
    
        if (r4.f32369h.i() != false) goto L13;
     */
    @Override // ob.q, ob.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(String str, ic.i iVar, String str2, ic.a aVar) {
        ic.f fVar;
        super.e(str, iVar, str2, aVar);
        boolean equals = str.equals("[dtd]");
        if (!equals) {
            if (str.charAt(0) == '%') {
                W(this.L, this.f32373l);
            }
            fVar = this.f32202z;
            if (fVar == null && !equals && this.f32373l) {
                fVar.w(str, iVar, str2, aVar);
                return;
            }
            return;
        }
        ic.f fVar2 = this.f32202z;
        if (fVar2 != null && !this.F) {
            fVar2.v(this.f32369h, null);
        }
        ic.f fVar3 = this.f32202z;
        if (fVar3 != null) {
            fVar3.m(iVar, null);
        }
        this.f32368g.Y();
        this.M++;
        fVar = this.f32202z;
        if (fVar == null) {
        }
    }

    protected final void e0() {
        this.f32373l = false;
        if (!n0(true, !k0())) {
            A("MSG_SPACE_REQUIRED_BEFORE_ELEMENT_TYPE_IN_ELEMENTDECL", null);
        }
        String s10 = this.f32369h.s();
        if (s10 == null) {
            A("MSG_ELEMENT_TYPE_REQUIRED_IN_ELEMENTDECL", null);
        }
        if (!n0(true, !k0())) {
            A("MSG_SPACE_REQUIRED_BEFORE_CONTENTSPEC_IN_ELEMENTDECL", new Object[]{s10});
        }
        ic.e eVar = this.A;
        if (eVar != null) {
            eVar.x(s10, null);
        }
        this.f32373l = true;
        String str = "EMPTY";
        if (this.f32369h.C("EMPTY")) {
            ic.e eVar2 = this.A;
            if (eVar2 != null) {
                eVar2.t(null);
            }
        } else {
            str = "ANY";
            if (this.f32369h.C("ANY")) {
                ic.e eVar3 = this.A;
                if (eVar3 != null) {
                    eVar3.U(null);
                }
            } else {
                if (!this.f32369h.z(40)) {
                    A("MSG_OPEN_PAREN_OR_ELEMENT_TYPE_REQUIRED_IN_CHILDREN", new Object[]{s10});
                }
                ic.e eVar4 = this.A;
                if (eVar4 != null) {
                    eVar4.i(null);
                }
                this.Q.a();
                this.Q.f(PolyshapeWriter.KEY_ARG_START);
                this.L++;
                n0(false, !k0());
                if (this.f32369h.C("#PCDATA")) {
                    h0(s10);
                } else {
                    a0(s10);
                }
                str = this.Q.toString();
            }
        }
        ic.e eVar5 = this.A;
        if (eVar5 != null) {
            eVar5.K(null);
        }
        this.f32373l = false;
        n0(false, !k0());
        if (!this.f32369h.z(62)) {
            A("ElementDeclUnterminated", new Object[]{s10});
        }
        this.f32373l = true;
        this.L--;
        ic.f fVar = this.f32202z;
        if (fVar != null) {
            fVar.q(s10, str, null);
        }
    }

    protected final int g0(ic.j jVar, ic.j jVar2) {
        ic.j jVar3;
        int n10 = this.f32369h.n();
        if (n10 != 39 && n10 != 34) {
            A("OpenQuoteMissingInDecl", null);
        }
        int i10 = this.f32370i;
        ic.j jVar4 = this.P;
        int i11 = 0;
        if (this.f32369h.q(n10, jVar4) != n10) {
            this.Q.a();
            this.R.a();
            int i12 = 0;
            do {
                this.Q.g(this.P);
                this.R.g(this.P);
                if (this.f32369h.z(38)) {
                    if (this.f32369h.z(35)) {
                        this.R.h("&#");
                        D(this.Q, this.R);
                    } else {
                        this.Q.f('&');
                        this.R.f('&');
                        String s10 = this.f32369h.s();
                        if (s10 == null) {
                            A("NameRequiredInReference", null);
                        } else {
                            this.Q.h(s10);
                            this.R.h(s10);
                        }
                        if (this.f32369h.z(59)) {
                            this.Q.f(';');
                            this.R.f(';');
                        } else {
                            A("SemicolonRequiredInReference", new Object[]{s10});
                        }
                    }
                } else if (this.f32369h.z(37)) {
                    do {
                        this.R.f('%');
                        String s11 = this.f32369h.s();
                        if (s11 == null) {
                            A("NameRequiredInPEReference", null);
                        } else if (this.f32369h.z(59)) {
                            if (k0()) {
                                A("PEReferenceWithinMarkup", new Object[]{s11});
                            }
                            this.R.h(s11);
                            this.R.f(';');
                        } else {
                            A("SemicolonRequiredInPEReference", new Object[]{s11});
                        }
                        i12 += this.f32368g.D(o0(s11, true)) + 1;
                        this.f32369h.B();
                    } while (this.f32369h.z(37));
                } else {
                    int k10 = this.f32369h.k();
                    if (u.c(k10)) {
                        O(this.R);
                    } else {
                        if (s(k10)) {
                            A("InvalidCharInLiteral", new Object[]{Integer.toHexString(k10)});
                        } else if (k10 != n10 || i10 != this.f32370i) {
                            char c10 = (char) k10;
                            this.Q.f(c10);
                            this.R.f(c10);
                        }
                        this.f32369h.n();
                    }
                }
            } while (this.f32369h.q(n10, this.P) != n10);
            this.Q.g(this.P);
            this.R.g(this.P);
            x xVar = this.Q;
            jVar3 = this.R;
            i11 = i12;
            jVar4 = xVar;
        } else {
            jVar3 = jVar4;
        }
        jVar.d(jVar4);
        jVar2.d(jVar3);
        if (!this.f32369h.z(n10)) {
            A("CloseQuoteMissingInDecl", null);
        }
        return i11;
    }

    @Override // kc.e
    public void h(kc.k kVar) {
        if (kVar != null) {
            this.f32368g.Q(this);
            this.f32368g.U(kVar);
            return;
        }
        ic.f fVar = this.f32202z;
        if (fVar != null) {
            fVar.v(null, null);
            this.f32202z.z(null);
        }
    }

    protected final boolean j0() {
        boolean z10 = false;
        if (this.f32369h.C("<?xml")) {
            this.L++;
            if (v(this.f32369h.k())) {
                this.Q.a();
                this.Q.h("xml");
                if (this.f32363b) {
                    while (u(this.f32369h.k())) {
                        this.Q.f((char) this.f32369h.n());
                    }
                } else {
                    while (v(this.f32369h.k())) {
                        this.Q.f((char) this.f32369h.n());
                    }
                }
                hc.q qVar = this.f32366e;
                x xVar = this.Q;
                I(qVar.b(xVar.f29472a, xVar.f29473b, xVar.f29474c), this.P);
            } else {
                P(true, this.O);
                this.L--;
                String[] strArr = this.O;
                String str = strArr[0];
                String str2 = strArr[1];
                this.f32369h.y(str);
                if (!this.f32369h.f32326b.l()) {
                    this.f32369h.x(str2);
                }
                ic.f fVar = this.f32202z;
                if (fVar != null) {
                    fVar.e(str, str2, null);
                }
                z10 = true;
            }
        }
        this.f32368g.f32261x.f32320r = true;
        return z10;
    }

    protected final boolean k0() {
        return this.M == 0;
    }

    @Override // kc.e
    public boolean l(boolean z10) {
        this.f32368g.Q(this);
        if (this.B == 1) {
            this.D = true;
            boolean j02 = j0();
            if (this.B == 0) {
                return false;
            }
            l0(2);
            if (j02 && !z10) {
                return true;
            }
        }
        while (d0(z10)) {
            if (!z10) {
                return true;
            }
        }
        return false;
    }

    protected final void l0(int i10) {
        this.B = i10;
    }

    @Override // kc.a
    public Boolean n(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = X;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return Y[i10];
            }
            i10++;
        }
    }

    protected String o0(String str, boolean z10) {
        int i10 = this.K;
        String str2 = "%" + str;
        if (!this.E) {
            this.E = true;
            this.f32368g.L();
        }
        if (this.f32362a && !this.f32368g.H(str2)) {
            this.f32367f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "EntityNotDeclared", new Object[]{str}, (short) 1);
        }
        this.f32368g.X(this.f32366e.a(str2), z10);
        if (i10 != this.K && this.f32369h.i()) {
            j0();
        }
        return str2;
    }

    @Override // kc.e
    public boolean p(boolean z10, boolean z11, boolean z12) {
        this.f32369h = this.f32368g.C();
        this.f32368g.Q(this);
        this.C = z11;
        if (this.B == 1) {
            ic.f fVar = this.f32202z;
            if (fVar != null) {
                fVar.v(this.f32369h, null);
                this.F = true;
            }
            l0(2);
        }
        while (d0(z10)) {
            if (!z10) {
                return true;
            }
        }
        ic.f fVar2 = this.f32202z;
        if (fVar2 != null && !z12) {
            fVar2.z(null);
        }
        l0(1);
        return false;
    }

    @Override // ob.q, kc.a
    public void r(kc.b bVar) {
        super.r(bVar);
        k();
    }

    public g(hc.q qVar, n nVar, l lVar) {
        this.G = new int[5];
        this.I = new int[5];
        this.J = new boolean[5];
        this.O = new String[3];
        this.P = new ic.j();
        this.Q = new x();
        this.R = new x();
        this.S = new ic.j();
        this.T = new ic.j();
        this.U = new String[5];
        this.W = new x(128);
        this.f32366e = qVar;
        this.f32367f = nVar;
        this.f32368g = lVar;
        lVar.b("http://apache.org/xml/properties/internal/symbol-table", qVar);
    }
}
