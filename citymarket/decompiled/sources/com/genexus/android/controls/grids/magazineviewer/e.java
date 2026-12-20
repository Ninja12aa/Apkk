package com.genexus.android.controls.grids.magazineviewer;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.b;
import com.genexus.android.controls.grids.magazineviewer.c;
import com.genexus.android.controls.grids.viewpager.AutoGrowViewPager;
import com.genexus.android.controls.grids.viewpager.GxCirclePageIndicator;
import com.genexus.android.core.controls.g1;
import com.genexus.android.core.controls.grids.j;
import com.genexus.android.core.controls.y0;
import d3.a;
import d4.o;
import g3.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import k3.d0;
import k3.m;
import k3.n;
import k3.w;
import org.locationtech.spatial4j.io.PolyshapeWriter;
import u3.g0;

/* loaded from: classes.dex */
public class e extends LinearLayout implements y0, g1, j, d3.d, d3.a, d3.b {

    /* renamed from: a, reason: collision with root package name */
    private n f6422a;

    /* renamed from: b, reason: collision with root package name */
    private com.genexus.android.controls.grids.magazineviewer.b f6423b;

    /* renamed from: c, reason: collision with root package name */
    private d5.c f6424c;

    /* renamed from: d, reason: collision with root package name */
    protected c f6425d;

    /* renamed from: e, reason: collision with root package name */
    private com.genexus.android.core.controls.grids.e f6426e;

    /* renamed from: f, reason: collision with root package name */
    private com.genexus.android.core.controls.grids.c f6427f;

    /* renamed from: g, reason: collision with root package name */
    private d0 f6428g;

    /* renamed from: h, reason: collision with root package name */
    private GxCirclePageIndicator f6429h;

    /* renamed from: i, reason: collision with root package name */
    private androidx.viewpager.widget.b f6430i;

    /* renamed from: j, reason: collision with root package name */
    private b f6431j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f6432k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f6433l;

    /* renamed from: m, reason: collision with root package name */
    private int f6434m;

    /* renamed from: n, reason: collision with root package name */
    private int f6435n;

    /* renamed from: o, reason: collision with root package name */
    private int f6436o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f6437p;

