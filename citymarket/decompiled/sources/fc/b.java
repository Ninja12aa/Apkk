package fc;

import hc.p;
import hc.y;
import java.io.CharConversionException;
import java.io.IOException;
import je.n;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public abstract class b extends c implements n {

    /* renamed from: g, reason: collision with root package name */
    protected boolean f27904g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f27905h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f27906i;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f27907j;

    /* renamed from: k, reason: collision with root package name */
    protected boolean f27908k;

    /* renamed from: l, reason: collision with root package name */
    protected boolean f27909l;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f27910m;

    /* renamed from: n, reason: collision with root package name */
    protected je.c f27911n;

    /* renamed from: o, reason: collision with root package name */
    protected je.e f27912o;

    /* renamed from: p, reason: collision with root package name */
    protected ic.b f27913p;

    /* renamed from: q, reason: collision with root package name */
    protected je.d f27914q;

    /* renamed from: r, reason: collision with root package name */
    protected ke.a f27915r;

    /* renamed from: s, reason: collision with root package name */
    protected ke.d f27916s;

    /* renamed from: t, reason: collision with root package name */
    protected final ic.c f27917t;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f27918u;

    /* renamed from: v, reason: collision with root package name */
    protected String f27919v;

    /* renamed from: w, reason: collision with root package name */
    private final a f27920w;

    /* renamed from: x, reason: collision with root package name */
    private ic.a f27921x;

    /* renamed from: y, reason: collision with root package name */
    protected p f27922y;

    /* renamed from: z, reason: collision with root package name */
    private static final String[] f27903z = {"http://xml.org/sax/features/namespaces", "http://xml.org/sax/features/string-interning"};
    private static final String[] A = {"http://xml.org/sax/properties/lexical-handler", "http://xml.org/sax/properties/declaration-handler", "http://xml.org/sax/properties/dom-node"};

    protected static final class a implements je.a, je.b {

        /* renamed from: a, reason: collision with root package name */
        protected ic.d f27923a;

        protected a() {
        }

        @Override // je.b
        public String a(int i10) {
            return this.f27923a.a(i10);
        }

        public void b(ic.d dVar) {
            this.f27923a = dVar;
        }

        @Override // je.b
        public String c(int i10) {
            return this.f27923a.c(i10);
        }

        @Override // je.b
        public String d(int i10) {
            String d10 = this.f27923a.d(i10);
            return d10 != null ? d10 : "";
        }

        @Override // je.b
        public String e(int i10) {
            return this.f27923a.e(i10);
        }

        @Override // je.b
        public int getLength() {
            return this.f27923a.getLength();
        }
    }

    /* renamed from: fc.b$b, reason: collision with other inner class name */
    protected static final class C0212b implements je.i {

        /* renamed from: a, reason: collision with root package name */
        protected ic.h f27924a;

        public C0212b(ic.h hVar) {
            this.f27924a = hVar;
        }

        @Override // je.i
        public String a() {
            return this.f27924a.a();
        }

        @Override // je.i
        public int b() {
            return this.f27924a.b();
        }

        @Override // je.i
        public String c() {
            return this.f27924a.e();
        }

        @Override // je.i
        public int f() {
            return this.f27924a.f();
        }
    }

    protected b(kc.m mVar) {
        super(mVar);
        this.f27905h = false;
        this.f27906i = true;
        this.f27908k = true;
        this.f27909l = true;
        this.f27910m = false;
        this.f27917t = new ic.c();
        this.f27918u = false;
        this.f27920w = new a();
        this.f27921x = null;
        this.f27922y = null;
        mVar.k(f27903z);
        mVar.g(A);
        try {
            mVar.f("http://xml.org/sax/features/allow-dtd-events-after-endDTD", false);
        } catch (kc.c unused) {
        }
    }

    @Override // ic.g
    public void A(String str, ic.i iVar, String str2, ic.a aVar) {
        if (aVar != null) {
            try {
                if (Boolean.TRUE.equals(aVar.h("ENTITY_SKIPPED"))) {
                    je.c cVar = this.f27911n;
                    if (cVar != null) {
                        cVar.h(str);
                    }
                }
            } catch (je.j e10) {
                throw new ic.k(e10);
            }
        }
        ke.d dVar = this.f27916s;
        if (dVar != null) {
            dVar.w(str);
        }
    }

    @Override // ic.g
    public void D(String str, String str2, String str3, ic.a aVar) {
        this.f27925c = true;
        try {
            ke.d dVar = this.f27916s;
            if (dVar != null) {
                dVar.z(str, str2, str3);
            }
            if (this.f27915r != null) {
                this.f27922y = new p(25);
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    protected final void F() {
        int a10 = this.f27913p.a();
        if (a10 > 0) {
            for (int i10 = 0; i10 < a10; i10++) {
                this.f27911n.r(this.f27913p.b(i10));
            }
        }
    }

    @Override // ic.f
    public void G(String str, ic.i iVar, ic.a aVar) {
        try {
            if (this.f27915r != null) {
                this.f27915r.o(str, iVar.a(), this.f27908k ? iVar.e() : iVar.c());
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078 A[Catch: j -> 0x0038, TryCatch #0 {j -> 0x0038, blocks: (B:3:0x0002, B:5:0x0006, B:9:0x0020, B:11:0x002d, B:18:0x007d, B:21:0x0078, B:22:0x003a, B:24:0x0045, B:26:0x0054, B:28:0x0057, B:30:0x0061, B:32:0x0066, B:35:0x0069, B:36:0x004e), top: B:2:0x0002 }] */
    @Override // ic.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void H(String str, String str2, String str3, String[] strArr, String str4, ic.j jVar, ic.j jVar2, ic.a aVar) {
        try {
            if (this.f27915r != null) {
                StringBuffer stringBuffer = new StringBuffer(str);
                stringBuffer.append('<');
                stringBuffer.append(str2);
                String stringBuffer2 = stringBuffer.toString();
                if (this.f27922y.b(stringBuffer2) != null) {
                    return;
                }
                this.f27922y.h(stringBuffer2, Boolean.TRUE);
                if (!str3.equals("NOTATION")) {
                    if (str3.equals("ENUMERATION")) {
                    }
                    this.f27915r.k(str, str2, str3, str4, jVar != null ? null : jVar.toString());
                }
                StringBuffer stringBuffer3 = new StringBuffer();
                if (str3.equals("NOTATION")) {
                    stringBuffer3.append(str3);
                    stringBuffer3.append(" (");
                } else {
                    stringBuffer3.append(PolyshapeWriter.KEY_ARG_START);
                }
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    stringBuffer3.append(strArr[i10]);
                    if (i10 < strArr.length - 1) {
                        stringBuffer3.append('|');
                    }
                }
                stringBuffer3.append(PolyshapeWriter.KEY_ARG_END);
                str3 = stringBuffer3.toString();
                this.f27915r.k(str, str2, str3, str4, jVar != null ? null : jVar.toString());
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    @Override // fc.c, ic.g
    public void I(ic.c cVar, ic.d dVar, ic.a aVar) {
        try {
            if (this.f27912o != null) {
                this.f27920w.b(dVar);
                this.f27912o.h(cVar.f29470c, this.f27920w);
            }
            if (this.f27911n != null) {
                if (this.f27904g) {
                    n0();
                    int length = dVar.getLength();
                    if (!this.f27905h) {
                        for (int i10 = length - 1; i10 >= 0; i10--) {
                            dVar.s(i10, this.f27917t);
                            ic.c cVar2 = this.f27917t;
                            String str = cVar2.f29468a;
                            String str2 = y.f28838c;
                            if (str == str2 || cVar2.f29470c == str2) {
                                dVar.l(i10);
                            }
                        }
                    } else if (!this.f27910m) {
                        for (int i11 = length - 1; i11 >= 0; i11--) {
                            dVar.s(i11, this.f27917t);
                            ic.c cVar3 = this.f27917t;
                            String str3 = cVar3.f29468a;
                            String str4 = y.f28838c;
                            if (str3 == str4 || cVar3.f29470c == str4) {
                                cVar3.f29468a = "";
                                cVar3.f29471d = "";
                                cVar3.f29469b = "";
                                dVar.n(i11, cVar3);
                            }
                        }
                    }
                }
                this.f27921x = aVar;
                String str5 = cVar.f29471d;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = this.f27904g ? cVar.f29469b : "";
                this.f27920w.b(dVar);
                this.f27911n.l(str5, str6, cVar.f29470c, this.f27920w);
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    protected ke.a M() {
        return this.f27915r;
    }

    public je.f N() {
        je.f fVar = null;
        try {
            kc.i iVar = (kc.i) this.f27982a.a("http://apache.org/xml/properties/internal/entity-resolver");
            if (iVar != null) {
                if (iVar instanceof hc.g) {
                    fVar = ((hc.g) iVar).b();
                } else if (iVar instanceof hc.f) {
                    fVar = ((hc.f) iVar).d();
                }
            }
        } catch (kc.c unused) {
        }
        return fVar;
    }

    @Override // ic.g
    public void O(String str, String str2, String str3, ic.a aVar) {
        this.f27919v = str;
        this.f27907j = "yes".equals(str3);
    }

    @Override // ic.g
    public void Q(ic.j jVar, ic.a aVar) {
        int i10 = jVar.f29474c;
        if (i10 == 0) {
            return;
        }
        try {
            je.e eVar = this.f27912o;
            if (eVar != null) {
                eVar.d(jVar.f29472a, jVar.f29473b, i10);
            }
            je.c cVar = this.f27911n;
            if (cVar != null) {
                cVar.d(jVar.f29472a, jVar.f29473b, jVar.f29474c);
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    @Override // ic.f
    public void S(String str, ic.j jVar, ic.j jVar2, ic.a aVar) {
        try {
            ke.a aVar2 = this.f27915r;
            if (aVar2 != null) {
                aVar2.n(str, jVar.toString());
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    @Override // ic.f
    public void T(String str, ic.a aVar) {
        if (aVar != null) {
            try {
                if (Boolean.TRUE.equals(aVar.h("ENTITY_SKIPPED"))) {
                    return;
                }
            } catch (je.j e10) {
                throw new ic.k(e10);
            }
        }
        ke.d dVar = this.f27916s;
        if (dVar == null || !this.f27906i) {
            return;
        }
        dVar.y(str);
    }

    @Override // ic.g
    public void W(ic.h hVar, String str, ic.b bVar, ic.a aVar) {
        this.f27913p = bVar;
        try {
            je.e eVar = this.f27912o;
            if (eVar != null) {
                if (hVar != null) {
                    eVar.e(new C0212b(hVar));
                }
                je.e eVar2 = this.f27912o;
                if (eVar2 != null) {
                    eVar2.c();
                }
            }
            je.c cVar = this.f27911n;
            if (cVar != null) {
                if (hVar != null) {
                    cVar.e(new C0212b(hVar));
                }
                je.c cVar2 = this.f27911n;
                if (cVar2 != null) {
                    cVar2.c();
                }
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    @Override // ic.f
    public void Z(ic.a aVar) {
        T("[dtd]", aVar);
    }

    @Override // ic.g, ic.f
    public void a(String str, ic.j jVar, ic.a aVar) {
        try {
            je.e eVar = this.f27912o;
            if (eVar != null) {
                eVar.b(str, jVar.toString());
            }
            je.c cVar = this.f27911n;
            if (cVar != null) {
                cVar.b(str, jVar.toString());
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    @Override // ic.g
    public void a0(ic.a aVar) {
        try {
            je.e eVar = this.f27912o;
            if (eVar != null) {
                eVar.a();
            }
            je.c cVar = this.f27911n;
            if (cVar != null) {
                cVar.a();
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(String str, Object obj) {
        try {
        } catch (kc.c e10) {
            String b10 = e10.b();
            if (e10.c() == 0) {
            }
        }
        if (str.startsWith("http://xml.org/sax/properties/")) {
            int length = str.length() - 30;
            if (length == 15 && str.endsWith("lexical-handler")) {
                try {
                    m0((ke.d) obj);
                    return;
                } catch (ClassCastException unused) {
                    throw new je.l(hc.n.a(this.f27982a.getLocale(), "incompatible-class", new Object[]{str, "org.xml.sax.ext.LexicalHandler"}));
                }
            } else if (length == 19 && str.endsWith("declaration-handler")) {
                try {
                    i0((ke.a) obj);
                    return;
                } catch (ClassCastException unused2) {
                    throw new je.l(hc.n.a(this.f27982a.getLocale(), "incompatible-class", new Object[]{str, "org.xml.sax.ext.DeclHandler"}));
                }
            } else if ((length == 8 && str.endsWith("dom-node")) || (length == 20 && str.endsWith("document-xml-version"))) {
                throw new je.l(hc.n.a(this.f27982a.getLocale(), "property-read-only", new Object[]{str}));
            }
            String b102 = e10.b();
            if (e10.c() == 0) {
                throw new je.l(hc.n.a(this.f27982a.getLocale(), "property-not-supported", new Object[]{b102}));
            }
            throw new je.k(hc.n.a(this.f27982a.getLocale(), "property-not-recognized", new Object[]{b102}));
        }
        this.f27982a.b(str, obj);
    }

    @Override // ic.f
    public void b0(String str, ic.i iVar, String str2, ic.a aVar) {
        try {
            if (this.f27914q != null) {
                this.f27914q.i(str, iVar.a(), this.f27908k ? iVar.e() : iVar.c(), str2);
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    @Override // ic.g
    public void c(ic.a aVar) {
        try {
            ke.d dVar = this.f27916s;
            if (dVar != null) {
                dVar.v();
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    @Override // ic.g
    public void d(ic.a aVar) {
        try {
            ke.d dVar = this.f27916s;
            if (dVar != null) {
                dVar.p();
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    public je.g e0() {
        try {
            kc.j jVar = (kc.j) this.f27982a.a("http://apache.org/xml/properties/internal/error-handler");
            if (jVar == null || !(jVar instanceof hc.h)) {
                return null;
            }
            return ((hc.h) jVar).e();
        } catch (kc.c unused) {
            return null;
        }
    }

    @Override // je.n
    public void f(je.c cVar) {
        this.f27911n = cVar;
    }

    public boolean f0(String str) {
        try {
            if (str.startsWith("http://xml.org/sax/features/")) {
                int length = str.length() - 28;
                if (length == 18 && str.endsWith("namespace-prefixes")) {
                    return this.f27905h;
                }
                if (length == 16 && str.endsWith("string-interning")) {
                    return true;
                }
                if (length == 13 && str.endsWith("is-standalone")) {
                    return this.f27907j;
                }
                if (length == 7 && str.endsWith("xml-1.1")) {
                    return this.f27982a instanceof k;
                }
                if (length == 34 && str.endsWith("lexical-handler/parameter-entities")) {
                    return this.f27906i;
                }
                if (length == 16 && str.endsWith("resolve-dtd-uris")) {
                    return this.f27908k;
                }
                if (length == 10 && str.endsWith("xmlns-uris")) {
                    return this.f27910m;
                }
                if (length == 30 && str.endsWith("unicode-normalization-checking")) {
                    return false;
                }
                if (length == 20 && str.endsWith("use-entity-resolver2")) {
                    return this.f27909l;
                }
                if ((length == 15 && str.endsWith("use-attributes2")) || (length == 12 && str.endsWith("use-locator2"))) {
                    return true;
                }
            }
            return this.f27982a.e(str);
        } catch (kc.c e10) {
            String b10 = e10.b();
            if (e10.c() == 0) {
                throw new je.k(hc.n.a(this.f27982a.getLocale(), "feature-not-recognized", new Object[]{b10}));
            }
            throw new je.l(hc.n.a(this.f27982a.getLocale(), "feature-not-supported", new Object[]{b10}));
        }
    }

    @Override // ic.g, ic.f
    public void g(ic.j jVar, ic.a aVar) {
        try {
            ke.d dVar = this.f27916s;
            if (dVar != null) {
                dVar.q(jVar.f29472a, 0, jVar.f29474c);
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    protected ke.d g0() {
        return this.f27916s;
    }

    public void h(je.h hVar) {
        try {
            kc.k kVar = new kc.k(hVar.d(), hVar.e(), null);
            kVar.g(hVar.a());
            kVar.h(hVar.b());
            kVar.i(hVar.c());
            n(kVar);
        } catch (kc.l e10) {
            Exception a10 = e10.a();
            if (a10 != null && !(a10 instanceof CharConversionException)) {
                if (a10 instanceof je.j) {
                    throw ((je.j) a10);
                }
                if (!(a10 instanceof IOException)) {
                    throw new je.j(a10);
                }
                throw ((IOException) a10);
            }
            ke.e eVar = new ke.e();
            eVar.i(this.f27919v);
            eVar.g(e10.e());
            eVar.h(e10.c());
            eVar.e(e10.d());
            eVar.d(e10.b());
            if (a10 != null) {
                throw new je.m(e10.getMessage(), eVar, a10);
            }
        } catch (ic.k e11) {
            Exception a11 = e11.a();
            if (a11 == null) {
                throw new je.j(e11.getMessage());
            }
            if (a11 instanceof je.j) {
                throw ((je.j) a11);
            }
            if (!(a11 instanceof IOException)) {
                throw new je.j(a11);
            }
            throw ((IOException) a11);
        }
    }

    public Object h0(String str) {
        try {
            if (str.startsWith("http://xml.org/sax/properties/")) {
                int length = str.length() - 30;
                if (length == 20 && str.endsWith("document-xml-version")) {
                    return this.f27919v;
                }
                if (length == 15 && str.endsWith("lexical-handler")) {
                    return g0();
                }
                if (length == 19 && str.endsWith("declaration-handler")) {
                    return M();
                }
                if (length == 8 && str.endsWith("dom-node")) {
                    throw new je.l(hc.n.a(this.f27982a.getLocale(), "dom-node-read-not-supported", null));
                }
            }
            return this.f27982a.a(str);
        } catch (kc.c e10) {
            String b10 = e10.b();
            if (e10.c() == 0) {
                throw new je.k(hc.n.a(this.f27982a.getLocale(), "property-not-recognized", new Object[]{b10}));
            }
            throw new je.l(hc.n.a(this.f27982a.getLocale(), "property-not-supported", new Object[]{b10}));
        }
    }

    protected void i0(ke.a aVar) {
        if (this.f27918u) {
            throw new je.l(hc.n.a(this.f27982a.getLocale(), "property-not-parsing-supported", new Object[]{"http://xml.org/sax/properties/declaration-handler"}));
        }
        this.f27915r = aVar;
    }

    public void j0(je.f fVar) {
        kc.m mVar;
        Object gVar;
        try {
            kc.i iVar = (kc.i) this.f27982a.a("http://apache.org/xml/properties/internal/entity-resolver");
            if (this.f27909l && (fVar instanceof ke.c)) {
                if (iVar instanceof hc.f) {
                    ((hc.f) iVar).e((ke.c) fVar);
                    return;
                } else {
                    mVar = this.f27982a;
                    gVar = new hc.f((ke.c) fVar);
                }
            } else if (iVar instanceof hc.g) {
                ((hc.g) iVar).d(fVar);
                return;
            } else {
                mVar = this.f27982a;
                gVar = new hc.g(fVar);
            }
            mVar.b("http://apache.org/xml/properties/internal/entity-resolver", gVar);
        } catch (kc.c unused) {
        }
    }

    public void k0(je.g gVar) {
        try {
            kc.j jVar = (kc.j) this.f27982a.a("http://apache.org/xml/properties/internal/error-handler");
            if (jVar instanceof hc.h) {
                ((hc.h) jVar).g(gVar);
            } else {
                this.f27982a.b("http://apache.org/xml/properties/internal/error-handler", new hc.h(gVar));
            }
        } catch (kc.c unused) {
        }
    }

    @Override // ic.g
    public void l(ic.j jVar, ic.a aVar) {
        try {
            je.e eVar = this.f27912o;
            if (eVar != null) {
                eVar.f(jVar.f29472a, jVar.f29473b, jVar.f29474c);
            }
            je.c cVar = this.f27911n;
            if (cVar != null) {
                cVar.f(jVar.f29472a, jVar.f29473b, jVar.f29474c);
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    public void l0(String str, boolean z10) {
        try {
            if (str.startsWith("http://xml.org/sax/features/")) {
                int length = str.length() - 28;
                if (length == 10 && str.endsWith("namespaces")) {
                    this.f27982a.f(str, z10);
                    this.f27904g = z10;
                    return;
                }
                if (length == 18 && str.endsWith("namespace-prefixes")) {
                    this.f27905h = z10;
                    return;
                }
                if (length == 16 && str.endsWith("string-interning")) {
                    if (!z10) {
                        throw new je.l(hc.n.a(this.f27982a.getLocale(), "false-not-supported", new Object[]{str}));
                    }
                    return;
                }
                if (length == 34 && str.endsWith("lexical-handler/parameter-entities")) {
                    this.f27906i = z10;
                    return;
                }
                if (length == 16 && str.endsWith("resolve-dtd-uris")) {
                    this.f27908k = z10;
                    return;
                }
                if (length == 30 && str.endsWith("unicode-normalization-checking")) {
                    if (z10) {
                        throw new je.l(hc.n.a(this.f27982a.getLocale(), "true-not-supported", new Object[]{str}));
                    }
                    return;
                }
                if (length == 10 && str.endsWith("xmlns-uris")) {
                    this.f27910m = z10;
                    return;
                }
                if (length == 20 && str.endsWith("use-entity-resolver2")) {
                    if (z10 != this.f27909l) {
                        this.f27909l = z10;
                        j0(N());
                        return;
                    }
                    return;
                }
                if ((length == 13 && str.endsWith("is-standalone")) || ((length == 15 && str.endsWith("use-attributes2")) || ((length == 12 && str.endsWith("use-locator2")) || (length == 7 && str.endsWith("xml-1.1"))))) {
                    throw new je.l(hc.n.a(this.f27982a.getLocale(), "feature-read-only", new Object[]{str}));
                }
            }
            this.f27982a.f(str, z10);
        } catch (kc.c e10) {
            String b10 = e10.b();
            if (e10.c() != 0) {
                throw new je.l(hc.n.a(this.f27982a.getLocale(), "feature-not-supported", new Object[]{b10}));
            }
            throw new je.k(hc.n.a(this.f27982a.getLocale(), "feature-not-recognized", new Object[]{b10}));
        }
    }

    @Override // ic.f
    public void m(ic.i iVar, ic.a aVar) {
        w("[dtd]", null, null, aVar);
    }

    protected void m0(ke.d dVar) {
        if (this.f27918u) {
            throw new je.l(hc.n.a(this.f27982a.getLocale(), "property-not-parsing-supported", new Object[]{"http://xml.org/sax/properties/lexical-handler"}));
        }
        this.f27916s = dVar;
    }

    protected final void n0() {
        int a10 = this.f27913p.a();
        if (a10 > 0) {
            for (int i10 = 0; i10 < a10; i10++) {
                String b10 = this.f27913p.b(i10);
                String e10 = this.f27913p.e(b10);
                je.c cVar = this.f27911n;
                if (e10 == null) {
                    e10 = "";
                }
                cVar.x(b10, e10);
            }
        }
    }

    @Override // ic.g
    public void p(String str, ic.a aVar) {
        if (aVar != null) {
            try {
                if (Boolean.TRUE.equals(aVar.h("ENTITY_SKIPPED"))) {
                    return;
                }
            } catch (je.j e10) {
                throw new ic.k(e10);
            }
        }
        ke.d dVar = this.f27916s;
        if (dVar != null) {
            dVar.y(str);
        }
    }

    @Override // ic.f
    public void q(String str, String str2, ic.a aVar) {
        try {
            ke.a aVar2 = this.f27915r;
            if (aVar2 != null) {
                aVar2.C(str, str2);
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    @Override // fc.c, fc.m
    public void r() {
        super.r();
        this.f27925c = false;
        this.f27919v = "1.0";
        this.f27907j = false;
        this.f27904g = this.f27982a.e("http://xml.org/sax/features/namespaces");
        this.f27921x = null;
        this.f27922y = null;
    }

    @Override // ic.f
    public void u(String str, ic.i iVar, ic.a aVar) {
        try {
            if (this.f27914q != null) {
                this.f27914q.D(str, iVar.a(), this.f27908k ? iVar.e() : iVar.c());
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    @Override // ic.f
    public void w(String str, ic.i iVar, String str2, ic.a aVar) {
        if (aVar != null) {
            try {
                if (Boolean.TRUE.equals(aVar.h("ENTITY_SKIPPED"))) {
                    je.c cVar = this.f27911n;
                    if (cVar != null) {
                        cVar.h(str);
                    }
                }
            } catch (je.j e10) {
                throw new ic.k(e10);
            }
        }
        ke.d dVar = this.f27916s;
        if (dVar != null && this.f27906i) {
            dVar.w(str);
        }
    }

    @Override // fc.c, ic.g
    public void y(ic.c cVar, ic.a aVar) {
        try {
            je.e eVar = this.f27912o;
            if (eVar != null) {
                eVar.g(cVar.f29470c);
            }
            je.c cVar2 = this.f27911n;
            if (cVar2 != null) {
                this.f27921x = aVar;
                String str = cVar.f29471d;
                if (str == null) {
                    str = "";
                }
                cVar2.u(str, this.f27904g ? cVar.f29469b : "", cVar.f29470c);
                if (this.f27904g) {
                    F();
                }
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }

    @Override // ic.f
    public void z(ic.a aVar) {
        this.f27925c = false;
        try {
            ke.d dVar = this.f27916s;
            if (dVar != null) {
                dVar.t();
            }
            p pVar = this.f27922y;
            if (pVar != null) {
                pVar.a();
            }
        } catch (je.j e10) {
            throw new ic.k(e10);
        }
    }
}
