package cc;

import fc.h;
import hc.n;
import hc.o;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import je.g;
import je.j;
import je.k;
import je.l;

/* loaded from: classes3.dex */
public class e extends j9.f {

    /* renamed from: a, reason: collision with root package name */
    private final a f5933a;

    /* renamed from: b, reason: collision with root package name */
    private String f5934b;

    /* renamed from: c, reason: collision with root package name */
    private final kc.a f5935c;

    /* renamed from: d, reason: collision with root package name */
    private final kc.b f5936d;

    /* renamed from: e, reason: collision with root package name */
    private final ub.c f5937e;

    /* renamed from: f, reason: collision with root package name */
    private final f f5938f;

    /* renamed from: g, reason: collision with root package name */
    private final g f5939g;

    /* renamed from: h, reason: collision with root package name */
    private final je.f f5940h;

    public static class a extends h {
        private final HashMap D = new HashMap();
        private final HashMap E = new HashMap();
        private final e F;

        a(e eVar) {
            this.F = eVar;
        }

        private void o0() {
            try {
                this.F.f5935c.r(this.F.f5936d);
            } catch (kc.c e10) {
                throw new j(e10);
            }
        }

        private void r0(String str, boolean z10) {
            try {
                this.F.f5935c.f(str, z10);
            } catch (kc.c e10) {
                String b10 = e10.b();
                if (e10.c() != 0) {
                    throw new l(n.a(this.f27982a.getLocale(), "feature-not-supported", new Object[]{b10}));
                }
                throw new k(n.a(this.f27982a.getLocale(), "feature-not-recognized", new Object[]{b10}));
            }
        }

        private void s0(String str, Object obj) {
            try {
                this.F.f5935c.b(str, obj);
            } catch (kc.c e10) {
                String b10 = e10.b();
                if (e10.c() != 0) {
                    throw new l(n.a(this.f27982a.getLocale(), "property-not-supported", new Object[]{b10}));
                }
                throw new k(n.a(this.f27982a.getLocale(), "property-not-recognized", new Object[]{b10}));
            }
        }

