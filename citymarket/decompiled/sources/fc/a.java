package fc;

import com.fasterxml.jackson.core.JsonFactory;
import he.n;
import he.o;
import he.q;
import he.r;
import java.util.Stack;
import lc.u;
import mb.e0;
import mb.f0;
import mb.g0;
import mb.h0;
import mb.i0;
import mb.j0;
import mb.k0;
import mb.n0;
import mb.p0;
import mb.r0;
import mb.s;
import mb.t0;
import mb.u0;
import mb.y0;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public abstract class a extends c {
    private static final String[] O = {"http://xml.org/sax/features/namespaces", "http://apache.org/xml/features/dom/create-entity-ref-nodes", "http://apache.org/xml/features/include-comments", "http://apache.org/xml/features/create-cdata-nodes", "http://apache.org/xml/features/dom/include-ignorable-whitespace", "http://apache.org/xml/features/dom/defer-node-expansion"};
    private static final String[] P = {"http://apache.org/xml/properties/dom/document-class-name", "http://apache.org/xml/properties/dom/current-element-node"};
    protected int A;
    protected int B;
    protected int C;
    protected boolean D;
    protected n E;
    protected boolean F;
    protected boolean G;
    protected boolean H;
    protected final Stack I;
    protected int J;
    protected Stack K;
    protected boolean L;
    private final ic.c M;
    private ic.h N;

    /* renamed from: g, reason: collision with root package name */
    protected boolean f27883g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f27884h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f27885i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f27886j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f27887k;

    /* renamed from: l, reason: collision with root package name */
    protected he.g f27888l;

    /* renamed from: m, reason: collision with root package name */
    protected mb.i f27889m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f27890n;

    /* renamed from: o, reason: collision with root package name */
    protected String f27891o;

    /* renamed from: p, reason: collision with root package name */
    protected he.i f27892p;

    /* renamed from: q, reason: collision with root package name */
    protected n f27893q;

    /* renamed from: r, reason: collision with root package name */
    protected he.b f27894r;

    /* renamed from: s, reason: collision with root package name */
    protected j0 f27895s;

    /* renamed from: t, reason: collision with root package name */
    protected int f27896t;

    /* renamed from: u, reason: collision with root package name */
    protected final StringBuffer f27897u;

    /* renamed from: v, reason: collision with root package name */
    protected StringBuffer f27898v;

    /* renamed from: w, reason: collision with root package name */
    protected boolean f27899w;

    /* renamed from: x, reason: collision with root package name */
    protected boolean f27900x;

    /* renamed from: y, reason: collision with root package name */
    protected s f27901y;

    /* renamed from: z, reason: collision with root package name */
    protected int f27902z;

    protected a(kc.m mVar) {
        super(mVar);
        this.f27897u = new StringBuffer(50);
        this.G = false;
        this.H = false;
        this.I = new Stack();
        this.J = 0;
        this.K = null;
        this.L = false;
        this.M = new ic.c();
        this.f27982a.k(O);
        this.f27982a.f("http://apache.org/xml/features/dom/create-entity-ref-nodes", true);
        this.f27982a.f("http://apache.org/xml/features/dom/include-ignorable-whitespace", true);
        this.f27982a.f("http://apache.org/xml/features/dom/defer-node-expansion", true);
        this.f27982a.f("http://apache.org/xml/features/include-comments", true);
        this.f27982a.f("http://apache.org/xml/features/create-cdata-nodes", true);
        this.f27982a.g(P);
        this.f27982a.b("http://apache.org/xml/properties/dom/document-class-name", "org.apache.xerces.dom.DocumentImpl");
    }

    @Override // ic.g
    public void A(String str, ic.i iVar, String str2, ic.a aVar) {
        if (this.f27899w) {
            int E2 = this.f27901y.E2(str, iVar.e());
            int i10 = this.A;
            if (i10 != -1) {
                int O2 = this.f27901y.O2(i10, false);
                while (true) {
                    if (O2 != -1) {
                        if (this.f27901y.V2(O2, false) == 6 && this.f27901y.S2(O2, false).equals(str)) {
                            this.f27896t = O2;
                            this.f27901y.t3(O2, str2);
                            break;
                        }
                        O2 = this.f27901y.g3(O2, false);
                    } else {
                        break;
                    }
                }
            }
            this.f27901y.p2(this.B, E2);
            this.B = E2;
            return;
        }
        if (this.H) {
            return;
        }
        h0(true);
        he.l N = this.f27888l.N(str);
        if (this.f27889m != null) {
            k0 k0Var = (k0) N;
            k0Var.m1(iVar.e());
            he.i iVar2 = this.f27892p;
            if (iVar2 != null) {
                j0 j0Var = (j0) iVar2.S().g(str);
                this.f27895s = j0Var;
                if (j0Var != null) {
                    j0Var.m1(str2);
                }
            }
            k0Var.R0(false);
        }
        this.L = true;
        this.f27893q.d0(N);
        this.f27893q = N;
    }

    @Override // fc.c, ic.f
    public void C(ic.a aVar) {
    }

    @Override // ic.g
    public void D(String str, String str2, String str3, ic.a aVar) {
        if (this.f27899w) {
            int A2 = this.f27901y.A2(str, str2, str3);
            this.A = A2;
            this.f27901y.p2(this.B, A2);
        } else {
            mb.i iVar = this.f27889m;
            if (iVar != null) {
                he.i s12 = iVar.s1(str, str2, str3);
                this.f27892p = s12;
                this.f27893q.d0(s12);
            }
        }
    }

    protected he.a F(ic.c cVar) {
        if (!this.f27900x) {
            return this.f27888l.q0(cVar.f29470c);
        }
        mb.i iVar = this.f27889m;
        return iVar != null ? iVar.q1(cVar.f29471d, cVar.f29470c, cVar.f29469b) : this.f27888l.X(cVar.f29471d, cVar.f29470c);
    }

    @Override // ic.f
    public void G(String str, ic.i iVar, ic.a aVar) {
        String str2;
        String a10 = iVar.a();
        String c10 = iVar.c();
        StringBuffer stringBuffer = this.f27898v;
        if (stringBuffer != null && !this.D) {
            stringBuffer.append("<!ENTITY ");
            if (str.startsWith("%")) {
                this.f27898v.append("% ");
                this.f27898v.append(str.substring(1));
            } else {
                this.f27898v.append(str);
            }
            this.f27898v.append(PolyshapeWriter.KEY_SEPERATOR);
            StringBuffer stringBuffer2 = this.f27898v;
            if (a10 != null) {
                stringBuffer2.append("PUBLIC '");
                this.f27898v.append(a10);
                stringBuffer2 = this.f27898v;
                str2 = "' '";
            } else {
                str2 = "SYSTEM '";
            }
            stringBuffer2.append(str2);
            this.f27898v.append(c10);
            this.f27898v.append("'>\n");
        }
        if (str.startsWith("%")) {
            return;
        }
        he.i iVar2 = this.f27892p;
        if (iVar2 != null) {
            he.m S = iVar2.S();
            if (((j0) S.g(str)) == null) {
                j0 j0Var = (j0) this.f27889m.v1(str);
                j0Var.o1(a10);
                j0Var.p1(c10);
                j0Var.l1(iVar.d());
                S.f(j0Var);
            }
        }
        int i10 = this.A;
        if (i10 != -1) {
            int O2 = this.f27901y.O2(i10, false);
            while (O2 != -1) {
                if (this.f27901y.V2(O2, false) == 6 && this.f27901y.S2(O2, false).equals(str)) {
                    return;
                } else {
                    O2 = this.f27901y.g3(O2, false);
                }
            }
            this.f27901y.p2(this.A, this.f27901y.D2(str, a10, c10, null, iVar.d()));
        }
    }

    @Override // ic.f
    public void H(String str, String str2, String str3, String[] strArr, String str4, ic.j jVar, ic.j jVar2, ic.a aVar) {
        he.a q02;
        StringBuffer stringBuffer = this.f27898v;
        if (stringBuffer != null && !this.D) {
            stringBuffer.append("<!ATTLIST ");
            this.f27898v.append(str);
            this.f27898v.append(PolyshapeWriter.KEY_SEPERATOR);
            this.f27898v.append(str2);
            this.f27898v.append(PolyshapeWriter.KEY_SEPERATOR);
            if (str3.equals("ENUMERATION")) {
                this.f27898v.append(PolyshapeWriter.KEY_ARG_START);
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    if (i10 > 0) {
                        this.f27898v.append('|');
                    }
                    this.f27898v.append(strArr[i10]);
                }
                this.f27898v.append(PolyshapeWriter.KEY_ARG_END);
            } else {
                this.f27898v.append(str3);
            }
            if (str4 != null) {
                this.f27898v.append(PolyshapeWriter.KEY_SEPERATOR);
                this.f27898v.append(str4);
            }
            if (jVar != null) {
                this.f27898v.append(" '");
                for (int i11 = 0; i11 < jVar.f29474c; i11++) {
                    char c10 = jVar.f29472a[jVar.f29473b + i11];
                    if (c10 == '\'') {
                        this.f27898v.append("&apos;");
                    } else {
                        this.f27898v.append(c10);
                    }
                }
                this.f27898v.append('\'');
            }
            this.f27898v.append(">\n");
        }
        s sVar = this.f27901y;
        String str5 = null;
        if (sVar != null) {
            if (jVar != null) {
                int j32 = sVar.j3(str);
                if (j32 == -1) {
                    j32 = this.f27901y.C2(str);
                    this.f27901y.p2(this.A, j32);
                }
                if (this.f27900x) {
                    if (str2.startsWith("xmlns:") || str2.equals("xmlns")) {
                        str5 = ic.b.f29467b;
                    } else if (str2.startsWith("xml:")) {
                        str5 = ic.b.f29466a;
                    }
                }
                int w22 = this.f27901y.w2(str2, str5, jVar.toString(), false);
                if ("ID".equals(str3)) {
                    this.f27901y.s3(w22);
                }
                this.f27901y.p2(j32, w22);
                return;
            }
            return;
        }
        if (this.f27889m == null || jVar == null) {
            return;
        }
        g0 g0Var = (g0) ((f0) this.f27892p).k1().g(str);
        if (g0Var == null) {
            g0Var = this.f27889m.t1(str);
            ((f0) this.f27892p).k1().f(g0Var);
        }
        boolean z10 = this.f27900x;
        if (z10) {
            if (str2.startsWith("xmlns:") || str2.equals("xmlns")) {
                str5 = ic.b.f29467b;
            } else if (str2.startsWith("xml:")) {
                str5 = ic.b.f29466a;
            }
            q02 = this.f27889m.X(str5, str2);
        } else {
            q02 = this.f27889m.q0(str2);
        }
        mb.a aVar2 = (mb.a) q02;
        aVar2.i0(jVar.toString());
        aVar2.i1(false);
        aVar2.h1("ID".equals(str3));
        if (z10) {
            g0Var.e().e(aVar2);
        } else {
            g0Var.e().f(aVar2);
        }
    }

    @Override // fc.c, ic.g
    public void I(ic.c cVar, ic.d dVar, ic.a aVar) {
        boolean z10;
        lc.b bVar;
        String str;
        boolean z11;
        ic.c cVar2;
        String str2;
        if (this.f27899w) {
            int B2 = this.f27901y.B2(this.f27900x ? cVar.f29471d : null, cVar.f29470c);
            Object obj = null;
            for (int length = dVar.getLength() - 1; length >= 0; length--) {
                lc.a aVar2 = (lc.a) dVar.j(length).h("ATTRIBUTE_PSVI");
                if (aVar2 != null && this.f27900x) {
                    aVar2.h();
                    obj = aVar2.f();
                    if (obj != null) {
                        android.support.v4.media.session.b.a(obj);
                        throw null;
                    }
                    z10 = false;
                } else if (Boolean.TRUE.equals(dVar.j(length).h("ATTRIBUTE_DECLARED"))) {
                    obj = dVar.getType(length);
                    z10 = "ID".equals(obj);
                } else {
                    z10 = false;
                }
                this.f27901y.q3(B2, dVar.c(length), dVar.d(length), dVar.e(length), dVar.m(length), z10, obj);
            }
            this.f27901y.p2(this.B, B2);
            this.B = B2;
            return;
        }
        if (this.H) {
            this.J++;
            return;
        }
        he.j M = M(cVar);
        int length2 = dVar.getLength();
        boolean z12 = false;
        for (int i10 = 0; i10 < length2; i10++) {
            dVar.s(i10, this.M);
            he.a F = F(this.M);
            String e10 = dVar.e(i10);
            lc.a aVar3 = (lc.a) dVar.j(i10).h("ATTRIBUTE_PSVI");
            if (this.f27890n && aVar3 != null) {
                ((r0) F).m1(aVar3);
            }
            F.i0(e10);
            boolean m10 = dVar.m(i10);
            if (m10 || (!z12 && ((str2 = (cVar2 = this.M).f29471d) == null || str2 == ic.b.f29467b || cVar2.f29468a != null))) {
                M.M(F);
            } else {
                M.E(F);
                z12 = true;
            }
            if (this.f27889m != null) {
                mb.a aVar4 = (mb.a) F;
                if (aVar3 == null || !this.f27900x) {
                    if (Boolean.TRUE.equals(dVar.j(i10).h("ATTRIBUTE_DECLARED"))) {
                        str = dVar.getType(i10);
                        z11 = "ID".equals(str);
                    } else {
                        str = null;
                        z11 = false;
                    }
                    aVar4.j1(str);
                    if (z11) {
                        ((h0) M).l1(F, true);
                    }
                } else {
                    aVar3.h();
                    u f10 = aVar3.f();
                    if (f10 != null) {
                        android.support.v4.media.session.b.a(f10);
                        throw null;
                    }
                }
                aVar4.i1(m10);
            }
        }
        h0(false);
        if (aVar != null && (bVar = (lc.b) aVar.h("ELEMENT_PSVI")) != null && this.f27900x) {
            bVar.h();
            ((i0) M).o1(bVar.f());
        }
        this.f27893q.d0(M);
        this.f27893q = M;
    }

    @Override // fc.c, ic.f
    public void L(ic.a aVar) {
    }

    protected he.j M(ic.c cVar) {
        if (!this.f27900x) {
            return this.f27888l.e0(cVar.f29470c);
        }
        mb.i iVar = this.f27889m;
        return iVar != null ? iVar.u1(cVar.f29471d, cVar.f29470c, cVar.f29469b) : this.f27888l.t(cVar.f29471d, cVar.f29470c);
    }

    public final void N() {
        this.f27888l = null;
        this.f27889m = null;
        this.f27901y = null;
        this.f27892p = null;
        this.f27893q = null;
        this.f27894r = null;
        this.f27895s = null;
        this.E = null;
    }

    @Override // ic.g
    public void O(String str, String str2, String str3, ic.a aVar) {
        mb.i iVar;
        if (this.f27899w) {
            if (str != null) {
                this.f27901y.Y1(str);
            }
            this.f27901y.W1(str2);
            iVar = this.f27901y;
        } else {
            mb.i iVar2 = this.f27889m;
            if (iVar2 == null) {
                return;
            }
            if (str != null) {
                iVar2.Y1(str);
            }
            this.f27889m.W1(str2);
            iVar = this.f27889m;
        }
        iVar.X1("yes".equals(str3));
    }

    @Override // ic.g
    public void Q(ic.j jVar, ic.a aVar) {
        String jVar2;
        s sVar;
        if (this.f27899w) {
            if (this.F && this.f27887k) {
                if (this.C == -1) {
                    int x22 = this.f27901y.x2(jVar.toString());
                    this.f27901y.p2(this.B, x22);
                    this.C = x22;
                    this.B = x22;
                    return;
                }
                sVar = this.f27901y;
                jVar2 = jVar.toString();
            } else {
                if (this.f27883g || jVar.f29474c == 0) {
                    return;
                }
                jVar2 = jVar.toString();
                sVar = this.f27901y;
            }
            this.f27901y.p2(this.B, sVar.H2(jVar2, false));
            return;
        }
        if (this.H) {
            return;
        }
        if (this.F && this.f27887k) {
            he.b bVar = this.f27894r;
            if (bVar != null) {
                bVar.b0(jVar.toString());
                return;
            }
            he.b B = this.f27888l.B(jVar.toString());
            this.f27894r = B;
            this.f27893q.d0(B);
            this.f27893q = this.f27894r;
            return;
        }
        if (this.f27883g || jVar.f29474c == 0) {
            return;
        }
        n h02 = this.f27893q.h0();
        if (h02 == null || h02.t0() != 3) {
            this.G = true;
            this.f27893q.d0(this.f27888l.x(jVar.toString()));
            return;
        }
        if (this.G) {
            if (this.f27889m != null) {
                this.f27897u.append(((y0) h02).d1());
            } else {
                r rVar = (r) h02;
                this.f27897u.append(rVar.getData());
                rVar.m0(null);
            }
            this.G = false;
        }
        int i10 = jVar.f29474c;
        if (i10 > 0) {
            this.f27897u.append(jVar.f29472a, jVar.f29473b, i10);
        }
    }

    @Override // ic.f
    public void S(String str, ic.j jVar, ic.j jVar2, ic.a aVar) {
        StringBuffer stringBuffer = this.f27898v;
        if (stringBuffer != null && !this.D) {
            stringBuffer.append("<!ENTITY ");
            if (str.startsWith("%")) {
                this.f27898v.append("% ");
                this.f27898v.append(str.substring(1));
            } else {
                this.f27898v.append(str);
            }
            this.f27898v.append(PolyshapeWriter.KEY_SEPERATOR);
            String jVar3 = jVar2.toString();
            boolean z10 = jVar3.indexOf(39) == -1;
            this.f27898v.append(z10 ? '\'' : JsonFactory.DEFAULT_QUOTE_CHAR);
            this.f27898v.append(jVar3);
            this.f27898v.append(z10 ? '\'' : JsonFactory.DEFAULT_QUOTE_CHAR);
            this.f27898v.append(">\n");
        }
        if (str.startsWith("%")) {
            return;
        }
        he.i iVar = this.f27892p;
        if (iVar != null) {
            he.m S = iVar.S();
            if (((j0) S.g(str)) == null) {
                j0 j0Var = (j0) this.f27889m.v1(str);
                j0Var.l1((String) this.I.peek());
                S.f(j0Var);
            }
        }
        int i10 = this.A;
        if (i10 != -1) {
            int O2 = this.f27901y.O2(i10, false);
            while (O2 != -1) {
                if (this.f27901y.V2(O2, false) == 6 && this.f27901y.S2(O2, false).equals(str)) {
                    return;
                } else {
                    O2 = this.f27901y.g3(O2, false);
                }
            }
            this.f27901y.p2(this.A, this.f27901y.D2(str, null, null, null, (String) this.I.peek()));
        }
    }

    @Override // ic.f
    public void T(String str, ic.a aVar) {
        this.I.pop();
    }

    @Override // fc.c, ic.f
    public void V(short s10, ic.a aVar) {
    }

    @Override // ic.g
    public void W(ic.h hVar, String str, ic.b bVar, ic.a aVar) {
        t0 t0Var;
        this.N = hVar;
        if (this.f27899w) {
            s sVar = new s(this.f27900x);
            this.f27901y = sVar;
            this.f27888l = sVar;
            this.f27902z = sVar.z2();
            this.f27901y.T1(str);
            this.f27901y.S1(hVar.e());
            this.B = this.f27902z;
            return;
        }
        if (this.f27891o.equals("org.apache.xerces.dom.DocumentImpl")) {
            e0 e0Var = new e0();
            this.f27888l = e0Var;
            t0Var = e0Var;
            this.f27889m = t0Var;
        } else {
            if (!this.f27891o.equals("org.apache.xerces.dom.PSVIDocumentImpl")) {
                try {
                    ClassLoader d10 = g.d();
                    Class<?> f10 = g.f(this.f27891o, d10, true);
                    this.f27888l = (he.g) f10.newInstance();
                    if (g.f("org.apache.xerces.dom.CoreDocumentImpl", d10, true).isAssignableFrom(f10)) {
                        this.f27889m = (mb.i) this.f27888l;
                        if (g.f("org.apache.xerces.dom.PSVIDocumentImpl", d10, true).isAssignableFrom(f10)) {
                            this.f27890n = true;
                        }
                        this.f27889m.V1(false);
                        this.f27889m.T1(str);
                        if (hVar != null) {
                            this.f27889m.S1(hVar.e());
                        }
                    }
                } catch (ClassNotFoundException unused) {
                } catch (Exception unused2) {
                    throw new RuntimeException(mb.l.a("http://www.w3.org/dom/DOMTR", "CannotCreateDocumentClass", new Object[]{this.f27891o}));
                }
                this.f27893q = this.f27888l;
            }
            t0 t0Var2 = new t0();
            this.f27888l = t0Var2;
            t0Var = t0Var2;
            this.f27889m = t0Var;
            this.f27890n = true;
        }
        t0Var.V1(false);
        this.f27889m.T1(str);
        this.f27889m.S1(hVar.e());
        this.f27893q = this.f27888l;
    }

    @Override // fc.c, ic.f
    public void X(ic.j jVar, ic.a aVar) {
    }

    @Override // fc.c, ic.g
    public void Y(ic.c cVar, ic.d dVar, ic.a aVar) {
        I(cVar, dVar, aVar);
        y(cVar, aVar);
    }

    @Override // ic.f
    public void Z(ic.a aVar) {
        this.D = false;
        this.I.pop();
    }

    @Override // ic.g, ic.f
    public void a(String str, ic.j jVar, ic.a aVar) {
        if (!this.f27883g) {
            if (this.f27899w) {
                this.f27901y.p2(this.B, this.f27901y.G2(str, jVar.toString()));
                return;
            } else {
                if (this.H) {
                    return;
                }
                q Y = this.f27888l.Y(str, jVar.toString());
                h0(false);
                this.f27893q.d0(Y);
                return;
            }
        }
        StringBuffer stringBuffer = this.f27898v;
        if (stringBuffer == null || this.D) {
            return;
        }
        stringBuffer.append("<?");
        this.f27898v.append(str);
        if (jVar.f29474c > 0) {
            StringBuffer stringBuffer2 = this.f27898v;
            stringBuffer2.append(PolyshapeWriter.KEY_SEPERATOR);
            stringBuffer2.append(jVar.f29472a, jVar.f29473b, jVar.f29474c);
        }
        this.f27898v.append("?>");
    }

    @Override // ic.g
    public void a0(ic.a aVar) {
        if (this.f27899w) {
            ic.h hVar = this.N;
            if (hVar != null) {
                this.f27901y.T1(hVar.h());
            }
            this.B = -1;
            return;
        }
        mb.i iVar = this.f27889m;
        if (iVar != null) {
            ic.h hVar2 = this.N;
            if (hVar2 != null) {
                iVar.T1(hVar2.h());
            }
            this.f27889m.V1(true);
        }
        this.f27893q = null;
    }

    @Override // ic.f
    public void b0(String str, ic.i iVar, String str2, ic.a aVar) {
        String str3;
        String a10 = iVar.a();
        String c10 = iVar.c();
        StringBuffer stringBuffer = this.f27898v;
        if (stringBuffer != null && !this.D) {
            stringBuffer.append("<!ENTITY ");
            this.f27898v.append(str);
            this.f27898v.append(PolyshapeWriter.KEY_SEPERATOR);
            StringBuffer stringBuffer2 = this.f27898v;
            if (a10 != null) {
                stringBuffer2.append("PUBLIC '");
                this.f27898v.append(a10);
                if (c10 != null) {
                    stringBuffer2 = this.f27898v;
                    str3 = "' '";
                }
                this.f27898v.append("' NDATA ");
                this.f27898v.append(str2);
                this.f27898v.append(">\n");
            } else {
                str3 = "SYSTEM '";
            }
            stringBuffer2.append(str3);
            this.f27898v.append(c10);
            this.f27898v.append("' NDATA ");
            this.f27898v.append(str2);
            this.f27898v.append(">\n");
        }
        he.i iVar2 = this.f27892p;
        if (iVar2 != null) {
            he.m S = iVar2.S();
            if (((j0) S.g(str)) == null) {
                j0 j0Var = (j0) this.f27889m.v1(str);
                j0Var.o1(a10);
                j0Var.p1(c10);
                j0Var.n1(str2);
                j0Var.l1(iVar.d());
                S.f(j0Var);
            }
        }
        int i10 = this.A;
        if (i10 != -1) {
            int O2 = this.f27901y.O2(i10, false);
            while (O2 != -1) {
                if (this.f27901y.V2(O2, false) == 6 && this.f27901y.S2(O2, false).equals(str)) {
                    return;
                } else {
                    O2 = this.f27901y.g3(O2, false);
                }
            }
            this.f27901y.p2(this.A, this.f27901y.D2(str, a10, c10, str2, iVar.d()));
        }
    }

    @Override // ic.g
    public void c(ic.a aVar) {
        this.F = false;
        if (this.f27899w) {
            if (this.C != -1) {
                this.B = this.f27901y.c3(this.B, false);
                this.C = -1;
                return;
            }
            return;
        }
        if (this.H || this.f27894r == null) {
            return;
        }
        this.f27893q = this.f27893q.z();
        this.f27894r = null;
    }

    @Override // fc.c, ic.f
    public void c0(String str, ic.a aVar) {
    }

    @Override // ic.g
    public void d(ic.a aVar) {
        this.F = true;
        if (this.f27899w || this.H || !this.f27887k) {
            return;
        }
        h0(false);
    }

    @Override // fc.c, ic.g, ic.f
    public void e(String str, String str2, ic.a aVar) {
        if (this.f27883g) {
            return;
        }
        if (this.f27899w) {
            int i10 = this.f27896t;
            if (i10 != -1) {
                this.f27901y.r3(i10, str, str2);
                return;
            }
            return;
        }
        j0 j0Var = this.f27895s;
        if (j0Var == null || this.H) {
            return;
        }
        j0Var.q1(str2);
        if (str != null) {
            this.f27895s.r1(str);
        }
    }

    public he.g e0() {
        return this.f27888l;
    }

    protected final void f0(int i10) {
        short V2 = this.f27901y.V2(i10, false);
        if (V2 != 1) {
            if (V2 == 7 && this.f27901y.b3(this.B, false) == null) {
                this.f27901y.M2(this.f27896t);
                return;
            }
            return;
        }
        String b32 = this.f27901y.b3(this.B, false);
        if (b32 == null) {
            b32 = this.f27901y.M2(this.f27896t);
        }
        String str = b32;
        if (str == null || str.equals(this.f27901y.x0())) {
            return;
        }
        this.f27901y.p3(i10, "xml:base", "http://www.w3.org/XML/1998/namespace", str, true);
    }

    @Override // ic.g, ic.f
    public void g(ic.j jVar, ic.a aVar) {
        if (this.f27883g) {
            StringBuffer stringBuffer = this.f27898v;
            if (stringBuffer == null || this.D) {
                return;
            }
            stringBuffer.append("<!--");
            int i10 = jVar.f29474c;
            if (i10 > 0) {
                this.f27898v.append(jVar.f29472a, jVar.f29473b, i10);
            }
            this.f27898v.append("-->");
            return;
        }
        if (!this.f27886j || this.H) {
            return;
        }
        if (this.f27899w) {
            this.f27901y.p2(this.B, this.f27901y.y2(jVar.toString()));
        } else {
            he.d L = this.f27888l.L(jVar.toString());
            h0(false);
            this.f27893q.d0(L);
        }
    }

    protected final void g0(n nVar) {
        if (this.f27889m != null) {
            short t02 = nVar.t0();
            if (t02 != 1) {
                if (t02 == 7) {
                    ((k0) this.f27893q).k1();
                    return;
                }
                return;
            }
            if (this.f27900x) {
                if (((he.j) nVar).c0("http://www.w3.org/XML/1998/namespace", "base") != null) {
                    return;
                }
            } else if (((he.j) nVar).n0("xml:base") != null) {
                return;
            }
            String k12 = ((k0) this.f27893q).k1();
            if (k12 == null || k12.equals(this.f27889m.x0())) {
                return;
            }
            he.j jVar = (he.j) nVar;
            if (this.f27900x) {
                jVar.f0("http://www.w3.org/XML/1998/namespace", "xml:base", k12);
            } else {
                jVar.p0("xml:base", k12);
            }
        }
    }

    protected void h0(boolean z10) {
        this.G = z10;
        n h02 = this.f27893q.h0();
        if (h02 == null || this.f27897u.length() <= 0) {
            return;
        }
        if (h02.t0() == 3) {
            if (this.f27889m != null) {
                ((y0) h02).e1(this.f27897u.toString());
            } else {
                ((r) h02).W(this.f27897u.toString());
            }
        }
        this.f27897u.setLength(0);
    }

    protected void i0(String str) {
        if (str == null) {
            str = "org.apache.xerces.dom.DocumentImpl";
        }
        if (!str.equals("org.apache.xerces.dom.DocumentImpl") && !str.equals("org.apache.xerces.dom.PSVIDocumentImpl")) {
            try {
                if (!he.g.class.isAssignableFrom(g.f(str, g.d(), true))) {
                    throw new IllegalArgumentException(mb.l.a("http://www.w3.org/dom/DOMTR", "InvalidDocumentClassName", new Object[]{str}));
                }
            } catch (ClassNotFoundException unused) {
                throw new IllegalArgumentException(mb.l.a("http://www.w3.org/dom/DOMTR", "MissingDocumentClassName", new Object[]{str}));
            }
        }
        this.f27891o = str;
        if (str.equals("org.apache.xerces.dom.DocumentImpl")) {
            return;
        }
        this.f27899w = false;
    }

    @Override // ic.g
    public void l(ic.j jVar, ic.a aVar) {
        if (!this.f27885i || this.H) {
            return;
        }
        if (this.f27899w) {
            this.f27901y.p2(this.B, this.f27901y.H2(jVar.toString(), true));
            return;
        }
        n h02 = this.f27893q.h0();
        if (h02 != null && h02.t0() == 3) {
            ((r) h02).b0(jVar.toString());
            return;
        }
        r x10 = this.f27888l.x(jVar.toString());
        if (this.f27889m != null) {
            ((y0) x10).f1(true);
        }
        this.f27893q.d0(x10);
    }

    @Override // ic.f
    public void m(ic.i iVar, ic.a aVar) {
        this.I.push(iVar.d());
        this.D = true;
    }

    @Override // ic.g
    public void p(String str, ic.a aVar) {
        if (this.f27899w) {
            int i10 = this.A;
            if (i10 != -1) {
                int O2 = this.f27901y.O2(i10, false);
                while (true) {
                    if (O2 == -1) {
                        break;
                    }
                    if (this.f27901y.V2(O2, false) == 6 && this.f27901y.S2(O2, false).equals(str)) {
                        this.f27896t = O2;
                        break;
                    }
                    O2 = this.f27901y.g3(O2, false);
                }
            }
            int i11 = this.f27896t;
            if (i11 != -1 && this.f27901y.O2(i11, false) == -1) {
                int O22 = this.f27901y.O2(this.B, false);
                int i12 = -1;
                while (O22 != -1) {
                    int t22 = this.f27901y.t2(O22, true);
                    this.f27901y.i3(this.f27896t, t22, i12);
                    O22 = this.f27901y.g3(O22, false);
                    i12 = t22;
                }
            }
            if (this.f27884h) {
                this.B = this.f27901y.c3(this.B, false);
            } else {
                int O23 = this.f27901y.O2(this.B, false);
                int c32 = this.f27901y.c3(this.B, false);
                int i13 = this.B;
                int i14 = O23;
                while (i14 != -1) {
                    f0(i14);
                    int g32 = this.f27901y.g3(i14, false);
                    this.f27901y.i3(c32, i14, i13);
                    i13 = i14;
                    i14 = g32;
                }
                if (O23 == -1) {
                    O23 = this.f27901y.g3(i13, false);
                }
                this.f27901y.m3(c32, O23);
                this.B = c32;
            }
            this.f27896t = -1;
            return;
        }
        if (this.H) {
            return;
        }
        h0(true);
        he.i iVar = this.f27892p;
        if (iVar != null) {
            j0 j0Var = (j0) iVar.S().g(str);
            this.f27895s = j0Var;
            if (j0Var != null) {
                if (j0Var != null && j0Var.getFirstChild() == null) {
                    this.f27895s.Y0(false, true);
                    for (n firstChild = this.f27893q.getFirstChild(); firstChild != null; firstChild = firstChild.m()) {
                        this.f27895s.d0(firstChild.j(true));
                    }
                    this.f27895s.Y0(true, true);
                }
                this.f27895s = null;
            }
        }
        this.L = false;
        if (this.f27884h) {
            if (this.f27889m != null) {
                ((n0) this.f27893q).Y0(true, true);
            }
            this.f27893q = this.f27893q.z();
        }
        if (this.f27884h) {
            return;
        }
        o o02 = this.f27893q.o0();
        n z10 = this.f27893q.z();
        int length = o02.getLength();
        if (length > 0) {
            n g02 = this.f27893q.g0();
            n d10 = o02.d(0);
            if (g02 != null && g02.t0() == 3 && d10.t0() == 3) {
                ((r) g02).b0(d10.D());
                this.f27893q.l0(d10);
            } else {
                g0(z10.k0(d10, this.f27893q));
            }
            for (int i15 = 1; i15 < length; i15++) {
                g0(z10.k0(o02.d(0), this.f27893q));
            }
        }
        z10.l0(this.f27893q);
        this.f27893q = z10;
    }

    @Override // ic.f
    public void q(String str, String str2, ic.a aVar) {
        StringBuffer stringBuffer = this.f27898v;
        if (stringBuffer == null || this.D) {
            return;
        }
        stringBuffer.append("<!ELEMENT ");
        this.f27898v.append(str);
        this.f27898v.append(PolyshapeWriter.KEY_SEPERATOR);
        this.f27898v.append(str2);
        this.f27898v.append(">\n");
    }

    @Override // fc.c, fc.m
    public void r() {
        super.r();
        this.f27884h = this.f27982a.e("http://apache.org/xml/features/dom/create-entity-ref-nodes");
        this.f27885i = this.f27982a.e("http://apache.org/xml/features/dom/include-ignorable-whitespace");
        this.f27899w = this.f27982a.e("http://apache.org/xml/features/dom/defer-node-expansion");
        this.f27900x = this.f27982a.e("http://xml.org/sax/features/namespaces");
        this.f27886j = this.f27982a.e("http://apache.org/xml/features/include-comments");
        this.f27887k = this.f27982a.e("http://apache.org/xml/features/create-cdata-nodes");
        i0((String) this.f27982a.a("http://apache.org/xml/properties/dom/document-class-name"));
        this.f27888l = null;
        this.f27889m = null;
        this.f27890n = false;
        this.f27892p = null;
        this.A = -1;
        this.f27901y = null;
        this.f27893q = null;
        this.f27897u.setLength(0);
        this.E = null;
        this.f27883g = false;
        this.D = false;
        this.F = false;
        this.G = false;
        this.f27894r = null;
        this.C = -1;
        this.I.removeAllElements();
    }

    @Override // ic.f
    public void u(String str, ic.i iVar, ic.a aVar) {
        he.i iVar2;
        String str2;
        String a10 = iVar.a();
        String c10 = iVar.c();
        StringBuffer stringBuffer = this.f27898v;
        if (stringBuffer != null && !this.D) {
            stringBuffer.append("<!NOTATION ");
            this.f27898v.append(str);
            StringBuffer stringBuffer2 = this.f27898v;
            if (a10 != null) {
                stringBuffer2.append(" PUBLIC '");
                this.f27898v.append(a10);
                if (c10 != null) {
                    stringBuffer2 = this.f27898v;
                    str2 = "' '";
                }
                this.f27898v.append("'>\n");
            } else {
                str2 = " SYSTEM '";
            }
            stringBuffer2.append(str2);
            this.f27898v.append(c10);
            this.f27898v.append("'>\n");
        }
        if (this.f27889m != null && (iVar2 = this.f27892p) != null) {
            he.m l10 = iVar2.l();
            if (l10.g(str) == null) {
                p0 p0Var = (p0) this.f27889m.w1(str);
                p0Var.b1(a10);
                p0Var.c1(c10);
                p0Var.a1(iVar.d());
                l10.f(p0Var);
            }
        }
        int i10 = this.A;
        if (i10 != -1) {
            int O2 = this.f27901y.O2(i10, false);
            while (O2 != -1) {
                if (this.f27901y.V2(O2, false) == 12 && this.f27901y.S2(O2, false).equals(str)) {
                    return;
                } else {
                    O2 = this.f27901y.e3(O2, false);
                }
            }
            this.f27901y.p2(this.A, this.f27901y.F2(str, a10, c10, iVar.d()));
        }
    }

    @Override // fc.c, ic.f
    public void v(ic.h hVar, ic.a aVar) {
        this.f27883g = true;
        if (hVar != null) {
            this.I.push(hVar.d());
        }
        if (this.f27899w || this.f27889m != null) {
            this.f27898v = new StringBuffer(1024);
        }
    }

    @Override // ic.f
    public void w(String str, ic.i iVar, String str2, ic.a aVar) {
        if (aVar != null && this.f27898v != null && !this.D && Boolean.TRUE.equals(aVar.h("ENTITY_SKIPPED"))) {
            StringBuffer stringBuffer = this.f27898v;
            stringBuffer.append(str);
            stringBuffer.append(";\n");
        }
        this.I.push(iVar.e());
    }

    @Override // fc.c, ic.g
    public void y(ic.c cVar, ic.a aVar) {
        lc.b bVar;
        lc.b bVar2;
        if (this.f27899w) {
            if (aVar != null && (bVar = (lc.b) aVar.h("ELEMENT_PSVI")) != null) {
                bVar.h();
                this.f27901y.v3(this.B, bVar.f());
            }
            this.B = this.f27901y.c3(this.B, false);
            return;
        }
        if (aVar != null && this.f27889m != null && ((this.f27900x || this.f27890n) && (bVar2 = (lc.b) aVar.h("ELEMENT_PSVI")) != null)) {
            if (this.f27900x) {
                bVar2.h();
                ((i0) this.f27893q).o1(bVar2.f());
            }
            if (this.f27890n) {
                ((u0) this.f27893q).p1(bVar2);
            }
        }
        h0(false);
        this.f27893q = this.f27893q.z();
    }

    @Override // ic.f
    public void z(ic.a aVar) {
        this.f27883g = false;
        if (!this.I.isEmpty()) {
            this.I.pop();
        }
        StringBuffer stringBuffer = this.f27898v;
        String stringBuffer2 = (stringBuffer == null || stringBuffer.length() <= 0) ? null : this.f27898v.toString();
        if (this.f27899w) {
            if (stringBuffer2 != null) {
                this.f27901y.u3(this.A, stringBuffer2);
            }
        } else {
            if (this.f27889m == null || stringBuffer2 == null) {
                return;
            }
            ((f0) this.f27892p).l1(stringBuffer2);
        }
    }
}
