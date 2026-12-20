package zb;

import hc.q;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import ob.n;
import ob.o;
import ob.r;
import wb.x;

/* loaded from: classes3.dex */
public class l extends fc.d {
    protected final ub.c A;
    protected boolean B;
    protected boolean C;
    private boolean D;

    /* renamed from: m, reason: collision with root package name */
    protected final org.apache.xerces.impl.dv.a f37037m;

    /* renamed from: n, reason: collision with root package name */
    protected final o f37038n;

    /* renamed from: o, reason: collision with root package name */
    protected final ob.g f37039o;

    /* renamed from: p, reason: collision with root package name */
    protected org.apache.xerces.impl.dv.a f37040p;

    /* renamed from: q, reason: collision with root package name */
    protected ob.f f37041q;

    /* renamed from: r, reason: collision with root package name */
    protected ob.c f37042r;

    /* renamed from: s, reason: collision with root package name */
    protected org.apache.xerces.impl.dv.a f37043s;

    /* renamed from: t, reason: collision with root package name */
    protected kc.g f37044t;

    /* renamed from: u, reason: collision with root package name */
    protected kc.e f37045u;

    /* renamed from: v, reason: collision with root package name */
    protected jc.d f37046v;

    /* renamed from: w, reason: collision with root package name */
    protected final r f37047w;

    /* renamed from: x, reason: collision with root package name */
    protected final n f37048x;

    /* renamed from: y, reason: collision with root package name */
    protected final ob.l f37049y;

    /* renamed from: z, reason: collision with root package name */
    protected kc.k f37050z;

    public l() {
        this(null, null, null);
    }

    private void r(kc.a aVar) {
        String[] N = aVar.N();
        k(N);
        String[] M = aVar.M();
        g(M);
        if (N != null) {
            for (String str : N) {
                Boolean n10 = aVar.n(str);
                if (n10 != null && !this.f28781d.containsKey(str)) {
                    this.f28781d.put(str, n10);
                    this.C = true;
                }
            }
        }
        if (M != null) {
            for (String str2 : M) {
                Object F = aVar.F(str2);
                if (F != null && !this.f28779b.containsKey(str2)) {
                    this.f28779b.put(str2, F);
                    this.C = true;
                }
            }
        }
    }

    private void v() {
        if (this.D) {
            return;
        }
        this.f37040p = org.apache.xerces.impl.dv.a.getInstance("org.apache.xerces.impl.dv.dtd.XML11DTDDVFactoryImpl");
        ob.c cVar = new ob.c();
        this.f37042r = cVar;
        r(cVar);
        ob.f fVar = new ob.f();
        this.f37041q = fVar;
        r(fVar);
        this.D = true;
    }

    public void A(kc.k kVar) {
        this.f37050z = kVar;
    }

    @Override // hc.l, kc.b, kc.m
    public Object a(String str) {
        return "http://apache.org/xml/properties/locale".equals(str) ? getLocale() : super.a(str);
    }

    @Override // fc.d, hc.l, kc.m
    public void b(String str, Object obj) {
        this.C = true;
        if ("http://apache.org/xml/properties/locale".equals(str)) {
            q((Locale) obj);
        }
        this.f37038n.b(str, obj);
        this.f37039o.b(str, obj);
        if (this.D) {
            try {
                this.f37042r.b(str, obj);
            } catch (Exception unused) {
            }
            try {
                this.f37041q.b(str, obj);
            } catch (Exception unused2) {
            }
        }
        super.b(str, obj);
    }

    @Override // hc.l, kc.b, kc.m
    public boolean e(String str) {
        return str.equals("http://apache.org/xml/features/internal/parser-settings") ? this.C : super.e(str);
    }

    @Override // fc.d, hc.l, kc.m
    public void f(String str, boolean z10) {
        this.C = true;
        this.f37038n.f(str, z10);
        this.f37039o.f(str, z10);
        if (this.D) {
            try {
                this.f37042r.f(str, z10);
            } catch (Exception unused) {
            }
            try {
                this.f37041q.f(str, z10);
            } catch (Exception unused2) {
            }
        }
        super.f(str, z10);
    }

    @Override // kc.m
    public void h(kc.k kVar) {
        if (this.B) {
            throw new ic.k("FWK005 parse may not be called while parsing.");
        }
        this.B = true;
        try {
            try {
                try {
                    A(kVar);
                    w(true);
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
            this.B = false;
            s();
        }
    }

    @Override // fc.d, hc.l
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
        }
        super.l(str);
    }

