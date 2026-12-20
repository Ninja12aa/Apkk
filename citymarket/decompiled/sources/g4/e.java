package g4;

import g4.d;
import java.util.LinkedHashMap;
import k3.w;
import n5.p;
import u3.d0;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class e extends g4.d {

    /* renamed from: a, reason: collision with root package name */
    private final w f28112a;

    /* renamed from: b, reason: collision with root package name */
    private final d5.c f28113b;

    /* renamed from: c, reason: collision with root package name */
    private final s3.b f28114c;

    /* renamed from: d, reason: collision with root package name */
    private final g4.b f28115d;

    /* renamed from: e, reason: collision with root package name */
    private final g4.b f28116e;

    /* renamed from: f, reason: collision with root package name */
    private String f28117f;

    /* renamed from: g, reason: collision with root package name */
    private String f28118g;

    /* renamed from: h, reason: collision with root package name */
    private d f28119h;

    private static class b extends g4.b {
        public b(w wVar) {
            super(wVar, "_hc_rev");
        }
    }

    private class c extends d {
        public c(d.a aVar, String str) {
            super(e.this.f28116e, aVar, str);
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void h(d3.m mVar) {
            e.this.f28118g = mVar.f26075b;
            super.h(mVar);
        }
    }

    private abstract class d extends p.a {

        /* renamed from: b, reason: collision with root package name */
        private final g4.b f28121b;

        /* renamed from: c, reason: collision with root package name */
        private final d.a f28122c;

        /* renamed from: d, reason: collision with root package name */
        private final String f28123d;

        public d(g4.b bVar, d.a aVar, String str) {
            this.f28121b = bVar;
            this.f28122c = aVar;
            this.f28123d = str;
        }

        @Override // n5.p.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public d3.m d() {
            if (!v.d(this.f28123d)) {
                return d3.m.a("");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i10 = 0;
            while (i10 < this.f28121b.f28111c.size()) {
                String str = (String) this.f28121b.f28111c.get(i10);
                linkedHashMap.put(str, i10 == 0 ? this.f28123d : e.this.f28113b.r(str));
                i10++;
            }
            return e.this.f28114c.i(this.f28121b.f28110b, linkedHashMap);
        }

        /* renamed from: k */
        public void h(d3.m mVar) {
            d.a aVar = this.f28122c;
            if (aVar != null) {
                aVar.a(mVar);
            }
        }
    }

    /* renamed from: g4.e$e, reason: collision with other inner class name */
    private static class C0214e extends g4.b {
        public C0214e(w wVar) {
            super(wVar, "_hc");
            if (this.f28111c.size() != 0) {
                this.f28111c.set(0, n.f(wVar.W0()));
            }
        }
    }

    private class f extends d {
        public f(d.a aVar, String str) {
            super(e.this.f28115d, aVar, str);
        }

        @Override // n5.p.a
        /* renamed from: k */
        public void h(d3.m mVar) {
            e.this.f28117f = mVar.f26075b;
            super.h(mVar);
        }
    }

    private class g implements d0 {
        private g() {
        }

        @Override // u3.d0
        public CharSequence a(String str) {
            return e.this.new c(null, str).d().f26075b;
        }

        @Override // u3.d0
        public boolean b() {
            return true;
        }
    }

    public e(d5.c cVar, w wVar) {
        if (!o(wVar)) {
            throw new IllegalArgumentException("LayoutItemDefinition does not have input type descriptions");
        }
        this.f28112a = wVar;
        this.f28113b = cVar;
        this.f28114c = g0.f34456a.s(cVar.p().h());
        this.f28115d = new C0214e(wVar);
        this.f28116e = new b(wVar);
        this.f28117f = "";
        this.f28118g = "";
    }

    public static boolean o(w wVar) {
        return (wVar == null || wVar.W0() == null || !wVar.W0().k("@InputType").equalsIgnoreCase("Descriptions")) ? false : true;
    }

    private void p(d dVar) {
        d dVar2 = this.f28119h;
        if (dVar2 != null) {
            dVar2.c();
            this.f28119h = null;
        }
        this.f28119h = dVar;
        n5.p.f(dVar);
    }

    @Override // g4.d
    public Integer a() {
        e3.d e10;
        int length;
        String f10 = n.f(this.f28112a.W0());
        if (!v.d(f10) || (e10 = g0.f34456a.getDefinition().e(f10)) == null || (length = e10.getLength()) == 0) {
            return null;
        }
        return Integer.valueOf(length);
    }

    @Override // g4.d
    public boolean b() {
        return false;
    }

    @Override // g4.d
    public String c() {
        return this.f28118g;
    }

    @Override // g4.d
    public String d() {
        return this.f28117f;
    }

    @Override // g4.d
    public d0 e() {
        return new g();
    }

    @Override // g4.d
    public void g(String str, d.a aVar) {
        this.f28118g = str;
        p(new f(aVar, str));
    }

    @Override // g4.d
    public void h(String str, d.a aVar) {
        this.f28117f = str;
        p(new c(aVar, str));
    }
}
