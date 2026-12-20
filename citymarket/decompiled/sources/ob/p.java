package ob;

import hc.y;

/* loaded from: classes3.dex */
public class p implements kc.a, ic.g, kc.h {

    /* renamed from: i, reason: collision with root package name */
    private static final String[] f32342i = {"http://xml.org/sax/features/namespaces"};

    /* renamed from: j, reason: collision with root package name */
    private static final Boolean[] f32343j = {null};

    /* renamed from: k, reason: collision with root package name */
    private static final String[] f32344k = {"http://apache.org/xml/properties/internal/symbol-table", "http://apache.org/xml/properties/internal/error-reporter"};

    /* renamed from: l, reason: collision with root package name */
    private static final Object[] f32345l = {null, null};

    /* renamed from: a, reason: collision with root package name */
    protected boolean f32346a;

    /* renamed from: b, reason: collision with root package name */
    protected hc.q f32347b;

    /* renamed from: c, reason: collision with root package name */
    protected n f32348c;

    /* renamed from: d, reason: collision with root package name */
    protected ic.g f32349d;

    /* renamed from: e, reason: collision with root package name */
    protected kc.h f32350e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f32351f;

    /* renamed from: g, reason: collision with root package name */
    private ic.b f32352g;

    /* renamed from: h, reason: collision with root package name */
    private final ic.c f32353h = new ic.c();

    @Override // ic.g
    public void A(String str, ic.i iVar, String str2, ic.a aVar) {
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        gVar.A(str, iVar, str2, aVar);
    }

    @Override // ic.g
    public void B(kc.h hVar) {
        this.f32350e = hVar;
    }

    @Override // ic.g
    public void D(String str, String str2, String str3, ic.a aVar) {
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        gVar.D(str, str2, str3, aVar);
    }

