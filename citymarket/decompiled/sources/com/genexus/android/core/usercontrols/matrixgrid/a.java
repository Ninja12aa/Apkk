package com.genexus.android.core.usercontrols.matrixgrid;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AbsoluteLayout;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import androidx.core.view.k0;
import com.genexus.android.core.controls.GxLinearLayout;
import com.genexus.android.core.controls.GxTextView;
import com.genexus.android.core.controls.g1;
import com.genexus.android.core.controls.grids.GridItemLayout;
import com.genexus.android.core.controls.grids.j;
import com.genexus.android.core.controls.y0;
import d4.o;
import g3.q;
import j5.k;
import j5.l;
import j5.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k3.d0;
import k3.n;
import k3.w;
import n5.t;
import u3.g0;
import x3.h;
import x3.v;
import x3.x;

/* loaded from: classes.dex */
public class a extends LinearLayout implements com.genexus.android.core.usercontrols.matrixgrid.d, y0, j, g1, d3.d {

    /* renamed from: a, reason: collision with root package name */
    private TableLayout f7524a;

    /* renamed from: b, reason: collision with root package name */
    private TableLayout f7525b;

    /* renamed from: c, reason: collision with root package name */
    private TableLayout f7526c;

    /* renamed from: d, reason: collision with root package name */
    private ObservableVerticalScrollView f7527d;

    /* renamed from: e, reason: collision with root package name */
    private ObservableHorizontalScrollView f7528e;

    /* renamed from: f, reason: collision with root package name */
    private GxAbsoluteLayout f7529f;

    /* renamed from: g, reason: collision with root package name */
    private MatrixTwoDScrollView f7530g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7531h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f7532i;

    /* renamed from: j, reason: collision with root package name */
    private final com.genexus.android.core.controls.grids.e f7533j;

    /* renamed from: k, reason: collision with root package name */
    private final Context f7534k;

    /* renamed from: l, reason: collision with root package name */
    private final d5.c f7535l;

    /* renamed from: m, reason: collision with root package name */
    private com.genexus.android.core.controls.grids.c f7536m;

    /* renamed from: n, reason: collision with root package name */
    private final com.genexus.android.core.usercontrols.matrixgrid.c f7537n;

    /* renamed from: o, reason: collision with root package name */
    private p3.j f7538o;

    /* renamed from: p, reason: collision with root package name */
    private Rect f7539p;

    /* renamed from: q, reason: collision with root package name */
    private final ArrayList f7540q;

    /* renamed from: r, reason: collision with root package name */
    private final f f7541r;

    /* renamed from: s, reason: collision with root package name */
    private d0 f7542s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f7543t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f7544u;

    /* renamed from: v, reason: collision with root package name */
    private d f7545v;

    /* renamed from: w, reason: collision with root package name */
    private int f7546w;

    /* renamed from: x, reason: collision with root package name */
    private final View.OnClickListener f7547x;

    /* renamed from: y, reason: collision with root package name */
    private com.genexus.android.core.usercontrols.matrixgrid.b f7548y;

    /* renamed from: com.genexus.android.core.usercontrols.matrixgrid.a$a, reason: collision with other inner class name */
    class ViewTreeObserverOnGlobalLayoutListenerC0121a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f7549a;

