package com.genexus.android.core.controls;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.genexus.android.core.controls.grids.GridItemLayout;
import com.genexus.android.core.controls.o0;
import com.genexus.android.core.controls.y0;
import g3.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import k3.n;
import y3.t2;

/* loaded from: classes.dex */
public class o0 extends ListView implements y0, g1, d3.d, com.genexus.android.core.controls.grids.l, com.genexus.android.core.controls.grids.k, AbsListView.RecyclerListener {

    /* renamed from: a, reason: collision with root package name */
    private final d5.c f6891a;

    /* renamed from: b, reason: collision with root package name */
    private final k3.n f6892b;

    /* renamed from: c, reason: collision with root package name */
    private final m1 f6893c;

    /* renamed from: d, reason: collision with root package name */
    private final com.genexus.android.core.controls.grids.c f6894d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6895e;

    /* renamed from: f, reason: collision with root package name */
    private e3.a f6896f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6897g;

    /* renamed from: h, reason: collision with root package name */
    private Drawable f6898h;

    /* renamed from: i, reason: collision with root package name */
    private Drawable f6899i;

    /* renamed from: j, reason: collision with root package name */
    private p3.j f6900j;

    /* renamed from: k, reason: collision with root package name */
    private final AbsListView.OnScrollListener f6901k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f6902l;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o0.this.setSelection(0);
        }
    }

    class b {

        /* renamed from: a, reason: collision with root package name */
        private boolean f6904a = false;

        /* renamed from: b, reason: collision with root package name */
        private boolean f6905b = false;

        b() {
        }

        private void a() {
            if (this.f6904a && this.f6905b && o0.this.f6892b.g2() == n.b.KeepWhileExecuting) {
                u3.f fVar = u3.g0.f34458c;
                com.genexus.android.core.controls.grids.c cVar = o0.this.f6894d;
                Objects.requireNonNull(cVar);
                fVar.h(new p0(cVar));
            }
        }

        public void b() {
            this.f6905b = true;
            a();
        }

        public void c() {
            this.f6904a = true;
            a();
        }
    }

    class c implements AbsListView.OnScrollListener {
        c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
            o0.this.f6893c.d0();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
        }
    }

    private class d implements AbsListView.MultiChoiceModeListener {

        /* renamed from: a, reason: collision with root package name */
        private List f6908a;

        private d() {
        }

        private void a(ActionMode actionMode) {
            actionMode.setTitle(String.format(u3.g0.f34473r.q(i2.w.T), Integer.valueOf(o0.this.getCheckedItemCount())));
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            o0.this.f6893c.N(((k3.p) this.f6908a.get(menuItem.getItemId())).G());
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            a(actionMode);
            o0.this.f6897g = true;
            this.f6908a = new ArrayList();
            if (o0.this.f6896f != null) {
                Iterator it = o0.this.f6892b.c2().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    k3.p pVar = (k3.p) it.next();
                    if (pVar.G() == o0.this.f6896f) {
                        this.f6908a.add(pVar);
                        break;
                    }
                }
            } else {
                this.f6908a.addAll(o0.this.f6892b.c2());
            }
            for (int i10 = 0; i10 < this.f6908a.size(); i10++) {
                k3.p pVar2 = (k3.p) this.f6908a.get(i10);
                t2.h(o0.this.getContext(), menu.add(0, i10, 0, pVar2.getCaption()), pVar2, null);
            }
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            o0.this.f6897g = false;
        }

        @Override // android.widget.AbsListView.MultiChoiceModeListener
        public void onItemCheckedStateChanged(ActionMode actionMode, int i10, long j10, boolean z10) {
            a(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return true;
        }

        /* synthetic */ d(o0 o0Var, a aVar) {
            this();
        }
    }

    public o0(Context context, d5.c cVar, k3.n nVar) {
        super(context);
        this.f6901k = new c();
        this.f6891a = cVar;
        this.f6892b = nVar;
        m1 m1Var = new m1(this, cVar, nVar);
        this.f6893c = m1Var;
        com.genexus.android.core.controls.grids.c cVar2 = new com.genexus.android.core.controls.grids.c(getContext(), m1Var, nVar);
        this.f6894d = cVar2;
        cVar2.u(this.f6895e);
        cVar2.c(nVar);
        if (nVar.l2()) {
            setStackFromBottom(true);
            setTranscriptMode(1);
        }
        this.f6898h = getSelector();
        this.f6899i = getDivider();
        setFocusable(false);
        setRecyclerListener(this);
        m1Var.f0(true, "", this.f6900j);
        setCacheColorHint(0);
        S(new y(context, nVar));
        setAdapter((ListAdapter) cVar2);
    }

    private static int M(k3.g0 g0Var, int i10) {
        return g0Var.R1() + Math.max(i10, g0Var.getThemeClass() != null ? g0Var.getThemeClass().H1().e() + g0Var.getThemeClass().D1().e() : 0);
    }

    private static int N(k3.n nVar) {
        if (nVar.getThemeClass() == null) {
            return 0;
        }
        return Math.max(nVar.getThemeClass().i2() != null ? nVar.getThemeClass().i2().H1().e() + nVar.getThemeClass().i2().D1().e() : 0, nVar.getThemeClass().f2() != null ? nVar.getThemeClass().f2().H1().e() + nVar.getThemeClass().f2().D1().e() : 0);
    }

    private void P(d4.o oVar) {
        setFastScrollEnabled(oVar.m());
        this.f6894d.t(oVar);
        Q(oVar);
        this.f6893c.f0(oVar.o(), oVar.l(), this.f6900j);
    }

    private void Q(d4.o oVar) {
        for (int i10 = 0; i10 < oVar.f().size(); i10++) {
            setItemChecked(i10, ((r3.b) oVar.f().get(i10)).S());
        }
    }

    private void R(p3.j jVar) {
        if (this.f6892b.Q1() != null) {
            if (jVar == null) {
                return;
            }
            if ((jVar.f2() == null || !jVar.f2().q2()) && (jVar.i2() == null || !jVar.i2().q2())) {
                setSelector(this.f6898h);
                return;
            }
        }
        setSelector(R.color.transparent);
    }

    private void S(y yVar) {
        setHeaderDividersEnabled(false);
        setFooterDividersEnabled(false);
        if (!yVar.d()) {
            setDivider(null);
            setDividerHeight(0);
        } else if (yVar.c()) {
            setDivider(this.f6899i);
        } else {
            setDivider(yVar.a());
            setDividerHeight(yVar.b());
        }
    }

    private void setFastScrollEnabled(s3.a aVar) {
        if (aVar == null || aVar.g() == null || !aVar.g().f()) {
            return;
        }
        setFastScrollEnabled(true);
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        this.f6893c.X(jVar);
        S(new y(getContext(), this.f6892b, jVar));
        R(jVar);
        this.f6894d.notifyDataSetChanged();
    }

    @Override // d3.d
    public /* synthetic */ void B(String str, q.b bVar) {
        d3.c.c(this, str, bVar);
    }

    public int L() {
        int M;
        int count = this.f6894d.getCount();
        if (count == 0) {
            return 0;
        }
        int N = N(this.f6892b);
        if (this.f6892b.d2().size() > 1) {
            Iterator<E> it = this.f6894d.getData().f().iterator();
            int i10 = 0;
            M = 0;
            while (it.hasNext()) {
                M += M(this.f6894d.h((r3.b) it.next(), i10 % 2 == 0), N);
                i10++;
            }
        } else {
            int i11 = (count + 1) / 2;
            M = (i11 * M(this.f6892b.R1(true), N)) + ((count - i11) * M(this.f6892b.R1(false), N));
        }
        if (this.f6892b.k2()) {
            GxTextView gxTextView = (GxTextView) ((GridItemLayout) LayoutInflater.from(getContext()).inflate(i2.u.f29143m, (ViewGroup) this, false)).findViewById(i2.t.G);
            this.f6893c.e(gxTextView);
            int O1 = ((k3.j) this.f6892b.s1()).O1();
            for (int i12 = 0; i12 < count; i12++) {
                if (this.f6894d.k(i12)) {
                    gxTextView.setText(this.f6894d.f(i12));
                    gxTextView.measure(View.MeasureSpec.makeMeasureSpec(O1, Integer.MIN_VALUE), 0);
                    M += gxTextView.getMeasuredHeight();
                }
            }
        }
        return (this.f6892b.getThemeClass() != null ? this.f6892b.getThemeClass().D1().e() : 0) + (this.f6892b.getThemeClass() != null ? this.f6892b.getThemeClass().H1().e() : 0) + M + (getDividerHeight() * (count - 1));
    }

    public boolean O(GridItemLayout gridItemLayout) {
        return this.f6892b.Q1() != null || this.f6893c.D(gridItemLayout.getEntity());
    }

    @Override // com.genexus.android.core.controls.y0
    public void c(d4.o oVar) {
        if (!this.f6892b.l2() || getAdapter() == null) {
            P(oVar);
            if (oVar.g()) {
                post(new a());
                return;
            }
            return;
        }
        int firstVisiblePosition = getFirstVisiblePosition() + (oVar.d() - this.f6894d.getCount());
        View childAt = getChildAt(getHeaderViewsCount());
        int top = childAt == null ? 0 : childAt.getTop();
        if (this.f6893c.c0()) {
            firstVisiblePosition += getHeaderViewsCount();
        }
        P(oVar);
        setSelectionFromTop(firstVisiblePosition, top);
    }

    @Override // com.genexus.android.core.controls.grids.l
    public void d(boolean z10, e3.a aVar) {
        this.f6895e = z10;
        this.f6894d.u(z10);
        if (!z10) {
            setChoiceMode(0);
            clearChoices();
        } else {
            setChoiceMode(3);
            setMultiChoiceModeListener(new d(this, null));
            this.f6896f = aVar;
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    @Override // com.genexus.android.core.controls.y0
    public void e(y0.a aVar) {
        this.f6893c.V(aVar);
        setOnScrollListener(this.f6901k);
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f6900j;
    }

    @Override // com.genexus.android.core.controls.grids.k
    public void j() {
        this.f6893c.O();
    }

    @Override // com.genexus.android.core.controls.grids.l
    public void k(int i10, boolean z10) {
        setItemChecked(i10, z10);
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    protected void layoutChildren() {
        try {
            if (findFocus() instanceof EditText) {
                this.f6902l = true;
            }
            super.layoutChildren();
            this.f6902l = false;
        } catch (Throwable th) {
            this.f6902l = false;
            throw th;
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i10, int i11) {
        this.f6893c.a0();
        super.onMeasure(i10, i11);
        this.f6893c.b0();
    }

    @Override // android.widget.AbsListView.RecyclerListener
    public void onMovedToScrapHeap(View view) {
        try {
            this.f6902l = true;
            View findFocus = view.findFocus();
            if (findFocus != null) {
                n5.i.b(findFocus);
                findFocus.clearFocus();
            }
            this.f6902l = false;
            this.f6893c.o(view);
        } catch (Throwable th) {
            this.f6902l = false;
            throw th;
        }
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView
    public boolean performItemClick(View view, int i10, long j10) {
        boolean z10 = this.f6895e && !this.f6897g;
        if (super.performItemClick(view, i10, j10) && !z10) {
            return true;
        }
        final b bVar = new b();
        r3.b bVar2 = (r3.b) getAdapter().getItem(i10);
        if (bVar2 != null && this.f6892b.h2() == n.c.None) {
            this.f6894d.r(i10, true, new Runnable() { // from class: com.genexus.android.core.controls.m0
                @Override // java.lang.Runnable
                public final void run() {
                    o0.b.this.c();
                }
            });
        }
        return this.f6893c.M(bVar2, new Runnable() { // from class: com.genexus.android.core.controls.n0
            @Override // java.lang.Runnable
            public final void run() {
                o0.b.this.b();
            }
        });
    }

    @Override // d3.d
    public q.b r(String str) {
        if ("SelectedIndex".equalsIgnoreCase(str)) {
            return q.b.E(this.f6894d.i() + 1);
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        if (this.f6902l) {
            return true;
        }
        return super.requestFocus(i10, rect);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        this.f6893c.c(layoutParams);
        super.setLayoutParams(layoutParams);
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f6900j = jVar;
        A(jVar);
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        int h10;
        if ("Select".equalsIgnoreCase(str) && list.size() == 1) {
            int h11 = ((q.b) list.get(0)).h() - 1;
            if (h11 >= getCount()) {
                return null;
            }
            i2.l.d(this, h11);
            this.f6894d.q(h11, true);
        } else {
            if (!"Deselect".equalsIgnoreCase(str) || list.size() != 1 || (h10 = ((q.b) list.get(0)).h() - 1) >= getCount()) {
                return null;
            }
            this.f6894d.e(h10, true);
        }
        return null;
    }
}
