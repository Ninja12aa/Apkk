package ob;

import com.fasterxml.jackson.core.JsonFactory;
import hc.t;
import hc.u;
import hc.x;
import hc.y;
import java.io.CharConversionException;
import java.io.EOFException;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public abstract class h extends q implements kc.g, k {
    private static final String[] Z = {"http://xml.org/sax/features/namespaces", "http://xml.org/sax/features/validation", "http://apache.org/xml/features/scanner/notify-builtin-refs", "http://apache.org/xml/features/scanner/notify-char-refs"};

    /* renamed from: a0, reason: collision with root package name */
    private static final Boolean[] f32203a0;

    /* renamed from: b0, reason: collision with root package name */
    private static final String[] f32204b0;

    /* renamed from: c0, reason: collision with root package name */
    private static final Object[] f32205c0;
    protected int B;
    protected int C;
    protected boolean E;
    protected boolean F;
    protected boolean G;
    protected ob.b H;
    protected ic.c I;
    protected a L;
    private boolean X;

    /* renamed from: z, reason: collision with root package name */
    protected ic.g f32206z;
    protected int[] A = new int[4];
    protected boolean D = false;
    protected final b J = new b();
    protected boolean K = false;
    protected final a M = S();
    protected final ic.c N = new ic.c();
    protected final ic.c O = new ic.c();
    protected final t P = new t();
    protected final ic.j Q = new ic.j();
    protected final ic.j R = new ic.j();
    private final String[] S = new String[3];
    private final x T = new x();
    private final x U = new x();
    private final ic.c V = new ic.c();
    private final char[] W = new char[1];
    private ic.a Y = null;

    protected interface a {
        boolean a(boolean z10);
    }

    protected static class b {

        /* renamed from: a, reason: collision with root package name */
        protected ic.c[] f32207a = new ic.c[10];

        /* renamed from: b, reason: collision with root package name */
        protected int f32208b;

        public b() {
            int i10 = 0;
            while (true) {
                ic.c[] cVarArr = this.f32207a;
                if (i10 >= cVarArr.length) {
                    return;
                }
                cVarArr[i10] = new ic.c();
                i10++;
            }
        }

        public void a() {
            this.f32208b = 0;
        }

        public void b(ic.c cVar) {
            ic.c[] cVarArr = this.f32207a;
            int i10 = this.f32208b - 1;
            this.f32208b = i10;
            cVar.b(cVarArr[i10]);
        }

        public ic.c c(ic.c cVar) {
            int i10 = this.f32208b;
            ic.c[] cVarArr = this.f32207a;
            if (i10 == cVarArr.length) {
                ic.c[] cVarArr2 = new ic.c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, 0, i10);
                this.f32207a = cVarArr2;
                int i11 = this.f32208b;
                while (true) {
                    ic.c[] cVarArr3 = this.f32207a;
                    if (i11 >= cVarArr3.length) {
                        break;
                    }
                    cVarArr3[i11] = new ic.c();
                    i11++;
                }
            }
            this.f32207a[this.f32208b].b(cVar);
            ic.c[] cVarArr4 = this.f32207a;
            int i12 = this.f32208b;
            this.f32208b = i12 + 1;
            return cVarArr4[i12];
        }
    }

    protected class c implements a {
        protected c() {
        }

        @Override // ob.h.a
        public boolean a(boolean z10) {
            CharConversionException charConversionException;
            String str;
            String str2;
            Object[] objArr;
            n nVar;
            h hVar;
            h hVar2;
            h hVar3;
            ic.g gVar;
            while (true) {
                boolean z11 = false;
                try {
                    h hVar4 = h.this;
                    int i10 = hVar4.C;
                    int i11 = 2;
                    if (i10 != 1) {
                        if (i10 == 2) {
                            hVar4.Y();
                            hVar = h.this;
                        } else if (i10 == 3) {
                            hVar4.H();
                            hVar = h.this;
                        } else if (i10 == 4) {
                            hVar4.A("DoctypeIllegalInContent", null);
                            hVar = h.this;
                        } else if (i10 != 6) {
                            i11 = 8;
                            if (i10 != 7) {
                                if (i10 == 8) {
                                    hVar4.B++;
                                    hVar4.h0(7);
                                    if (h.this.f32369h.z(35)) {
                                        h.this.X();
                                    } else {
                                        h.this.b0();
                                    }
                                } else if (i10 == 15) {
                                    hVar4.W(z10);
                                    hVar = h.this;
                                } else if (i10 == 16) {
                                    if (hVar4.f32369h.C("<?xml")) {
                                        h hVar5 = h.this;
                                        hVar5.B++;
                                        if (hVar5.v(hVar5.f32369h.k())) {
                                            h.this.T.a();
                                            h.this.T.h("xml");
                                            if (!h.this.f32363b) {
                                                while (true) {
                                                    h hVar6 = h.this;
                                                    if (!hVar6.v(hVar6.f32369h.k())) {
                                                        break;
                                                    }
                                                    h.this.T.f((char) h.this.f32369h.n());
                                                }
                                            } else {
                                                while (true) {
                                                    h hVar7 = h.this;
                                                    if (!hVar7.u(hVar7.f32369h.k())) {
                                                        break;
                                                    }
                                                    h.this.T.f((char) h.this.f32369h.n());
                                                }
                                            }
                                            h hVar8 = h.this;
                                            String b10 = hVar8.f32366e.b(hVar8.T.f29472a, h.this.T.f29473b, h.this.T.f29474c);
                                            h hVar9 = h.this;
                                            hVar9.I(b10, hVar9.Q);
                                        } else {
                                            h.this.f0(true);
                                        }
                                    }
                                    hVar = h.this;
                                    hVar.f32368g.f32261x.f32320r = true;
                                }
                            } else if (hVar4.f32369h.z(60)) {
                                h.this.h0(1);
                                z11 = true;
                            } else if (h.this.f32369h.z(38)) {
                                hVar2 = h.this;
                                hVar2.h0(i11);
                                z11 = true;
                            } else {
                                while (true) {
                                    int Z = h.this.Z();
                                    if (Z == 60) {
                                        h.this.f32369h.n();
                                        h.this.h0(1);
                                        break;
                                    }
                                    if (Z == 38) {
                                        h.this.f32369h.n();
                                        h.this.h0(8);
                                        break;
                                    }
                                    if (Z != -1 && h.this.s(Z)) {
                                        if (u.c(Z)) {
                                            h.this.T.a();
                                            h hVar10 = h.this;
                                            if (hVar10.O(hVar10.T) && (gVar = (hVar3 = h.this).f32206z) != null) {
                                                gVar.Q(hVar3.T, null);
                                            }
                                        } else {
                                            h.this.A("InvalidCharInContent", new Object[]{Integer.toString(Z, 16)});
                                            h.this.f32369h.n();
                                        }
                                    }
                                    if (!z10) {
                                        break;
                                    }
                                }
                            }
                        } else {
                            if (e()) {
                                return true;
                            }
                            hVar = h.this;
                        }
                        hVar.h0(7);
                    } else {
                        hVar4.B++;
                        if (!hVar4.f32369h.z(47)) {
                            h hVar11 = h.this;
                            if (hVar11.w(hVar11.f32369h.k())) {
                                h.this.c0();
                                hVar = h.this;
                            } else {
                                if (h.this.f32369h.z(33)) {
                                    if (h.this.f32369h.z(45)) {
                                        if (!h.this.f32369h.z(45)) {
                                            h.this.A("InvalidCommentStart", null);
                                        }
                                        hVar2 = h.this;
                                        hVar2.h0(i11);
                                    } else if (h.this.f32369h.C("[CDATA[")) {
                                        h.this.h0(15);
                                    } else if (!d()) {
                                        h.this.A("MarkupNotRecognizedInContent", null);
                                    }
                                } else if (h.this.f32369h.z(63)) {
                                    h.this.h0(3);
                                } else {
                                    h hVar12 = h.this;
                                    if (hVar12.x(hVar12.f32369h.k())) {
                                        h.this.c0();
                                        hVar = h.this;
                                    } else {
                                        h.this.A("MarkupNotRecognizedInContent", null);
                                        hVar = h.this;
                                    }
                                }
                                z11 = true;
                            }
                        } else {
                            if (h.this.a0() == 0 && b()) {
                                return true;
                            }
                            hVar = h.this;
                        }
                        hVar.h0(7);
                    }
                    if (!z10 && !z11) {
                        return true;
                    }
                } catch (EOFException e10) {
                    c(e10);
                    return false;
                } catch (sb.c e11) {
                    sb.c cVar = e11;
                    n nVar2 = h.this.f32367f;
                    str = cVar.b();
                    str2 = cVar.c();
                    objArr = cVar.a();
                    nVar = nVar2;
                    charConversionException = cVar;
                    nVar.k(str, str2, objArr, (short) 2, charConversionException);
                    return false;
                } catch (CharConversionException e12) {
                    charConversionException = e12;
                    str = "http://www.w3.org/TR/1998/REC-xml-19980210";
                    str2 = "CharConversionFailure";
                    objArr = null;
                    nVar = h.this.f32367f;
                    nVar.k(str, str2, objArr, (short) 2, charConversionException);
                    return false;
                }
            }
        }

        protected abstract boolean b();

        protected abstract void c(EOFException eOFException);

        protected abstract boolean d();

        protected abstract boolean e();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f32203a0 = new Boolean[]{null, null, bool, bool};
        f32204b0 = new String[]{"http://apache.org/xml/properties/internal/symbol-table", "http://apache.org/xml/properties/internal/error-reporter", "http://apache.org/xml/properties/internal/entity-manager", "http://apache.org/xml/properties/internal/entity-resolver"};
        f32205c0 = new Object[]{null, null, null, null};
    }

    private void U(char c10, String str) {
        ic.g gVar = this.f32206z;
        if (gVar != null) {
            if (this.K) {
                gVar.A(str, null, null, null);
            }
            char[] cArr = this.W;
            cArr[0] = c10;
            this.Q.e(cArr, 0, 1);
            this.f32206z.Q(this.Q, null);
            if (this.K) {
                this.f32206z.p(str, null);
            }
        }
    }

    @Override // kc.a
    public Object F(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = f32204b0;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return f32205c0[i10];
            }
            i10++;
        }
    }

    @Override // ob.q
    protected void I(String str, ic.j jVar) {
        super.I(str, jVar);
        this.B--;
        ic.g gVar = this.f32206z;
        if (gVar != null) {
            gVar.a(str, jVar, null);
        }
    }

    @Override // kc.a
    public String[] M() {
        return (String[]) f32204b0.clone();
    }

    @Override // kc.a
    public String[] N() {
        return (String[]) Z.clone();
    }

    protected abstract a S();

    protected String T(int i10) {
        if (i10 == 1) {
            return "SCANNER_STATE_START_OF_MARKUP";
        }
        if (i10 == 2) {
            return "SCANNER_STATE_COMMENT";
        }
        if (i10 == 3) {
            return "SCANNER_STATE_PI";
        }
        if (i10 == 4) {
            return "SCANNER_STATE_DOCTYPE";
        }
        if (i10 == 6) {
            return "SCANNER_STATE_ROOT_ELEMENT";
        }
        if (i10 == 7) {
            return "SCANNER_STATE_CONTENT";
        }
        if (i10 == 8) {
            return "SCANNER_STATE_REFERENCE";
        }
        switch (i10) {
            case 13:
                return "SCANNER_STATE_END_OF_INPUT";
            case 14:
                return "SCANNER_STATE_TERMINATED";
            case 15:
                return "SCANNER_STATE_CDATA";
            case 16:
                return "SCANNER_STATE_TEXT_DECL";
            default:
                return "??? (" + i10 + PolyshapeWriter.KEY_ARG_END;
        }
    }

    protected void V(ic.d dVar) {
        if (this.f32363b) {
            this.f32369h.u(this.O);
        } else {
            String s10 = this.f32369h.s();
            this.O.c(null, s10, s10, null);
        }
        this.f32369h.B();
        if (!this.f32369h.z(61)) {
            A("EqRequiredInAttribute", new Object[]{this.I.f29470c, this.O.f29470c});
        }
        this.f32369h.B();
        int length = dVar.getLength();
        int o10 = dVar.o(this.O, y.f28840e, null);
        if (length == dVar.getLength()) {
            A("AttributeNotUnique", new Object[]{this.I.f29470c, this.O.f29470c});
        }
        boolean C = C(this.Q, this.R, this.O.f29470c, this.G, this.I.f29470c);
        dVar.h(o10, this.Q.toString());
        if (!C) {
            dVar.q(o10, this.R.toString());
        }
        dVar.g(o10, true);
    }

    protected boolean W(boolean z10) {
        ic.g gVar;
        ic.g gVar2;
        x xVar;
        ic.g gVar3 = this.f32206z;
        if (gVar3 != null) {
            gVar3.d(null);
        }
        while (true) {
            this.T.a();
            int i10 = 0;
            if (this.f32369h.p("]]", this.T)) {
                ic.g gVar4 = this.f32206z;
                if (gVar4 != null) {
                    gVar4.Q(this.T, null);
                }
                int k10 = this.f32369h.k();
                if (k10 != -1 && s(k10)) {
                    if (u.c(k10)) {
                        this.T.a();
                        O(this.T);
                        gVar = this.f32206z;
                        if (gVar != null) {
                            gVar.Q(this.T, null);
                        }
                    } else {
                        A("InvalidCharInCDSect", new Object[]{Integer.toString(k10, 16)});
                        this.f32369h.n();
                    }
                }
            } else {
                ic.g gVar5 = this.f32206z;
                if (gVar5 != null) {
                    x xVar2 = this.T;
                    if (xVar2.f29474c > 0) {
                        gVar5.Q(xVar2, null);
                    }
                }
                int i11 = 0;
                while (this.f32369h.z(93)) {
                    i11++;
                }
                if (this.f32206z != null && i11 > 0) {
                    this.T.a();
                    if (i11 > 2048) {
                        int i12 = i11 / 2048;
                        int i13 = i11 % 2048;
                        for (int i14 = 0; i14 < 2048; i14++) {
                            this.T.f(']');
                        }
                        while (i10 < i12) {
                            this.f32206z.Q(this.T, null);
                            i10++;
                        }
                        if (i13 != 0) {
                            xVar = this.T;
                            xVar.f29474c = i13;
                            gVar2 = this.f32206z;
                        }
                    } else {
                        while (i10 < i11) {
                            this.T.f(']');
                            i10++;
                        }
                        gVar2 = this.f32206z;
                        xVar = this.T;
                    }
                    gVar2.Q(xVar, null);
                }
                if (this.f32369h.z(62)) {
                    break;
                }
                if (this.f32206z != null) {
                    this.T.a();
                    this.T.h("]]");
                    gVar = this.f32206z;
                    gVar.Q(this.T, null);
                }
            }
        }
        this.B--;
        ic.g gVar6 = this.f32206z;
        if (gVar6 != null) {
            gVar6.c(null);
        }
        return true;
    }

    protected void X() {
        ic.g gVar;
        ic.a aVar;
        this.U.a();
        int D = D(this.U, null);
        this.B--;
        if (D == -1 || (gVar = this.f32206z) == null) {
            return;
        }
        if (this.f32364c) {
            gVar.A(this.f32371j, null, null, null);
        }
        if (!this.f32362a || D > 32) {
            aVar = null;
        } else {
            ic.a aVar2 = this.Y;
            if (aVar2 != null) {
                aVar2.i();
            } else {
                this.Y = new hc.a();
            }
            aVar = this.Y;
            aVar.j("CHAR_REF_PROBABLE_WS", Boolean.TRUE);
        }
        this.f32206z.Q(this.U, aVar);
        if (this.f32364c) {
            this.f32206z.p(this.f32371j, null);
        }
    }

    protected void Y() {
        E(this.T);
        this.B--;
        ic.g gVar = this.f32206z;
        if (gVar != null) {
            gVar.g(this.T, null);
        }
    }

    protected int Z() {
        ic.j jVar = this.Q;
        int o10 = this.f32369h.o(jVar);
        if (o10 == 13) {
            this.f32369h.n();
            this.T.a();
            this.T.g(this.Q);
            this.T.f((char) o10);
            jVar = this.T;
            o10 = -1;
        }
        ic.g gVar = this.f32206z;
        if (gVar != null && jVar.f29474c > 0) {
            gVar.Q(jVar, null);
        }
        if (o10 != 93 || this.Q.f29474c != 0) {
            return o10;
        }
        this.T.a();
        this.T.f((char) this.f32369h.n());
        this.D = true;
        if (this.f32369h.z(93)) {
            do {
                this.T.f(']');
            } while (this.f32369h.z(93));
            if (this.f32369h.z(62)) {
                A("CDEndInContent", null);
            }
        }
        ic.g gVar2 = this.f32206z;
        if (gVar2 != null) {
            x xVar = this.T;
            if (xVar.f29474c != 0) {
                gVar2.Q(xVar, null);
            }
        }
        this.D = false;
        return -1;
    }

    @Override // ob.q, ob.k
    public void a(String str, ic.a aVar) {
        ic.g gVar;
        if (this.D) {
            x xVar = this.T;
            if (xVar.f29474c != 0 && (gVar = this.f32206z) != null) {
                gVar.Q(xVar, null);
                this.T.f29474c = 0;
            }
        }
        super.a(str, aVar);
        if (this.B != this.A[this.f32370i]) {
            A("MarkupEntityMismatch", null);
        }
        if (this.f32206z == null || this.f32372k || str.equals("[xml]")) {
            return;
        }
        this.f32206z.p(str, aVar);
    }

    protected int a0() {
        this.J.b(this.N);
        if (!this.f32369h.C(this.N.f29470c)) {
            A("ETagRequired", new Object[]{this.N.f29470c});
        }
        this.f32369h.B();
        if (!this.f32369h.z(62)) {
            A("ETagUnterminated", new Object[]{this.N.f29470c});
        }
        int i10 = this.B - 2;
        this.B = i10;
        if (i10 < this.A[this.f32370i - 1]) {
            A("ElementEntityMismatch", new Object[]{this.I.f29470c});
        }
        ic.g gVar = this.f32206z;
        if (gVar != null) {
            gVar.y(this.N, null);
        }
        return this.B;
    }

    @Override // ob.q, kc.a
    public void b(String str, Object obj) {
        super.b(str, obj);
        if (str.startsWith("http://apache.org/xml/properties/")) {
            int length = str.length() - 33;
            if (length == 23 && str.endsWith("internal/entity-manager")) {
                this.f32368g = (l) obj;
            } else if (length == 24 && str.endsWith("internal/entity-resolver")) {
                this.H = obj instanceof ob.b ? (ob.b) obj : null;
            }
        }
    }

    protected void b0() {
        char c10;
        String s10 = this.f32369h.s();
        if (s10 == null) {
            A("NameRequiredInReference", null);
            return;
        }
        if (!this.f32369h.z(59)) {
            A("SemicolonRequiredInReference", new Object[]{s10});
        }
        this.B--;
        String str = q.f32357u;
        if (s10 == str) {
            c10 = '&';
        } else {
            str = q.f32358v;
            if (s10 == str) {
                c10 = '<';
            } else {
                str = q.f32359w;
                if (s10 == str) {
                    c10 = '>';
                } else {
                    str = q.f32360x;
                    if (s10 == str) {
                        c10 = JsonFactory.DEFAULT_QUOTE_CHAR;
                    } else {
                        str = q.f32361y;
                        if (s10 != str) {
                            if (this.f32368g.K(s10)) {
                                A("ReferenceToUnparsedEntity", new Object[]{s10});
                                return;
                            }
                            if (!this.f32368g.H(s10)) {
                                if (!this.G) {
                                    A("EntityNotDeclared", new Object[]{s10});
                                } else if (this.f32362a) {
                                    this.f32367f.j("http://www.w3.org/TR/1998/REC-xml-19980210", "EntityNotDeclared", new Object[]{s10}, (short) 1);
                                }
                            }
                            this.f32368g.X(s10, false);
                            return;
                        }
                        c10 = '\'';
                    }
                }
            }
        }
        U(c10, str);
    }

    protected boolean c0() {
        boolean z10;
        if (this.f32363b) {
            this.f32369h.u(this.N);
        } else {
            String s10 = this.f32369h.s();
            this.N.c(null, s10, s10, null);
        }
        ic.c cVar = this.N;
        String str = cVar.f29470c;
        this.I = this.J.c(cVar);
        this.P.f();
        while (true) {
            boolean B = this.f32369h.B();
            int k10 = this.f32369h.k();
            if (k10 == 62) {
                this.f32369h.n();
                z10 = false;
                break;
            }
            if (k10 == 47) {
                this.f32369h.n();
                if (!this.f32369h.z(62)) {
                    A("ElementUnterminated", new Object[]{str});
                }
                z10 = true;
            } else {
                if ((!w(k10) || !B) && (!x(k10) || !B)) {
                    A("ElementUnterminated", new Object[]{str});
                }
                V(this.P);
            }
        }
        ic.g gVar = this.f32206z;
        if (gVar != null) {
            if (z10) {
                int i10 = this.B - 1;
                this.B = i10;
                if (i10 < this.A[this.f32370i - 1]) {
                    A("ElementEntityMismatch", new Object[]{this.I.f29470c});
                }
                this.f32206z.Y(this.N, this.P, null);
                this.J.b(this.N);
            } else {
                gVar.I(this.N, this.P, null);
            }
        }
        return z10;
    }

    protected boolean d0() {
        boolean z10;
        ic.c cVar = this.N;
        String str = cVar.f29470c;
        this.I = this.J.c(cVar);
        this.P.f();
        while (true) {
            int k10 = this.f32369h.k();
            if (k10 == 62) {
                this.f32369h.n();
                z10 = false;
                break;
            }
            if (k10 == 47) {
                this.f32369h.n();
                if (!this.f32369h.z(62)) {
                    A("ElementUnterminated", new Object[]{str});
                }
                z10 = true;
            } else {
                if ((!w(k10) || !this.X) && (!x(k10) || !this.X)) {
                    A("ElementUnterminated", new Object[]{str});
                }
                V(this.P);
                this.X = this.f32369h.B();
            }
        }
        ic.g gVar = this.f32206z;
        if (gVar != null) {
            if (z10) {
                int i10 = this.B - 1;
                this.B = i10;
                if (i10 < this.A[this.f32370i - 1]) {
                    A("ElementEntityMismatch", new Object[]{this.I.f29470c});
                }
                this.f32206z.Y(this.N, this.P, null);
                this.J.b(this.N);
            } else {
                gVar.I(this.N, this.P, null);
            }
        }
        return z10;
    }

    @Override // ob.q, ob.k
    public void e(String str, ic.i iVar, String str2, ic.a aVar) {
        int i10 = this.f32370i;
        int[] iArr = this.A;
        if (i10 == iArr.length) {
            int[] iArr2 = new int[iArr.length * 2];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.A = iArr2;
        }
        this.A[this.f32370i] = this.B;
        super.e(str, iVar, str2, aVar);
        if (this.F && this.f32368g.I(str)) {
            A("MSG_REFERENCE_TO_EXTERNALLY_DECLARED_ENTITY_WHEN_STANDALONE", new Object[]{str});
        }
        if (this.f32206z == null || this.f32372k || str.equals("[xml]")) {
            return;
        }
        this.f32206z.A(str, iVar, str2, aVar);
    }

    protected void e0() {
        if (this.f32363b) {
            this.f32369h.u(this.N);
        } else {
            String s10 = this.f32369h.s();
            this.N.c(null, s10, s10, null);
        }
        this.X = this.f32369h.B();
    }

    @Override // ob.q, kc.a
    public void f(String str, boolean z10) {
        super.f(str, z10);
        if (str.startsWith("http://apache.org/xml/features/") && str.length() - 31 == 27 && str.endsWith("scanner/notify-builtin-refs")) {
            this.K = z10;
        }
    }

    protected void f0(boolean z10) {
        super.P(z10, this.S);
        this.B--;
        String[] strArr = this.S;
        String str = strArr[0];
        String str2 = strArr[1];
        String str3 = strArr[2];
        boolean z11 = str3 != null && str3.equals("yes");
        this.F = z11;
        this.f32368g.S(z11);
        this.f32369h.y(str);
        ic.g gVar = this.f32206z;
        if (gVar != null) {
            if (z10) {
                gVar.e(str, str2, null);
            } else {
                gVar.O(str, str2, str3, null);
            }
        }
        if (str2 == null || this.f32369h.f32326b.l()) {
            return;
        }
        this.f32369h.x(str2);
    }

    protected final void g0(a aVar) {
        this.L = aVar;
    }

    protected final void h0(int i10) {
        this.C = i10;
    }

    @Override // kc.h
    public void i(ic.g gVar) {
        this.f32206z = gVar;
    }

    @Override // kc.g
    public boolean m(boolean z10) {
        this.f32369h = this.f32368g.C();
        this.f32368g.Q(this);
        while (this.L.a(z10)) {
            if (!z10) {
                return true;
            }
        }
        return false;
    }

    @Override // kc.a
    public Boolean n(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = Z;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return f32203a0[i10];
            }
            i10++;
        }
    }

    @Override // ob.q, kc.a
    public void r(kc.b bVar) {
        super.r(bVar);
        this.P.O(this.f32363b);
        this.B = 0;
        this.I = null;
        this.J.a();
        this.E = false;
        this.F = false;
        this.G = false;
        this.D = false;
        h0(7);
        g0(this.M);
        if (this.f32365d) {
            try {
                this.K = bVar.e("http://apache.org/xml/features/scanner/notify-builtin-refs");
            } catch (kc.c unused) {
                this.K = false;
            }
            try {
                Object a10 = bVar.a("http://apache.org/xml/properties/internal/entity-resolver");
                this.H = a10 instanceof ob.b ? (ob.b) a10 : null;
            } catch (kc.c unused2) {
                this.H = null;
            }
        }
    }
}
