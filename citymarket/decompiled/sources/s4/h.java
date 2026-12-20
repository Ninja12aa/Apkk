package s4;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.swiperefreshlayout.widget.c;
import com.genexus.android.core.activities.SearchResultsActivity;
import com.genexus.android.core.controls.GxImageViewStatic;
import com.genexus.android.core.controls.GxTextBlockTextView;
import com.genexus.android.core.controls.LoadingIndicatorView;
import com.genexus.android.core.controls.e1;
import com.genexus.android.core.controls.g1;
import com.genexus.android.core.controls.o0;
import com.genexus.android.core.controls.x0;
import com.genexus.android.core.controls.y0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.net.HttpHeaders;
import d4.n;
import e3.b0;
import g3.q;
import i2.w;
import i2.y;
import j5.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k3.d0;
import k3.n;
import s4.h;
import u3.a0;
import u3.g0;
import x2.f0;
import x2.h1;
import y3.x1;

/* loaded from: classes.dex */
public class h extends LinearLayout implements e1, x0, d4.j, g1, c.j {

    /* renamed from: x, reason: collision with root package name */
    public static final a f33720x = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final d5.c f33721a;

    /* renamed from: b, reason: collision with root package name */
    private final k3.n f33722b;

    /* renamed from: c, reason: collision with root package name */
    private j f33723c;

    /* renamed from: d, reason: collision with root package name */
    private d4.k f33724d;

    /* renamed from: e, reason: collision with root package name */
    private final y0 f33725e;

    /* renamed from: f, reason: collision with root package name */
    private final View f33726f;

    /* renamed from: g, reason: collision with root package name */
    private final GxImageViewStatic f33727g;

    /* renamed from: h, reason: collision with root package name */
    private final GxTextBlockTextView f33728h;

    /* renamed from: i, reason: collision with root package name */
    private final TextView f33729i;

    /* renamed from: j, reason: collision with root package name */
    private final LoadingIndicatorView f33730j;

    /* renamed from: k, reason: collision with root package name */
    private androidx.swiperefreshlayout.widget.c f33731k;

    /* renamed from: l, reason: collision with root package name */
    private d4.o f33732l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f33733m;

    /* renamed from: n, reason: collision with root package name */
    private final x1.f f33734n;

    /* renamed from: o, reason: collision with root package name */
    private p3.j f33735o;

    /* renamed from: p, reason: collision with root package name */
    private List f33736p;

    /* renamed from: q, reason: collision with root package name */
    private final com.genexus.android.core.controls.m f33737q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f33738r;

    /* renamed from: s, reason: collision with root package name */
    private final String f33739s;

    /* renamed from: t, reason: collision with root package name */
    private final b0 f33740t;

    /* renamed from: u, reason: collision with root package name */
    private final String f33741u;

    /* renamed from: v, reason: collision with root package name */
    private final int f33742v;