    @Override // fc.d, hc.l
    protected void m(String str) {
        if (str.startsWith("http://apache.org/xml/properties/") && str.length() - 33 == 20 && str.endsWith("internal/dtd-scanner")) {
            return;
        }
        if (str.startsWith("http://java.sun.com/xml/jaxp/properties/") && str.length() - 40 == 12 && str.endsWith("schemaSource")) {
            return;
        }
        super.m(str);
    }

    @Override // fc.d
    public void o() {
        super.o();
    }

    @Override // fc.d
    public void q(Locale locale) {
        super.q(locale);
        this.f37048x.m(locale);
    }

    public void s() {
        this.f37049y.k();
    }

    protected void t() {
        org.apache.xerces.impl.dv.a aVar = this.f37043s;
        org.apache.xerces.impl.dv.a aVar2 = this.f37037m;
        if (aVar != aVar2) {
            this.f37043s = aVar2;
            b("http://apache.org/xml/properties/internal/datatype-validator-factory", aVar2);
        }
        kc.g gVar = this.f37044t;
        o oVar = this.f37038n;
        if (gVar != oVar) {
            this.f37044t = oVar;
            b("http://apache.org/xml/properties/internal/document-scanner", oVar);
        }
        this.f37038n.i(this.f27932i);
        ic.g gVar2 = this.f27932i;
        if (gVar2 != null) {
            gVar2.B(this.f37038n);
        }
        this.f27935l = this.f37038n;
        kc.e eVar = this.f37045u;
        ob.g gVar3 = this.f37039o;
        if (eVar != gVar3) {
            this.f37045u = gVar3;
            b("http://apache.org/xml/properties/internal/dtd-scanner", gVar3);
        }
        this.f37039o.c(this.f27933j);
        ic.f fVar = this.f27933j;
        if (fVar != null) {
            fVar.o(this.f37039o);
        }
        this.f37039o.d(this.f27934k);
        ic.e eVar2 = this.f27934k;
        if (eVar2 != null) {
            eVar2.s(this.f37039o);
        }
    }

    protected void u() {
        org.apache.xerces.impl.dv.a aVar = this.f37043s;
        org.apache.xerces.impl.dv.a aVar2 = this.f37040p;
        if (aVar != aVar2) {
            this.f37043s = aVar2;
            b("http://apache.org/xml/properties/internal/datatype-validator-factory", aVar2);
        }
        kc.g gVar = this.f37044t;
        ob.f fVar = this.f37041q;
        if (gVar != fVar) {
            this.f37044t = fVar;
            b("http://apache.org/xml/properties/internal/document-scanner", fVar);
        }
        this.f37041q.i(this.f27932i);
        ic.g gVar2 = this.f27932i;
        if (gVar2 != null) {
            gVar2.B(this.f37041q);
        }
        this.f27935l = this.f37041q;
        kc.e eVar = this.f37045u;
        ob.c cVar = this.f37042r;
        if (eVar != cVar) {
            this.f37045u = cVar;
            b("http://apache.org/xml/properties/internal/dtd-scanner", cVar);
        }
        this.f37042r.c(this.f27933j);
        ic.f fVar2 = this.f27933j;
        if (fVar2 != null) {
            fVar2.o(this.f37042r);
        }
        this.f37042r.d(this.f27934k);
        ic.e eVar2 = this.f27934k;
        if (eVar2 != null) {
            eVar2.s(this.f37042r);
        }
    }