    /* renamed from: q, reason: collision with root package name */
    private p3.j f6438q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f6439r;

    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            e.this.f6423b.m();
        }
    }

    private class b extends b.m {
        private b() {
        }

        @Override // androidx.viewpager.widget.b.j
        public void onPageSelected(int i10) {
            if (e.this.f6437p) {
                e.this.f6437p = false;
            } else {
                if (e.this.getResources().getConfiguration().orientation == 1) {
                    e.this.f6435n = i10;
                } else {
                    e.this.f6436o = i10;
                }
                e eVar = e.this;
                eVar.f6434m = i10 * eVar.f6425d.e();
                e.this.f6433l = true;
                e.this.f6427f.q(e.this.f6434m, true);
                e.this.W();
            }
            e.this.Z();
            e.this.a0();
        }

        /* synthetic */ b(e eVar, a aVar) {
            this();
        }
    }

    public e(Context context, d5.c cVar, n nVar) {
        super(context);
        this.f6432k = false;
        this.f6433l = false;
        this.f6434m = 0;
        this.f6435n = 0;
        this.f6436o = 0;
        this.f6437p = false;
        this.f6439r = false;
        this.f6424c = cVar;
        setLayoutDefinition(nVar);
    }

    private void T(Boolean bool) {
        d0 d0Var = this.f6428g;
        int b10 = this.f6425d.b();
        this.f6425d.t(bool.booleanValue());
        this.f6428g = new d0(d0Var.c(), d0Var.a() + (b10 - this.f6425d.b()));
    }

    private void U(int i10, boolean z10) {
        int e10 = i10 / this.f6425d.e();
        if (i10 % this.f6425d.e() != 0) {
            e10++;
        }
        if (z10) {
            this.f6437p = true;
        }
        int i11 = e10 - 1;
        this.f6430i.Q(i11, false);
        setCurrentPage(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        e3.a i12 = this.f6422a.i1("PageChanged");
        int currentPage = getCurrentPage();
        int e10 = this.f6425d.e() * currentPage;
        g0.f34465j.b("GxMagazineViewer firePageChanged currentpage " + currentPage + " selectedIndex " + e10);
        if (i12 != null) {
            try {
                this.f6439r = false;
                this.f6426e.I(i12, this.f6427f.a(e10), new d5.b(this));
            } catch (IllegalStateException unused) {
                g0.f34465j.b("GxMagazineViewer, firePageChangedEvent could not be performed yet");
                this.f6439r = true;
            }
        }
    }

    private void X() {
        setOrientation(1);
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        if (this.f6425d.j()) {
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            layoutInflater.inflate(r2.g.f33327b, relativeLayout);
            addView(relativeLayout, -1, -1);
        } else {
            layoutInflater.inflate(r2.g.f33326a, this);
        }
        this.f6431j = new b(this, null);
        this.f6430i = (androidx.viewpager.widget.b) findViewById(r2.e.f33323a);
        if (this.f6422a.j2() && this.f6422a.w1()) {
            ((AutoGrowViewPager) this.f6430i).setAutoGrow(true);
        }
        GxCirclePageIndicator gxCirclePageIndicator = (GxCirclePageIndicator) findViewById(r2.e.f33324b);
        this.f6429h = gxCirclePageIndicator;
        gxCirclePageIndicator.setOnPageChangeListener(this.f6431j);
        this.f6427f = new com.genexus.android.core.controls.grids.c(getContext(), this.f6426e, this.f6422a);
        V(true);
    }

    private boolean Y(int i10) {
        int e10 = i10 / this.f6425d.e();
        if (i10 % this.f6425d.e() != 0) {
            e10++;
        }
        return e10 != getCurrentPage() + 1 && i10 % this.f6425d.e() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        com.genexus.android.core.activities.b k10 = com.genexus.android.core.activities.b.k(this.f6424c.p().e());
        if (k10 != null) {
            k10.z(a.EnumC0187a.GRID_PAGE_CHANGED);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a0() {
        boolean z10 = this.f6432k && getCurrentPage() + 2 >= this.f6423b.f();
        if (z10) {
            this.f6426e.H();
        }
        return z10;
    }

    private void b0() {
        this.f6429h.setOptions(this.f6425d);
        this.f6423b.w(this.f6428g);
        this.f6423b.m();
    }

    private int getCurrentPage() {
        return getResources().getConfiguration().orientation == 1 ? this.f6435n : this.f6436o;
    }

    private void setCurrentPage(int i10) {
        if (getResources().getConfiguration().orientation == 1) {
            this.f6435n = i10;
        } else {
            this.f6436o = i10;
        }
    }

    private void setLayoutDefinition(w wVar) {
        n nVar = (n) wVar;
        this.f6422a = nVar;
        if (nVar != null) {
            setControlInfo(nVar.W0());
        }
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        this.f6426e.X(jVar);
    }

    public void B(String str, q.b bVar) {
        if (!"CurrentPage".equalsIgnoreCase(str) || bVar == null) {
            if ("SelectedIndex".equalsIgnoreCase(str)) {
                this.f6427f.q(Integer.valueOf(bVar.h() - 1).intValue(), true);
                return;
            } else {
                if ("ShowPageController".equalsIgnoreCase(str)) {
                    T(g0.f34473r.z(String.valueOf(bVar)));
                    b0();
                    return;
                }
                return;
            }
        }
        if (this.f6423b != null) {
            int max = Math.max(1, bVar.h());
            int f10 = this.f6423b.f();
            if (f10 > 0) {
                max = Math.min(max, f10);
                g0.f34465j.b("GxMagazineViewer set current item " + max + " total " + f10);
                this.f6430i.Q(max + (-1), false);
            }
            setCurrentPage(max - 1);
        }
    }

    protected void V(boolean z10) {
        androidx.viewpager.widget.b bVar;
        if (this.f6427f == null || this.f6425d == null || this.f6426e == null || (bVar = this.f6430i) == null) {
            throw new IllegalStateException("Cannot finishViewInitialization without calling initView first");
        }
        int currentItem = bVar.getCurrentItem();
        this.f6423b = new com.genexus.android.controls.grids.magazineviewer.b(new com.genexus.android.controls.grids.magazineviewer.a(getContext(), this.f6425d, this.f6427f, this.f6426e), this.f6428g);
        if (z10) {
            this.f6427f.registerDataSetObserver(new a());
        }
        this.f6430i.setAdapter(this.f6423b);
        this.f6429h.setViewPager(this.f6430i);
        this.f6429h.setOptions(this.f6425d);
        int currentItem2 = this.f6430i.getCurrentItem();
        if (currentItem2 != currentItem) {
            this.f6431j.onPageSelected(currentItem2);
        }
    }

    @Override // com.genexus.android.core.controls.y0
    public void c(o oVar) {
        this.f6427f.t(oVar);
        this.f6423b.m();
        this.f6432k = oVar.o();
        if (this.f6423b.f() > 0 && getCurrentPage() >= 0 && getCurrentPage() < this.f6423b.f()) {
            if (getCurrentPage() != this.f6430i.getCurrentItem()) {
                this.f6437p = true;
                this.f6430i.Q(getCurrentPage(), false);
            } else if (this.f6439r) {
                g0.f34465j.b("firePageChangedEvent pending");
                W();
            }
        }
        if (a0()) {
            return;
        }
        this.f6429h.c();
        if (this.f6423b.f() == 1) {
            T(Boolean.FALSE);
            b0();
        }
    }

    @Override // com.genexus.android.core.controls.y0
    public void e(y0.a aVar) {
        com.genexus.android.core.controls.grids.e eVar = new com.genexus.android.core.controls.grids.e(this, this.f6424c, this.f6422a, false);
        this.f6426e = eVar;
        eVar.V(aVar);
    }

    @Override // d3.b
    public String getControlId() {
        return this.f6422a.getName();
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f6438q;
    }

    @Override // d3.b
    public void k(Map map) {
        this.f6433l = ((Boolean) map.get("RecalculatePage")).booleanValue();
        this.f6434m = ((Integer) map.get("CurrentFirstItem")).intValue();
        this.f6435n = ((Integer) map.get("CurrentPagePortrait")).intValue();
        this.f6436o = ((Integer) map.get("CurrentPageLandscape")).intValue();
        if (this.f6433l) {
            setCurrentPage(this.f6434m / this.f6425d.e());
            this.f6434m = getCurrentPage() * this.f6425d.e();
            this.f6433l = false;
            if (getCurrentPage() != this.f6430i.getCurrentItem()) {
                this.f6430i.Q(getCurrentPage(), false);
            }
        }
    }

    @Override // d3.b
    public void m(Map map) {
        map.put("RecalculatePage", Boolean.valueOf(this.f6433l));
        map.put("CurrentFirstItem", Integer.valueOf(this.f6434m));
        map.put("CurrentPagePortrait", Integer.valueOf(this.f6435n));
        map.put("CurrentPageLandscape", Integer.valueOf(this.f6436o));
    }

    public q.b r(String str) {
        int i10;
        if ("CurrentPage".equalsIgnoreCase(str)) {
            i10 = getCurrentPage();
        } else {
            if (!"SelectedIndex".equalsIgnoreCase(str)) {
                return null;
            }
            i10 = this.f6427f.i();
        }
        return q.b.E(i10 + 1);
    }

    @Override // d3.a
    public void s(a.EnumC0187a enumC0187a) {
        androidx.viewpager.widget.b bVar;
        if (enumC0187a != a.EnumC0187a.ACTIVITY_DESTROYED || (bVar = this.f6430i) == null) {
            return;
        }
        bVar.setAdapter(null);
    }

    @Override // com.genexus.android.core.controls.grids.j
    public void setAbsoluteSize(d0 d0Var) {
        this.f6428g = new d0(d0Var.c(), d0Var.a() - this.f6425d.b());
        X();
    }

    protected void setControlInfo(m mVar) {
        c cVar;
        c.a aVar;
        this.f6425d = new c();
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : g0.f34473r.c(mVar.k("@SDMagazineViewerRowsPerColumn"), PolyshapeWriter.KEY_SEPERATOR)) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str)));
            }
        } catch (NumberFormatException e10) {
            g0.f34465j.e("Invalid SDMagazineViewerRowsPerColumn", e10);
        }
        this.f6425d.q(arrayList);
        this.f6425d.p(mVar.y("@SDMagazineViewerItemsPerPage"));
        this.f6425d.o(mVar.k("@SDMagazineViewerHeaderText"));
        this.f6425d.t(mVar.R("@SDMagazineViewerShowFooter"));
        if (mVar.k("@SDMagazineViewerPageLayout").compareToIgnoreCase("specific") == 0) {
            cVar = this.f6425d;
            aVar = c.a.Specific;
        } else {
            cVar = this.f6425d;
            aVar = c.a.Random;
        }
        cVar.r(aVar);
        p3.j i10 = g0.f34475t.i(mVar.k("@SDMagazineViewerPageControllerClass"));
        if (i10 != null) {
            this.f6425d.m(i10);
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        this.f6426e.c(layoutParams);
        super.setLayoutParams(layoutParams);
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f6438q = jVar;
        A(jVar);
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        if ("EnsureVisible".equalsIgnoreCase(str) && list.size() == 1) {
            int h10 = ((q.b) list.get(0)).h();
            if (h10 <= 0) {
                return null;
            }
            U(h10, false);
            return null;
        }
        if (!"Select".equalsIgnoreCase(str) || list.size() != 1) {
            return null;
        }
        int h11 = ((q.b) list.get(0)).h();
        boolean Y = Y(h11);
        U(h11, false);
        int i10 = h11 - 1;
        this.f6427f.q(i10, false);
        if (!Y) {
            return null;
        }
        this.f6427f.q(i10, false);
        return null;
    }
}
