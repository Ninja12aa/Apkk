package i5;

import android.content.Context;
import android.content.Intent;
import android.graphics.Insets;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.b;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.activities.GenexusActivity;
import d4.n;
import e3.h0;
import e3.s;
import e5.l;
import i2.q;
import i2.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k3.d0;
import k3.e0;
import k3.v;
import k3.w;
import p3.j;
import s4.m;
import s4.p;
import s4.u;
import u3.g0;
import x2.f0;
import x2.h1;

/* loaded from: classes.dex */
public class d extends f5.a {

    /* renamed from: a, reason: collision with root package name */
    private final GenexusActivity f29283a;

    /* renamed from: b, reason: collision with root package name */
    private final e3.g f29284b;

    /* renamed from: e, reason: collision with root package name */
    private final j f29287e;

    /* renamed from: f, reason: collision with root package name */
    private LinearLayout f29288f;

    /* renamed from: g, reason: collision with root package name */
    private l4.c f29289g;

    /* renamed from: h, reason: collision with root package name */
    private androidx.viewpager.widget.b f29290h;

    /* renamed from: i, reason: collision with root package name */
    private Space f29291i;

    /* renamed from: j, reason: collision with root package name */
    private r3.b f29292j;

    /* renamed from: k, reason: collision with root package name */
    private Fragment f29293k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f29294l;

    /* renamed from: m, reason: collision with root package name */
    private ArrayList f29295m;

    /* renamed from: n, reason: collision with root package name */
    private int f29296n;

    /* renamed from: o, reason: collision with root package name */
    private int f29297o;

    /* renamed from: p, reason: collision with root package name */
    private h f29298p = null;

    /* renamed from: q, reason: collision with root package name */
    private int f29299q = 0;

    /* renamed from: r, reason: collision with root package name */
    private final f0.a f29300r = new a();

    /* renamed from: s, reason: collision with root package name */
    private final b.j f29301s = new c();

    /* renamed from: c, reason: collision with root package name */
    private final Handler f29285c = new Handler(Looper.myLooper());

    /* renamed from: d, reason: collision with root package name */
    private final ArrayList f29286d = new ArrayList();

    class a implements f0.a {

        /* renamed from: i5.d$a$a, reason: collision with other inner class name */
        class RunnableC0230a implements Runnable {
            RunnableC0230a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f29294l = true;
                d.this.M(null);
            }
        }

        a() {
        }

        @Override // x2.f0.a
        public void a(f0 f0Var, boolean z10) {
            g0.f34458c.h(new RunnableC0230a());
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Integer f29304a;

        b(Integer num) {
            this.f29304a = num;
        }

        @Override // java.lang.Runnable
        public void run() {
            Integer num = this.f29304a;
            if (num == null || num.intValue() == 0) {
                d.this.f29301s.onPageSelected(0);
            } else {
                d.this.f29290h.setCurrentItem(this.f29304a.intValue());
            }
        }
    }

    class c implements b.j {
        c() {
        }

        private void a(g gVar) {
            Iterator it = d.this.f29286d.iterator();
            while (it.hasNext()) {
                g gVar2 = (g) it.next();
                if (gVar2 != gVar && gVar2.f29319f != null && gVar2.f29319f.isSelected()) {
                    gVar2.f29319f.setSelected(false);
                    d.this.H(gVar2.f29319f);
                }
            }
            gVar.f29319f.setSelected(true);
            d.this.H(gVar.f29319f);
        }

        @Override // androidx.viewpager.widget.b.j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.b.j
        public void onPageScrolled(int i10, float f10, int i11) {
        }

        @Override // androidx.viewpager.widget.b.j
        public void onPageSelected(int i10) {
            d.this.f29296n = i10;
            g K = d.this.K();
            a(K);
            if (K.f29316c) {
                d.this.U(true);
            } else {
                h1 a10 = h1.a(d.this.f29283a, d.this.f29284b.h0());
                a10.r("com.artech.ui.navigation.tabbed.TabbedNavigationController::CURRENT_TAB", Integer.valueOf(i10));
                K.f29316c = true;
                d.this.T(a10, K);
            }
            if (K == null || K.f29314a == d.this.f29297o) {
                return;
            }
            d.this.f29297o = K.f29314a;
            h1 a11 = h1.a(d.this.f29283a, d.this.f29284b.h0());
            d dVar = d.this;
            dVar.P(dVar.f29284b, "ActivePageChanged", a11, d.this.f29292j, null);
        }
    }

