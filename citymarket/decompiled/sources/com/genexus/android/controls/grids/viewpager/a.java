package com.genexus.android.controls.grids.viewpager;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.b;
import com.genexus.android.core.controls.g1;
import com.genexus.android.core.controls.grids.e;
import com.genexus.android.core.controls.grids.j;
import com.genexus.android.core.controls.y0;
import d3.d;
import d4.o;
import d5.c;
import g3.q;
import java.util.List;
import java.util.Map;
import k3.d0;
import k3.m;
import k3.n;
import k3.w;
import r2.g;
import u3.g0;
import x3.h;

/* loaded from: classes.dex */
public class a extends LinearLayout implements y0, g1, j, d, d3.b {

    /* renamed from: a, reason: collision with root package name */
    private n f6455a;

    /* renamed from: b, reason: collision with root package name */
    private com.genexus.android.controls.grids.viewpager.b f6456b;

    /* renamed from: c, reason: collision with root package name */
    private c f6457c;

    /* renamed from: d, reason: collision with root package name */
    private e f6458d;

    /* renamed from: e, reason: collision with root package name */
    private d0 f6459e;

    /* renamed from: f, reason: collision with root package name */
    private androidx.viewpager.widget.b f6460f;

    /* renamed from: g, reason: collision with root package name */
    private GxCirclePageIndicator f6461g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f6462h;

    /* renamed from: i, reason: collision with root package name */
    private int f6463i;

    /* renamed from: j, reason: collision with root package name */
    protected com.genexus.android.controls.grids.magazineviewer.c f6464j;

    /* renamed from: k, reason: collision with root package name */
    private p3.j f6465k;

    private class b extends b.m {
        private b() {
        }

        @Override // androidx.viewpager.widget.b.j
        public void onPageSelected(int i10) {
            a.this.f6463i = i10;
            a.this.f6456b.A(i10);
            a.this.K(i10);
            a.this.O();
        }
    }

    public a(Context context, c cVar, n nVar) {
        super(context);
        this.f6462h = false;
        this.f6463i = 0;
        this.f6464j = new com.genexus.android.controls.grids.magazineviewer.c();
        this.f6457c = cVar;
        setLayoutDefinition(nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(int i10) {
        e3.a i12 = this.f6455a.i1("PageChanged");
        if (i12 == null || i10 < 0 || i10 >= this.f6456b.f()) {
            return;
        }
        this.f6458d.I(i12, this.f6456b.a(i10), new d5.b(this));
    }

    private void L() {
        this.f6458d.Q(this.f6459e.c(), this.f6459e.a());
        setOrientation(1);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        setLayoutParams(layoutParams);
        LayoutInflater layoutInflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
        if (this.f6464j.j()) {
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            layoutInflater.inflate(g.f33327b, relativeLayout);
            addView(relativeLayout, -1, -1);
        } else {
            layoutInflater.inflate(g.f33326a, this);
        }
        this.f6460f = (androidx.viewpager.widget.b) findViewById(r2.e.f33323a);
        GxCirclePageIndicator gxCirclePageIndicator = (GxCirclePageIndicator) findViewById(r2.e.f33324b);
        this.f6461g = gxCirclePageIndicator;
        gxCirclePageIndicator.setOnPageChangeListener(new b());
        this.f6461g.setOptions(this.f6464j);
    }

    private void N() {
        if (this.f6456b == null) {
            com.genexus.android.controls.grids.viewpager.b bVar = new com.genexus.android.controls.grids.viewpager.b(getContext(), this, this.f6458d, this.f6455a);
            this.f6456b = bVar;
            this.f6460f.setAdapter(bVar);
            this.f6461g.setViewPager(this.f6460f);
            this.f6456b.z(this.f6460f.getCurrentItem(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O() {
        boolean z10 = this.f6462h && getCurrentPage() + 2 >= this.f6456b.f();
        if (z10) {
            this.f6458d.H();
        }
        return z10;
    }

    private void setLayoutDefinition(w wVar) {
        n nVar = (n) wVar;
        this.f6455a = nVar;
        if (nVar != null) {
            setControlInfo(nVar.W0());
        }
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        this.f6458d.X(jVar);
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        if (!"CurrentPage".equalsIgnoreCase(str) || bVar == null) {
            return;
        }
        this.f6460f.setCurrentItem(h.a(bVar.h() - 1, 0, this.f6456b.f() - 1));
    }

    public void M(View view) {
        this.f6458d.J(this.f6456b.a(this.f6463i));
    }

    @Override // com.genexus.android.core.controls.y0
    public void c(o oVar) {
        int i10;
        N();
        this.f6456b.B(oVar);
        this.f6462h = oVar.o();
        if (this.f6456b.f() > 0 && (i10 = this.f6463i) >= 0 && i10 < this.f6456b.f() && this.f6463i != this.f6460f.getCurrentItem()) {
            this.f6460f.Q(this.f6463i, false);
            this.f6461g.c();
        }
        if (O()) {
            return;
        }
        this.f6461g.c();
    }

    @Override // com.genexus.android.core.controls.y0
    public void e(y0.a aVar) {
        e eVar = new e(this, this.f6457c, this.f6455a);
        this.f6458d = eVar;
        eVar.V(aVar);
    }

    @Override // d3.b
    public String getControlId() {
        return this.f6455a.getName();
    }

    public int getCurrentPage() {
        return this.f6463i;
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f6465k;
    }

    @Override // d3.b
    public void k(Map map) {
        setCurrentPage(((Integer) map.get("CurrentPage")).intValue());
        this.f6460f.Q(this.f6463i, false);
    }

    @Override // d3.b
    public void m(Map map) {
        map.put("CurrentPage", Integer.valueOf(getCurrentPage()));
    }

    @Override // d3.d
    public q.b r(String str) {
        int x10;
        int i10;
        if ("CurrentPage".equalsIgnoreCase(str)) {
            x10 = this.f6463i;
        } else {
            if (!"SelectedIndex".equalsIgnoreCase(str)) {
                return null;
            }
            com.genexus.android.controls.grids.viewpager.b bVar = this.f6456b;
            if (bVar == null) {
                i10 = 0;
                return q.b.E(i10);
            }
            x10 = bVar.x();
        }
        i10 = x10 + 1;
        return q.b.E(i10);
    }

    @Override // com.genexus.android.core.controls.grids.j
    public void setAbsoluteSize(d0 d0Var) {
        this.f6459e = new d0(d0Var.c(), d0Var.a() - this.f6464j.b());
        L();
    }

    protected void setControlInfo(m mVar) {
        com.genexus.android.controls.grids.magazineviewer.c cVar = new com.genexus.android.controls.grids.magazineviewer.c();
        this.f6464j = cVar;
        cVar.t(mVar.R("@SDPagedGridShowPageController"));
        p3.j i10 = g0.f34475t.i(mVar.k("@SDPagedGridPageControllerClass"));
        if (i10 != null) {
            this.f6464j.m(i10);
        }
    }

    public void setCurrentPage(int i10) {
        this.f6463i = i10;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        this.f6458d.c(layoutParams);
        super.setLayoutParams(layoutParams);
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f6465k = jVar;
        A(jVar);
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        if (!"Select".equalsIgnoreCase(str) || list.size() != 1) {
            return null;
        }
        int h10 = ((q.b) list.get(0)).h() - 1;
        setCurrentPage(h10);
        this.f6460f.Q(h10, false);
        com.genexus.android.controls.grids.viewpager.b bVar = this.f6456b;
        if (bVar == null) {
            return null;
        }
        bVar.z(h10, true);
        return null;
    }
}