    /* renamed from: w, reason: collision with root package name */
    private final y0.a f33743w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public static final class b implements y0.a {
        b() {
        }

        private final d4.m f() {
            if (h.this.f33724d != null) {
                d4.k kVar = h.this.f33724d;
                aa.k.c(kVar);
                return kVar.getParent();
            }
            j host = h.this.getHost();
            if (host != null && host.n() != null) {
                return host.n();
            }
            g0.f34465j.d("GridContainer has neither a specific controller nor an associated host with a controller.");
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(b bVar, h1 h1Var, e3.a aVar, r3.b bVar2) {
            aa.k.f(bVar, "this$0");
            aa.k.f(h1Var, "$context");
            aa.k.f(aVar, "$action");
            aa.k.f(bVar2, "$entity");
            bVar.h(h1Var, aVar, bVar2);
        }

        private final boolean h(h1 h1Var, e3.a aVar, r3.b bVar) {
            while (true) {
                if (!x2.d.O(h.this.getDefinition().getName() + ".SelectionChanged")) {
                    return a(h1Var, aVar, bVar);
                }
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                }
            }
        }

        @Override // com.genexus.android.core.controls.y0.a
        public boolean a(h1 h1Var, e3.a aVar, r3.b bVar) {
            aa.k.f(aVar, "action");
            d4.m f10 = f();
            if (f10 == null || h.this.f33732l == null) {
                return false;
            }
            if (bVar != null) {
                d4.o oVar = h.this.f33732l;
                r3.f f11 = oVar != null ? oVar.f() : null;
                if (f11 != null) {
                    f11.y(bVar);
                }
            }
            if (h.this.f33723c != null) {
                j host = h.this.getHost();
                r3.b m10 = host != null ? host.m() : null;
                if (h1Var == null) {
                    j host2 = h.this.getHost();
                    h1Var = host2 != null ? host2.p() : null;
                }
                if (bVar == null) {
                    bVar = m10;
                }
            }
            f10.a(h1Var, aVar, bVar);
            return true;
        }

        @Override // com.genexus.android.core.controls.y0.a
        public void b() {
            if (h.this.f33724d == null || h.this.f33733m) {
                return;
            }
            d4.o oVar = h.this.f33732l;
            if (oVar == null || !oVar.n()) {
                h.this.f33733m = true;
                d4.k kVar = h.this.f33724d;
                if (kVar != null) {
                    kVar.d();
                }
            }
        }

        @Override // com.genexus.android.core.controls.y0.a
        public boolean c(final h1 h1Var, final r3.b bVar, Runnable runnable) {
            aa.k.f(h1Var, "context");
            aa.k.f(bVar, "entity");
            d4.m f10 = f();
            if (f10 == null) {
                return false;
            }
            if (f10.k(bVar)) {
                if (runnable != null) {
                    runnable.run();
                }
                return true;
            }
            if (h.this.getDefinition().Q1() == null) {
                return false;
            }
            final x2.c cVar = new x2.c(h.this.getDefinition().Q1(), null, runnable);
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                return h(h1Var, cVar, bVar);
            }
            n5.p.e(new Runnable() { // from class: s4.i
                @Override // java.lang.Runnable
                public final void run() {
                    h.b.g(h.b.this, h1Var, cVar, bVar);
                }
            });
            return true;
        }

