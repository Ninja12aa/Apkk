package fc;

import hc.q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import ob.n;
import ob.o;
import ob.r;
import pb.p;
import wb.x;

/* loaded from: classes3.dex */
public class l extends hc.l implements kc.m, k {
    protected org.apache.xerces.impl.dv.a A;
    protected ob.f B;
    protected ob.d C;
    protected pb.f D;
    protected pb.e E;
    protected ob.c F;
    protected pb.d G;
    protected jc.d H;
    protected n I;
    protected ob.l J;
    protected wb.k K;
    protected kc.g L;
    protected org.apache.xerces.impl.dv.a M;
    protected kc.e N;
    private boolean O;

    /* renamed from: f, reason: collision with root package name */
    protected q f27960f;

    /* renamed from: g, reason: collision with root package name */
    protected kc.k f27961g;

    /* renamed from: h, reason: collision with root package name */
    protected final ub.c f27962h;

    /* renamed from: i, reason: collision with root package name */
    protected final r f27963i;

    /* renamed from: j, reason: collision with root package name */
    protected Locale f27964j;

    /* renamed from: k, reason: collision with root package name */
    protected final ArrayList f27965k;

    /* renamed from: l, reason: collision with root package name */
    protected final ArrayList f27966l;

    /* renamed from: m, reason: collision with root package name */
    protected final ArrayList f27967m;

    /* renamed from: n, reason: collision with root package name */
    protected ic.g f27968n;

    /* renamed from: o, reason: collision with root package name */
    protected ic.f f27969o;

    /* renamed from: p, reason: collision with root package name */
    protected ic.e f27970p;

    /* renamed from: q, reason: collision with root package name */
    protected kc.h f27971q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f27972r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f27973s;

    /* renamed from: t, reason: collision with root package name */
    protected final org.apache.xerces.impl.dv.a f27974t;

    /* renamed from: u, reason: collision with root package name */
    protected final o f27975u;

    /* renamed from: v, reason: collision with root package name */
    protected ob.i f27976v;

    /* renamed from: w, reason: collision with root package name */
    protected final pb.l f27977w;

    /* renamed from: x, reason: collision with root package name */
    protected pb.l f27978x;

    /* renamed from: y, reason: collision with root package name */
    protected final kc.e f27979y;

    /* renamed from: z, reason: collision with root package name */
    protected final pb.k f27980z;

    public l() {
        this(null, null, null);
    }

    private void u() {
        if (this.O) {
            return;
        }
        this.A = org.apache.xerces.impl.dv.a.getInstance("org.apache.xerces.impl.dv.dtd.XML11DTDDVFactoryImpl");
        ob.c cVar = new ob.c();
        this.F = cVar;
        q(cVar);
        pb.d dVar = new pb.d();
        this.G = dVar;
        q(dVar);
        ob.f fVar = new ob.f();
        this.B = fVar;
        q(fVar);
        pb.f fVar2 = new pb.f();
        this.D = fVar2;
        q(fVar2);
        this.O = true;
    }

    public void A(Locale locale) {
        this.f27964j = locale;
        this.I.m(locale);
    }

    @Override // hc.l, kc.b, kc.m
    public Object a(String str) {
        return "http://apache.org/xml/properties/locale".equals(str) ? getLocale() : super.a(str);
    }

