package q2;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.genexus.android.core.controls.LoadingIndicatorView;
import com.genexus.android.core.controls.g1;
import com.genexus.android.core.controls.y;
import com.genexus.android.core.controls.y0;
import d4.o;
import e3.l0;
import g3.q;
import i2.q;
import java.util.List;
import k3.n;
import n5.t;
import u3.g0;

/* loaded from: classes.dex */
public class b extends com.simplecityapps.recyclerview_fastscroll.views.a implements y0, g1, d3.d, com.genexus.android.core.controls.grids.l, com.genexus.android.core.controls.grids.k {

    /* renamed from: i, reason: collision with root package name */
    private final n f32864i;

    /* renamed from: j, reason: collision with root package name */
    private final com.genexus.android.core.controls.grids.e f32865j;

    /* renamed from: k, reason: collision with root package name */
    private final k f32866k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f32867l;

    /* renamed from: m, reason: collision with root package name */
    private p3.j f32868m;

    /* renamed from: n, reason: collision with root package name */
    private int f32869n;

    /* renamed from: o, reason: collision with root package name */
    private e3.a f32870o;

    /* renamed from: p, reason: collision with root package name */
    private ActionMode f32871p;

    /* renamed from: q, reason: collision with root package name */
    private ActionMode.Callback f32872q;