        @Override // com.genexus.android.core.controls.y0.a
        public h1 d() {
            h1 p10 = h.this.f33721a.p();
            aa.k.e(p10, "this@GridContainer.coordinator.uiContext");
            return p10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h(Context context, d5.c cVar, k3.n nVar) {
        super(context);
        ViewGroup.LayoutParams layoutParams;
        aa.k.f(context, "context");
        aa.k.f(cVar, "coordinator");
        aa.k.f(nVar, "definition");
        this.f33721a = cVar;
        this.f33722b = nVar;
        this.f33734n = new x1.f();
        String name = nVar.getName();
        aa.k.e(name, "definition.name");
        this.f33739s = name;
        this.f33740t = nVar.c1();
        b0 dataSource = getDataSource();
        String name2 = dataSource != null ? dataSource.getName() : null;
        if (name2 == null) {
            name2 = nVar.getName();
            aa.k.e(name2, "definition.name");
        }
        this.f33741u = name2;
        this.f33742v = nVar.e2();
        b bVar = new b();
        this.f33743w = bVar;
        setWillNotDraw(true);
        this.f33737q = new com.genexus.android.core.controls.m(this);
        setOrientation(1);
        TextView textView = new TextView(getContext());
        this.f33729i = textView;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, g0.f34458c.f(48));
        layoutParams2.setMargins(g0.f34458c.f(8), 0, 0, 0);
        textView.setLayoutParams(layoutParams2);
        textView.setGravity(16);
        textView.setVisibility(8);
        addView(textView);
        y0 b10 = v.b(context, cVar, nVar);
        this.f33725e = b10;
        aa.k.d(b10, "null cannot be cast to non-null type android.view.View");
        View view = (View) b10;
        this.f33726f = view;
        b10.e(bVar);
        if (!nVar.w1() || !nVar.j2()) {
            layoutParams = (nVar.w1() || nVar.c1() == null || !nVar.c1().k().q()) ? new LinearLayout.LayoutParams(-1, -1) : layoutParams;
            if (nVar.m2() || nVar.l2()) {
                this.f33731k = null;
                addView(view);
            } else {
                androidx.swiperefreshlayout.widget.c cVar2 = new androidx.swiperefreshlayout.widget.c(context);
                cVar2.addView(view);
                cVar2.setOnRefreshListener(this);
                Integer r10 = n5.t.r(context, i2.q.f29046c);
                if (r10 != null) {
                    cVar2.setColorSchemeColors(r10.intValue());
                }
                this.f33731k = cVar2;
                addView(cVar2);
            }
            GxImageViewStatic gxImageViewStatic = new GxImageViewStatic(context, null, null);
            this.f33727g = gxImageViewStatic;
            gxImageViewStatic.setId(View.generateViewId());
            gxImageViewStatic.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(13, -1);
            gxImageViewStatic.setLayoutParams(layoutParams3);
            GxTextBlockTextView gxTextBlockTextView = new GxTextBlockTextView(context);
            this.f33728h = gxTextBlockTextView;
            gxTextBlockTextView.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(13, -1);
            layoutParams4.addRule(3, gxImageViewStatic.getId());
            gxTextBlockTextView.setLayoutParams(layoutParams4);
            RelativeLayout relativeLayout = new RelativeLayout(context);
            relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            relativeLayout.addView(gxImageViewStatic);
            relativeLayout.addView(gxTextBlockTextView);
            addView(relativeLayout);
            LoadingIndicatorView loadingIndicatorView = new LoadingIndicatorView(getContext());
            this.f33730j = loadingIndicatorView;
            loadingIndicatorView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            addView(loadingIndicatorView);
            setGridVisibility(8);
            if (nVar.h2() != n.c.Always) {
                d(true, null);
                return;
            }
            return;
        }
        layoutParams = new LinearLayout.LayoutParams(-2, -2);
        view.setLayoutParams(layoutParams);
        if (nVar.m2()) {
        }
        this.f33731k = null;
        addView(view);
        GxImageViewStatic gxImageViewStatic2 = new GxImageViewStatic(context, null, null);
        this.f33727g = gxImageViewStatic2;
        gxImageViewStatic2.setId(View.generateViewId());
        gxImageViewStatic2.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams32 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams32.addRule(13, -1);
        gxImageViewStatic2.setLayoutParams(layoutParams32);
        GxTextBlockTextView gxTextBlockTextView2 = new GxTextBlockTextView(context);
        this.f33728h = gxTextBlockTextView2;
        gxTextBlockTextView2.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams42 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams42.addRule(13, -1);
        layoutParams42.addRule(3, gxImageViewStatic2.getId());
        gxTextBlockTextView2.setLayoutParams(layoutParams42);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        relativeLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        relativeLayout2.addView(gxImageViewStatic2);
        relativeLayout2.addView(gxTextBlockTextView2);
        addView(relativeLayout2);
        LoadingIndicatorView loadingIndicatorView2 = new LoadingIndicatorView(getContext());
        this.f33730j = loadingIndicatorView2;
        loadingIndicatorView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(loadingIndicatorView2);
        setGridVisibility(8);
        if (nVar.h2() != n.c.Always) {
        }
    }

    private final void C(d4.o oVar) {
        String f22 = this.f33722b.f2();
        Iterator<E> it = oVar.f().iterator();
        while (it.hasNext()) {
            r3.b bVar = (r3.b) it.next();
            if (f22 != null) {
                bVar.x(f22);
            }
        }
    }

    private final boolean D() {
        e3.a B = this.f33721a.B(this, "PullRelease");
        if (B == null) {
            return false;
        }
        f0 a10 = x2.e.a(this.f33721a.p(), B, null, B.W0());
        return a10.S() || a10.R(getName(), HttpHeaders.REFRESH);
    }

    private final void F(boolean z10) {
        d4.k kVar = this.f33724d;
        if (kVar != null) {
            aa.k.c(kVar);
            kVar.getParent().getParent().G(this.f33724d, new d4.n(n.a.MANUAL, z10));
        } else {
            j jVar = this.f33723c;
            y2.a.y(this, null, jVar != null ? jVar.m() : null, false);
        }
    }

    private final boolean H(d4.n nVar) {
        d4.k kVar;
        return (nVar.f26145a == n.a.IMPLICIT || (kVar = this.f33724d) == null || !(kVar.getParent().getParent().l() instanceof SearchResultsActivity)) ? false : true;
    }

