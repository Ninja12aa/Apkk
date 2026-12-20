package s4;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.activities.GenexusActivity;
import com.genexus.android.core.activities.z;
import com.genexus.android.core.controls.GxLinearLayout;
import com.genexus.android.core.controls.LoadingIndicatorView;
import com.genexus.android.layout.GxLayout;
import e3.b0;
import e3.c0;
import e3.h0;
import e3.k0;
import e3.q0;
import e3.t0;
import e3.w;
import i2.y;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k3.d0;
import k3.v;
import u3.g0;
import x2.f0;
import x2.h1;
import x2.j0;
import x2.v0;
import y3.f1;
import y3.x1;

/* loaded from: classes.dex */
public class n extends s4.a implements j, d4.j, v0 {
    private d4.o A;
    private t B;
    private f3.b D;
    private boolean E;

    /* renamed from: e, reason: collision with root package name */
    private k f33749e;

    /* renamed from: f, reason: collision with root package name */
    private j f33750f;

    /* renamed from: g, reason: collision with root package name */
    private v f33751g;

    /* renamed from: h, reason: collision with root package name */
    private d4.m f33752h;

    /* renamed from: i, reason: collision with root package name */
    private c0 f33753i;

    /* renamed from: j, reason: collision with root package name */
    private short f33754j;

    /* renamed from: k, reason: collision with root package name */
    private String f33755k;

    /* renamed from: o, reason: collision with root package name */
    private q f33759o;

    /* renamed from: p, reason: collision with root package name */
    private LoadingIndicatorView f33760p;

    /* renamed from: q, reason: collision with root package name */
    private GxLinearLayout f33761q;

    /* renamed from: r, reason: collision with root package name */
    private com.genexus.android.layout.o f33762r;

    /* renamed from: s, reason: collision with root package name */
    private View f33763s;

    /* renamed from: u, reason: collision with root package name */
    private boolean f33765u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f33766v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f33767w;

    /* renamed from: x, reason: collision with root package name */
    private r3.b f33768x;

    /* renamed from: z, reason: collision with root package name */
    private boolean f33770z;

    /* renamed from: l, reason: collision with root package name */
    private boolean f33756l = true;

    /* renamed from: m, reason: collision with root package name */
    private boolean f33757m = false;

    /* renamed from: n, reason: collision with root package name */
    private View f33758n = null;

    /* renamed from: t, reason: collision with root package name */
    private boolean f33764t = false;
    private IntentFilter F = new IntentFilter("GxEvents");
    private BroadcastReceiver G = new a();
    private final ViewTreeObserver.OnScrollChangedListener H = new c();
    private final x1.f C = new x1.f();

