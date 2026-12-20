package fc;

import hc.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes3.dex */
public abstract class d extends hc.l implements kc.m {

    /* renamed from: f, reason: collision with root package name */
    protected q f27929f;

    /* renamed from: g, reason: collision with root package name */
    protected Locale f27930g;

    /* renamed from: h, reason: collision with root package name */
    protected ArrayList f27931h;

    /* renamed from: i, reason: collision with root package name */
    protected ic.g f27932i;

    /* renamed from: j, reason: collision with root package name */
    protected ic.f f27933j;

    /* renamed from: k, reason: collision with root package name */
    protected ic.e f27934k;

    /* renamed from: l, reason: collision with root package name */
    protected kc.h f27935l;

    protected d(q qVar, kc.b bVar) {
        super(bVar);
        this.f27931h = new ArrayList();
        this.f28780c = new ArrayList();
        this.f28778a = new ArrayList();
        this.f28781d = new HashMap();
        this.f28779b = new HashMap();
        k(new String[]{"http://apache.org/xml/features/internal/parser-settings", "http://xml.org/sax/features/validation", "http://xml.org/sax/features/namespaces", "http://xml.org/sax/features/external-general-entities", "http://xml.org/sax/features/external-parameter-entities"});
        HashMap hashMap = this.f28781d;
        Boolean bool = Boolean.TRUE;
        hashMap.put("http://apache.org/xml/features/internal/parser-settings", bool);
        this.f28781d.put("http://xml.org/sax/features/validation", Boolean.FALSE);
        this.f28781d.put("http://xml.org/sax/features/namespaces", bool);
        this.f28781d.put("http://xml.org/sax/features/external-general-entities", bool);
        this.f28781d.put("http://xml.org/sax/features/external-parameter-entities", bool);
        g(new String[]{"http://xml.org/sax/properties/xml-string", "http://apache.org/xml/properties/internal/symbol-table", "http://apache.org/xml/properties/internal/error-handler", "http://apache.org/xml/properties/internal/entity-resolver"});
        qVar = qVar == null ? new q() : qVar;
        this.f27929f = qVar;
        this.f28779b.put("http://apache.org/xml/properties/internal/symbol-table", qVar);
    }

    @Override // hc.l, kc.m
    public void b(String str, Object obj) {
        int size = this.f27931h.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((kc.a) this.f27931h.get(i10)).b(str, obj);
        }
        super.b(str, obj);
    }

    @Override // kc.m
    public void c(ic.f fVar) {
        this.f27933j = fVar;
    }

    @Override // kc.m
    public void d(ic.e eVar) {
        this.f27934k = eVar;
    }

    @Override // hc.l, kc.m
    public void f(String str, boolean z10) {
        int size = this.f27931h.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((kc.a) this.f27931h.get(i10)).f(str, z10);
        }
        super.f(str, z10);
    }

    @Override // kc.m
    public Locale getLocale() {
        return this.f27930g;
    }

    @Override // kc.m
    public void i(ic.g gVar) {
        this.f27932i = gVar;
        kc.h hVar = this.f27935l;
        if (hVar != null) {
            hVar.i(gVar);
            ic.g gVar2 = this.f27932i;
            if (gVar2 != null) {
                gVar2.B(this.f27935l);
            }
        }
    }

    @Override // kc.m
    public void j(kc.i iVar) {
        this.f28779b.put("http://apache.org/xml/properties/internal/entity-resolver", iVar);
    }

    @Override // hc.l
    protected void l(String str) {
        if (str.startsWith("http://apache.org/xml/features/") && str.length() - 31 == 24 && str.endsWith("internal/parser-settings")) {
            throw new kc.c((short) 1, str);
        }
        super.l(str);
    }

    @Override // hc.l
    protected void m(String str) {
        if (str.startsWith("http://xml.org/sax/properties/") && str.length() - 30 == 10 && str.endsWith("xml-string")) {
            throw new kc.c((short) 1, str);
        }
        super.m(str);
    }

    protected void n(kc.a aVar) {
        if (this.f27931h.contains(aVar)) {
            return;
        }
        this.f27931h.add(aVar);
        String[] N = aVar.N();
        k(N);
        String[] M = aVar.M();
        g(M);
        if (N != null) {
            for (String str : N) {
                Boolean n10 = aVar.n(str);
                if (n10 != null) {
                    super.f(str, n10.booleanValue());
                }
            }
        }
        if (M != null) {
            for (String str2 : M) {
                Object F = aVar.F(str2);
                if (F != null) {
                    super.b(str2, F);
                }
            }
        }
    }

    protected void o() {
        int size = this.f27931h.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((kc.a) this.f27931h.get(i10)).r(this);
        }
    }

    public void p(kc.j jVar) {
        this.f28779b.put("http://apache.org/xml/properties/internal/error-handler", jVar);
    }

    public void q(Locale locale) {
        this.f27930g = locale;
    }
}