    private final void I(d4.o oVar) {
        int i10;
        if (oVar.f().size() != 0) {
            setGridVisibility(0);
            this.f33727g.setVisibility(8);
            this.f33728h.setVisibility(8);
        } else {
            String V1 = this.f33722b.V1();
            aa.k.e(V1, "definition.emptyDataSetText");
            if (V1.length() > 0) {
                this.f33728h.setText(g0.f34473r.r(this.f33722b.V1()));
                com.genexus.android.layout.m.a(this.f33728h, this.f33722b.W1());
                this.f33728h.setVisibility(0);
                i10 = 8;
            } else {
                i10 = 0;
            }
            String T1 = this.f33722b.T1();
            aa.k.e(T1, "definition.emptyDataSetImage");
            if (T1.length() > 0) {
                u3.m mVar = g0.f34462g;
                GxImageViewStatic gxImageViewStatic = this.f33727g;
                String T12 = this.f33722b.T1();
                aa.k.e(T12, "definition.emptyDataSetImage");
                mVar.f(gxImageViewStatic, T12);
                com.genexus.android.layout.m.a(this.f33727g, this.f33722b.U1());
                this.f33727g.setVisibility(0);
                i10 = 8;
            }
            setGridVisibility(i10);
        }
        J(oVar);
        this.f33730j.setVisibility(8);
        this.f33730j.c();
    }

    private final void J(d4.o oVar) {
        String H;
        String H2;
        ArrayList arrayList = new ArrayList();
        s3.a m10 = oVar.m();
        if (m10 != null) {
            String l10 = m10.l();
            if (l10 != null && l10.length() != 0) {
                arrayList.add(g0.f34473r.n(w.f29172g, m10.l()));
            }
            if (m10.m()) {
                ArrayList arrayList2 = new ArrayList();
                for (h3.a aVar : m10.d().getFilter().d()) {
                    if (m10.e(aVar) != null) {
                        arrayList2.add(aVar.e());
                    }
                }
                a0 a0Var = g0.f34473r;
                int i10 = w.f29170f;
                H2 = o9.w.H(arrayList2, ", ", null, null, 0, null, null, 62, null);
                arrayList.add(a0Var.n(i10, H2));
            }
        }
        TextView textView = this.f33729i;
        H = o9.w.H(arrayList, " ", null, null, 0, null, null, 62, null);
        textView.setText(H);
        this.f33729i.setVisibility(arrayList.size() == 0 ? 8 : 0);
    }

    /* renamed from: get-isEnabled$annotations, reason: not valid java name */
    public static /* synthetic */ void m136getisEnabled$annotations() {
    }

    private final int getGridVisibility() {
        return this.f33726f.getVisibility();
    }

    private final boolean s() {
        k3.w wVar = this.f33722b;
        do {
            wVar = wVar.s1();
            if (wVar == null) {
                return true;
            }
        } while (!(wVar instanceof k3.n));
        return false;
    }