    /* renamed from: i5.d$d, reason: collision with other inner class name */
    class RunnableC0231d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f29307a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ h1 f29308b;

        RunnableC0231d(g gVar, h1 h1Var) {
            this.f29307a = gVar;
            this.f29308b = h1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.j(new l(this.f29308b, new z2.b(this.f29307a.f29315b.Y())), null);
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f29310a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f29311b;

        e(l lVar, g gVar) {
            this.f29310a = lVar;
            this.f29311b = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            v d02;
            if (d.this.f29283a.isFinishing() || d.this.f29283a.isDestroyed()) {
                return;
            }
            int width = (d.this.f29290h.getWidth() - d.this.f29290h.getPaddingLeft()) - d.this.f29290h.getPaddingRight();
            int height = (d.this.f29290h.getHeight() - d.this.f29290h.getPaddingTop()) - d.this.f29290h.getPaddingBottom();
            z2.b f10 = this.f29310a.f();
            h0 h0Var = f10.f36699b;
            if ((h0Var instanceof s) && (d02 = ((s) h0Var).d0(f10.f36700c)) != null) {
                height = y2.a.q(d.this.f29283a, d02) - d.this.f29299q;
                if (d.this.R(d02, true, false)) {
                    height += y2.a.n(d.this.f29283a);
                }
            }
            Fragment Q = f10.f36698a == z2.c.Form ? d.this.f29283a.Q(this.f29311b.o(), f10, new z2.d(true, null, new d0(width, height)), this.f29310a.a().h()) : u.l(f10.f36703f);
            if (!this.f29311b.f29317d.isAdded()) {
                g0.f34465j.c("Replace in tab fragment discarded.");
                return;
            }
            this.f29311b.f29318e = Q;
            this.f29311b.f29317d.r(Q);
            if (Q instanceof s4.a) {
                ((s4.a) Q).E(true);
            }
            if (this.f29311b.f29314a == d.this.f29297o) {
                d.this.U(false);
            }
        }
    }

    private class f extends l4.c {
        public f(Context context) {
            super(context);
            setTag(com.genexus.android.layout.s.f7723d, Boolean.TRUE);
        }

        @Override // l4.c
        protected View i(androidx.viewpager.widget.a aVar, int i10) {
            g gVar = (g) d.this.f29295m.get(i10);
            w wVar = new w(null);
            wVar.setName(gVar.f29315b.Y());
            String T0 = gVar.f29315b.T0();
            String P0 = gVar.f29315b.P0();
            String V0 = gVar.f29315b.V0();
            String name = gVar.f29315b.getName();
            LinearLayout h10 = h(getContext());
            h10.setTag(com.genexus.android.layout.s.f7723d, Boolean.TRUE);
            h10.setTag(com.genexus.android.layout.s.f7720a, wVar);
            h10.setTag(com.genexus.android.layout.s.f7725f, name);
            h10.setTag(com.genexus.android.layout.s.f7721b, d.this.f29287e);
            boolean z10 = d.this.f29284b.H() == 48 || d.this.f29284b.H() == 80;
            l4.h.h(h10, e0.N1(d.this.f29287e, z10), x3.v.d(T0) && z10);
            TextView textView = (TextView) h10.findViewById(t.f29097h0);
            textView.setText(T0);
            l4.h.o(textView, V0, P0, d.this.f29284b.H());
            d.this.H(textView);
            gVar.f29319f = textView;
            return h10;
        }
    }

    private static class g {

        /* renamed from: a, reason: collision with root package name */
        private int f29314a;

        /* renamed from: b, reason: collision with root package name */
        private e3.f f29315b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f29316c;

        /* renamed from: d, reason: collision with root package name */
        private i5.a f29317d;

        /* renamed from: e, reason: collision with root package name */
        private Fragment f29318e;