    @Override // hc.l, kc.m
    public void b(String str, Object obj) {
        this.f27973s = true;
        if ("http://apache.org/xml/properties/locale".equals(str)) {
            A((Locale) obj);
        }
        int size = this.f27965k.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((kc.a) this.f27965k.get(i10)).b(str, obj);
        }
        int size2 = this.f27967m.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((kc.a) this.f27967m.get(i11)).b(str, obj);
        }
        int size3 = this.f27966l.size();
        for (int i12 = 0; i12 < size3; i12++) {
            try {
                ((kc.a) this.f27966l.get(i12)).b(str, obj);
            } catch (Exception unused) {
            }
        }
        super.b(str, obj);
    }

    @Override // kc.m
    public void c(ic.f fVar) {
        this.f27969o = fVar;
    }

    @Override // kc.m
    public void d(ic.e eVar) {
        this.f27970p = eVar;
    }

    @Override // hc.l, kc.b, kc.m
    public boolean e(String str) {
        return str.equals("http://apache.org/xml/features/internal/parser-settings") ? this.f27973s : super.e(str);
    }

    @Override // hc.l, kc.m
    public void f(String str, boolean z10) {
        this.f27973s = true;
        int size = this.f27965k.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((kc.a) this.f27965k.get(i10)).f(str, z10);
        }
        int size2 = this.f27967m.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((kc.a) this.f27967m.get(i11)).f(str, z10);
        }
        int size3 = this.f27966l.size();
        for (int i12 = 0; i12 < size3; i12++) {
            try {
                ((kc.a) this.f27966l.get(i12)).f(str, z10);
            } catch (Exception unused) {
            }
        }
        super.f(str, z10);
    }

    @Override // kc.m
    public Locale getLocale() {
        return this.f27964j;
    }

    @Override // kc.m
    public void h(kc.k kVar) {
        if (this.f27972r) {
            throw new ic.k("FWK005 parse may not be called while parsing.");
        }
        this.f27972r = true;
        try {
            try {
                try {
                    z(kVar);
                    v(true);
                } catch (ic.k e10) {
                    throw e10;
                } catch (IOException e11) {
                    throw e11;
                }
            } catch (RuntimeException e12) {
                throw e12;
            } catch (Exception e13) {
                throw new ic.k(e13);
            }
        } finally {
            this.f27972r = false;
            r();
        }
    }

    @Override // kc.m
    public void i(ic.g gVar) {
        this.f27968n = gVar;
        kc.h hVar = this.f27971q;
        if (hVar != null) {
            hVar.i(gVar);
            ic.g gVar2 = this.f27968n;
            if (gVar2 != null) {
                gVar2.B(this.f27971q);
            }
        }
    }

    @Override // kc.m
    public void j(kc.i iVar) {
        this.f28779b.put("http://apache.org/xml/properties/internal/entity-resolver", iVar);
    }

    @Override // hc.l
    protected void l(String str) {
        if (str.startsWith("http://apache.org/xml/features/")) {
            int length = str.length() - 31;
            if (length == 18 && str.endsWith("validation/dynamic")) {
                return;
            }
            if (length == 35 && str.endsWith("validation/default-attribute-values")) {
                throw new kc.c((short) 1, str);
            }
            if (length == 34 && str.endsWith("validation/validate-content-models")) {
                throw new kc.c((short) 1, str);
            }
            if (length == 30 && str.endsWith("nonvalidating/load-dtd-grammar")) {
                return;
            }
            if (length == 31 && str.endsWith("nonvalidating/load-external-dtd")) {
                return;
            }
            if (length == 29 && str.endsWith("validation/validate-datatypes")) {
                throw new kc.c((short) 1, str);
            }
            if (length == 17 && str.endsWith("validation/schema")) {
                return;
            }
            if (length == 31 && str.endsWith("validation/schema-full-checking")) {
                return;
            }
            if (length == 34 && str.endsWith("validation/schema/normalized-value")) {
                return;
            }
            if (length == 33 && str.endsWith("validation/schema/element-default")) {
                return;
            }
            if (length == 24 && str.endsWith("internal/parser-settings")) {
                throw new kc.c((short) 1, str);
            }
        }
        super.l(str);
    }

    @Override // hc.l
    protected void m(String str) {
        if (str.startsWith("http://apache.org/xml/properties/")) {
            int length = str.length() - 33;
            if (length == 20 && str.endsWith("internal/dtd-scanner")) {
                return;
            }
            if (length == 30 && str.endsWith("schema/external-schemaLocation")) {
                return;
            }
            if (length == 41 && str.endsWith("schema/external-noNamespaceSchemaLocation")) {
                return;
            }
        }
        if (str.startsWith("http://java.sun.com/xml/jaxp/properties/") && str.length() - 40 == 12 && str.endsWith("schemaSource")) {
            return;
        }
        if (str.startsWith("http://xml.org/sax/properties/") && str.length() - 30 == 10 && str.endsWith("xml-string")) {
            throw new kc.c((short) 1, str);
        }
        super.m(str);
    }

    protected void n(kc.a aVar) {
        if (this.f27967m.contains(aVar)) {
            return;
        }
        this.f27967m.add(aVar);
        p(aVar);
    }

    protected void o(kc.a aVar) {
        if (this.f27965k.contains(aVar)) {
            return;
        }
        this.f27965k.add(aVar);
        p(aVar);
    }

    protected void p(kc.a aVar) {
        String[] N = aVar.N();
        k(N);
        String[] M = aVar.M();
        g(M);
        if (N != null) {
            for (String str : N) {
                Boolean n10 = aVar.n(str);
                if (n10 != null && !this.f28781d.containsKey(str)) {
                    this.f28781d.put(str, n10);
                    this.f27973s = true;
                }
            }
        }
        if (M != null) {
            for (String str2 : M) {
                Object F = aVar.F(str2);
                if (F != null && !this.f28779b.containsKey(str2)) {
                    this.f28779b.put(str2, F);
                    this.f27973s = true;
                }
            }
        }
    }

    protected void q(kc.a aVar) {
        if (this.f27966l.contains(aVar)) {
            return;
        }
        this.f27966l.add(aVar);
        p(aVar);
    }

    public void r() {
        this.J.k();
    }

    protected void s() {
        pb.l lVar;
        org.apache.xerces.impl.dv.a aVar = this.M;
        org.apache.xerces.impl.dv.a aVar2 = this.f27974t;
        if (aVar != aVar2) {
            this.M = aVar2;
            b("http://apache.org/xml/properties/internal/datatype-validator-factory", aVar2);
        }
        kc.e eVar = this.N;
        kc.e eVar2 = this.f27979y;
        if (eVar != eVar2) {
            this.N = eVar2;
            b("http://apache.org/xml/properties/internal/dtd-scanner", eVar2);
            b("http://apache.org/xml/properties/internal/dtd-processor", this.f27980z);
        }
        this.f27979y.c(this.f27980z);
        this.f27980z.o(this.f27979y);
        this.f27980z.c(this.f27969o);
        ic.f fVar = this.f27969o;
        if (fVar != null) {
            fVar.o(this.f27980z);
        }
        this.f27979y.d(this.f27980z);
        this.f27980z.s(this.f27979y);
        this.f27980z.d(this.f27970p);
        ic.e eVar3 = this.f27970p;
        if (eVar3 != null) {
            eVar3.s(this.f27980z);
        }
        Object obj = this.f28781d.get("http://xml.org/sax/features/namespaces");
        Boolean bool = Boolean.TRUE;
        if (obj == bool) {
            kc.g gVar = this.L;
            o oVar = this.f27975u;
            if (gVar != oVar) {
                this.L = oVar;
                b("http://apache.org/xml/properties/internal/document-scanner", oVar);
                b("http://apache.org/xml/properties/internal/validator/dtd", this.f27977w);
            }
            this.f27975u.q0(this.f27977w);
            this.f27975u.i(this.f27977w);
            this.f27977w.B(this.f27975u);
            this.f27977w.i(this.f27968n);
            ic.g gVar2 = this.f27968n;
            if (gVar2 != null) {
                gVar2.B(this.f27977w);
            }
            lVar = this.f27977w;
        } else {
            if (this.f27976v == null) {
                this.f27976v = new ob.i();
                this.f27978x = new pb.l();
                o(this.f27976v);
                o(this.f27978x);
            }
            kc.g gVar3 = this.L;
            ob.i iVar = this.f27976v;
            if (gVar3 != iVar) {
                this.L = iVar;
                b("http://apache.org/xml/properties/internal/document-scanner", iVar);
                b("http://apache.org/xml/properties/internal/validator/dtd", this.f27978x);
            }
            this.f27976v.i(this.f27978x);
            this.f27978x.B(this.f27976v);
            this.f27978x.i(this.f27968n);
            ic.g gVar4 = this.f27968n;
            if (gVar4 != null) {
                gVar4.B(this.f27978x);
            }
            lVar = this.f27978x;
        }
        this.f27971q = lVar;
        if (this.f28781d.get("http://apache.org/xml/features/validation/schema") == bool) {
            if (this.K == null) {
                wb.k kVar = new wb.k();
                this.K = kVar;
                b("http://apache.org/xml/properties/internal/validator/schema", kVar);
                n(this.K);
                this.K.r(this);
                if (this.I.e("http://www.w3.org/TR/xml-schema-1") == null) {
                    this.I.g("http://www.w3.org/TR/xml-schema-1", new x());
                }
            }
            this.f27971q.i(this.K);
            this.K.B(this.f27971q);
            this.K.i(this.f27968n);
            ic.g gVar5 = this.f27968n;
            if (gVar5 != null) {
                gVar5.B(this.K);
            }
            this.f27971q = this.K;
        }
    }

    protected void t() {
        kc.h hVar;
        org.apache.xerces.impl.dv.a aVar = this.M;
        org.apache.xerces.impl.dv.a aVar2 = this.A;
        if (aVar != aVar2) {
            this.M = aVar2;
            b("http://apache.org/xml/properties/internal/datatype-validator-factory", aVar2);
        }
        kc.e eVar = this.N;
        ob.c cVar = this.F;
        if (eVar != cVar) {
            this.N = cVar;
            b("http://apache.org/xml/properties/internal/dtd-scanner", cVar);
            b("http://apache.org/xml/properties/internal/dtd-processor", this.G);
        }
        this.F.c(this.G);
        this.G.o(this.F);
        this.G.c(this.f27969o);
        ic.f fVar = this.f27969o;
        if (fVar != null) {
            fVar.o(this.G);
        }
        this.F.d(this.G);
        this.G.s(this.F);
        this.G.d(this.f27970p);
        ic.e eVar2 = this.f27970p;
        if (eVar2 != null) {
            eVar2.s(this.G);
        }
        Object obj = this.f28781d.get("http://xml.org/sax/features/namespaces");
        Boolean bool = Boolean.TRUE;
        if (obj == bool) {
            kc.g gVar = this.L;
            ob.f fVar2 = this.B;
            if (gVar != fVar2) {
                this.L = fVar2;
                b("http://apache.org/xml/properties/internal/document-scanner", fVar2);
                b("http://apache.org/xml/properties/internal/validator/dtd", this.D);
            }
            this.B.q0(this.D);
            this.B.i(this.D);
            this.D.B(this.B);
            this.D.i(this.f27968n);
            ic.g gVar2 = this.f27968n;
            if (gVar2 != null) {
                gVar2.B(this.D);
            }
            hVar = this.D;
        } else {
            if (this.C == null) {
                ob.d dVar = new ob.d();
                this.C = dVar;
                q(dVar);
                pb.e eVar3 = new pb.e();
                this.E = eVar3;
                q(eVar3);
            }
            kc.g gVar3 = this.L;
            ob.d dVar2 = this.C;
            if (gVar3 != dVar2) {
                this.L = dVar2;
                b("http://apache.org/xml/properties/internal/document-scanner", dVar2);
                b("http://apache.org/xml/properties/internal/validator/dtd", this.E);
            }
            this.C.i(this.E);
            this.E.B(this.C);
            this.E.i(this.f27968n);
            ic.g gVar4 = this.f27968n;
            if (gVar4 != null) {
                gVar4.B(this.E);
            }
            hVar = this.E;
        }
        this.f27971q = hVar;
        if (this.f28781d.get("http://apache.org/xml/features/validation/schema") == bool) {
            if (this.K == null) {
                wb.k kVar = new wb.k();
                this.K = kVar;
                b("http://apache.org/xml/properties/internal/validator/schema", kVar);
                n(this.K);
                this.K.r(this);
                if (this.I.e("http://www.w3.org/TR/xml-schema-1") == null) {
                    this.I.g("http://www.w3.org/TR/xml-schema-1", new x());
                }
            }
            this.f27971q.i(this.K);
            this.K.B(this.f27971q);
            this.K.i(this.f27968n);
            ic.g gVar5 = this.f27968n;
            if (gVar5 != null) {
                gVar5.B(this.K);
            }
            this.f27971q = this.K;
        }
    }

    public boolean v(boolean z10) {
        if (this.f27961g != null) {
            try {
                this.f27962h.d();
                this.f27963i.c(this);
                x();
                short a10 = this.f27963i.a(this.f27961g);
                if (a10 == 1) {
                    s();
                    w();
                } else {
                    if (a10 != 2) {
                        return false;
                    }
                    u();
                    t();
                    y();
                }
                this.f27973s = false;
                this.f27963i.d((ob.k) this.L, a10);
                this.f27961g = null;
            } catch (ic.k e10) {
                throw e10;
            } catch (IOException e11) {
                throw e11;
            } catch (RuntimeException e12) {
                throw e12;
            } catch (Exception e13) {
                throw new ic.k(e13);
            }
        }
        try {
            return this.L.m(z10);
        } catch (ic.k e14) {
            throw e14;
        } catch (IOException e15) {
            throw e15;
        } catch (RuntimeException e16) {
            throw e16;
        } catch (Exception e17) {
            throw new ic.k(e17);
        }
    }

    protected void w() {
        int size = this.f27965k.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((kc.a) this.f27965k.get(i10)).r(this);
        }
    }

    protected void x() {
        int size = this.f27967m.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((kc.a) this.f27967m.get(i10)).r(this);
        }
    }

    protected void y() {
        int size = this.f27966l.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((kc.a) this.f27966l.get(i10)).r(this);
        }
    }

    public void z(kc.k kVar) {
        this.f27961g = kVar;
    }

    public l(q qVar, jc.d dVar, kc.b bVar) {
        super(bVar);
        this.f27972r = false;
        this.f27973s = false;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = null;
        this.E = null;
        this.F = null;
        this.G = null;
        this.O = false;
        this.f27965k = new ArrayList();
        this.f27966l = new ArrayList();
        this.f27967m = new ArrayList();
        this.f28780c = new ArrayList();
        this.f28778a = new ArrayList();
        this.f28781d = new HashMap();
        this.f28779b = new HashMap();
        k(new String[]{"http://apache.org/xml/features/continue-after-fatal-error", "http://apache.org/xml/features/nonvalidating/load-external-dtd", "http://xml.org/sax/features/validation", "http://xml.org/sax/features/namespaces", "http://apache.org/xml/features/validation/schema/normalized-value", "http://apache.org/xml/features/validation/schema/element-default", "http://apache.org/xml/features/validation/schema/augment-psvi", "http://apache.org/xml/features/generate-synthetic-annotations", "http://apache.org/xml/features/validate-annotations", "http://apache.org/xml/features/honour-all-schemaLocations", "http://apache.org/xml/features/namespace-growth", "http://apache.org/xml/features/internal/tolerate-duplicates", "http://apache.org/xml/features/validation/schema/ignore-xsi-type-until-elemdecl", "http://apache.org/xml/features/validation/id-idref-checking", "http://apache.org/xml/features/validation/identity-constraint-checking", "http://apache.org/xml/features/validation/unparsed-entity-checking", "http://apache.org/xml/features/internal/validation/schema/use-grammar-pool-only", "http://apache.org/xml/features/validation/schema", "http://apache.org/xml/features/validation/schema-full-checking", "http://xml.org/sax/features/external-general-entities", "http://xml.org/sax/features/external-parameter-entities", "http://apache.org/xml/features/internal/parser-settings"});
        HashMap hashMap = this.f28781d;
        Boolean bool = Boolean.FALSE;
        hashMap.put("http://xml.org/sax/features/validation", bool);
        HashMap hashMap2 = this.f28781d;
        Boolean bool2 = Boolean.TRUE;
        hashMap2.put("http://xml.org/sax/features/namespaces", bool2);
        this.f28781d.put("http://xml.org/sax/features/external-general-entities", bool2);
        this.f28781d.put("http://xml.org/sax/features/external-parameter-entities", bool2);
        this.f28781d.put("http://apache.org/xml/features/continue-after-fatal-error", bool);
        this.f28781d.put("http://apache.org/xml/features/nonvalidating/load-external-dtd", bool2);
        this.f28781d.put("http://apache.org/xml/features/validation/schema/element-default", bool2);
        this.f28781d.put("http://apache.org/xml/features/validation/schema/normalized-value", bool2);
        this.f28781d.put("http://apache.org/xml/features/validation/schema/augment-psvi", bool2);
        this.f28781d.put("http://apache.org/xml/features/generate-synthetic-annotations", bool);
        this.f28781d.put("http://apache.org/xml/features/validate-annotations", bool);
        this.f28781d.put("http://apache.org/xml/features/honour-all-schemaLocations", bool);
        this.f28781d.put("http://apache.org/xml/features/namespace-growth", bool);
        this.f28781d.put("http://apache.org/xml/features/internal/tolerate-duplicates", bool);
        this.f28781d.put("http://apache.org/xml/features/validation/schema/ignore-xsi-type-until-elemdecl", bool);
        this.f28781d.put("http://apache.org/xml/features/validation/id-idref-checking", bool2);
        this.f28781d.put("http://apache.org/xml/features/validation/identity-constraint-checking", bool2);
        this.f28781d.put("http://apache.org/xml/features/validation/unparsed-entity-checking", bool2);
        this.f28781d.put("http://apache.org/xml/features/internal/validation/schema/use-grammar-pool-only", bool);
        this.f28781d.put("http://apache.org/xml/features/internal/parser-settings", bool2);
        g(new String[]{"http://apache.org/xml/properties/internal/symbol-table", "http://apache.org/xml/properties/internal/error-handler", "http://apache.org/xml/properties/internal/entity-resolver", "http://apache.org/xml/properties/internal/error-reporter", "http://apache.org/xml/properties/internal/entity-manager", "http://apache.org/xml/properties/internal/document-scanner", "http://apache.org/xml/properties/internal/dtd-scanner", "http://apache.org/xml/properties/internal/dtd-processor", "http://apache.org/xml/properties/internal/validator/dtd", "http://apache.org/xml/properties/internal/datatype-validator-factory", "http://apache.org/xml/properties/internal/validation-manager", "http://apache.org/xml/properties/internal/validator/schema", "http://xml.org/sax/properties/xml-string", "http://apache.org/xml/properties/internal/grammar-pool", "http://java.sun.com/xml/jaxp/properties/schemaSource", "http://java.sun.com/xml/jaxp/properties/schemaLanguage", "http://apache.org/xml/properties/schema/external-schemaLocation", "http://apache.org/xml/properties/schema/external-noNamespaceSchemaLocation", "http://apache.org/xml/properties/locale", "http://apache.org/xml/properties/validation/schema/root-type-definition", "http://apache.org/xml/properties/validation/schema/root-element-declaration", "http://apache.org/xml/properties/internal/validation/schema/dv-factory"});
        q qVar2 = qVar == null ? new q() : qVar;
        this.f27960f = qVar2;
        this.f28779b.put("http://apache.org/xml/properties/internal/symbol-table", qVar2);
        this.H = dVar;
        if (dVar != null) {
            this.f28779b.put("http://apache.org/xml/properties/internal/grammar-pool", dVar);
        }
        ob.l lVar = new ob.l();
        this.J = lVar;
        this.f28779b.put("http://apache.org/xml/properties/internal/entity-manager", lVar);
        n(this.J);
        n nVar = new n();
        this.I = nVar;
        nVar.l(this.J.C());
        this.f28779b.put("http://apache.org/xml/properties/internal/error-reporter", this.I);
        n(this.I);
        o oVar = new o();
        this.f27975u = oVar;
        this.f28779b.put("http://apache.org/xml/properties/internal/document-scanner", oVar);
        o(oVar);
        ob.g gVar = new ob.g();
        this.f27979y = gVar;
        this.f28779b.put("http://apache.org/xml/properties/internal/dtd-scanner", gVar);
        o(gVar);
        pb.k kVar = new pb.k();
        this.f27980z = kVar;
        this.f28779b.put("http://apache.org/xml/properties/internal/dtd-processor", kVar);
        o(kVar);
        p pVar = new p();
        this.f27977w = pVar;
        this.f28779b.put("http://apache.org/xml/properties/internal/validator/dtd", pVar);
        o(pVar);
        org.apache.xerces.impl.dv.a aVar = org.apache.xerces.impl.dv.a.getInstance();
        this.f27974t = aVar;
        this.f28779b.put("http://apache.org/xml/properties/internal/datatype-validator-factory", aVar);
        ub.c cVar = new ub.c();
        this.f27962h = cVar;
        this.f28779b.put("http://apache.org/xml/properties/internal/validation-manager", cVar);
        this.f27963i = new r();
        if (this.I.e("http://www.w3.org/TR/1998/REC-xml-19980210") == null) {
            tb.a aVar2 = new tb.a();
            this.I.g("http://www.w3.org/TR/1998/REC-xml-19980210", aVar2);
            this.I.g("http://www.w3.org/TR/1999/REC-xml-names-19990114", aVar2);
        }
        try {
            A(Locale.getDefault());
        } catch (ic.k unused) {
        }
        this.f27973s = false;
    }
}