    private final void setGridVisibility(int i10) {
        this.f33726f.setVisibility(i10);
        androidx.swiperefreshlayout.widget.c cVar = this.f33731k;
        if (cVar == null) {
            return;
        }
        cVar.setVisibility(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(h hVar) {
        aa.k.f(hVar, "this$0");
        final androidx.swiperefreshlayout.widget.c cVar = hVar.f33731k;
        if (cVar != null) {
            g0.f34458c.h(new Runnable() { // from class: s4.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.x(androidx.swiperefreshlayout.widget.c.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(androidx.swiperefreshlayout.widget.c cVar) {
        aa.k.f(cVar, "$it");
        cVar.setRefreshing(false);
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        y0 y0Var = this.f33725e;
        if (y0Var instanceof g1) {
            ((g1) y0Var).setThemeClass(jVar);
            setTag(com.genexus.android.layout.s.f7721b, jVar);
        }
        Object obj = this.f33725e;
        aa.k.d(obj, "null cannot be cast to non-null type android.view.View");
        m2.b.a((View) obj, jVar);
        p3.j jVar2 = this.f33735o;
        if (jVar2 != null) {
            this.f33730j.setThemeClass(jVar2.a2());
        }
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        y0 y0Var = this.f33725e;
        if (y0Var instanceof d3.d) {
            ((d3.d) y0Var).B(str, bVar);
        }
    }

    public final void G() {
        y0 y0Var = this.f33725e;
        com.genexus.android.core.controls.grids.k kVar = y0Var instanceof com.genexus.android.core.controls.grids.k ? (com.genexus.android.core.controls.grids.k) y0Var : null;
        if (kVar != null) {
            kVar.j();
        }
    }

    @Override // androidx.swiperefreshlayout.widget.c.j
    public void a() {
        if (D() ? this.f33721a.y(this, "PullRelease") : this.f33721a.s(this, "PullRelease", null, new Runnable() { // from class: s4.f
            @Override // java.lang.Runnable
            public final void run() {
                h.v(h.this);
            }
        })) {
            return;
        }
        F(true);
    }

    @Override // d4.j
    public boolean b() {
        return this.f33733m;
    }

    @Override // d4.j
    public void c(d4.o oVar) {
        aa.k.f(oVar, "data");
        androidx.swiperefreshlayout.widget.c cVar = this.f33731k;
        if (cVar != null) {
            cVar.setRefreshing(false);
        }
        if (oVar.e()) {
            d4.o oVar2 = this.f33732l;
            if (oVar2 != null) {
                I(oVar2);
                return;
            }
            return;
        }
        x1 A = g0.f34456a.get().A();
        h1 p10 = this.f33721a.p();
        aa.k.e(p10, "coordinator.uiContext");
        if (A.r(p10, oVar.k(), oVar.l(), this.f33734n) != x1.b.NOT_HANDLED) {
            return;
        }
        if (this.f33722b.h2() != n.c.None) {
            C(oVar);
        }
        this.f33733m = false;
        oVar.r(this.f33738r);
        this.f33732l = oVar;
        y0 y0Var = this.f33725e;
        if (y0Var != null) {
            y0Var.c(oVar);
        }
        this.f33738r = false;
        if (this.f33722b.w1() && (this.f33725e instanceof o0) && oVar.f().size() != 0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = ((o0) this.f33725e).L();
            setLayoutParams(layoutParams);
        }
        I(oVar);
    }

    @Override // com.genexus.android.core.controls.e1
    public void d(boolean z10, e3.a aVar) {
        d4.o oVar;
        if (!z10 && (oVar = this.f33732l) != null) {
            Iterator<E> it = oVar.f().iterator();
            while (it.hasNext()) {
                ((r3.b) it.next()).O(false);
            }
        }
        y0 y0Var = this.f33725e;
        if (y0Var instanceof com.genexus.android.core.controls.grids.l) {
            ((com.genexus.android.core.controls.grids.l) y0Var).d(z10, aVar);
        } else {
            u3.q qVar = g0.f34465j;
            StringBuilder sb2 = new StringBuilder();
            sb2.append('\'');
            y0 y0Var2 = this.f33725e;
            sb2.append(y0Var2 != null ? y0Var2.getClass().getName() : null);
            sb2.append("' does not support multiple selection.");
            qVar.d(sb2.toString());
        }
        if (z10 || this.f33722b.h2() != n.c.Always) {
            return;
        }
        d(true, null);
    }

    @Override // d4.j
    public void e(d4.n nVar) {
        aa.k.f(nVar, "params");
        if (nVar.a() || H(nVar)) {
            setGridVisibility(8);
            this.f33730j.d();
            this.f33730j.setVisibility(0);
            this.f33729i.setVisibility(8);
        }
        if (nVar.f26146b) {
            return;
        }
        this.f33738r = true;
    }

    @Override // android.view.View, com.genexus.android.core.controls.b1
    /* renamed from: get-isEnabled, reason: not valid java name and merged with bridge method [inline-methods] */
    public boolean isEnabled() {
        return this.f33726f.isEnabled();
    }

    @Override // com.genexus.android.core.controls.b1
    public String getCaption() {
        return this.f33737q.getCaption();
    }

    @Override // com.genexus.android.core.controls.e1
    public r3.f getData() {
        d4.o oVar = this.f33732l;
        r3.f f10 = oVar != null ? oVar.f() : null;
        return f10 == null ? new r3.f() : f10;
    }

    @Override // d4.j
    public b0 getDataSource() {
        return this.f33740t;
    }

    @Override // d4.j
    public String getDataSourceId() {
        return this.f33741u;
    }

    @Override // d4.j
    public String getDataSourceMember() {
        String P1 = this.f33722b.P1();
        aa.k.e(P1, "member");
        return P1.length() > 0 ? P1 : !s() ? getName() : "";
    }

    @Override // d4.j
    public int getDataSourceRowsPerPage() {
        return this.f33742v;
    }

    @Override // com.genexus.android.core.controls.e1
    public final k3.n getDefinition() {
        return this.f33722b;
    }

    public final View getGridView() {
        return this.f33726f;
    }

    @Override // com.genexus.android.core.controls.x0
    public j getHost() {
        if (this.f33723c == null) {
            ViewParent parent = getParent();
            while (true) {
                if (parent == null) {
                    break;
                }
                if (parent instanceof x0) {
                    this.f33723c = ((x0) parent).getHost();
                    break;
                }
                parent = parent.getParent();
            }
        }
        return this.f33723c;
    }

    @Override // com.genexus.android.core.controls.b1
    public String getName() {
        return this.f33739s;
    }

    @Override // com.genexus.android.core.controls.b1
    public p3.j getThemeClass() {
        return this.f33735o;
    }

    @Override // com.genexus.android.core.controls.b1
    public View getView() {
        return this.f33726f;
    }

    @Override // d4.j
    public boolean isActive() {
        if (!isShown()) {
            return false;
        }
        com.genexus.android.layout.j jVar = (com.genexus.android.layout.j) y.b(com.genexus.android.layout.j.class, this);
        if (jVar != null) {
            return jVar.F();
        }
        return true;
    }

    @Override // com.genexus.android.core.controls.b1
    public boolean isVisible() {
        return this.f33737q.isVisible();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (getGridVisibility() != 0 || this.f33736p == null) {
            return;
        }
        y0 y0Var = this.f33725e;
        aa.k.d(y0Var, "null cannot be cast to non-null type com.genexus.android.core.base.controls.IGxControlRuntime");
        ((d3.d) y0Var).z("Select", this.f33736p);
        this.f33736p = null;
    }

    @Override // d3.d
    public q.b r(String str) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        y0 y0Var = this.f33725e;
        if (y0Var instanceof d3.d) {
            return ((d3.d) y0Var).r(str);
        }
        return null;
    }

    @Override // android.view.View, com.genexus.android.core.controls.b1
    /* renamed from: set-isEnabled, reason: not valid java name and merged with bridge method [inline-methods] */
    public void setEnabled(boolean z10) {
        this.f33726f.setEnabled(z10);
    }

    public final void setAbsoluteSize(d0 d0Var) {
        if (n5.d.a(com.genexus.android.core.controls.grids.j.class, this.f33725e) != null) {
            com.genexus.android.core.controls.grids.j jVar = (com.genexus.android.core.controls.grids.j) this.f33725e;
            aa.k.c(jVar);
            jVar.setAbsoluteSize(d0Var);
        }
    }

    @Override // com.genexus.android.core.controls.b1
    public void setCaption(String str) {
        this.f33737q.setCaption(str);
    }

    @Override // d4.j
    public void setController(d4.k kVar) {
        aa.k.f(kVar, "controller");
        this.f33724d = kVar;
        this.f33733m = true;
    }

    @Override // d3.e
    public void setExecutionContext(y3.a0 a0Var) {
        aa.k.f(a0Var, "context");
        y0 y0Var = this.f33725e;
        if (y0Var instanceof d3.e) {
            ((d3.e) y0Var).setExecutionContext(a0Var);
        }
    }

    @Override // com.genexus.android.core.controls.b1
    public void setFocus(boolean z10) {
        this.f33737q.setFocus(z10);
    }

    @Override // com.genexus.android.core.controls.x0
    public void setHost(j jVar) {
        this.f33723c = jVar;
    }

    @Override // com.genexus.android.core.controls.b1
    public void setThemeClass(p3.j jVar) {
        this.f33735o = jVar;
        A(jVar);
    }

    @Override // com.genexus.android.core.controls.b1
    public void setVisible(boolean z10) {
        this.f33737q.setVisible(z10);
    }

    @Override // com.genexus.android.core.controls.b1
    public Object y(Class cls) {
        aa.k.f(cls, "c");
        if (cls.isInstance(this)) {
            return cls.cast(this);
        }
        return null;
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        aa.k.f(list, "parameters");
        if (ha.q.n(HttpHeaders.REFRESH, str, true)) {
            F(false);
            return null;
        }
        if (!(this.f33725e instanceof d3.d)) {
            return null;
        }
        if (this.f33732l != null || !ha.q.n("Select", str, true)) {
            return ((d3.d) this.f33725e).z(str, list);
        }
        this.f33736p = list;
        return null;
    }

    /* renamed from: getDefinition, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ k3.w m139getDefinition() {
        return this.f33722b;
    }
}