        ViewTreeObserverOnGlobalLayoutListenerC0121a(o oVar) {
            this.f7549a = oVar;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            a.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            a.this.S(this.f7549a);
            a.this.f7544u = true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.f7533j.K(((GridItemLayout) view).getEntity(), new d5.b(view));
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        private final x f7552a;

        public c(int i10, int i11, int i12) {
            this.f7552a = new x(Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f7552a.equals(((c) obj).f7552a);
            }
            return false;
        }

        public int hashCode() {
            return this.f7552a.hashCode();
        }

        public String toString() {
            return this.f7552a.toString();
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f7553a;

        /* renamed from: b, reason: collision with root package name */
        public final int f7554b;

        public d(int i10, int i11) {
            this.f7553a = i10;
            this.f7554b = i11;
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        private GxLinearLayout f7555a;

        /* renamed from: b, reason: collision with root package name */
        private Rect f7556b;

        /* renamed from: c, reason: collision with root package name */
        private c f7557c;

        public Rect a() {
            return this.f7556b;
        }

        public c b() {
            return this.f7557c;
        }

        public GxLinearLayout c() {
            return this.f7555a;
        }

        public void d(int i10, Rect rect) {
            this.f7556b = rect;
            this.f7557c = new c(i10, rect.width(), rect.height());
        }

        public void e(GxLinearLayout gxLinearLayout) {
            this.f7555a = gxLinearLayout;
        }
    }

    public a(Context context, d5.c cVar, n nVar) {
        super(context);
        this.f7531h = false;
        this.f7532i = true;
        this.f7539p = new Rect();
        this.f7540q = new ArrayList();
        this.f7541r = new f();
        this.f7547x = new b();
        this.f7534k = context;
        this.f7535l = cVar;
        this.f7537n = new com.genexus.android.core.usercontrols.matrixgrid.c(context, nVar);
        this.f7533j = new com.genexus.android.core.controls.grids.e(this, cVar, nVar);
        this.f7548y = new com.genexus.android.core.usercontrols.matrixgrid.b(null);
        LayoutInflater.from(context).inflate(m.f29609a, (ViewGroup) this, true);
        L();
    }

    private void G(int i10, e eVar) {
        View view;
        Rect a10 = eVar.a();
        this.f7536m.s(a10.width(), a10.height());
        GxLinearLayout gxLinearLayout = (GxLinearLayout) this.f7541r.a(eVar.b());
        if (gxLinearLayout != null) {
            view = gxLinearLayout.getChildAt(0);
            gxLinearLayout.setVisibility(0);
        } else {
            view = null;
        }
        r3.b a11 = this.f7536m.a(i10);
        View view2 = this.f7536m.getView(i10, view, null);
        view2.setOnClickListener(this.f7547x);
        AbsoluteLayout.LayoutParams layoutParams = new AbsoluteLayout.LayoutParams(a10.width(), a10.height(), a10.left, a10.top);
        if (view == null) {
            gxLinearLayout = new GxLinearLayout(getContext());
            gxLinearLayout.addView(view2, new LinearLayout.LayoutParams(-1, -1));
            this.f7529f.a(gxLinearLayout, layoutParams);
        } else {
            gxLinearLayout.setLayoutParams(layoutParams);
            if (view != view2) {
                gxLinearLayout.removeAllViews();
                gxLinearLayout.addView(view2, new LinearLayout.LayoutParams(-1, -1));
                view.setOnClickListener(null);
            }
        }
        gxLinearLayout.A(a11.S() ? this.f7548y.e() : this.f7548y.a());
        eVar.e(gxLinearLayout);
    }

    private View J(r3.b bVar) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        GxTextView gxTextView = new GxTextView(getContext(), (w) null);
        if (v.d(this.f7537n.E())) {
            gxTextView.setText(bVar.k(this.f7537n.E()));
        }
        gxTextView.setPadding(5, 0, 5, 0);
        gxTextView.A(this.f7548y.g());
        GxTextView gxTextView2 = new GxTextView(getContext(), (w) null);
        if (v.d(this.f7537n.D())) {
            gxTextView2.setText(bVar.k(this.f7537n.D()));
        }
        gxTextView2.setPadding(5, 0, 5, 0);
        gxTextView2.A(this.f7548y.g());
        linearLayout.addView(gxTextView);
        linearLayout.addView(gxTextView2);
        return linearLayout;
    }

    private View K(r3.b bVar, int i10) {
        int G = this.f7537n.G();
        int l10 = this.f7537n.l();
        GxLinearLayout gxLinearLayout = new GxLinearLayout(getContext());
        gxLinearLayout.setOrientation(1);
        GxTextView gxTextView = new GxTextView(getContext(), (w) null);
        gxTextView.setText(bVar.k(this.f7537n.K()));
        gxTextView.A(this.f7548y.k());
        gxTextView.setGravity(17);
        GxTextView gxTextView2 = new GxTextView(getContext(), (w) null);
        gxTextView2.setText(bVar.k(this.f7537n.J()));
        gxTextView2.A(this.f7548y.i());
        gxTextView2.setPadding(5, 0, 0, 0);
        gxTextView2.setGravity(17);
        gxLinearLayout.addView(gxTextView);
        gxLinearLayout.addView(gxTextView2);
        GxLinearLayout gxLinearLayout2 = new GxLinearLayout(getContext());
        gxLinearLayout2.setGravity(17);
        p3.j c10 = i10 % 2 == 0 ? this.f7548y.c() : this.f7548y.d();
        if (this.f7537n.M(i10)) {
            c10 = this.f7548y.f();
            l10 = this.f7537n.u();
        }
        int t10 = (!this.f7537n.L() || this.f7537n.v() >= i10) ? 0 : this.f7537n.t();
        gxLinearLayout2.A(c10);
        this.f7529f.a(gxLinearLayout2, new AbsoluteLayout.LayoutParams(this.f7537n.x(), l10, 0, (i10 * this.f7537n.l()) + t10));
        gxLinearLayout.setVerticalGravity(16);
        gxLinearLayout.setMinimumWidth(G);
        gxLinearLayout.setMinimumHeight(l10);
        gxLinearLayout.setLayoutParams(new TableRow.LayoutParams(G, l10));
        gxLinearLayout.A(c10);
        return gxLinearLayout;
    }

    private void L() {
        ObservableVerticalScrollView observableVerticalScrollView = (ObservableVerticalScrollView) findViewById(l.f29595g);
        this.f7527d = observableVerticalScrollView;
        observableVerticalScrollView.setScrollViewListener(this);
        k0.G0(this.f7527d, 2);
        this.f7526c = (TableLayout) findViewById(l.f29596h);
        this.f7524a = (TableLayout) findViewById(l.f29597i);
        ObservableHorizontalScrollView observableHorizontalScrollView = (ObservableHorizontalScrollView) findViewById(l.f29593e);
        this.f7528e = observableHorizontalScrollView;
        observableHorizontalScrollView.setScrollViewListener(this);
        k0.G0(this.f7528e, 2);
        TableLayout tableLayout = (TableLayout) findViewById(l.f29592d);
        this.f7525b = tableLayout;
        tableLayout.setHorizontalScrollBarEnabled(false);
        MatrixTwoDScrollView matrixTwoDScrollView = (MatrixTwoDScrollView) findViewById(l.f29594f);
        this.f7530g = matrixTwoDScrollView;
        matrixTwoDScrollView.setScrollViewListener(this);
        k0.G0(this.f7530g, 0);
        this.f7530g.setHorizontalScrollBarEnabled(false);
        GxAbsoluteLayout gxAbsoluteLayout = (GxAbsoluteLayout) findViewById(l.f29591c);
        this.f7529f = gxAbsoluteLayout;
        gxAbsoluteLayout.setBackgroundColor(0);
    }

    private void M(o oVar) {
        float f10;
        float f11;
        e eVar;
        if (this.f7537n.L()) {
            this.f7546w = this.f7537n.v() * this.f7537n.l();
        }
        Iterator<E> it = oVar.f().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            r3.b bVar = (r3.b) it.next();
            com.genexus.android.core.usercontrols.matrixgrid.c cVar = this.f7537n;
            float A = cVar.A(bVar.k(cVar.B()));
            if (this.f7537n.C() != null) {
                com.genexus.android.core.usercontrols.matrixgrid.c cVar2 = this.f7537n;
                f10 = cVar2.A(bVar.k(cVar2.C()));
            } else {
                f10 = A;
            }
            com.genexus.android.core.usercontrols.matrixgrid.c cVar3 = this.f7537n;
            float H = cVar3.H(bVar.k(cVar3.k()));
            if (this.f7537n.I() != null) {
                com.genexus.android.core.usercontrols.matrixgrid.c cVar4 = this.f7537n;
                f11 = cVar4.H(bVar.k(cVar4.I()));
            } else {
                f11 = H;
            }
            Rect g10 = this.f7537n.g(A, f10, H, f11, this.f7546w);
            if (this.f7537n.L() && g10.top == this.f7546w) {
                bVar.O(true);
            }
            if (i10 >= this.f7540q.size()) {
                eVar = new e();
                this.f7540q.add(eVar);
            } else {
                eVar = (e) this.f7540q.get(i10);
                Q(eVar);
            }
            eVar.d(this.f7536m.getItemViewType(i10), g10);
            i10++;
        }
        while (i10 < this.f7540q.size()) {
            this.f7540q.remove(i10);
        }
    }