        /* renamed from: f, reason: collision with root package name */
        private TextView f29319f;

        /* renamed from: g, reason: collision with root package name */
        private String f29320g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f29321h;

        /* renamed from: i, reason: collision with root package name */
        int f29322i;

        private g() {
        }

        /* synthetic */ g(a aVar) {
            this();
        }

        z2.a o() {
            return new z2.a(null, "[TabbedNavigation]::TAB." + this.f29314a);
        }
    }

    private class h extends androidx.fragment.app.s {
        private h() {
            super(d.this.f29283a.getSupportFragmentManager());
        }

        @Override // androidx.fragment.app.s, androidx.viewpager.widget.a
        public void c(ViewGroup viewGroup, int i10, Object obj) {
            super.c(viewGroup, i10, ((g) obj).f29317d);
        }

        @Override // androidx.viewpager.widget.a
        public int f() {
            return d.this.f29295m.size();
        }

        @Override // androidx.viewpager.widget.a
        public int g(Object obj) {
            int indexOf = d.this.f29295m.indexOf((g) obj);
            if (indexOf != -1) {
                return indexOf;
            }
            return -2;
        }

        @Override // androidx.viewpager.widget.a
        public CharSequence h(int i10) {
            return ((g) d.this.f29295m.get(i10)).f29315b.T0();
        }

        @Override // androidx.fragment.app.s, androidx.viewpager.widget.a
        public Object k(ViewGroup viewGroup, int i10) {
            g gVar = (g) d.this.f29295m.get(i10);
            super.k(viewGroup, i10);
            return gVar;
        }

        @Override // androidx.viewpager.widget.a
        public boolean l(View view, Object obj) {
            return ((g) obj).f29317d.getView() == view;
        }

        @Override // androidx.fragment.app.s, androidx.viewpager.widget.a
        public void r(ViewGroup viewGroup, int i10, Object obj) {
            g gVar = (g) obj;
            super.r(viewGroup, i10, gVar.f29318e != null ? gVar.f29318e : gVar.f29317d);
        }

        @Override // androidx.fragment.app.s
        public Fragment w(int i10) {
            return ((g) d.this.f29295m.get(i10)).f29317d;
        }

        @Override // androidx.fragment.app.s
        public long x(int i10) {
            return ((g) d.this.f29295m.get(i10)).f29314a;
        }

        /* synthetic */ h(d dVar, a aVar) {
            this();
        }
    }