        @Override // fc.b, je.n
        public synchronized void b(String str, Object obj) {
            try {
                if (str == null) {
                    throw new NullPointerException();
                }
                if (this.F != null) {
                    if ("http://java.sun.com/xml/jaxp/properties/schemaLanguage".equals(str)) {
                        e.c(this.F);
                        if ("http://www.w3.org/2001/XMLSchema".equals(obj)) {
                            if (this.F.i()) {
                                this.F.f5934b = "http://www.w3.org/2001/XMLSchema";
                                l0("http://apache.org/xml/features/validation/schema", true);
                                if (!this.E.containsKey("http://java.sun.com/xml/jaxp/properties/schemaLanguage")) {
                                    this.E.put("http://java.sun.com/xml/jaxp/properties/schemaLanguage", super.h0("http://java.sun.com/xml/jaxp/properties/schemaLanguage"));
                                }
                                super.b("http://java.sun.com/xml/jaxp/properties/schemaLanguage", "http://www.w3.org/2001/XMLSchema");
                            }
                        } else {
                            if (obj != null) {
                                throw new l(n.a(this.f27982a.getLocale(), "schema-not-supported", null));
                            }
                            this.F.f5934b = null;
                            l0("http://apache.org/xml/features/validation/schema", false);
                        }
                        return;
                    }
                    if ("http://java.sun.com/xml/jaxp/properties/schemaSource".equals(str)) {
                        e.c(this.F);
                        String str2 = (String) h0("http://java.sun.com/xml/jaxp/properties/schemaLanguage");
                        if (str2 == null || !"http://www.w3.org/2001/XMLSchema".equals(str2)) {
                            throw new l(n.a(this.f27982a.getLocale(), "jaxp-order-not-supported", new Object[]{"http://java.sun.com/xml/jaxp/properties/schemaLanguage", "http://java.sun.com/xml/jaxp/properties/schemaSource"}));
                        }
                        if (!this.E.containsKey("http://java.sun.com/xml/jaxp/properties/schemaSource")) {
                            this.E.put("http://java.sun.com/xml/jaxp/properties/schemaSource", super.h0("http://java.sun.com/xml/jaxp/properties/schemaSource"));
                        }
                        super.b(str, obj);
                        return;
                    }
                }
                if (!this.E.containsKey(str)) {
                    this.E.put(str, super.h0(str));
                }
                e eVar = this.F;
                if (eVar != null && eVar.f5935c != null) {
                    s0(str, obj);
                }
                super.b(str, obj);
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // fc.b
        public synchronized boolean f0(String str) {
            if (str == null) {
                throw new NullPointerException();
            }
            if (!str.equals("http://javax.xml.XMLConstants/feature/secure-processing")) {
                return super.f0(str);
            }
            try {
                return super.h0("http://apache.org/xml/properties/security-manager") != null;
            } catch (j unused) {
                return false;
            }
        }

        @Override // fc.b, je.n
        public void h(je.h hVar) {
            e eVar = this.F;
            if (eVar != null && eVar.f5935c != null) {
                if (this.F.f5937e != null) {
                    this.F.f5937e.d();
                    this.F.f5938f.d();
                }
                o0();
            }
            super.h(hVar);
        }

        @Override // fc.b
        public synchronized Object h0(String str) {
            if (str == null) {
                throw new NullPointerException();
            }
            if (this.F == null || !"http://java.sun.com/xml/jaxp/properties/schemaLanguage".equals(str)) {
                return super.h0(str);
            }
            return this.F.f5934b;
        }

        @Override // fc.b
        public synchronized void l0(String str, boolean z10) {
            o oVar;
            try {
                if (str == null) {
                    throw new NullPointerException();
                }
                if (!str.equals("http://javax.xml.XMLConstants/feature/secure-processing")) {
                    if (!this.D.containsKey(str)) {
                        this.D.put(str, super.f0(str) ? Boolean.TRUE : Boolean.FALSE);
                    }
                    e eVar = this.F;
                    if (eVar != null && eVar.f5935c != null) {
                        r0(str, z10);
                    }
                    super.l0(str, z10);
                    return;
                }
                if (z10) {
                    try {
                        oVar = new o();
                    } catch (k e10) {
                        if (z10) {
                            throw e10;
                        }
                    } catch (l e11) {
                        if (z10) {
                            throw e11;
                        }
                    }
                } else {
                    oVar = null;
                }
                b("http://apache.org/xml/properties/security-manager", oVar);
            } catch (Throwable th) {
                throw th;
            }
        }

        void p0(String str, boolean z10) {
            super.l0(str, z10);
        }

        void q0(String str, Object obj) {
            super.b(str, obj);
        }
    }

    e(d dVar, Hashtable hashtable) {
        this(dVar, hashtable, false);
    }

    static /* synthetic */ l9.a c(e eVar) {
        eVar.getClass();
        return null;
    }

    private void j(Hashtable hashtable) {
        if (hashtable != null) {
            for (Map.Entry entry : hashtable.entrySet()) {
                this.f5933a.p0((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
            }
        }
    }

    @Override // j9.f
    public je.n a() {
        return this.f5933a;
    }

    public boolean i() {
        try {
            return this.f5933a.f0("http://xml.org/sax/features/validation");
        } catch (j e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    e(d dVar, Hashtable hashtable, boolean z10) {
        this.f5934b = null;
        a aVar = new a(this);
        this.f5933a = aVar;
        aVar.p0("http://xml.org/sax/features/namespaces", dVar.a());
        aVar.p0("http://xml.org/sax/features/namespace-prefixes", !dVar.a());
        if (dVar.i()) {
            aVar.p0("http://apache.org/xml/features/xinclude", true);
        }
        if (z10) {
            aVar.q0("http://apache.org/xml/properties/security-manager", new o());
        }
        j(hashtable);
        if (dVar.b()) {
            cc.a aVar2 = new cc.a();
            this.f5939g = aVar2;
            aVar.k0(aVar2);
        } else {
            this.f5939g = aVar.e0();
        }
        aVar.p0("http://xml.org/sax/features/validation", dVar.b());
        dVar.h();
        this.f5937e = null;
        this.f5936d = null;
        this.f5935c = null;
        this.f5940h = aVar.N();
    }
}