    private void P() {
        if (this.f7536m == null) {
            this.f7536m = new com.genexus.android.core.controls.grids.c(getContext(), this.f7533j, this.f7537n.e());
        }
    }

    private void Q(e eVar) {
        if (eVar.c() != null) {
            this.f7533j.o(eVar.c().getChildAt(0));
            this.f7541r.b(eVar.b(), eVar.c());
            eVar.c().setVisibility(4);
            eVar.e(null);
        }
    }

    private void R(d dVar) {
        if (!this.f7543t) {
            this.f7545v = dVar;
            return;
        }
        d dVar2 = new d(dVar.f7553a - 1, dVar.f7554b - 1);
        int m10 = dVar2.f7554b * this.f7537n.m();
        int l10 = dVar2.f7553a * this.f7537n.l();
        if (this.f7537n.L() && dVar2.f7553a > this.f7537n.v()) {
            l10 += this.f7537n.t();
        }
        int a10 = h.a(m10, 0, this.f7537n.x());
        int a11 = h.a(l10, 0, this.f7537n.w());
        this.f7528e.scrollTo(a10, 0);
        this.f7527d.scrollTo(0, a11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(o oVar) {
        d dVar = this.f7545v;
        if (dVar != null) {
            R(dVar);
            this.f7545v = null;
        } else {
            T();
        }
        if (oVar.o()) {
            this.f7533j.H();
        }
    }

    private void T() {
        if (this.f7529f.getLocalVisibleRect(this.f7539p)) {
            Rect rect = this.f7539p;
            rect.left -= 30;
            rect.right += 30;
            rect.top -= 30;
            rect.bottom += 30;
            for (int i10 = 0; i10 < this.f7540q.size(); i10++) {
                e eVar = (e) this.f7540q.get(i10);
                Rect a10 = eVar.a();
                if (!this.f7539p.intersects(a10.left, a10.top, a10.right, a10.bottom)) {
                    Q(eVar);
                } else if (eVar.c() == null) {
                    G(i10, eVar);
                }
            }
        }
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        this.f7533j.X(jVar);
        com.genexus.android.core.controls.grids.c cVar = this.f7536m;
        if (cVar != null) {
            cVar.notifyDataSetChanged();
        }
    }

    @Override // d3.d
    public /* synthetic */ void B(String str, q.b bVar) {
        d3.c.c(this, str, bVar);
    }

    protected void N(r3.f fVar) {
        TableLayout.LayoutParams layoutParams = new TableLayout.LayoutParams(-2, -2);
        Iterator<E> it = fVar.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            r3.b bVar = (r3.b) it.next();
            TableRow tableRow = new TableRow(getContext());
            tableRow.setLayoutParams(layoutParams);
            View K = K(bVar, i10);
            i10++;
            tableRow.addView(K);
            this.f7526c.addView(tableRow);
        }
        if (this.f7548y.j() != null) {
            t.J(this.f7526c, this.f7548y.j(), n5.a.f31544d);
        }
        this.f7524a.setMinimumWidth(this.f7537n.G());
    }

    protected void O(r3.f fVar) {
        TableLayout.LayoutParams layoutParams = new TableLayout.LayoutParams(this.f7537n.m(), -2);
        layoutParams.setMargins(1, 1, 1, 1);
        layoutParams.weight = 1.0f;
        TableRow tableRow = new TableRow(getContext());
        tableRow.setLayoutParams(layoutParams);
        Iterator<E> it = fVar.iterator();
        while (it.hasNext()) {
            tableRow.addView(J((r3.b) it.next()), new TableRow.LayoutParams(this.f7537n.m(), this.f7537n.z()));
        }
        if (this.f7548y.h() != null) {
            t.J(this.f7525b, this.f7548y.h(), n5.a.f31544d);
        }
        this.f7525b.addView(tableRow);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    @Override // com.genexus.android.core.controls.y0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(o oVar) {
        Bitmap bitmap;
        if (this.f7532i) {
            this.f7537n.N(this.f7535l, this.f7542s);
            this.f7529f.setMinimumHeight(this.f7537n.w());
            this.f7529f.setMinimumWidth(this.f7537n.x());
            if (this.f7537n.y() == null || this.f7537n.F() == null) {
                g0.f34465j.c("Cannot populate Matrix Grid , do not have X And Y axis data");
                return;
            } else {
                O(this.f7537n.y());
                N(this.f7537n.F());
                this.f7532i = false;
            }
        }
        P();
        this.f7536m.t(oVar);
        M(oVar);
        this.f7543t = true;
        p3.j e10 = this.f7548y.e();
        if (e10 != null) {
            Drawable i10 = g0.f34462g.i(this.f7534k, e10.W0(), true);
            if (i10 instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) i10).getBitmap();
                if (bitmap == null) {
                    bitmap = BitmapFactory.decodeResource(getContext().getResources(), k.f29587a);
                }
                if (this.f7537n.L()) {
                    this.f7530g.setIndicatorBitmap(null);
                } else {
                    this.f7530g.setIndicatorBitmap(bitmap);
                    this.f7530g.r(this.f7546w, this.f7537n.u());
                }
                if (this.f7544u) {
                    getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0121a(oVar));
                    return;
                } else {
                    S(oVar);
                    return;
                }
            }
        }
        bitmap = null;
        if (bitmap == null) {
        }
        if (this.f7537n.L()) {
        }
        if (this.f7544u) {
        }
    }

    @Override // com.genexus.android.core.controls.y0
    public void e(y0.a aVar) {
        this.f7533j.V(aVar);
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f7538o;
    }

    @Override // com.genexus.android.core.usercontrols.matrixgrid.d
    public void j(View view, int i10, int i11, int i12, int i13) {
        if (view == this.f7528e && !this.f7531h) {
            this.f7531h = true;
            MatrixTwoDScrollView matrixTwoDScrollView = this.f7530g;
            matrixTwoDScrollView.scrollTo(i10, matrixTwoDScrollView.getScrollY());
            this.f7531h = false;
            T();
        }
        if (view == this.f7527d && !this.f7531h) {
            this.f7531h = true;
            MatrixTwoDScrollView matrixTwoDScrollView2 = this.f7530g;
            matrixTwoDScrollView2.scrollTo(matrixTwoDScrollView2.getScrollX(), i11);
            this.f7531h = false;
            T();
        }
        if (view != this.f7530g || this.f7531h) {
            return;
        }
        this.f7531h = true;
        if (i10 != i12) {
            ObservableHorizontalScrollView observableHorizontalScrollView = this.f7528e;
            observableHorizontalScrollView.scrollTo(i10, observableHorizontalScrollView.getScrollY());
        }
        if (i11 != i13) {
            ObservableVerticalScrollView observableVerticalScrollView = this.f7527d;
            observableVerticalScrollView.scrollTo(observableVerticalScrollView.getScrollX(), i11);
        }
        this.f7531h = false;
        T();
    }

    @Override // d3.d
    public /* synthetic */ q.b r(String str) {
        return d3.c.b(this, str);
    }

    @Override // com.genexus.android.core.controls.grids.j
    public void setAbsoluteSize(d0 d0Var) {
        this.f7542s = d0Var;
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f7538o = jVar;
        this.f7548y = new com.genexus.android.core.usercontrols.matrixgrid.b(jVar);
        A(jVar);
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        if (!str.equalsIgnoreCase("ScrollToCoordinates") || list.size() < 2) {
            return null;
        }
        R(new d(g0.f34473r.t(((q.b) list.get(1)).l(), 0), g0.f34473r.t(((q.b) list.get(0)).l(), 0)));
        return null;
    }
}