    public d(GenexusActivity genexusActivity, e3.g gVar) {
        this.f29283a = genexusActivity;
        this.f29284b = gVar;
        this.f29287e = gVar.K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(TextView textView) {
        j jVar = this.f29287e;
        if (jVar != null) {
            l4.h.g(textView, p3.h.g(jVar), p3.h.b(this.f29287e));
        }
    }

    private void I() {
        Integer r10 = n5.t.r(this.f29283a, q.f29050g);
        if (this.f29284b.d() != null && x3.v.d(this.f29284b.d().V0())) {
            r10 = n5.t.t(this.f29284b.d().V0());
        }
        if (r10 != null) {
            this.f29289g.setBackgroundColor(r10.intValue());
        }
        if (this.f29283a.getSupportActionBar() != null) {
            this.f29289g.setElevation(this.f29283a.getSupportActionBar().k());
            j jVar = this.f29287e;
            if (jVar == null || p3.h.f(jVar) == 0) {
                this.f29283a.getSupportActionBar().B(0.0f);
            }
        }
        l4.h.d(this.f29288f, null, this.f29289g, this.f29287e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public g K() {
        int i10 = this.f29296n;
        if (i10 < 0 || i10 >= this.f29295m.size()) {
            return null;
        }
        return (g) this.f29295m.get(this.f29296n);
    }

    private void L() {
        for (e3.f fVar : this.f29284b.A()) {
            g gVar = new g(null);
            gVar.f29314a = this.f29286d.size();
            gVar.f29315b = fVar;
            gVar.f29316c = false;
            gVar.f29317d = i5.a.l(gVar.f29314a, gVar.f29315b.getName());
            gVar.f29321h = true;
            this.f29286d.add(gVar);
        }
        this.f29296n = -1;
        this.f29295m = new ArrayList();
        V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(Integer num) {
        g0.f34465j.b("initTabLayout Called ");
        if (((androidx.viewpager.widget.b) this.f29288f.findViewById(t.f29095g0)) != null) {
            g0.f34465j.g("duplicate initTabLayout Called , ignore call");
            return;
        }
        androidx.viewpager.widget.b bVar = new androidx.viewpager.widget.b(this.f29283a);
        this.f29290h = bVar;
        bVar.setId(t.f29095g0);
        this.f29290h.setOffscreenPageLimit(this.f29286d.size());
        this.f29288f.addView(this.f29290h, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        j jVar = this.f29287e;
        int i10 = (jVar == null || p3.h.f(jVar) != 1) ? 0 : 1;
        int N1 = e0.N1(this.f29287e, this.f29284b.H() == 48 || this.f29284b.H() == 80);
        this.f29299q = N1;
        f fVar = new f(c4.a.b(this.f29283a));
        this.f29289g = fVar;
        this.f29288f.addView(fVar, i10, new LinearLayout.LayoutParams(-1, N1));
        if (Build.VERSION.SDK_INT >= 30) {
            Space space = new Space(this.f29283a);
            this.f29291i = space;
            this.f29288f.addView(space, new LinearLayout.LayoutParams(-1, 0));
        }
        this.f29289g.setDistributeEvenly(this.f29284b.G() == e0.a.Fixed);
        I();
        h hVar = new h(this, null);
        this.f29298p = hVar;
        this.f29290h.setAdapter(hVar);
        this.f29289g.setViewPager(this.f29290h);
        this.f29289g.setOnPageChangeListener(this.f29301s);
        g0.f34458c.m(new b(num));
    }

    private void O() {
        this.f29283a.getWindow().getDecorView().setSystemUiVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P(h0 h0Var, String str, h1 h1Var, r3.b bVar, f0.a aVar) {
        e3.a f10 = h0Var.f(str);
        if (f10 == null) {
            return false;
        }
        f0 a10 = x2.e.a(h1Var, f10, new x2.g(bVar), f10.W0());
        if (aVar != null) {
            a10.g0(aVar);
        }
        new x2.d(a10).C();
        return true;
    }

    private boolean S(e3.e0 e0Var) {
        View decorView;
        int systemUiVisibility = this.f29283a.getWindow().getDecorView().getSystemUiVisibility();
        if (e0Var.b()) {
            r1 = systemUiVisibility == 0 || systemUiVisibility == 8192;
            decorView = this.f29283a.getWindow().getDecorView();
            systemUiVisibility = 1280;
        } else {
            decorView = this.f29283a.getWindow().getDecorView();
        }
        decorView.setSystemUiVisibility(systemUiVisibility);
        return r1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(h1 h1Var, g gVar) {
        if (gVar.f29315b.R0() == 100) {
            this.f29285c.post(new RunnableC0231d(gVar, h1Var));
        } else {
            e3.a O0 = gVar.f29315b.O0();
            new x2.d(x2.e.a(h1Var, O0, new x2.g(this.f29292j), O0.W0())).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void U(boolean z10) {
        g gVar = (g) this.f29295m.get(this.f29296n);
        Fragment fragment = gVar.f29318e;
        if (fragment == 0 || fragment.equals(this.f29293k)) {
            return;
        }
        androidx.lifecycle.h hVar = this.f29293k;
        if (hVar != null && (hVar instanceof s4.j)) {
            ((s4.j) hVar).L(false);
        }
        this.f29293k = fragment;
        if (fragment instanceof s4.j) {
            s4.j jVar = (s4.j) fragment;
            jVar.L(true);
            R(jVar.O(), true, false);
            jVar.q();
            if (g0.f34473r.i(gVar.f29320g)) {
                this.f29283a.setTitle(gVar.f29320g);
            }
            if (z10) {
                jVar.o(n.f26143c);
            }
        }
    }

    private void V() {
        this.f29295m.clear();
        Iterator it = this.f29286d.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            if (gVar.f29321h) {
                gVar.f29322i = this.f29295m.size();
                this.f29295m.add(gVar);
            } else {
                gVar.f29322i = -1;
            }
        }
    }

    public int J() {
        return this.f29290h.getCurrentItem();
    }

    public void N() {
        V();
        h hVar = this.f29298p;
        if (hVar != null) {
            hVar.m();
            this.f29289g.setViewPager(this.f29290h);
        }
    }

    public void Q(int i10) {
        if (i10 < 0 || i10 >= this.f29298p.f()) {
            g0.f34465j.d("TabbedNavigationController setActivePage index out of range");
        } else {
            this.f29290h.setCurrentItem(i10);
        }
    }

    public boolean R(e3.e0 e0Var, boolean z10, boolean z11) {
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        int navigationBars;
        Insets insets;
        int i10;
        int i11;
        f5.b.s(this.f29283a, e0Var, z10, z11);
        if (Build.VERSION.SDK_INT < 30) {
            return S(e0Var);
        }
        if (!e0Var.b()) {
            this.f29283a.getWindow().setDecorFitsSystemWindows(true);
            this.f29291i.setLayoutParams(new LinearLayout.LayoutParams(-1, 0));
            return false;
        }
        this.f29283a.getWindow().setDecorFitsSystemWindows(false);
        currentWindowMetrics = this.f29283a.getWindowManager().getCurrentWindowMetrics();
        windowInsets = currentWindowMetrics.getWindowInsets();
        navigationBars = WindowInsets.Type.navigationBars();
        insets = windowInsets.getInsets(navigationBars);
        Space space = this.f29291i;
        i10 = insets.bottom;
        i11 = insets.top;
        space.setLayoutParams(new LinearLayout.LayoutParams(-1, i10 + i11));
        return true;
    }

    @Override // e5.i
    public boolean b(String str) {
        int c10 = i5.b.c(str);
        if (c10 == -1 || c10 < 1 || c10 > this.f29286d.size()) {
            return false;
        }
        g gVar = (g) this.f29286d.get(c10 - 1);
        if (!gVar.f29321h) {
            gVar.f29321h = true;
            gVar.f29316c = false;
            gVar.f29318e = null;
            V();
            N();
        }
        int i10 = gVar.f29322i;
        if (i10 >= 0) {
            this.f29290h.setCurrentItem(i10);
        }
        return true;
    }

    @Override // f5.a, e5.i
    public void c(p pVar) {
        super.c(pVar);
        pVar.g("com.artech.ui.navigation.tabbed.TabbedNavigationController::CURRENT_TAB", Integer.valueOf(this.f29296n));
        if (this.f29294l) {
            pVar.g("com.artech.ui.navigation.tabbed.TabbedNavigationController::DATA", this.f29292j);
        }
    }

    @Override // f5.a, e5.i
    public List d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new m() { // from class: i5.c
        });
        Iterator it = this.f29286d.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            s4.j jVar = (s4.j) gVar.f29318e;
            if (jVar != null && jVar.isActive()) {
                arrayList.add(jVar);
                for (s4.a aVar : this.f29283a.g0()) {
                    if (aVar.equals(gVar.f29318e)) {
                        arrayList.add(aVar);
                    }
                }
            }
        }
        ActivityHelper.b(this.f29283a, arrayList);
        return arrayList;
    }

    @Override // e5.i
    public Pair e(Bundle bundle, z2.b bVar) {
        j jVar = this.f29287e;
        if (jVar != null && p3.h.f(jVar) == 1) {
            ActivityHelper.H(this.f29283a);
            ActivityHelper.S(this.f29283a);
            O();
        }
        this.f29283a.setContentView(i2.u.f29155y);
        this.f29288f = (LinearLayout) this.f29283a.findViewById(t.f29124v);
        return new Pair(this.f29288f, Boolean.FALSE);
    }

    @Override // e5.i
    public boolean g(String str) {
        int c10 = i5.b.c(str);
        if (c10 == -1 || c10 < 1 || c10 > this.f29286d.size()) {
            return true;
        }
        return ((g) this.f29286d.get(c10 - 1)).f29321h;
    }

    @Override // e5.i
    public boolean h(z2.b bVar, p pVar) {
        Integer num;
        if (this.f29284b == null) {
            throw new IllegalArgumentException("TabbedNavigationController requires a Dashboard view definition.");
        }
        r3.b e10 = r3.d.e();
        this.f29292j = e10;
        e10.m(this.f29284b.E());
        if (!this.f29284b.e()) {
            ActivityHelper.N(this.f29283a, false);
        }
        L();
        if (pVar != null) {
            num = (Integer) pVar.c("com.artech.ui.navigation.tabbed.TabbedNavigationController::CURRENT_TAB");
            r3.b bVar2 = (r3.b) pVar.c("com.artech.ui.navigation.tabbed.TabbedNavigationController::DATA");
            if (bVar2 != null) {
                this.f29294l = true;
                this.f29292j = bVar2;
            }
        } else {
            num = null;
        }
        if (this.f29294l) {
            M(num);
        } else {
            if (!P(this.f29284b, "ClientStart", h1.a(this.f29283a, this.f29284b.h0()), this.f29292j, this.f29300r)) {
                this.f29300r.a(null, true);
            }
        }
        return true;
    }

    @Override // f5.a, e5.i
    public boolean i(s4.j jVar, CharSequence charSequence) {
        Iterator it = this.f29286d.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            s4.j jVar2 = (s4.j) gVar.f29318e;
            if (jVar2 != null && jVar2.equals(jVar)) {
                gVar.f29320g = charSequence.toString();
            }
        }
        return false;
    }

    @Override // e5.i
    public e5.j j(l lVar, Intent intent) {
        Integer num = (Integer) lVar.a().l("com.artech.ui.navigation.tabbed.TabbedNavigationController::CURRENT_TAB");
        if (num == null) {
            return f5.b.p(this.f29283a, lVar) ? e5.j.HANDLED_WAIT_FOR_RESULT : e5.j.NOT_HANDLED;
        }
        g gVar = (g) this.f29295m.get(num.intValue());
        if (!gVar.f29316c || gVar.f29318e != null) {
            throw new IllegalStateException("Invalid state when about to set tab item content!");
        }
        g0.f34458c.g(new e(lVar, gVar));
        return e5.j.HANDLED_CONTINUE;
    }

    @Override // f5.a, e5.i
    public boolean l() {
        if (this.f29284b.f("Back") == null) {
            return false;
        }
        P(this.f29284b, "Back", h1.a(this.f29283a, this.f29284b.h0()), this.f29292j, null);
        return true;
    }

    @Override // e5.i
    public e3.f m(String str) {
        for (e3.f fVar : this.f29284b.A()) {
            if (str.equalsIgnoreCase(fVar.getName())) {
                return fVar;
            }
        }
        return null;
    }

    @Override // e5.i
    public boolean n(String str) {
        int c10 = i5.b.c(str);
        if (c10 == -1 || c10 < 1 || c10 > this.f29286d.size()) {
            return false;
        }
        ((g) this.f29286d.get(c10 - 1)).f29321h = false;
        V();
        N();
        return true;
    }

    @Override // e5.i
    public void onCreate(Bundle bundle) {
        ActivityHelper.U(this.f29283a);
        this.f29283a.setTitle(this.f29284b.getCaption());
        if (ActivityHelper.P(this.f29283a)) {
            g0.f34465j.d("orientation should be change before in LayoutFragment Activity onCreate");
        }
        ActivityHelper.d(this.f29283a, this.f29284b);
        if (bundle == null || this.f29283a.getSupportFragmentManager().s0().size() == 0) {
            return;
        }
        androidx.fragment.app.w m10 = this.f29283a.getSupportFragmentManager().m();
        for (Fragment fragment : this.f29283a.getSupportFragmentManager().s0()) {
            if ((fragment instanceof s4.a) || (fragment instanceof u) || (fragment instanceof i5.a)) {
                m10.o(fragment);
            }
        }
        m10.i();
    }

    @Override // f5.a, e5.i
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        androidx.lifecycle.h hVar = this.f29293k;
        if (hVar != null && (hVar instanceof s4.l) && ((s4.l) hVar).onKeyUp(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }
}