    @Override // kc.a
    public Object F(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = f32344k;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return f32345l[i10];
            }
            i10++;
        }
    }

    @Override // ic.g
    public void I(ic.c cVar, ic.d dVar, ic.a aVar) {
        if (this.f32346a) {
            o(cVar, dVar, aVar, false);
            return;
        }
        ic.g gVar = this.f32349d;
        if (gVar != null) {
            gVar.I(cVar, dVar, aVar);
        }
    }

    @Override // kc.a
    public String[] M() {
        return (String[]) f32344k.clone();
    }

    @Override // kc.a
    public String[] N() {
        return (String[]) f32342i.clone();
    }

    @Override // ic.g
    public void O(String str, String str2, String str3, ic.a aVar) {
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        gVar.O(str, str2, str3, aVar);
    }

    @Override // ic.g
    public void Q(ic.j jVar, ic.a aVar) {
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        gVar.Q(jVar, aVar);
    }

    @Override // ic.g
    public void W(ic.h hVar, String str, ic.b bVar, ic.a aVar) {
        this.f32352g = bVar;
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        gVar.W(hVar, str, bVar, aVar);
    }

    @Override // ic.g
    public void Y(ic.c cVar, ic.d dVar, ic.a aVar) {
        if (this.f32346a) {
            o(cVar, dVar, aVar, true);
            k(cVar, aVar, true);
        } else {
            ic.g gVar = this.f32349d;
            if (gVar != null) {
                gVar.Y(cVar, dVar, aVar);
            }
        }
    }

    @Override // ic.g, ic.f
    public void a(String str, ic.j jVar, ic.a aVar) {
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        gVar.a(str, jVar, aVar);
    }

    @Override // ic.g
    public void a0(ic.a aVar) {
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        gVar.a0(aVar);
    }

    @Override // kc.a
    public void b(String str, Object obj) {
        if (str.startsWith("http://apache.org/xml/properties/")) {
            int length = str.length() - 33;
            if (length == 21 && str.endsWith("internal/symbol-table")) {
                this.f32347b = (hc.q) obj;
            } else if (length == 23 && str.endsWith("internal/error-reporter")) {
                this.f32348c = (n) obj;
            }
        }
    }

    @Override // ic.g
    public void c(ic.a aVar) {
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        gVar.c(aVar);
    }

    @Override // ic.g
    public void d(ic.a aVar) {
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        gVar.d(aVar);
    }

    @Override // ic.g, ic.f
    public void e(String str, String str2, ic.a aVar) {
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        gVar.e(str, str2, aVar);
    }

    @Override // kc.a
    public void f(String str, boolean z10) {
    }

    @Override // ic.g, ic.f
    public void g(ic.j jVar, ic.a aVar) {
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        gVar.g(jVar, aVar);
    }

    @Override // kc.h
    public void i(ic.g gVar) {
        this.f32349d = gVar;
    }

    protected void k(ic.c cVar, ic.a aVar, boolean z10) {
        String str = cVar.f29468a;
        if (str == null) {
            str = y.f28836a;
        }
        String e10 = this.f32352g.e(str);
        cVar.f29471d = e10;
        if (e10 != null) {
            cVar.f29468a = str;
        }
        ic.g gVar = this.f32349d;
        if (gVar != null && !this.f32351f && !z10) {
            gVar.y(cVar, aVar);
        }
        this.f32352g.c();
    }

    @Override // ic.g
    public void l(ic.j jVar, ic.a aVar) {
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        gVar.l(jVar, aVar);
    }

    @Override // kc.a
    public Boolean n(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = f32342i;
            if (i10 >= strArr.length) {
                return null;
            }
            if (strArr[i10].equals(str)) {
                return f32343j[i10];
            }
            i10++;
        }
    }

    protected void o(ic.c cVar, ic.d dVar, ic.a aVar, boolean z10) {
        int i10;
        this.f32352g.d();
        if (cVar.f29468a == y.f28838c) {
            this.f32348c.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "ElementXMLNSPrefix", new Object[]{cVar.f29470c}, (short) 2);
        }
        int length = dVar.getLength();
        for (int i11 = 0; i11 < length; i11++) {
            String a10 = dVar.a(i11);
            String r10 = dVar.r(i11);
            String str = y.f28838c;
            if (r10 == str || (r10 == y.f28836a && a10 == str)) {
                String a11 = this.f32347b.a(dVar.e(i11));
                if (r10 == str && a10 == str) {
                    this.f32348c.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "CantBindXMLNS", new Object[]{dVar.c(i11)}, (short) 2);
                }
                if (a11 == ic.b.f29467b) {
                    this.f32348c.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "CantBindXMLNS", new Object[]{dVar.c(i11)}, (short) 2);
                }
                if (a10 == y.f28837b) {
                    if (a11 != ic.b.f29466a) {
                        this.f32348c.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "CantBindXML", new Object[]{dVar.c(i11)}, (short) 2);
                    }
                } else if (a11 == ic.b.f29466a) {
                    this.f32348c.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "CantBindXML", new Object[]{dVar.c(i11)}, (short) 2);
                }
                String str2 = a10 != str ? a10 : y.f28836a;
                if (s(a11, a10)) {
                    this.f32348c.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "EmptyPrefixedAttName", new Object[]{dVar.c(i11)}, (short) 2);
                } else {
                    ic.b bVar = this.f32352g;
                    if (a11.length() == 0) {
                        a11 = null;
                    }
                    bVar.g(str2, a11);
                }
            }
        }
        String str3 = cVar.f29468a;
        if (str3 == null) {
            str3 = y.f28836a;
        }
        String e10 = this.f32352g.e(str3);
        cVar.f29471d = e10;
        if (cVar.f29468a == null && e10 != null) {
            cVar.f29468a = y.f28836a;
        }
        String str4 = cVar.f29468a;
        if (str4 != null && e10 == null) {
            this.f32348c.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "ElementPrefixUnbound", new Object[]{str4, cVar.f29470c}, (short) 2);
        }
        int i12 = 0;
        while (true) {
            i10 = 3;
            if (i12 >= length) {
                break;
            }
            dVar.s(i12, this.f32353h);
            ic.c cVar2 = this.f32353h;
            String str5 = cVar2.f29468a;
            if (str5 == null) {
                str5 = y.f28836a;
            }
            String str6 = cVar2.f29470c;
            String str7 = y.f28838c;
            if (str6 == str7) {
                cVar2.f29471d = this.f32352g.e(str7);
            } else if (str5 != y.f28836a) {
                cVar2.f29471d = this.f32352g.e(str5);
                if (this.f32353h.f29471d == null) {
                    this.f32348c.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "AttributePrefixUnbound", new Object[]{cVar.f29470c, str6, str5}, (short) 2);
                }
            } else {
                i12++;
            }
            dVar.n(i12, this.f32353h);
            i12++;
        }
        int length2 = dVar.getLength();
        int i13 = 0;
        while (i13 < length2 - 1) {
            String d10 = dVar.d(i13);
            if (d10 != null && d10 != ic.b.f29467b) {
                String a12 = dVar.a(i13);
                int i14 = i13 + 1;
                while (i14 < length2) {
                    String a13 = dVar.a(i14);
                    String d11 = dVar.d(i14);
                    if (a12 == a13 && d10 == d11) {
                        n nVar = this.f32348c;
                        Object[] objArr = new Object[i10];
                        objArr[0] = cVar.f29470c;
                        objArr[1] = a12;
                        objArr[2] = d10;
                        nVar.j("http://www.w3.org/TR/1999/REC-xml-names-19990114", "AttributeNSNotUnique", objArr, (short) 2);
                    }
                    i14++;
                    i10 = 3;
                }
            }
            i13++;
            i10 = 3;
        }
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        if (z10) {
            gVar.Y(cVar, dVar, aVar);
        } else {
            gVar.I(cVar, dVar, aVar);
        }
    }

    @Override // ic.g
    public void p(String str, ic.a aVar) {
        ic.g gVar = this.f32349d;
        if (gVar == null || this.f32351f) {
            return;
        }
        gVar.p(str, aVar);
    }

    @Override // kc.a
    public void r(kc.b bVar) {
        try {
            this.f32346a = bVar.e("http://xml.org/sax/features/namespaces");
        } catch (kc.c unused) {
            this.f32346a = true;
        }
        this.f32347b = (hc.q) bVar.a("http://apache.org/xml/properties/internal/symbol-table");
        this.f32348c = (n) bVar.a("http://apache.org/xml/properties/internal/error-reporter");
    }

    protected boolean s(String str, String str2) {
        return str == y.f28836a && str2 != y.f28838c;
    }

    @Override // ic.g
    public void y(ic.c cVar, ic.a aVar) {
        if (this.f32346a) {
            k(cVar, aVar, false);
            return;
        }
        ic.g gVar = this.f32349d;
        if (gVar != null) {
            gVar.y(cVar, aVar);
        }
    }
}
