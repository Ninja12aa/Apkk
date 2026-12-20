package fc;

import hc.q;
import java.io.IOException;
import java.util.Locale;
import ob.n;
import ob.p;

/* loaded from: classes3.dex */
public abstract class f extends d {

    /* renamed from: m, reason: collision with root package name */
    protected jc.d f27936m;

    /* renamed from: n, reason: collision with root package name */
    protected org.apache.xerces.impl.dv.a f27937n;

    /* renamed from: o, reason: collision with root package name */
    protected n f27938o;

    /* renamed from: p, reason: collision with root package name */
    protected ob.l f27939p;

    /* renamed from: q, reason: collision with root package name */
    protected kc.g f27940q;

    /* renamed from: r, reason: collision with root package name */
    protected kc.k f27941r;

    /* renamed from: s, reason: collision with root package name */
    protected kc.e f27942s;

    /* renamed from: t, reason: collision with root package name */
    protected pb.k f27943t;

    /* renamed from: u, reason: collision with root package name */
    protected pb.l f27944u;

    /* renamed from: v, reason: collision with root package name */
    protected p f27945v;

    /* renamed from: w, reason: collision with root package name */
    protected ub.c f27946w;

    /* renamed from: x, reason: collision with root package name */
    protected boolean f27947x;

    public f(q qVar, jc.d dVar, kc.b bVar) {
        super(qVar, bVar);
        this.f27947x = false;
        k(new String[]{"http://apache.org/xml/features/continue-after-fatal-error", "http://apache.org/xml/features/nonvalidating/load-external-dtd"});
        f("http://apache.org/xml/features/continue-after-fatal-error", false);
        f("http://apache.org/xml/features/nonvalidating/load-external-dtd", true);
        g(new String[]{"http://apache.org/xml/properties/internal/error-reporter", "http://apache.org/xml/properties/internal/entity-manager", "http://apache.org/xml/properties/internal/document-scanner", "http://apache.org/xml/properties/internal/dtd-scanner", "http://apache.org/xml/properties/internal/dtd-processor", "http://apache.org/xml/properties/internal/validator/dtd", "http://apache.org/xml/properties/internal/namespace-binder", "http://apache.org/xml/properties/internal/grammar-pool", "http://apache.org/xml/properties/internal/datatype-validator-factory", "http://apache.org/xml/properties/internal/validation-manager", "http://java.sun.com/xml/jaxp/properties/schemaSource", "http://java.sun.com/xml/jaxp/properties/schemaLanguage", "http://apache.org/xml/properties/locale"});
        this.f27936m = dVar;
        if (dVar != null) {
            b("http://apache.org/xml/properties/internal/grammar-pool", dVar);
        }
        ob.l z10 = z();
        this.f27939p = z10;
        b("http://apache.org/xml/properties/internal/entity-manager", z10);
        n(this.f27939p);
        n A = A();
        this.f27938o = A;
        A.l(this.f27939p.C());
        b("http://apache.org/xml/properties/internal/error-reporter", this.f27938o);
        n(this.f27938o);
        kc.g y10 = y();
        this.f27940q = y10;
        b("http://apache.org/xml/properties/internal/document-scanner", y10);
        kc.g gVar = this.f27940q;
        if (gVar instanceof kc.a) {
            n((kc.a) gVar);
        }
        kc.e v10 = v();
        this.f27942s = v10;
        if (v10 != null) {
            b("http://apache.org/xml/properties/internal/dtd-scanner", v10);
            kc.e eVar = this.f27942s;
            if (eVar instanceof kc.a) {
                n((kc.a) eVar);
            }
        }
        pb.k u10 = u();
        this.f27943t = u10;
        if (u10 != null) {
            b("http://apache.org/xml/properties/internal/dtd-processor", u10);
            n(this.f27943t);
        }
        pb.l w10 = w();
        this.f27944u = w10;
        if (w10 != null) {
            b("http://apache.org/xml/properties/internal/validator/dtd", w10);
            n(this.f27944u);
        }
        p B = B();
        this.f27945v = B;
        if (B != null) {
            b("http://apache.org/xml/properties/internal/namespace-binder", B);
            n(this.f27945v);
        }
        org.apache.xerces.impl.dv.a x10 = x();
        this.f27937n = x10;
        if (x10 != null) {
            b("http://apache.org/xml/properties/internal/datatype-validator-factory", x10);
        }
        ub.c C = C();
        this.f27946w = C;
        if (C != null) {
            b("http://apache.org/xml/properties/internal/validation-manager", C);
        }
        if (this.f27938o.e("http://www.w3.org/TR/1998/REC-xml-19980210") == null) {
            tb.a aVar = new tb.a();
            this.f27938o.g("http://www.w3.org/TR/1998/REC-xml-19980210", aVar);
            this.f27938o.g("http://www.w3.org/TR/1999/REC-xml-names-19990114", aVar);
        }
        try {
            q(Locale.getDefault());
        } catch (ic.k unused) {
        }
    }