    class a extends RecyclerView.t {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            super.onScrolled(recyclerView, i10, i11);
            if (b.this.f32867l) {
                if (b.this.F0() + (b.this.G0() * 5) >= b.this.getLayoutManager().getItemCount()) {
                    b.this.f32865j.H();
                }
            }
        }
    }

    /* renamed from: q2.b$b, reason: collision with other inner class name */
    class ActionModeCallbackC0277b implements ActionMode.Callback {
        ActionModeCallbackC0277b() {
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            if (menuItem.getItemId() != d.f32879a) {
                return false;
            }
            b.this.f32865j.N(b.this.f32870o);
            actionMode.finish();
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            actionMode.getMenuInflater().inflate(e.f32880a, menu);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            b.this.f32866k.x(false);
            b.this.f32871p = null;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }
    }

    public b(Context context, d5.c cVar, n nVar) {
        super(context);
        this.f32869n = -1;
        this.f32872q = new ActionModeCallbackC0277b();
        this.f32864i = nVar;
        if (nVar != null) {
            I0(nVar.W0(), nVar.R("@inverseLoad"));
        }
        com.genexus.android.core.controls.grids.e E0 = E0(cVar, nVar);
        this.f32865j = E0;
        M0(new y(getContext(), nVar));
        k kVar = new k(nVar, E0, this);
        this.f32866k = kVar;
        setAdapter(kVar);
        J0();
        addOnItemTouchListener(this);
    }

    private void J0() {
        addOnScrollListener(new a());
    }

    private void L0(o oVar) {
        for (int i10 = 0; i10 < oVar.f().size(); i10++) {
            this.f32866k.v(i10, ((r3.b) oVar.f().get(i10)).S());
        }
    }

    private void M0(y yVar) {
        LinearLayoutManager linearLayoutManager;
        if (getItemDecorationCount() > 0) {
            removeItemDecorationAt(0);
        }
        if (yVar.d() && (linearLayoutManager = (LinearLayoutManager) n5.d.a(LinearLayoutManager.class, getLayoutManager())) != null && linearLayoutManager.getOrientation() == 1) {
            if (yVar.c()) {
                addItemDecoration(new androidx.recyclerview.widget.i(getContext(), linearLayoutManager.getOrientation()));
            } else {
                addItemDecoration(new q2.a(yVar));
            }
        }
    }

    private void setFastScrollEnabled(s3.a aVar) {
        if (aVar == null || aVar.g() == null || !aVar.g().f() || aVar.g().c().size() <= 0) {
            setFastScrollEnabled(false);
            return;
        }
        setFastScrollEnabled(true);
        Integer r10 = t.r(getContext(), q.f29046c);
        if (r10 != null) {
            setPopupBgColor(r10.intValue());
        }
        this.f32866k.w(((l0) aVar.g().c().get(0)).getName());
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        this.f32865j.X(jVar);
        M0(new y(getContext(), this.f32864i, jVar));
        this.f32866k.notifyDataSetChanged();
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        List list = (List) n5.d.a(List.class, bVar.p());
        if (list != null) {
            for (int i10 = 0; i10 < list.size() && i10 < this.f32866k.getItemCount(); i10++) {
                this.f32865j.S(this.f32866k.j(i10), (com.genexus.android.layout.g) list.get(i10));
            }
        }
    }

    protected com.genexus.android.core.controls.grids.e E0(d5.c cVar, n nVar) {
        return new com.genexus.android.core.controls.grids.e(this, cVar, nVar, false);
    }

    protected int F0() {
        LinearLayoutManager linearLayoutManager;
        RecyclerView.o layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            if (!(layoutManager instanceof GridLayoutManager)) {
                return layoutManager.getItemCount();
            }
            linearLayoutManager = (GridLayoutManager) layoutManager;
        }
        return linearLayoutManager.findLastVisibleItemPosition();
    }

    protected int G0() {
        RecyclerView.o layoutManager = getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).U();
        }
        return 1;
    }

    public void H0(int i10) {
        this.f32869n = i10;
    }

    protected void I0(k3.m mVar, boolean z10) {
    }

    public void K0(boolean z10, String str, p3.j jVar) {
        k kVar;
        LinearLayout linearLayout;
        if (z10) {
            LoadingIndicatorView loadingIndicatorView = new LoadingIndicatorView(getContext());
            loadingIndicatorView.setStyle(LoadingIndicatorView.c.SMALL);
            if (jVar != null) {
                loadingIndicatorView.setThemeClass(jVar.a2());
            }
            loadingIndicatorView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 17.0f));
            linearLayout = new LinearLayout(getContext());
            linearLayout.setLayoutParams(new RecyclerView.p(-1, -2));
            linearLayout.addView(loadingIndicatorView);
            kVar = this.f32866k;
        } else {
            if (g0.f34473r.i(str)) {
                LoadingIndicatorView loadingIndicatorView2 = new LoadingIndicatorView(getContext());
                loadingIndicatorView2.setText(str);
                this.f32866k.u(loadingIndicatorView2);
                return;
            }
            kVar = this.f32866k;
            linearLayout = null;
        }
        kVar.u(linearLayout);
    }

    @Override // com.genexus.android.core.controls.y0
    public void c(o oVar) {
        setFastScrollEnabled(oVar.m());
        this.f32867l = oVar.o();
        int k10 = this.f32866k.k();
        this.f32866k.t(oVar);
        L0(oVar);
        if (k10 >= 0 && this.f32866k.k() == -1 && k10 < this.f32866k.getItemCount()) {
            this.f32866k.r(k10, false);
        }
        K0(oVar.o(), oVar.l(), this.f32868m);
    }

    @Override // com.genexus.android.core.controls.grids.l
    public void d(boolean z10, e3.a aVar) {
        ActionMode actionMode;
        this.f32866k.x(z10);
        if (z10) {
            this.f32870o = aVar;
            if (aVar == null || this.f32871p != null) {
                return;
            } else {
                actionMode = startActionMode(this.f32872q);
            }
        } else {
            actionMode = null;
            this.f32870o = null;
            ActionMode actionMode2 = this.f32871p;
            if (actionMode2 != null) {
                actionMode2.finish();
            }
        }
        this.f32871p = actionMode;
    }

    @Override // com.genexus.android.core.controls.y0
    public void e(y0.a aVar) {
        this.f32865j.V(aVar);
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f32868m;
    }

    @Override // com.genexus.android.core.controls.grids.k
    public void j() {
        this.f32865j.O();
    }

    @Override // com.genexus.android.core.controls.grids.l
    public void k(int i10, boolean z10) {
        this.f32866k.v(i10, z10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        int i14 = this.f32869n;
        if (i14 >= 0) {
            scrollToPosition(i14);
            this.f32869n = -1;
            super.onLayout(z10, i10, i11, i12, i13);
        }
    }

    @Override // d3.d
    public q.b r(String str) {
        if ("SelectedIndex".equalsIgnoreCase(str)) {
            return q.b.E(this.f32866k.k() + 1);
        }
        return null;
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f32868m = jVar;
        A(jVar);
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        int h10;
        if ("Select".equalsIgnoreCase(str) && list.size() == 1) {
            int h11 = ((q.b) list.get(0)).h() - 1;
            if (h11 >= this.f32866k.getItemCount()) {
                return null;
            }
            smoothScrollToPosition(h11);
            this.f32866k.r(h11, true);
        } else {
            if (!"Deselect".equalsIgnoreCase(str) || list.size() != 1 || (h10 = ((q.b) list.get(0)).h() - 1) >= this.f32866k.getItemCount()) {
                return null;
            }
            this.f32866k.i(h10, true);
        }
        return null;
    }
}