    /* renamed from: y, reason: collision with root package name */
    private com.genexus.android.layout.d f33769y = new com.genexus.android.layout.d();

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String string = intent.getExtras().getString("__GxAction");
                if (n.this.f33753i == null) {
                    g0.f34465j.d("LayoutFragment onReceive with null definition.");
                    return;
                }
                for (e3.a aVar : n.this.f33753i.t()) {
                    if (aVar.getName().equalsIgnoreCase(string)) {
                        r3.b m10 = n.this.m();
                        Iterator it = aVar.R0().iterator();
                        int i10 = 0;
                        while (it.hasNext()) {
                            m10.b(((e3.b) it.next()).c(), intent.getExtras().getString(String.valueOf(i10)));
                            i10++;
                        }
                        n.this.B(aVar, null, true);
                    }
                }
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (n.this.getActivity() != null) {
                GenexusActivity genexusActivity = (GenexusActivity) n5.d.a(GenexusActivity.class, n.this.getActivity());
                if (genexusActivity != null) {
                    genexusActivity.E(n.this);
                }
                n.this.E = true;
                n.this.dismissAllowingStateLoss();
                com.genexus.android.layout.u.n(n.this.getActivity(), "GX::ShowingPopup");
            }
        }
    }

    class c implements ViewTreeObserver.OnScrollChangedListener {

        /* renamed from: a, reason: collision with root package name */
        private boolean f33773a = true;

        c() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            if (n.this.getActivity() == null || n.this.f33751g == null) {
                return;
            }
            if (n.this.f33758n == null && n.this.f33762r != null) {
                n nVar = n.this;
                nVar.f33758n = nVar.f33762r.getFirstChild();
            }
            if (n.this.f33758n != null) {
                Rect rect = new Rect();
                boolean globalVisibleRect = n.this.f33758n.getGlobalVisibleRect(rect);
                int i10 = rect.bottom;
                int m10 = y2.a.m(n.this.getActivity(), n.this.f33751g);
                if (i10 < m10 && this.f33773a && globalVisibleRect) {
                    ActivityHelper.F(n.this.getActivity(), n.this.f33751g, true);
                    this.f33773a = false;
                } else {
                    if (i10 <= m10 || this.f33773a || !globalVisibleRect) {
                        return;
                    }
                    ActivityHelper.G(n.this.getActivity(), n.this.f33751g, true);
                    this.f33773a = true;
                }
            }
        }
    }

    private void S(d4.o oVar) {
        this.f33760p.setVisibility(8);
        this.f33760p.c();
        T(0);
    }

    private void T(int i10) {
        this.f33763s.setVisibility(i10);
    }

    private void U() {
        for (s4.b bVar : this.f33759o.f()) {
            if (bVar.getStatus() == 0) {
                bVar.setParentFragment(this);
                if (!bVar.b()) {
                    bVar.setStatus(1);
                }
            }
        }
        R();
    }

    private s4.a V(s4.b bVar) {
        if (bVar.getFragment() != null) {
            throw new IllegalStateException("ComponentContainer already has a Fragment.");
        }
        k3.k definition = bVar.getDefinition();
        if (definition == null || definition.M1() == null) {
            return null;
        }
        return this.f33749e.Q(new z2.a(this.f33752h.getId(), definition.getName()), new z2.b(definition.M1(), this.f33754j, d0(definition), this.f33752h.o().f36702e), z2.d.a(this, bVar.getComponentSize()), null);
    }

    private void W() {
        g0.f34458c.g(new b());
    }

    private void X() {
        if (this.f33767w) {
            return;
        }
        d0 u10 = u();
        if (u10 == null) {
            u10 = y2.a.r(getActivity(), this.f33749e.v());
        }
        this.f33759o.e(this.f33762r, u10);
    }

    private void Y(List list, h0 h0Var) {
        Date parse;
        e3.s sVar = (e3.s) n5.d.a(e3.s.class, h0Var);
        if (sVar != null) {
            List c10 = sVar.c();
            for (int i10 = 0; i10 < list.size() && i10 < c10.size(); i10++) {
                String c11 = ((k0) c10.get(i10)).Q0().c();
                if (f3.c.e(c11) && (parse = new SimpleDateFormat("yyyyMMddHHmmss").parse((String) list.get(i10), new ParsePosition(0))) != null) {
                    list.set(i10, c11.equalsIgnoreCase("date") ? g0.f34473r.x(parse) : g0.f34473r.l(parse, f3.c.k(c11, ((k0) c10.get(i10)).getLength()), ((k0) c10.get(i10)).l() == 12));
                }
            }
        }
    }

    private View a0() {
        return this.f33764t ? this.f33761q : (View) this.f33762r;
    }

    private List f0() {
        r3.b m10 = m();
        ArrayList arrayList = new ArrayList();
        if (m10 != null) {
            Iterator it = getDefinition().c().iterator();
            while (it.hasNext()) {
                arrayList.add(m10.a(((k0) it.next()).getName()));
            }
        }
        return arrayList;
    }

    private static boolean j0(h1 h1Var, r3.b bVar) {
        List<w> a10 = w.a(bVar);
        if (a10.size() <= 0) {
            return false;
        }
        f0 f0Var = new f0(h1Var, null, null, true);
        for (w wVar : a10) {
            try {
                f0Var.L(j0.R(h1Var, bVar, wVar.b(), true));
            } catch (IllegalArgumentException unused) {
                g0.f34465j.c("Cannot parse redirect from server, ignore Dyncall: " + wVar.b());
                return false;
            }
        }
        new x2.d(f0Var).C();
        return true;
    }

    private void m0(t tVar) {
        com.genexus.android.layout.d dVar = (com.genexus.android.layout.d) tVar.b("RuntimeControlProperties");
        if (dVar != null) {
            this.f33769y = dVar;
            dVar.a(p());
        }
        for (d3.b bVar : y.d(d3.b.class, a0())) {
            Map map = (Map) tVar.b("ControlState::" + bVar.getControlId());
            if (map != null) {
                bVar.k(map);
            }
        }
    }

    private void q0() {
        if (this.f33767w) {
            return;
        }
        for (d4.j jVar : this.f33759o.k()) {
            if (!equals(jVar)) {
                this.f33752h.p(jVar);
            }
        }
    }

    private void r0() {
        if (this.f33767w) {
            return;
        }
        this.f33752h.p(this);
    }

    @Override // s4.a
    public void A(t tVar) {
        if (tVar == null) {
            return;
        }
        if (this.f33767w) {
            m0(tVar);
        } else {
            this.B = tVar;
        }
    }

    @Override // s4.a
    public void C(t tVar) {
        for (d3.b bVar : y.d(d3.b.class, a0())) {
            HashMap hashMap = new HashMap();
            bVar.m(hashMap);
            if (hashMap.size() != 0) {
                tVar.e("ControlState::" + bVar.getControlId(), hashMap);
            }
        }
        tVar.e("RuntimeControlProperties", this.f33769y);
    }

    @Override // s4.j
    public short D() {
        return this.f33754j;
    }

    @Override // s4.a, s4.j
    public void L(boolean z10) {
        if (this.f33765u != z10) {
            this.f33765u = z10;
            setHasOptionsMenu(z10);
        }
    }

    @Override // s4.j
    public boolean N() {
        return this.f33770z;
    }

    @Override // s4.j
    public v O() {
        return this.f33751g;
    }

    public void R() {
        if (getActivity() == null || !getActivity().isDestroyed()) {
            for (s4.b bVar : this.f33759o.f()) {
                if (bVar.getStatus() == 1) {
                    if (isAdded()) {
                        androidx.fragment.app.w m10 = getChildFragmentManager().m();
                        if (bVar.getFragment() == null) {
                            bVar.setId(bVar.getContentControlId());
                            if ((!bVar.c()) || bVar.getPendingAttach()) {
                                s4.a V = V(bVar);
                                if (V != null) {
                                    if ((V instanceof n) && (this.f33757m || bVar.e())) {
                                        ((n) V).p0(false);
                                    }
                                    m10.b(bVar.getId(), V);
                                    bVar.setFragment(V);
                                }
                                if (bVar.getPendingAttach()) {
                                    bVar.setPendingAttach(false);
                                }
                            } else {
                                g0.f34465j.d("Not activating ComponentContainer because is not visible id: " + bVar.getContentControlId());
                            }
                        }
                        if (bVar.getFragment() != null) {
                            m10.i();
                            bVar.setActive(true);
                        }
                    } else {
                        g0.f34465j.d("Fragment has not been attached yet");
                    }
                }
                if (bVar.getStatus() == 3) {
                    bVar.setActive(false);
                }
            }
        }
    }

    protected q Z() {
        return this.f33759o;
    }

    @Override // d4.j
    public boolean b() {
        return !this.f33770z;
    }

    public d5.h b0() {
        q qVar = this.f33759o;
        if (qVar != null) {
            return qVar.i();
        }
        return null;
    }

    @Override // d4.j
    public void c(d4.o oVar) {
        if (oVar.e()) {
            return;
        }
        if (!this.f33766v) {
            this.A = oVar;
            return;
        }
        if ((getActivity() == null || !getActivity().isDestroyed()) && g0.f34456a.get().A().r(p(), oVar.k(), oVar.l(), this.C) == x1.b.NOT_HANDLED) {
            if (g0.f34473r.i(oVar.l())) {
                this.f33760p.setText(oVar.l());
            }
            if (oVar.k() == 4) {
                T(8);
            }
            if (oVar.j() != null) {
                this.f33768x = oVar.j();
                this.f33770z = true;
                if (j0(p(), this.f33768x)) {
                    return;
                }
                U();
                S(oVar);
                this.f33759o.d(oVar);
                c4.a.d(getActivity());
            }
        }
    }

    z c0() {
        return (z) n5.d.a(z.class, getActivity());
    }

    public List d0(k3.k kVar) {
        List list = this.f33752h.o().f36701d;
        if (kVar.c().size() == 0 || this.f33768x == null) {
            return list;
        }
        try {
            return x2.h.f(kVar.c(), this.f33768x);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Illegal Argument in Panel " + y(), e10);
        }
    }

    @Override // d4.j
    public void e(d4.n nVar) {
    }

    protected short e0() {
        return (short) 0;
    }

    public View g0() {
        return a0();
    }

    @Override // d4.j
    public b0 getDataSource() {
        v vVar = this.f33751g;
        if (vVar != null) {
            return vVar.m();
        }
        return null;
    }

    @Override // d4.j
    public String getDataSourceId() {
        b0 dataSource = getDataSource();
        if (dataSource != null) {
            return dataSource.getName();
        }
        c0 c0Var = this.f33753i;
        return c0Var != null ? c0Var.getName() : "";
    }

    @Override // d4.j
    public String getDataSourceMember() {
        return null;
    }

    @Override // d4.j
    public int getDataSourceRowsPerPage() {
        return 0;
    }

    @Override // s4.j
    public h0 getDefinition() {
        return this.f33753i;
    }

    public com.genexus.android.layout.d h0() {
        return this.f33769y;
    }

    public void i0(f3.b bVar, k kVar, j jVar, d4.m mVar) {
        this.D = f3.b.e(bVar, mVar.getDefinition().h0());
        this.f33749e = kVar;
        this.f33750f = jVar;
        this.f33752h = mVar;
        this.f33753i = mVar.getDefinition();
        this.f33754j = mVar.o().f36700c;
        this.f33755k = mVar.o().toString();
        c0 c0Var = this.f33753i;
        if (c0Var != null) {
            this.f33751g = c0Var.d0(this.f33754j);
            c0 c0Var2 = this.f33753i;
            if (c0Var2 instanceof q0) {
                ((q0) c0Var2).Z0("View");
            }
        }
    }

    @Override // s4.j
    public boolean isActive() {
        j jVar = this.f33750f;
        if (jVar == null || jVar.isActive()) {
            return this.f33765u;
        }
        return false;
    }

    @Override // x2.v0
    public void j(Menu menu) {
        q qVar = this.f33759o;
        if (qVar != null) {
            Iterator it = qVar.j().iterator();
            while (it.hasNext()) {
                ((v0) it.next()).j(menu);
            }
        }
    }

    public void k0(s4.b bVar) {
        if (bVar.getFragment() == null) {
            throw new IllegalStateException("ComponentContainer doesn't have a Fragment.");
        }
        getChildFragmentManager().m().o(bVar.getFragment()).h();
        this.f33749e.E(bVar.getFragment());
        bVar.setFragment(null);
    }

    public void l0(s4.b bVar, String str) {
        h0 h0Var;
        if (bVar.getFragment() != null) {
            k0(bVar);
        }
        k3.k definition = bVar.getDefinition();
        if (!g0.f34473r.i(str) || definition == null) {
            return;
        }
        e3.a O = j0.O(p(), str);
        String k10 = O.k("@instanceComponent");
        if (x3.v.d(k10)) {
            h0Var = g0.f34456a.getDefinition().x(O.S0() + "." + k10);
        } else {
            h0Var = null;
        }
        if (h0Var == null) {
            h0Var = g0.f34456a.getDefinition().x(O.S0());
        }
        if (h0Var != null) {
            List f10 = x2.h.f(O.c(), this.f33768x);
            Y(f10, h0Var);
            s4.a Q = this.f33749e.Q(new z2.a(this.f33752h.getId(), definition.getName()), new z2.b(h0Var, this.f33754j, f10, null), z2.d.a(this, bVar.getComponentSize()), null);
            if (Q != null) {
                if (bVar.getFragment() != null || bVar.getId() != -1) {
                    g0.f34465j.b("replace dynamic component fragment in container");
                    getChildFragmentManager().m().b(bVar.getId(), Q).h();
                    bVar.setFragment(Q);
                    return;
                }
                g0.f34465j.b("replace dynamic component fragment in a non inicialize container");
                androidx.fragment.app.w m10 = getChildFragmentManager().m();
                if (bVar.getPendingAttach()) {
                    bVar.setPendingAttach(false);
                }
                bVar.setId(bVar.getContentControlId());
                if ((Q instanceof n) && (this.f33757m || bVar.e())) {
                    ((n) Q).p0(false);
                }
                m10.b(bVar.getId(), Q);
                bVar.setFragment(Q);
                m10.i();
            }
        }
    }

    @Override // d5.a, s4.j
    public r3.b m() {
        r3.b bVar = this.f33768x;
        if (bVar != null) {
            q qVar = this.f33759o;
            if (qVar != null) {
                qVar.c(bVar);
            }
        } else {
            t0 t0Var = t0.f27211e;
            c0 c0Var = this.f33753i;
            if (c0Var != null && c0Var.z() != null) {
                t0Var = this.f33753i.z().i();
            }
            r3.b f10 = r3.d.f(t0Var);
            this.f33768x = f10;
            f10.m(this.f33753i.E());
        }
        return this.f33768x;
    }

    @Override // s4.j
    public d4.m n() {
        return this.f33752h;
    }

    public void n0() {
        o oVar = (o) n5.d.a(GenexusActivity.class, getActivity());
        if (oVar != null) {
            oVar.f0(this);
            oVar.onActivityResult(20, 0, null);
        }
        W();
    }

    @Override // s4.j
    public void o(d4.n nVar) {
        d4.m mVar = this.f33752h;
        if (mVar != null) {
            mVar.getParent().H(this.f33752h, nVar, true);
        }
    }

    public void o0() {
        Intent intent = new Intent();
        s0(intent);
        o oVar = (o) n5.d.a(o.class, getActivity());
        if (oVar != null) {
            oVar.onActivityResult(20, -1, intent);
        }
        W();
    }

    @Override // androidx.appcompat.app.z, androidx.fragment.app.d
    public Dialog onCreateDialog(Bundle bundle) {
        return new r(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        v vVar;
        if (this.f33752h == null) {
            return new View(layoutInflater.getContext());
        }
        boolean z10 = (!this.f33756l || (vVar = this.f33751g) == null || com.genexus.android.layout.h.f7700e.a(vVar) || p3.e.g(this.f33751g)) ? false : true;
        this.f33757m = z10;
        View inflate = layoutInflater.inflate(z10 ? i2.u.f29147q : i2.u.f29146p, viewGroup, false);
        if (x3.v.d(g0.f34473r.q(i2.w.f29201u0))) {
            SurfaceView surfaceView = new SurfaceView(layoutInflater.getContext());
            surfaceView.setLayoutParams(new GxLayout.b(0, 0, 0, 0));
            surfaceView.setVisibility(8);
            ((ViewGroup) inflate).addView(surfaceView);
        }
        NestedScrollView nestedScrollView = (NestedScrollView) inflate.findViewById(i2.t.Z);
        this.f33762r = com.genexus.android.layout.r.e(layoutInflater.getContext(), this.f33751g, null);
        if (this.f33757m) {
            ((View) this.f33762r).setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            nestedScrollView.addView((View) this.f33762r);
        } else {
            ((View) this.f33762r).setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
            ((ViewGroup) inflate).addView((View) this.f33762r);
        }
        this.f33760p = (LoadingIndicatorView) inflate.findViewById(i2.t.R);
        v vVar2 = this.f33751g;
        if (vVar2 != null && vVar2.s() != null) {
            this.f33760p.setThemeClass(this.f33751g.s().a2());
        }
        this.f33759o = new q(this, c0(), this.f33751g, e0(), this.f33754j);
        if (z() && this.f33757m && this.f33751g.b()) {
            nestedScrollView.getViewTreeObserver().addOnScrollChangedListener(this.H);
            if (getActivity() != null && this.f33751g != null) {
                ActivityHelper.G(getActivity(), this.f33751g, false);
            }
        }
        if (this.f33759o.g()) {
            ViewGroup viewGroup2 = (ViewGroup) ((ViewGroup) this.f33762r).getParent();
            viewGroup2.removeView((ViewGroup) this.f33762r);
            this.f33761q = new GxLinearLayout(getActivity());
            viewGroup2.addView(this.f33761q, new ViewGroup.LayoutParams(-1, -1));
            ViewGroup.LayoutParams layoutParams = this.f33761q.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams).weight = 1.0f;
            }
            this.f33761q.addView((ViewGroup) this.f33762r, new LinearLayout.LayoutParams(-1, -1));
            this.f33764t = true;
        }
        this.f33763s = nestedScrollView;
        if (nestedScrollView == null) {
            this.f33763s = a0();
        }
        T(8);
        X();
        r0();
        this.f33766v = true;
        d4.o oVar = this.A;
        if (oVar != null) {
            c(oVar);
            this.A = null;
        }
        q0();
        this.f33767w = true;
        t tVar = this.B;
        if (tVar != null) {
            m0(tVar);
            this.B = null;
        }
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        q qVar = this.f33759o;
        if (qVar != null) {
            qVar.p();
        }
        this.f33750f = null;
        this.f33749e = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.d, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (this.E) {
            return;
        }
        n0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        k0.a.b(p()).e(this.G);
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        k0.a.b(p()).c(this.G, this.F);
    }

    @Override // s4.a, androidx.fragment.app.d, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        d4.m mVar = this.f33752h;
        if (mVar != null) {
            mVar.n(this);
        }
        g0.f34479x.e(getActivity(), this.f33753i);
    }

    @Override // s4.a, s4.j
    public h1 p() {
        return new h1(getActivity(), this, a0(), this.D);
    }

    public void p0(boolean z10) {
        this.f33756l = z10;
    }

    @Override // s4.j
    public void q() {
        com.genexus.android.layout.o oVar;
        if (getActivity() == null || this.f33751g == null) {
            return;
        }
        if (this.f33758n == null && (oVar = this.f33762r) != null) {
            this.f33758n = oVar.getFirstChild();
        }
        if (this.f33758n != null) {
            Rect rect = new Rect();
            this.f33758n.getGlobalVisibleRect(rect);
            int i10 = rect.bottom;
            int m10 = y2.a.m(getActivity(), this.f33751g);
            if (!this.f33751g.b() || i10 < m10) {
                ActivityHelper.F(getActivity(), this.f33751g, true);
            } else if (i10 > m10) {
                ActivityHelper.G(getActivity(), this.f33751g, true);
            }
        }
    }

    public void s0(Intent intent) {
        if (getActivity() != null) {
            Intent intent2 = getActivity().getIntent();
            if (intent2.getShortExtra("Mode", (short) 0) == 3) {
                if (intent2.getBooleanExtra("com.artech.actions.WorkWithAction.IS_BC_INSERT", false)) {
                    for (s4.a aVar : t()) {
                        if (aVar instanceof s) {
                            ((s) aVar).s0(intent);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
        f1.j(intent, "Parameters", x3.f.e(f0()));
    }

    @Override // d4.j
    public void setController(d4.k kVar) {
    }

    @Override // s4.a
    public List t() {
        ArrayList arrayList = new ArrayList();
        q qVar = this.f33759o;
        if (qVar != null) {
            Iterator it = qVar.f().iterator();
            while (it.hasNext()) {
                s4.a fragment = ((s4.b) it.next()).getFragment();
                if (fragment != null) {
                    arrayList.add(fragment);
                    arrayList.addAll(fragment.t());
                }
            }
        }
        return arrayList;
    }

    @Override // s4.a
    public String y() {
        String str = this.f33755k;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Cannot call this method before initialize()");
    }
}