    protected n A() {
        return new n();
    }

    protected p B() {
        return new p();
    }

    protected ub.c C() {
        return new ub.c();
    }

    public boolean D(boolean z10) {
        if (this.f27941r != null) {
            try {
                o();
                this.f27940q.h(this.f27941r);
                this.f27941r = null;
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
            return this.f27940q.m(z10);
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

    public void E(kc.k kVar) {
        this.f27941r = kVar;
    }

    @Override // hc.l, kc.b, kc.m
    public Object a(String str) {
        return "http://apache.org/xml/properties/locale".equals(str) ? getLocale() : super.a(str);
    }

    @Override // fc.d, hc.l, kc.m
    public void b(String str, Object obj) {
        if ("http://apache.org/xml/properties/locale".equals(str)) {
            q((Locale) obj);
        }
        super.b(str, obj);
    }

    @Override // kc.m
    public void h(kc.k kVar) {
        if (this.f27947x) {
            throw new ic.k("FWK005 parse may not be called while parsing.");
        }
        this.f27947x = true;
        try {
            try {
                try {
                    E(kVar);
                    D(true);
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
            this.f27947x = false;
            r();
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
        super.m(str);
    }

    @Override // fc.d
    protected void o() {
        ub.c cVar = this.f27946w;
        if (cVar != null) {
            cVar.d();
        }
        t();
        super.o();
    }

    @Override // fc.d
    public void q(Locale locale) {
        super.q(locale);
        this.f27938o.m(locale);
    }

    public void r() {
        this.f27939p.k();
    }

    protected void s() {
        ic.e eVar;
        kc.d dVar;
        kc.e eVar2 = this.f27942s;
        if (eVar2 != null) {
            this.f28779b.put("http://apache.org/xml/properties/internal/dtd-scanner", eVar2);
            pb.k kVar = this.f27943t;
            if (kVar != null) {
                this.f28779b.put("http://apache.org/xml/properties/internal/dtd-processor", kVar);
                this.f27942s.c(this.f27943t);
                this.f27943t.o(this.f27942s);
                this.f27943t.c(this.f27933j);
                ic.f fVar = this.f27933j;
                if (fVar != null) {
                    fVar.o(this.f27943t);
                }
                this.f27942s.d(this.f27943t);
                this.f27943t.s(this.f27942s);
                this.f27943t.d(this.f27934k);
                eVar = this.f27934k;
                if (eVar == null) {
                    return;
                } else {
                    dVar = this.f27943t;
                }
            } else {
                this.f27942s.c(this.f27933j);
                ic.f fVar2 = this.f27933j;
                if (fVar2 != null) {
                    fVar2.o(this.f27942s);
                }
                this.f27942s.d(this.f27934k);
                eVar = this.f27934k;
                if (eVar == null) {
                    return;
                } else {
                    dVar = this.f27942s;
                }
            }
            eVar.s(dVar);
        }
    }

    protected void t() {
        kc.h hVar;
        p pVar;
        kc.h hVar2;
        pb.l lVar = this.f27944u;
        if (lVar != null) {
            this.f27940q.i(lVar);
            if (this.f28781d.get("http://xml.org/sax/features/namespaces") == Boolean.TRUE) {
                this.f27944u.i(this.f27945v);
                this.f27944u.B(this.f27940q);
                this.f27945v.i(this.f27932i);
                pVar = this.f27945v;
                hVar2 = this.f27944u;
                pVar.B(hVar2);
                hVar = this.f27945v;
            } else {
                this.f27944u.i(this.f27932i);
                this.f27944u.B(this.f27940q);
                hVar = this.f27944u;
            }
        } else if (this.f28781d.get("http://xml.org/sax/features/namespaces") == Boolean.TRUE) {
            this.f27940q.i(this.f27945v);
            this.f27945v.i(this.f27932i);
            pVar = this.f27945v;
            hVar2 = this.f27940q;
            pVar.B(hVar2);
            hVar = this.f27945v;
        } else {
            this.f27940q.i(this.f27932i);
            hVar = this.f27940q;
        }
        this.f27935l = hVar;
        s();
    }

    protected pb.k u() {
        return new pb.k();
    }

    protected kc.e v() {
        return new ob.g();
    }

    protected pb.l w() {
        return new pb.l();
    }

    protected org.apache.xerces.impl.dv.a x() {
        return org.apache.xerces.impl.dv.a.getInstance();
    }

    protected kc.g y() {
        return new ob.i();
    }

    protected ob.l z() {
        return new ob.l();
    }
}
