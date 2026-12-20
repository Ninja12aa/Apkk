package cc;

import hc.o;
import java.util.Hashtable;
import java.util.Map;
import je.g;
import je.h;
import je.j;
import mb.l;

/* loaded from: classes3.dex */
public class c extends j9.a {

    /* renamed from: a, reason: collision with root package name */
    private final fc.e f5923a;

    /* renamed from: b, reason: collision with root package name */
    private final kc.a f5924b;

    /* renamed from: c, reason: collision with root package name */
    private final kc.b f5925c;

    /* renamed from: d, reason: collision with root package name */
    private final ub.c f5926d;

    /* renamed from: e, reason: collision with root package name */
    private final f f5927e;

    /* renamed from: f, reason: collision with root package name */
    private final g f5928f;

    /* renamed from: g, reason: collision with root package name */
    private final je.f f5929g;

    c(b bVar, Hashtable hashtable, Hashtable hashtable2, boolean z10) {
        fc.e eVar = new fc.e();
        this.f5923a = eVar;
        if (bVar.f()) {
            a aVar = new a();
            this.f5928f = aVar;
            b(aVar);
        } else {
            this.f5928f = eVar.k0();
        }
        eVar.o0("http://xml.org/sax/features/validation", bVar.f());
        eVar.o0("http://xml.org/sax/features/namespaces", bVar.e());
        eVar.o0("http://apache.org/xml/features/dom/include-ignorable-whitespace", !bVar.d());
        eVar.o0("http://apache.org/xml/features/dom/create-entity-ref-nodes", !bVar.b());
        eVar.o0("http://apache.org/xml/features/include-comments", !bVar.c());
        eVar.o0("http://apache.org/xml/features/create-cdata-nodes", !bVar.a());
        if (bVar.k()) {
            eVar.o0("http://apache.org/xml/features/xinclude", true);
        }
        if (z10) {
            eVar.b("http://apache.org/xml/properties/security-manager", new o());
        }
        bVar.j();
        this.f5926d = null;
        this.f5925c = null;
        this.f5924b = null;
        f(hashtable2);
        e(hashtable);
        this.f5929g = eVar.j0();
    }

    private void d() {
        try {
            this.f5924b.r(this.f5925c);
        } catch (kc.c e10) {
            throw new j(e10);
        }
    }

    private void e(Hashtable hashtable) {
        if (hashtable == null) {
            return;
        }
        for (Map.Entry entry : hashtable.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Boolean) {
                this.f5923a.o0(str, ((Boolean) value).booleanValue());
            } else if (!"http://java.sun.com/xml/jaxp/properties/schemaLanguage".equals(str)) {
                if ("http://java.sun.com/xml/jaxp/properties/schemaSource".equals(str)) {
                    if (c()) {
                        String str2 = (String) hashtable.get("http://java.sun.com/xml/jaxp/properties/schemaLanguage");
                        if (str2 == null || !"http://www.w3.org/2001/XMLSchema".equals(str2)) {
                            throw new IllegalArgumentException(l.a("http://www.w3.org/dom/DOMTR", "jaxp-order-not-supported", new Object[]{"http://java.sun.com/xml/jaxp/properties/schemaLanguage", "http://java.sun.com/xml/jaxp/properties/schemaSource"}));
                        }
                    } else {
                        continue;
                    }
                }
                this.f5923a.b(str, value);
            } else if ("http://www.w3.org/2001/XMLSchema".equals(value) && c()) {
                this.f5923a.o0("http://apache.org/xml/features/validation/schema", true);
                this.f5923a.b("http://java.sun.com/xml/jaxp/properties/schemaLanguage", "http://www.w3.org/2001/XMLSchema");
            }
        }
    }

    private void f(Hashtable hashtable) {
        if (hashtable != null) {
            for (Map.Entry entry : hashtable.entrySet()) {
                this.f5923a.o0((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
            }
        }
    }

    @Override // j9.a
    public he.g a(h hVar) {
        if (hVar == null) {
            throw new IllegalArgumentException(l.a("http://www.w3.org/dom/DOMTR", "jaxp-null-input-source", null));
        }
        if (this.f5924b != null) {
            ub.c cVar = this.f5926d;
            if (cVar != null) {
                cVar.d();
                this.f5927e.d();
            }
            d();
        }
        this.f5923a.h(hVar);
        he.g e02 = this.f5923a.e0();
        this.f5923a.N();
        return e02;
    }

    @Override // j9.a
    public void b(g gVar) {
        this.f5923a.n0(gVar);
    }

    public boolean c() {
        try {
            return this.f5923a.l0("http://xml.org/sax/features/validation");
        } catch (j e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }
}
