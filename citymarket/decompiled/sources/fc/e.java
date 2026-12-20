package fc;

import hc.n;
import hc.q;
import java.io.CharConversionException;
import java.io.IOException;

/* loaded from: classes3.dex */
public class e extends a {
    private static final String[] R = {"http://apache.org/xml/properties/internal/symbol-table", "http://apache.org/xml/properties/internal/grammar-pool"};
    protected boolean Q;

    public e() {
        this(null, null);
    }

    public void b(String str, Object obj) {
        try {
            this.f27982a.b(str, obj);
        } catch (kc.c e10) {
            String b10 = e10.b();
            if (e10.c() != 0) {
                throw new je.l(n.a(this.f27982a.getLocale(), "property-not-supported", new Object[]{b10}));
            }
            throw new je.k(n.a(this.f27982a.getLocale(), "property-not-recognized", new Object[]{b10}));
        }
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
            le.b bVar = new le.b();
            bVar.g(e10.e());
            bVar.h(e10.c());
            bVar.e(e10.d());
            bVar.d(e10.b());
            if (a10 != null) {
                throw new je.m(e10.getMessage(), bVar, a10);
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

    public je.f j0() {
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

    public je.g k0() {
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

    public boolean l0(String str) {
        try {
            return str.equals("http://xml.org/sax/features/use-entity-resolver2") ? this.Q : this.f27982a.e(str);
        } catch (kc.c e10) {
            String b10 = e10.b();
            if (e10.c() == 0) {
                throw new je.k(n.a(this.f27982a.getLocale(), "feature-not-recognized", new Object[]{b10}));
            }
            throw new je.l(n.a(this.f27982a.getLocale(), "feature-not-supported", new Object[]{b10}));
        }
    }

    public void m0(je.f fVar) {
        kc.m mVar;
        Object gVar;
        try {
            kc.i iVar = (kc.i) this.f27982a.a("http://apache.org/xml/properties/internal/entity-resolver");
            if (this.Q && (fVar instanceof ke.c)) {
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

    public void n0(je.g gVar) {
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

    public void o0(String str, boolean z10) {
        try {
            if (!str.equals("http://xml.org/sax/features/use-entity-resolver2")) {
                this.f27982a.f(str, z10);
            } else if (z10 != this.Q) {
                this.Q = z10;
                m0(j0());
            }
        } catch (kc.c e10) {
            String b10 = e10.b();
            if (e10.c() != 0) {
                throw new je.l(n.a(this.f27982a.getLocale(), "feature-not-supported", new Object[]{b10}));
            }
            throw new je.k(n.a(this.f27982a.getLocale(), "feature-not-recognized", new Object[]{b10}));
        }
    }

    public e(q qVar, jc.d dVar) {
        super((kc.m) g.a("org.apache.xerces.xni.parser.XMLParserConfiguration", "org.apache.xerces.parsers.XIncludeAwareParserConfiguration"));
        this.Q = true;
        this.f27982a.g(R);
        if (qVar != null) {
            this.f27982a.b("http://apache.org/xml/properties/internal/symbol-table", qVar);
        }
        if (dVar != null) {
            this.f27982a.b("http://apache.org/xml/properties/internal/grammar-pool", dVar);
        }
    }
}