    public boolean w(boolean z10) {
        if (this.f37050z != null) {
            try {
                this.A.d();
                this.f37047w.c(this);
                o();
                short a10 = this.f37047w.a(this.f37050z);
                if (a10 == 1) {
                    t();
                    y();
                } else {
                    if (a10 != 2) {
                        return false;
                    }
                    v();
                    u();
                    z();
                }
                this.C = false;
                this.f37047w.d((ob.k) this.f37044t, a10);
                this.f37050z = null;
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
            return this.f37044t.m(z10);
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

    public void x() {
    }

    protected final void y() {
        this.f37038n.r(this);
        this.f37039o.r(this);
    }

    protected final void z() {
        this.f37041q.r(this);
        this.f37042r.r(this);
    }

    public l(q qVar, jc.d dVar, kc.b bVar) {
        super(qVar, bVar);
        this.f37040p = null;
        this.f37041q = null;
        this.f37042r = null;
        this.B = false;
        this.C = false;
        this.D = false;
        k(new String[]{"http://apache.org/xml/features/internal/parser-settings", "http://apache.org/xml/features/validation/warn-on-duplicate-attdef", "http://apache.org/xml/features/validation/warn-on-undeclared-elemdef", "http://apache.org/xml/features/allow-java-encodings", "http://apache.org/xml/features/continue-after-fatal-error", "http://apache.org/xml/features/nonvalidating/load-external-dtd", "http://apache.org/xml/features/scanner/notify-builtin-refs", "http://apache.org/xml/features/scanner/notify-char-refs", "http://apache.org/xml/features/generate-synthetic-annotations"});
        HashMap hashMap = this.f28781d;
        Boolean bool = Boolean.TRUE;
        hashMap.put("http://apache.org/xml/features/internal/parser-settings", bool);
        HashMap hashMap2 = this.f28781d;
        Boolean bool2 = Boolean.FALSE;
        hashMap2.put("http://apache.org/xml/features/validation/warn-on-duplicate-attdef", bool2);
        this.f28781d.put("http://apache.org/xml/features/validation/warn-on-undeclared-elemdef", bool2);
        this.f28781d.put("http://apache.org/xml/features/allow-java-encodings", bool2);
        this.f28781d.put("http://apache.org/xml/features/continue-after-fatal-error", bool2);
        this.f28781d.put("http://apache.org/xml/features/nonvalidating/load-external-dtd", bool);
        this.f28781d.put("http://apache.org/xml/features/scanner/notify-builtin-refs", bool2);
        this.f28781d.put("http://apache.org/xml/features/scanner/notify-char-refs", bool2);
        this.f28781d.put("http://apache.org/xml/features/generate-synthetic-annotations", bool2);
        g(new String[]{"http://apache.org/xml/properties/internal/error-reporter", "http://apache.org/xml/properties/internal/entity-manager", "http://apache.org/xml/properties/internal/document-scanner", "http://apache.org/xml/properties/internal/dtd-scanner", "http://apache.org/xml/properties/internal/validator/dtd", "http://apache.org/xml/properties/internal/namespace-binder", "http://apache.org/xml/properties/internal/grammar-pool", "http://apache.org/xml/properties/internal/datatype-validator-factory", "http://apache.org/xml/properties/internal/validation-manager", "http://apache.org/xml/features/generate-synthetic-annotations", "http://apache.org/xml/properties/locale"});
        this.f37046v = dVar;
        if (dVar != null) {
            b("http://apache.org/xml/properties/internal/grammar-pool", dVar);
        }
        ob.l lVar = new ob.l();
        this.f37049y = lVar;
        this.f28779b.put("http://apache.org/xml/properties/internal/entity-manager", lVar);
        n(lVar);
        n nVar = new n();
        this.f37048x = nVar;
        nVar.l(lVar.C());
        this.f28779b.put("http://apache.org/xml/properties/internal/error-reporter", nVar);
        n(nVar);
        o oVar = new o();
        this.f37038n = oVar;
        this.f28779b.put("http://apache.org/xml/properties/internal/document-scanner", oVar);
        r(oVar);
        ob.g gVar = new ob.g();
        this.f37039o = gVar;
        this.f28779b.put("http://apache.org/xml/properties/internal/dtd-scanner", gVar);
        r(gVar);
        org.apache.xerces.impl.dv.a aVar = org.apache.xerces.impl.dv.a.getInstance();
        this.f37037m = aVar;
        this.f28779b.put("http://apache.org/xml/properties/internal/datatype-validator-factory", aVar);
        ub.c cVar = new ub.c();
        this.A = cVar;
        this.f28779b.put("http://apache.org/xml/properties/internal/validation-manager", cVar);
        this.f37047w = new r();
        if (nVar.e("http://www.w3.org/TR/1998/REC-xml-19980210") == null) {
            tb.a aVar2 = new tb.a();
            nVar.g("http://www.w3.org/TR/1998/REC-xml-19980210", aVar2);
            nVar.g("http://www.w3.org/TR/1999/REC-xml-names-19990114", aVar2);
        }
        if (nVar.e("http://www.w3.org/TR/xml-schema-1") == null) {
            nVar.g("http://www.w3.org/TR/xml-schema-1", new x());
        }
        try {
            q(Locale.getDefault());
        } catch (ic.k unused) {
        }
    }
}
