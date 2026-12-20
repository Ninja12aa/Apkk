package s4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.genexus.android.core.activities.a0;
import com.genexus.android.core.controls.GxSectionLink;
import com.genexus.android.core.controls.c1;
import com.genexus.android.core.controls.e1;
import com.genexus.android.core.controls.x0;
import com.genexus.android.core.controls.z0;
import i2.y;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import k3.d0;
import k3.g0;
import k3.n;
import k3.v;
import x2.v0;
import y3.v1;

/* loaded from: classes.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private final a0 f33792a;

    /* renamed from: b, reason: collision with root package name */
    private final n f33793b;

    /* renamed from: c, reason: collision with root package name */
    private final v f33794c;

    /* renamed from: d, reason: collision with root package name */
    private final d5.h f33795d;

    /* renamed from: e, reason: collision with root package name */
    private final short f33796e;

    /* renamed from: f, reason: collision with root package name */
    private final short f33797f;

    /* renamed from: o, reason: collision with root package name */
    private com.genexus.android.layout.o f33806o;

    /* renamed from: p, reason: collision with root package name */
    private r3.b f33807p;

    /* renamed from: q, reason: collision with root package name */
    private View.OnClickListener f33808q = new a();

    /* renamed from: r, reason: collision with root package name */
    private View.OnClickListener f33809r = new b();

    /* renamed from: s, reason: collision with root package name */
    private View.OnClickListener f33810s = new c();

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f33798g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private ArrayList f33799h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f33800i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private ArrayList f33801j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private ArrayList f33802k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    private ArrayList f33803l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    private ArrayList f33804m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    private HashSet f33805n = new HashSet();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z0 z0Var = (z0) n5.d.a(z0.class, view);
            if (z0Var != null) {
                String b22 = k3.n.b2(z0Var.getAction());
                e1 e1Var = b22 != null ? (e1) n5.d.a(e1.class, q.this.f33793b.b0().c(b22)) : null;
                if (e1Var == null || e1Var.getDefinition().h2() != n.c.OnAction) {
                    q.this.f33793b.B(z0Var.getAction(), new d5.b(view), false);
                } else {
                    e1Var.d(true, z0Var.getAction());
                }
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y2.a.x(q.this.f33793b.p(), view, q.this.f33807p);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((GxSectionLink) view).m(q.this.f33793b);
        }
    }

    public q(n nVar, a0 a0Var, v vVar, short s10, short s11) {
        this.f33792a = a0Var;
        this.f33793b = nVar;
        this.f33794c = vVar;
        this.f33795d = new d5.h(nVar.p(), nVar);
        this.f33796e = s10;
        this.f33797f = s11;
    }

    private g0 h() {
        g0 m10 = m();
        if (m10 != null) {
            return m10.getContent();
        }
        return null;
    }

    private g0 m() {
        v vVar = this.f33794c;
        if (vVar != null) {
            return vVar.r();
        }
        return null;
    }

    private static void n(z0 z0Var, r3.b bVar) {
        z0Var.setEntity(bVar);
    }

    private boolean o(View view, r3.b bVar) {
        c1 c1Var = (c1) n5.d.a(c1.class, view);
        if (c1Var == null) {
            return false;
        }
        y2.a.E(c1Var, bVar);
        return true;
    }

    private void q(d0 d0Var) {
        this.f33798g.clear();
        this.f33799h.clear();
        this.f33800i.clear();
        this.f33801j.clear();
        this.f33802k.clear();
        this.f33803l.clear();
        this.f33804m.clear();
        this.f33805n.clear();
        s(d0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0009 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void r(View view, List list, List list2, List list3) {
        ArrayList arrayList;
        View.OnClickListener onClickListener;
        this.f33803l.addAll(list3);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view2 = (View) it.next();
            if (view2 instanceof x0) {
                this.f33805n.add((x0) view2);
            }
            if (view2 instanceof z0) {
                this.f33800i.add((z0) view2);
                onClickListener = this.f33808q;
            } else if (view2 instanceof GxSectionLink) {
                onClickListener = this.f33810s;
            } else {
                this.f33798g.add(view2);
                if (!(view2 instanceof c1)) {
                    this.f33799h.add((c1) view2);
                }
            }
            view2.setOnClickListener(onClickListener);
            if (!(view2 instanceof c1)) {
            }
        }
        this.f33801j.add(this.f33793b);
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            d4.j jVar = (d4.j) it2.next();
            if (jVar instanceof x0) {
                this.f33805n.add((x0) jVar);
            }
            if (u3.g0.f34473r.i(jVar.getDataSourceMember())) {
                if (jVar.getDataSource() == this.f33793b.getDataSource()) {
                    arrayList = this.f33802k;
                    arrayList.add(jVar);
                } else {
                    u3.g0.f34465j.d("DSBV with DS member but with a different DS than the host is not supported.");
                }
            } else if (jVar.getDataSource() != this.f33793b.getDataSource()) {
                arrayList = this.f33801j;
                arrayList.add(jVar);
            }
        }
        Iterator it3 = this.f33805n.iterator();
        while (it3.hasNext()) {
            ((x0) it3.next()).setHost(this.f33793b);
        }
        this.f33804m.addAll(y.d(v0.class, view));
    }

    private void s(d0 d0Var) {
        v vVar = this.f33794c;
        if (vVar != null) {
            y2.a.C(vVar, d0Var);
        }
    }

    public void c(r3.b bVar) {
        if (bVar == null) {
            return;
        }
        y2.a.B(this.f33798g, bVar);
        Iterator it = this.f33798g.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view instanceof h) {
                ((h) view).G();
            }
        }
    }

    public void d(d4.o oVar) {
        r3.b j10 = oVar.j();
        this.f33807p = j10;
        this.f33795d.n(j10);
        com.genexus.android.layout.g j11 = com.genexus.android.layout.g.j(this.f33807p);
        Iterator it = this.f33798g.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            o(view, this.f33807p);
            com.genexus.android.core.controls.d dVar = (com.genexus.android.core.controls.d) n5.d.a(com.genexus.android.core.controls.d.class, view);
            if (dVar != null && y2.a.w(dVar, this.f33796e, this.f33797f) && !v1.d(dVar)) {
                dVar.setOnClickListener(this.f33809r);
            }
        }
        Iterator it2 = this.f33800i.iterator();
        while (it2.hasNext()) {
            n((z0) it2.next(), this.f33807p);
        }
        Iterator it3 = this.f33802k.iterator();
        while (it3.hasNext()) {
            y2.a.y((d4.j) it3.next(), oVar, this.f33807p, false);
        }
        if (this.f33806o != null) {
            j11.a(this.f33793b.p());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e(com.genexus.android.layout.o oVar, d0 d0Var) {
        ((ViewGroup) oVar).removeAllViews();
        q(d0Var);
        g0 m10 = m();
        if (m10 != null) {
            oVar.n(this.f33795d, m10.getContent());
        }
        com.genexus.android.layout.p pVar = new com.genexus.android.layout.p((Context) this.f33792a, this.f33795d, this.f33796e, this.f33797f);
        pVar.c(oVar, m10);
        oVar.f();
        r((View) oVar, pVar.f(), pVar.h(), pVar.g());
        this.f33806o = oVar;
    }

    public List f() {
        return this.f33803l;
    }

    public boolean g() {
        g0 h10 = h();
        if (h10 == null || h10.getThemeClass() == null) {
            return false;
        }
        return h10.getThemeClass().r2();
    }

    public d5.h i() {
        return this.f33795d;
    }

    public List j() {
        return this.f33804m;
    }

    public List k() {
        return this.f33801j;
    }

    public c1 l(String str) {
        Iterator it = this.f33799h.iterator();
        while (it.hasNext()) {
            c1 c1Var = (c1) it.next();
            if (c1Var.getGxTag() != null && c1Var.getGxTag().equalsIgnoreCase(str)) {
                return c1Var;
            }
        }
        return null;
    }

    public void p() {
        this.f33795d.n(null);
    }
}
