package l4;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewpager.widget.b;
import com.genexus.android.core.controls.g1;
import com.genexus.android.layout.CustomScrollView;
import com.genexus.android.layout.s;
import g3.q;
import i2.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k3.e0;
import k3.f0;
import p3.j;
import s4.n;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class a extends LinearLayout implements g1, d3.d, d3.b, y.b {

    /* renamed from: a, reason: collision with root package name */
    private final d5.c f30482a;

    /* renamed from: b, reason: collision with root package name */
    private final e0 f30483b;

    /* renamed from: c, reason: collision with root package name */
    private List f30484c;

    /* renamed from: d, reason: collision with root package name */
    private j f30485d;

    /* renamed from: e, reason: collision with root package name */
    private j f30486e;

    /* renamed from: f, reason: collision with root package name */
    private b f30487f;

    /* renamed from: g, reason: collision with root package name */
    private androidx.viewpager.widget.b f30488g;

    /* renamed from: h, reason: collision with root package name */
    private e f30489h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f30490i;

    /* renamed from: j, reason: collision with root package name */
    private int f30491j;

    /* renamed from: k, reason: collision with root package name */
    private List f30492k;

    /* renamed from: l, reason: collision with root package name */
    private int f30493l;

    /* renamed from: m, reason: collision with root package name */
    private int f30494m;

    /* renamed from: n, reason: collision with root package name */
    private final b.j f30495n;

    /* renamed from: l4.a$a, reason: collision with other inner class name */
    class C0254a implements b.j {

        /* renamed from: a, reason: collision with root package name */
        private List f30496a = null;

        C0254a() {
        }

        private void a(d dVar) {
            List<s4.b> list = this.f30496a;
            n nVar = null;
            if (list != null) {
                for (s4.b bVar : list) {
                    if (bVar.getStatus() == 2) {
                        bVar.setStatus(3);
                        if (bVar.getParentFragment() != null) {
                            nVar = bVar.getParentFragment();
                        }
                    }
                    if (bVar.getStatus() == 1 && bVar.getParentFragment() == null) {
                        bVar.setStatus(0);
                    }
                }
            }
            if (dVar != null) {
                List<s4.b> d10 = y.d(s4.b.class, dVar.f30503d);
                this.f30496a = d10;
                for (s4.b bVar2 : d10) {
                    if (bVar2.getStatus() == 1 && bVar2.getParentFragment() != null) {
                        nVar = bVar2.getParentFragment();
                    }
                    if (bVar2.getStatus() == 0) {
                        bVar2.setStatus(1);
                        if (bVar2.getParentFragment() != null) {
                            nVar = bVar2.getParentFragment();
                            boolean z10 = !bVar2.c();
                            boolean hasTabParentVisible = bVar2.getHasTabParentVisible();
                            if (!z10 && bVar2.getFragment() == null && hasTabParentVisible) {
                                g0.f34465j.b("container without fragment " + bVar2.getDefinition().getName());
                            }
                        } else {
                            bVar2.setPendingAttach(true);
                        }
                    }
                }
            }
            if (nVar != null) {
                nVar.R();
            }
            if (a.this.f30490i || !(a.this.getContext() instanceof Activity)) {
                return;
            }
            c4.a.d((Activity) a.this.getContext());
        }

        @Override // androidx.viewpager.widget.b.j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.b.j
        public void onPageScrolled(int i10, float f10, int i11) {
        }

        @Override // androidx.viewpager.widget.b.j
        public void onPageSelected(int i10) {
            a.this.f30493l = i10;
            d currentTabItem = a.this.getCurrentTabItem();
            for (d dVar : a.this.f30484c) {
                if (dVar != currentTabItem) {
                    dVar.a(false);
                }
            }
            if (currentTabItem != null) {
                currentTabItem.a(true);
            }
            a(currentTabItem);
            if (currentTabItem == null || currentTabItem.f30505f == a.this.f30494m) {
                return;
            }
            a.this.f30494m = currentTabItem.f30505f;
            a.this.f30482a.y(a.this, "ActivePageChanged");
        }
    }

    private class b extends l4.c {
        public b(Context context) {
            super(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public l4.b m(d dVar) {
            f0 f0Var = dVar.f30500a;
            l4.b bVar = new l4.b(getContext(), a.this, dVar);
            g(bVar);
            bVar.c().setText(dVar.f30506g);
            h.o(bVar.c(), f0Var.N1(), f0Var.k0(), f0Var.M1());
            h.h(bVar, f0Var.s1().P1(), bVar.c().getText().length() != 0 && (f0Var.M1() == 48 || f0Var.M1() == 80));
            return bVar;
        }

        @Override // l4.c
        protected View i(androidx.viewpager.widget.a aVar, int i10) {
            return ((d) a.this.f30492k.get(i10)).f30504e;
        }
    }

    private class c extends androidx.viewpager.widget.b {
        public c(Context context) {
            super(context);
        }

        @Override // androidx.viewpager.widget.b, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (a.this.f30483b.M1()) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            return false;
        }

        @Override // androidx.viewpager.widget.b, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (a.this.f30483b.M1()) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final f0 f30500a;

        /* renamed from: b, reason: collision with root package name */
        public final String f30501b;

        /* renamed from: c, reason: collision with root package name */
        View f30502c;

        /* renamed from: d, reason: collision with root package name */
        public com.genexus.android.layout.j f30503d;

        /* renamed from: e, reason: collision with root package name */
        l4.b f30504e;

        /* renamed from: f, reason: collision with root package name */
        public int f30505f;

        /* renamed from: g, reason: collision with root package name */
        public CharSequence f30506g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f30507h;

        /* renamed from: i, reason: collision with root package name */
        int f30508i;

        d(f0 f0Var) {
            this.f30500a = f0Var;
            this.f30501b = f0Var.getName();
            this.f30506g = f0Var.getCaption();
            this.f30507h = f0Var.A1();
        }

        public void a(boolean z10) {
            l4.b bVar = this.f30504e;
            if (bVar != null) {
                bVar.setSelected(z10);
            }
            com.genexus.android.layout.j jVar = this.f30503d;
            if (jVar != null) {
                jVar.setIsActiveTab(z10);
            }
        }
    }

    private class e extends androidx.viewpager.widget.a {
        private e() {
        }

        @Override // androidx.viewpager.widget.a
        public void c(ViewGroup viewGroup, int i10, Object obj) {
            viewGroup.removeView(((d) obj).f30502c);
        }

        @Override // androidx.viewpager.widget.a
        public int f() {
            return a.this.f30492k.size();
        }

        @Override // androidx.viewpager.widget.a
        public int g(Object obj) {
            int indexOf = a.this.f30492k.indexOf((d) obj);
            if (indexOf != -1) {
                return indexOf;
            }
            return -2;
        }

        @Override // androidx.viewpager.widget.a
        public CharSequence h(int i10) {
            return ((d) a.this.f30492k.get(i10)).f30506g;
        }

        @Override // androidx.viewpager.widget.a
        public Object k(ViewGroup viewGroup, int i10) {
            d dVar = (d) a.this.f30492k.get(i10);
            viewGroup.addView(dVar.f30502c, 0);
            return dVar;
        }

        @Override // androidx.viewpager.widget.a
        public boolean l(View view, Object obj) {
            return ((d) obj).f30502c == view;
        }

        @Override // androidx.viewpager.widget.a
        public void r(ViewGroup viewGroup, int i10, Object obj) {
            if (a.this.f30493l == -1 && i10 == 0) {
                if (a.this.f30491j != 0) {
                    a.this.f30488g.setCurrentItem(a.this.f30491j);
                } else {
                    a.this.f30495n.onPageSelected(a.this.f30491j);
                }
            }
        }

        /* synthetic */ e(a aVar, C0254a c0254a) {
            this();
        }
    }

    public a(Context context, d5.c cVar, e0 e0Var) {
        super(context);
        this.f30495n = new C0254a();
        this.f30482a = cVar;
        this.f30483b = e0Var;
        D();
    }

    private d C(f0 f0Var) {
        d dVar = new d(f0Var);
        l4.b m10 = this.f30487f.m(dVar);
        dVar.f30504e = m10;
        m10.b();
        dVar.f30504e.setTag(s.f7725f, f0Var.getName());
        com.genexus.android.layout.j jVar = new com.genexus.android.layout.j(getContext(), f0Var.Q1(), this.f30482a);
        jVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        dVar.f30503d = jVar;
        jVar.setTag(s.f7726g, f0Var.getName());
        if (com.genexus.android.layout.h.f7700e.b(f0Var.Q1()) || this.f30483b.w1()) {
            dVar.f30502c = jVar;
        } else {
            CustomScrollView customScrollView = new CustomScrollView(getContext());
            customScrollView.addView(jVar);
            dVar.f30502c = customScrollView;
            jVar.setHasScroll(true);
        }
        return dVar;
    }

    private void D() {
        this.f30490i = true;
        this.f30487f = new b(getContext());
        this.f30488g = new c(getContext());
        setOrientation(1);
        addView(this.f30487f, new LinearLayout.LayoutParams(-1, -2));
        addView(this.f30488g, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.f30487f.setDistributeEvenly(this.f30483b.R1() == e0.a.Fixed);
        this.f30484c = new ArrayList();
        Iterator it = this.f30483b.O1().iterator();
        while (it.hasNext()) {
            d C = C((f0) it.next());
            C.f30505f = this.f30484c.size();
            this.f30484c.add(C);
        }
        this.f30493l = -1;
        this.f30492k = new ArrayList();
        G();
        e eVar = new e(this, null);
        this.f30489h = eVar;
        this.f30488g.setAdapter(eVar);
        this.f30487f.setViewPager(this.f30488g);
        this.f30487f.setOnPageChangeListener(this.f30495n);
        this.f30491j = 0;
        this.f30490i = false;
        this.f30488g.setOffscreenPageLimit(this.f30484c.size());
    }

    private void G() {
        this.f30492k.clear();
        for (d dVar : this.f30484c) {
            if (dVar.f30507h) {
                dVar.f30508i = this.f30492k.size();
                this.f30492k.add(dVar);
            } else {
                dVar.f30508i = -1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d getCurrentTabItem() {
        int i10 = this.f30493l;
        if (i10 < 0 || i10 >= this.f30492k.size()) {
            return null;
        }
        return (d) this.f30492k.get(this.f30493l);
    }

    private void setCurrentTabItem(d dVar) {
        int i10 = dVar.f30508i;
        if (i10 != -1) {
            this.f30491j = i10;
        }
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(j jVar) {
        if (jVar == null || jVar.equals(this.f30486e)) {
            return;
        }
        h.d(this, this.f30483b, this.f30487f, jVar);
        Iterator it = this.f30484c.iterator();
        while (it.hasNext()) {
            ((d) it.next()).f30504e.a(jVar);
        }
        this.f30486e = jVar;
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        Integer valueOf;
        if (!"ActivePage".equalsIgnoreCase(str) || bVar == null || (valueOf = Integer.valueOf(bVar.h())) == null || valueOf.intValue() < 1 || valueOf.intValue() > this.f30484c.size()) {
            return;
        }
        d dVar = (d) this.f30484c.get(valueOf.intValue() - 1);
        if (dVar.f30508i != -1) {
            for (s4.b bVar2 : y.d(s4.b.class, dVar.f30503d)) {
                if (bVar2.getStatus() == 0) {
                    boolean z10 = !bVar2.c();
                    boolean hasTabParentVisible = bVar2.getHasTabParentVisible();
                    if (!z10 && bVar2.getFragment() == null && hasTabParentVisible && bVar2.getParentFragment() != null) {
                        g0.f34465j.b("container pending attach from ActivePage " + bVar2.getDefinition().getName());
                        bVar2.setPendingAttach(true);
                    }
                }
            }
            this.f30488g.setCurrentItem(dVar.f30508i);
        }
    }

    public void F() {
        G();
        e eVar = this.f30489h;
        if (eVar != null) {
            eVar.m();
            this.f30487f.setViewPager(this.f30488g);
        }
    }

    @Override // d3.b
    public String getControlId() {
        return this.f30483b.getName();
    }

    @Override // i2.y.b
    public Collection<View> getCustomViewChildren() {
        ArrayList arrayList = new ArrayList();
        for (d dVar : this.f30484c) {
            arrayList.add(dVar.f30504e);
            arrayList.add(dVar.f30503d);
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public e0 getDefinition() {
        return this.f30483b;
    }

    public List<d> getTabItems() {
        return this.f30484c;
    }

    @Override // com.genexus.android.core.controls.g1
    public j getThemeClass() {
        return this.f30485d;
    }

    @Override // d3.b
    public void k(Map map) {
        String str = (String) n5.d.a(String.class, map.get("ActivePage"));
        if (v.d(str)) {
            for (d dVar : this.f30492k) {
                if (dVar.f30501b.equals(str)) {
                    setCurrentTabItem(dVar);
                }
            }
        }
    }

    @Override // d3.b
    public void m(Map map) {
        d currentTabItem = getCurrentTabItem();
        if (currentTabItem != null) {
            map.put("ActivePage", currentTabItem.f30501b);
        }
    }

    @Override // d3.d
    public q.b r(String str) {
        if (!"ActivePage".equalsIgnoreCase(str)) {
            return null;
        }
        return q.b.E(this.f30493l == -1 ? 0L : ((d) this.f30492k.get(r3)).f30505f + 1);
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(j jVar) {
        this.f30485d = jVar;
        A(jVar);
    }

    @Override // d3.d
    public /* synthetic */ q.b z(String str, List list) {
        return d3.c.a(this, str, list);
    }
}
