package com.genexus.android.core.controls.grids;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.controls.g1;
import com.genexus.android.core.controls.w1;
import com.genexus.android.core.controls.y0;
import com.genexus.android.core.controls.z0;
import com.genexus.android.layout.GxLayout;
import com.genexus.android.layout.m;
import com.genexus.android.layout.p;
import d4.o;
import e3.b0;
import e3.l0;
import e3.m0;
import i2.t;
import i2.u;
import i2.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.WeakHashMap;
import k3.n;
import u3.g0;
import x2.h1;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final View f6769a;

    /* renamed from: b, reason: collision with root package name */
    private final n f6770b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f6771c;

    /* renamed from: d, reason: collision with root package name */
    private Integer f6772d;

    /* renamed from: e, reason: collision with root package name */
    private Activity f6773e;

    /* renamed from: f, reason: collision with root package name */
    private y0.a f6774f;

    /* renamed from: g, reason: collision with root package name */
    private WeakHashMap f6775g;

    /* renamed from: h, reason: collision with root package name */
    private WeakHashMap f6776h;

    /* renamed from: i, reason: collision with root package name */
    private HashMap f6777i;

    /* renamed from: j, reason: collision with root package name */
    private w1 f6778j;

    /* renamed from: k, reason: collision with root package name */
    private b0 f6779k;

    /* renamed from: l, reason: collision with root package name */
    private m0 f6780l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f6781m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f6782n;

    /* renamed from: o, reason: collision with root package name */
    private HashMap f6783o;

    /* renamed from: p, reason: collision with root package name */
    private f f6784p;

    /* renamed from: q, reason: collision with root package name */
    private d5.c f6785q;

    /* renamed from: r, reason: collision with root package name */
    private d f6786r;

    /* renamed from: s, reason: collision with root package name */
    private View.OnClickListener f6787s;

    /* renamed from: t, reason: collision with root package name */
    private View.OnClickListener f6788t;

    /* renamed from: u, reason: collision with root package name */
    private LayoutInflater f6789u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f6790v;

    class a implements View.OnClickListener {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (e.this.f6774f != null && (view instanceof z0)) {
                z0 z0Var = (z0) view;
                e.this.I(z0Var.getAction(), z0Var.getEntity(), new d5.b(view));
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (e.this.f6774f != null && (view instanceof com.genexus.android.core.controls.d)) {
                e.this.O();
                com.genexus.android.core.controls.d dVar = (com.genexus.android.core.controls.d) view;
                y2.a.x(e.this.C(dVar.getEntity(), new d5.b(view)), view, dVar.getEntity());
            }
        }
    }

    public e(View view, d5.c cVar, n nVar) {
        this(view, cVar, nVar, true);
    }

    private String A(r3.b bVar) {
        StringBuilder sb2 = new StringBuilder("");
        m0 m0Var = this.f6780l;
        if (m0Var != null && m0Var.f()) {
            for (l0 l0Var : this.f6780l.c()) {
                sb2.append(y3.l0.d(bVar.k(l0Var.getName()), l0Var.b()));
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public h1 C(r3.b bVar, d5.b bVar2) {
        h1 h1Var = (h1) this.f6775g.get(bVar);
        if (h1Var == null) {
            throw new IllegalStateException(String.format("Could not get UIContext associated to entity '%s'", bVar.o()));
        }
        h1Var.o(bVar2);
        return h1Var;
    }

    private void P(h hVar) {
        if (hVar.g() != null) {
            y2.a.B(hVar.d(), hVar.g());
        }
    }

    private boolean Y() {
        m0 m0Var = this.f6780l;
        return m0Var != null && m0Var.f();
    }

    private void d(g gVar, r3.b bVar, com.genexus.android.layout.e eVar) {
        com.genexus.android.layout.g j10 = com.genexus.android.layout.g.j(bVar);
        if (!eVar.l(j10)) {
            n();
        }
        com.genexus.android.layout.d dVar = new com.genexus.android.layout.d();
        dVar.f(j10);
        dVar.f(gVar.v());
        f(gVar, dVar);
    }

    private static void f(g gVar, com.genexus.android.layout.d dVar) {
        gVar.w(false);
        dVar.a(gVar);
        gVar.w(true);
    }

    private boolean h(r3.b bVar, o oVar, int i10, boolean z10, h hVar, d5.i iVar, g gVar, boolean z11, boolean z12) {
        iVar.D(gVar);
        gVar.x(hVar);
        hVar.q(this.f6769a, i10, bVar, z10);
        com.genexus.android.layout.e r10 = r(hVar);
        if (!z11) {
            f(gVar, r10);
        }
        g1 g1Var = (g1) n5.d.a(g1.class, this.f6769a);
        if (g1Var != null) {
            p3.j themeClass = g1Var.getThemeClass();
            if (themeClass != null) {
                p3.j i22 = i10 % 2 == 0 ? themeClass.i2() : themeClass.f2();
                GxLayout i11 = hVar.i();
                p3.j l10 = i11.l(i22);
                if (l10 != null) {
                    m.b(i11, l10);
                }
            }
        } else {
            GxLayout i12 = hVar.i();
            p3.j themeClass2 = i12.getThemeClass();
            if (themeClass2 != null) {
                m.b(i12, themeClass2);
            }
        }
        boolean d10 = y2.a.d(oVar, hVar, bVar, this.f6787s, this.f6788t, z12, z10, this.f6770b);
        d(gVar, bVar, r10);
        return d10;
    }

    private void i(ArrayList arrayList) {
        if (this.f6782n != null || arrayList == null) {
            return;
        }
        int size = arrayList.size();
        this.f6783o = new HashMap();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            String A = A((r3.b) arrayList.get(i10));
            if (g0.f34473r.i(A)) {
                try {
                    Integer.valueOf(A);
                    this.f6783o.put(A, Integer.valueOf(i10));
                } catch (NumberFormatException unused) {
                    this.f6783o.put(A.substring(0, 1).toUpperCase(Locale.getDefault()), Integer.valueOf(i10));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(this.f6783o.keySet());
        Collections.sort(arrayList2);
        String[] strArr = new String[arrayList2.size()];
        this.f6782n = strArr;
        arrayList2.toArray(strArr);
    }

    private h l(GridItemLayout gridItemLayout, d5.d dVar, k3.g0 g0Var, n nVar) {
        GxLayout gxLayout = (GxLayout) gridItemLayout.findViewById(t.F);
        gxLayout.setTag(g0Var.getName());
        gxLayout.removeAllViews();
        gxLayout.setBackground(null);
        gxLayout.n(dVar, g0Var.getContent());
        p pVar = new p(gridItemLayout.getContext(), dVar, (short) 1, (short) 0);
        pVar.c(gxLayout, g0Var);
        return new h(gridItemLayout, this.f6784p, pVar.f(), gxLayout, nVar.f2());
    }

    private Context q() {
        return this.f6769a.getContext();
    }

    private com.genexus.android.layout.e r(h hVar) {
        k3.g0 y10 = y(hVar.g(), hVar.j() % 2 == 0, hVar.k());
        com.genexus.android.layout.e eVar = (com.genexus.android.layout.e) this.f6777i.get(y10.getName());
        if (eVar != null) {
            return eVar;
        }
        com.genexus.android.layout.e eVar2 = new com.genexus.android.layout.e(y10);
        this.f6777i.put(y10.getName(), eVar2);
        return eVar2;
    }

    private int x() {
        if (this.f6772d == null) {
            boolean k22 = this.f6770b.k2();
            boolean z10 = this.f6770b.h2() != n.c.None;
            this.f6772d = Integer.valueOf((k22 && z10) ? u.f29142l : (!k22 || z10) ? (k22 || !z10) ? u.f29141k : u.f29144n : u.f29143m);
        }
        return this.f6772d.intValue();
    }

    public Object[] B(ArrayList arrayList) {
        if (!Y()) {
            return new Object[0];
        }
        i(arrayList);
        return this.f6782n;
    }

    public boolean D(r3.b bVar) {
        if (bVar == null) {
            return false;
        }
        k3.g0 y10 = y(bVar, true, false);
        return (y(bVar, true, true) == y10 && y(bVar, false, true) == y(bVar, false, false)) ? false : true;
    }

    public boolean E(r3.b bVar, r3.b bVar2) {
        return this.f6786r.c(bVar, bVar2);
    }

    protected boolean F() {
        return false;
    }

    public void G(ArrayList arrayList) {
        Iterator it = new ArrayList(this.f6775g.keySet()).iterator();
        while (it.hasNext()) {
            r3.b bVar = (r3.b) it.next();
            if (!arrayList.contains(bVar)) {
                this.f6775g.remove(bVar);
            }
        }
    }

    public void H() {
        y0.a aVar = this.f6774f;
        if (aVar != null) {
            aVar.b();
        }
    }

    public boolean I(e3.a aVar, r3.b bVar, d5.b bVar2) {
        d3.f fVar;
        if (!d5.e.k(aVar.getName()) && p() != null && (fVar = (d3.f) n5.d.a(d3.f.class, p().getCurrentFocus())) != null) {
            fVar.F();
        }
        O();
        g0.f34465j.b("gridHelper runAction");
        if (!this.f6775g.isEmpty()) {
            y0.a aVar2 = this.f6774f;
            if (aVar2 != null) {
                return aVar2.a(C(bVar, bVar2), aVar, bVar);
            }
            return false;
        }
        g0.f34465j.c("gridHelper runAction. Cannot run " + aVar.getName() + " GridItemContext empty.");
        return false;
    }

    public boolean J(r3.b bVar) {
        return L(bVar, null, null);
    }

    public boolean K(r3.b bVar, d5.b bVar2) {
        return L(bVar, bVar2, null);
    }

    public boolean L(r3.b bVar, d5.b bVar2, Runnable runnable) {
        O();
        y0.a aVar = this.f6774f;
        if (aVar != null) {
            return aVar.c(C(bVar, bVar2), bVar, runnable);
        }
        return false;
    }

    public boolean M(r3.b bVar, Runnable runnable) {
        return L(bVar, null, runnable);
    }

    public boolean N(e3.a aVar) {
        O();
        y0.a aVar2 = this.f6774f;
        if (aVar2 != null) {
            return aVar2.a(null, aVar, null);
        }
        return false;
    }

    public void O() {
        Iterator it = y.d(GridItemLayout.class, this.f6769a).iterator();
        while (it.hasNext()) {
            P(((GridItemLayout) it.next()).getItemInfo());
        }
    }

    public void Q(int i10, int i11) {
        f fVar = this.f6784p;
        if (i10 == fVar.f6794b && i11 == fVar.f6795c) {
            return;
        }
        Iterator it = this.f6770b.d2().iterator();
        while (it.hasNext()) {
            y2.a.D((k3.g0) it.next(), i10, i11);
        }
        Iterator it2 = this.f6770b.X1().iterator();
        while (it2.hasNext()) {
            y2.a.D((k3.g0) it2.next(), i10, i11);
        }
        this.f6784p = new f(i10, i11, this.f6784p.f6796d);
    }

    public void R(o oVar) {
        this.f6779k = oVar.m() != null ? oVar.m().d() : null;
        this.f6780l = oVar.m() != null ? oVar.m().g() : null;
        boolean z10 = oVar.m() != null && oVar.m().n();
        this.f6781m = z10;
        this.f6786r.e(this.f6779k, this.f6780l, z10);
        G(oVar.f());
    }

    public void S(r3.b bVar, com.genexus.android.layout.g gVar) {
        if (this.f6776h == null) {
            this.f6776h = new WeakHashMap();
        }
        this.f6776h.put(bVar, gVar);
    }

    public void T(View view, View view2, r3.b bVar, r3.b bVar2, boolean z10) {
        U(h.c(view), h.c(view2), bVar, bVar2, z10);
    }

    public void U(h hVar, h hVar2, r3.b bVar, r3.b bVar2, boolean z10) {
        if (this.f6770b.l2()) {
            this.f6786r.g(hVar, hVar2, bVar, bVar2, z10);
        } else {
            this.f6786r.h(hVar, bVar, bVar2);
        }
    }

    public void V(y0.a aVar) {
        this.f6774f = aVar;
    }

    public void W(int i10) {
        if (i10 != this.f6784p.f6796d) {
            Iterator it = this.f6770b.d2().iterator();
            while (it.hasNext()) {
                ((k3.g0) it.next()).g2(i10);
            }
            Iterator it2 = this.f6770b.X1().iterator();
            while (it2.hasNext()) {
                ((k3.g0) it2.next()).g2(i10);
            }
            f fVar = this.f6784p;
            this.f6784p = new f(fVar.f6794b, fVar.f6795c, i10);
        }
    }

    public void X(p3.j jVar) {
        this.f6778j.A(jVar);
    }

    public void c(ViewGroup.LayoutParams layoutParams) {
        this.f6778j.b(layoutParams);
    }

    public void e(TextView textView) {
        g1 g1Var = (g1) n5.d.a(g1.class, this.f6769a);
        p3.j themeClass = g1Var != null ? g1Var.getThemeClass() : this.f6770b.getThemeClass();
        if (themeClass != null) {
            p3.j g22 = themeClass.g2();
            if (g22 == null) {
                g22 = new p3.j(themeClass.Z1(), themeClass.I1());
            }
            n5.t.N(textView, g22);
            n5.t.J(textView, g22, n5.a.b(this.f6770b));
            p3.f H1 = g22.H1();
            if (H1.f()) {
                textView.setPadding(g0.f34458c.f(4), 0, 0, 0);
            } else {
                textView.setPadding(H1.f32564a, H1.f32565b, H1.f32566c, H1.f32567d);
            }
        }
    }

    public void g(View view, r3.b bVar, o oVar, int i10, boolean z10) {
        com.genexus.android.layout.g gVar;
        g gVar2;
        h c10 = h.c(view);
        d5.i f10 = c10.f();
        if (c10.g() != bVar && (gVar2 = (g) this.f6775g.get(c10.g())) != null) {
            r(c10).l(gVar2.v());
        }
        g gVar3 = (g) this.f6775g.get(bVar);
        if (gVar3 == null) {
            gVar3 = k(bVar);
        }
        h(bVar, oVar, i10, z10, c10, f10, gVar3, false, false);
        WeakHashMap weakHashMap = this.f6776h;
        if (weakHashMap == null || (gVar = (com.genexus.android.layout.g) weakHashMap.get(bVar)) == null) {
            return;
        }
        gVar.a(gVar3);
    }

    public void j(ArrayList arrayList) {
        if (Y()) {
            this.f6782n = null;
            i(arrayList);
        }
    }

    public g k(r3.b bVar) {
        g gVar = new g(this.f6774f.d(), this);
        this.f6775g.put(bVar, gVar);
        return gVar;
    }

    public View m(k3.g0 g0Var) {
        d5.i iVar = new d5.i(new g(this.f6774f.d(), this), this, null);
        if (this.f6789u == null) {
            this.f6789u = LayoutInflater.from(q());
        }
        View inflate = this.f6789u.inflate(x(), (ViewGroup) null);
        h l10 = l((GridItemLayout) inflate, iVar, g0Var, this.f6770b);
        l10.a(inflate);
        l10.o(iVar);
        return inflate;
    }

    void n() {
        this.f6790v = true;
    }

    public void o(View view) {
        if (view != null) {
            view.setTag(t.f29109n0, null);
        }
        h c10 = h.c(view);
        if (c10 != null) {
            if (c10.g() != null) {
                g gVar = (g) this.f6775g.get(c10.g());
                com.genexus.android.layout.e r10 = r(c10);
                if (gVar != null && !r10.l(gVar.v())) {
                    n();
                }
            } else {
                g0.f34465j.b("ViewInfo data null , view already discarded.");
            }
            if (!F()) {
                P(c10);
            }
            c10.p(-1, null, false);
            if (this.f6771c) {
                return;
            }
            h.b(view);
        }
    }

    public Activity p() {
        if (this.f6773e == null) {
            Context q10 = q();
            this.f6773e = q10 instanceof Activity ? (Activity) q10 : ActivityHelper.j();
        }
        return this.f6773e;
    }

    public d5.c s() {
        return this.f6785q;
    }

    public n t() {
        return this.f6770b;
    }

    public View u() {
        return this.f6769a;
    }

    public CharSequence v(r3.b bVar) {
        return this.f6786r.b(bVar);
    }

    public h w(i iVar, int i10, View view, boolean z10, boolean z11) {
        boolean z12;
        d5.i f10;
        View view2 = view;
        if (view2 != null && view2.getTag(t.f29109n0) != null) {
            g0.f34465j.c("If passing in a previousView for reusing, make sure discardItemView() was called on it before.");
            view2 = null;
        }
        if (this.f6789u == null) {
            this.f6789u = LayoutInflater.from(q());
        }
        r3.b a10 = iVar.a(i10);
        g gVar = (g) this.f6775g.get(a10);
        if (gVar == null) {
            gVar = k(a10);
        }
        g gVar2 = gVar;
        h c10 = h.c(view2);
        if (view2 == null || c10 == null || c10.m() == null || !c10.m().equals(this.f6784p)) {
            view2 = this.f6789u.inflate(x(), (ViewGroup) null);
            z12 = true;
        } else {
            z12 = this.f6790v;
        }
        if (z12) {
            d5.i iVar2 = new d5.i(gVar2, this, a10);
            c10 = l((GridItemLayout) view2, iVar2, y(a10, i10 % 2 == 0, z11), this.f6770b);
            c10.a(view2);
            c10.o(iVar2);
            f10 = iVar2;
        } else {
            f10 = c10.f();
        }
        h hVar = c10;
        if (hVar.h() != null) {
            e(hVar.h());
        }
        this.f6790v = h(a10, iVar.getData(), i10, z10, hVar, f10, gVar2, z12, this.f6790v) | this.f6790v;
        hVar.n().setTag(t.f29109n0, Boolean.TRUE);
        return hVar;
    }

    public k3.g0 y(r3.b bVar, boolean z10, boolean z11) {
        com.genexus.android.layout.g j10 = com.genexus.android.layout.g.j(bVar);
        String e10 = j10.e(this.f6770b.getName(), "ItemLayout");
        String e11 = j10.e(this.f6770b.getName(), "ItemSelectedLayout");
        if (z11) {
            k3.g0 Y1 = this.f6770b.Y1(e11, z10);
            if (Y1 == null) {
                Y1 = this.f6770b.S1(z10);
            }
            if (Y1 != null) {
                return Y1;
            }
        }
        k3.g0 Y12 = this.f6770b.Y1(e10, z10);
        return Y12 == null ? this.f6770b.R1(z10) : Y12;
    }

    public int z(int i10, ArrayList arrayList) {
        if (!Y()) {
            return 0;
        }
        i(arrayList);
        String[] strArr = this.f6782n;
        if (i10 < strArr.length) {
            return ((Integer) this.f6783o.get(strArr[i10])).intValue();
        }
        return 0;
    }

    public e(View view, d5.c cVar, n nVar, boolean z10) {
        this.f6787s = new a();
        this.f6788t = new b();
        this.f6769a = view;
        this.f6785q = cVar;
        this.f6770b = nVar;
        this.f6771c = !g0.f34456a.e() && z10;
        this.f6775g = new WeakHashMap();
        this.f6777i = new HashMap();
        this.f6784p = new f(-1, -1, -1);
        this.f6778j = new w1(view, nVar);
        this.f6786r = new d(view, nVar);
    }
}
