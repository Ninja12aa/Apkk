package e3;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class m implements b0, Serializable {

    /* renamed from: a, reason: collision with root package name */
    private c0 f27154a;

    /* renamed from: c, reason: collision with root package name */
    private int f27156c;

    /* renamed from: f, reason: collision with root package name */
    private t0 f27159f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f27160g;

    /* renamed from: h, reason: collision with root package name */
    private List f27161h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f27162i;

    /* renamed from: j, reason: collision with root package name */
    private int f27163j;

    /* renamed from: k, reason: collision with root package name */
    private int f27164k;

    /* renamed from: l, reason: collision with root package name */
    private h3.b f27165l;

    /* renamed from: n, reason: collision with root package name */
    private String f27167n;

    /* renamed from: o, reason: collision with root package name */
    private String f27168o;

    /* renamed from: b, reason: collision with root package name */
    private boolean f27155b = true;

    /* renamed from: d, reason: collision with root package name */
    private final List f27157d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final List f27158e = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    private final n0 f27166m = new n0(this);

    public m(c0 c0Var, t3.b bVar) {
        this.f27154a = c0Var;
        a(bVar);
    }

    private void a(t3.b bVar) {
        h(bVar);
        t(bVar);
        x(bVar);
    }

    private void b(t3.b bVar, j0 j0Var) {
        t3.a e10 = bVar.e("data");
        for (int i10 = 0; i10 < e10.length(); i10++) {
            t3.b M = e10.M(i10);
            String l10 = M.l("@level");
            if (u3.g0.f34473r.i(l10)) {
                j0 j0Var2 = new j0(null);
                j0Var2.setName(l10);
                j0Var2.h1(true);
                j0Var2.v1(true);
                j0Var2.x1(this.f27159f);
                Iterator it = M.e("attribute").iterator();
                while (it.hasNext()) {
                    h f10 = f((t3.b) it.next());
                    if (f10 != null) {
                        j0Var2.f27142s.add(f10);
                    }
                }
                Iterator it2 = M.e("variable").iterator();
                while (it2.hasNext()) {
                    p s10 = s((t3.b) it2.next());
                    if (s10 != null) {
                        j0Var2.f27142s.add(s10);
                    }
                }
                b(M, j0Var2);
                j0Var.f27143t.add(j0Var2);
            }
        }
    }

    private static h f(t3.b bVar) {
        return new l(bVar);
    }

    private void h(t3.b bVar) {
        String l10 = bVar.l("@DataProvider");
        this.f27160g = bVar.a("@isCollection");
        this.f27156c = bVar.k("@hash");
        if (bVar.a("@onlyDefinition")) {
            this.f27155b = false;
        }
        this.f27162i = bVar.h("@CacheEnabled", true);
        this.f27164k = bVar.k("@CacheCheckForNewDataLapse") * 60;
        this.f27163j = bVar.k("@autoRefreshTime");
        t0 t0Var = new t0(l10);
        t0Var.f27214c.setName(l10);
        this.f27167n = bVar.l("@bc");
        this.f27168o = bVar.l("@level");
        t3.b c10 = bVar.c("parameters");
        if (c10 != null) {
            ArrayList arrayList = new ArrayList();
            this.f27161h = arrayList;
            l3.m.E(arrayList, c10);
        }
        Iterator it = bVar.e("attribute").iterator();
        while (it.hasNext()) {
            h f10 = f((t3.b) it.next());
            if (f10 != null) {
                this.f27157d.add(f10);
            }
        }
        Iterator it2 = bVar.e("variable").iterator();
        while (it2.hasNext()) {
            p s10 = s((t3.b) it2.next());
            if (s10 != null) {
                this.f27157d.add(s10);
            }
        }
        Iterator it3 = bVar.f("IgnoreOutput").iterator();
        while (it3.hasNext()) {
            this.f27158e.add((String) it3.next());
        }
        t0Var.f27214c.f27142s.addAll(this.f27157d);
        if (u3.g0.f34473r.i(this.f27167n)) {
            t0 f11 = u3.g0.f34456a.getDefinition().f(this.f27167n);
            if (f11 != null) {
                t0Var.k(f11);
            } else {
                u3.g0.f34465j.i("readMetadataError", "BC not found: " + this.f27167n);
            }
        }
        this.f27159f = t0Var;
        b(bVar, t0Var.f27214c);
    }

    private static p s(t3.b bVar) {
        return new p(bVar);
    }

    private void t(t3.b bVar) {
        h3.b b10 = h3.b.b(this);
        t3.b c10 = bVar.c("filter");
        if (c10 != null) {
            b10 = new h3.b(this, c10);
        }
        this.f27165l = b10;
    }

    private void x(t3.b bVar) {
        t3.b c10 = bVar.c("orders");
        if (c10 != null) {
            Iterator it = c10.e("order").iterator();
            while (it.hasNext()) {
                this.f27166m.add(new m0(this, (t3.b) it.next()));
            }
        }
        t3.b c11 = bVar.c("breakBy");
        if (c11 != null) {
            Iterator it2 = c11.e("attribute").iterator();
            while (it2.hasNext()) {
                h l10 = l(l3.i.a(((t3.b) it2.next()).l("@attribute")));
                if (l10 != null) {
                    this.f27166m.l(l10);
                }
            }
            this.f27166m.x(l3.i.a(c11.l("@descriptionAttribute")));
        }
    }

    @Override // e3.b0
    public List c() {
        List list = this.f27161h;
        return list != null ? list : this.f27154a.c();
    }

    @Override // e3.b0
    public boolean d() {
        return this.f27160g;
    }

    @Override // e3.b0
    public int e() {
        return this.f27156c;
    }

    @Override // e3.b0
    public x0 g() {
        return this.f27154a.g();
    }

    @Override // e3.b0
    public h3.b getFilter() {
        return this.f27165l;
    }

    @Override // e3.b0
    public String getName() {
        return this.f27159f.getName();
    }

    @Override // e3.b0
    public c0 getParent() {
        return this.f27154a;
    }

    @Override // e3.b0
    public t0 i() {
        return this.f27159f;
    }

    @Override // e3.b0
    public int j() {
        return this.f27163j;
    }

    @Override // e3.b0
    public n0 k() {
        return this.f27166m;
    }

    @Override // e3.b0
    public h l(String str) {
        if (!u3.g0.f34473r.i(str)) {
            return null;
        }
        return this.f27159f.a(i.c(str));
    }

    @Override // e3.b0
    public boolean m() {
        return this.f27162i;
    }

    @Override // e3.b0
    public boolean n() {
        return this.f27155b;
    }

    @Override // e3.b0
    public int o() {
        return this.f27164k;
    }

    @Override // e3.b0
    public boolean p(String str) {
        return this.f27158e.contains(str);
    }

    @Override // e3.b0
    public String q() {
        return this.f27167n;
    }

    @Override // e3.b0
    public List r() {
        return this.f27157d;
    }
}
