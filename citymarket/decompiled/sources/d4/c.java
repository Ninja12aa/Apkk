package d4;

import e3.b0;
import e3.t0;
import e3.u0;
import i2.w;
import java.util.ArrayList;
import n5.p;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class c implements l {

    /* renamed from: a, reason: collision with root package name */
    private final h f26098a;

    /* renamed from: b, reason: collision with root package name */
    private final e f26099b;

    /* renamed from: c, reason: collision with root package name */
    private final z2.b f26100c;

    /* renamed from: d, reason: collision with root package name */
    private final int f26101d = b.n();

    /* renamed from: e, reason: collision with root package name */
    private s3.b f26102e;

    /* renamed from: f, reason: collision with root package name */
    private t0 f26103f;

    /* renamed from: g, reason: collision with root package name */
    private c3.a f26104g;

    /* renamed from: h, reason: collision with root package name */
    private r3.b f26105h;

    /* renamed from: i, reason: collision with root package name */
    private j f26106i;

    /* renamed from: j, reason: collision with root package name */
    private p.a f26107j;

    /* renamed from: k, reason: collision with root package name */
    private o f26108k;

    class a extends p.a {
        a() {
        }

        @Override // n5.p.a
        public void i() {
            c.this.f26107j = this;
        }

        @Override // n5.p.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public o d() {
            return c.this.q();
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void h(o oVar) {
            if (c.this.f26106i != null && !e()) {
                c.this.f26106i.c(oVar);
            }
            c.this.f26108k = oVar;
            c.this.f26107j = null;
        }
    }

    public c(h hVar, e eVar, t0 t0Var) {
        this.f26098a = hVar;
        this.f26099b = eVar;
        this.f26100c = hVar.o();
        p(t0Var);
    }

    private void j(r3.b bVar) {
        ArrayList arrayList = new ArrayList();
        if (this.f26098a.o() != null && this.f26098a.o().f36699b != null) {
            arrayList.addAll(this.f26098a.o().f36699b.E());
        }
        e eVar = this.f26099b;
        if (eVar != null && eVar.a() != null) {
            arrayList.addAll(x3.f.c(this.f26099b.a().r(), u0.class));
        }
        if (arrayList.size() != 0) {
            bVar.m(arrayList);
        }
        f3.d.f(bVar, this.f26100c.f36700c);
    }

    private void p(t0 t0Var) {
        this.f26103f = t0Var;
        s3.b s10 = g0.f34456a.s(getParent().l().a());
        this.f26102e = s10;
        this.f26104g = s10.k(t0Var.getName());
        r3.b f10 = r3.d.f(t0Var);
        this.f26105h = f10;
        j(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public o q() {
        if (this.f26100c.f36700c == 3) {
            this.f26104g.g(this.f26105h);
            r(this.f26105h, this.f26100c);
            return o.a(this.f26105h, 3);
        }
        r3.b f10 = r3.d.f(this.f26103f);
        c3.g b10 = this.f26104g.b(f10, this.f26100c.f36701d);
        if (!b10.f()) {
            return new o(null, null, 3, new r3.f(), false, 2, String.format(g0.f34473r.q(w.f29204w), f3.d.a(this.f26100c.f36700c), b10.b()), false);
        }
        this.f26105h = f10;
        j(f10);
        return o.a(this.f26105h, 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void r(r3.b bVar, z2.b bVar2) {
        if (bVar2.f36700c == 3 && bVar2.f36702e.size() == 1 && ((String) bVar2.f36702e.firstKey()).equals("InitialValues")) {
            bVar.q(g0.f34472q.c((String) bVar2.f36702e.firstEntry().getValue()), (short) 2);
            return;
        }
        for (e3.h hVar : bVar.getLevel().f27142s) {
            String str = (String) bVar2.f36702e.get(hVar.getName());
            if (v.d(str)) {
                bVar.b(hVar.getName(), str);
            }
        }
    }

    private void s() {
        p.f(new a());
    }

    @Override // d4.l
    public void a() {
        this.f26106i = null;
    }

    @Override // d4.l
    public void b(j jVar) {
        this.f26106i = jVar;
    }

    @Override // d4.l
    public j c() {
        return this.f26106i;
    }

    @Override // d4.k
    public void d() {
    }

    @Override // d4.l
    public void e(n nVar) {
        if (this.f26107j == null && this.f26100c.f36700c != 3) {
            s();
        }
    }

    @Override // d4.k
    public b0 getDefinition() {
        return this.f26099b.a();
    }

    @Override // d4.k
    public int getId() {
        return this.f26101d;
    }

    @Override // d4.k
    public String getName() {
        return this.f26103f.getName();
    }

    @Override // d4.k
    public m getParent() {
        return this.f26098a;
    }

    public r3.b k() {
        return this.f26105h;
    }

    @Override // d4.k
    public e l() {
        return this.f26099b;
    }

    public c3.a m() {
        return this.f26104g;
    }

    public short n() {
        return this.f26100c.f36700c;
    }

    public s3.b o() {
        return this.f26102e;
    }

    @Override // d4.l
    public void onPause() {
        p.a aVar = this.f26107j;
        if (aVar != null) {
            aVar.c();
        }
    }

    @Override // d4.l
    public void onResume() {
        if (this.f26107j == null && this.f26108k == null) {
            s();
        }
    }
}
