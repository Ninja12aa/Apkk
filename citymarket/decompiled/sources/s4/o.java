package s4;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.activities.GenexusActivity;
import com.genexus.android.core.activities.x;
import com.genexus.android.core.activities.y;
import com.genexus.android.core.activities.z;
import e3.e0;
import e3.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import k3.d0;
import k3.v;
import u3.g0;
import x2.h1;

/* loaded from: classes.dex */
public abstract class o extends y implements z, k, b5.a {
    private boolean A;
    private f3.h B;
    private boolean C;

    /* renamed from: r, reason: collision with root package name */
    private com.genexus.android.core.activities.b f33775r;

    /* renamed from: s, reason: collision with root package name */
    private Set f33776s;

    /* renamed from: t, reason: collision with root package name */
    private Set f33777t;

    /* renamed from: u, reason: collision with root package name */
    private n f33778u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f33779v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f33780w;

    /* renamed from: x, reason: collision with root package name */
    private p f33781x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f33782y;

    /* renamed from: z, reason: collision with root package name */
    private long f33783z;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f33784a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ f3.h f33785b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Pair f33786c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Bundle f33787d;

        a(View view, f3.h hVar, Pair pair, Bundle bundle) {
            this.f33784a = view;
            this.f33785b = hVar;
            this.f33786c = pair;
            this.f33787d = bundle;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int i10;
            int i11;
            this.f33784a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            View findViewById = o.this.getWindow().findViewById(R.id.content);
            if (findViewById != null) {
                i10 = findViewById.getHeight();
                i11 = findViewById.getWidth();
            } else {
                i10 = 0;
                i11 = 0;
            }
            g0.f34465j.b("LayoutFragmentActivity view size height : " + i10);
            g0.f34465j.b("LayoutFragmentActivity view size width : " + i11);
            g0.f34465j.b("orientation : " + this.f33785b.toString());
            y2.a.a(o.this, this.f33785b, i10, i11, ((Boolean) this.f33786c.second).booleanValue());
            o.this.o0(this.f33787d);
            o.this.onResume();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.super.finish();
            o oVar = o.this;
            com.genexus.android.core.activities.k.x(oVar, oVar.getIntent());
        }
    }

    private void h0() {
        this.f33781x = (p) n5.d.a(p.class, getLastCustomNonConfigurationInstance());
    }

    private boolean n0() {
        return (this instanceof GenexusActivity) && (((GenexusActivity) this).s() instanceof i5.d);
    }

    @Override // com.genexus.android.core.activities.z
    public void A() {
        Intent intent = new Intent();
        n nVar = this.f33778u;
        if (nVar != null) {
            nVar.s0(intent);
        }
        setResult(-1, intent);
    }

    @Override // com.genexus.android.core.activities.z
    public Iterable F() {
        return this.f33777t;
    }

    @Override // com.genexus.android.core.activities.z
    public h0 K() {
        com.genexus.android.core.activities.b bVar = this.f33775r;
        if (bVar == null || bVar.q() == null || this.f33775r.q().c() == null) {
            return null;
        }
        return this.f33775r.q().c().e() != null ? this.f33775r.q().c().e() : this.f33775r.q().c().b();
    }

    protected void d0(h1 h1Var, z2.b bVar) {
        if (this.f33780w || !g0.f34456a.get().A().j(h1Var, bVar.f36699b)) {
            return;
        }
        this.f33780w = true;
        g0.f34465j.b(String.format("Redirecting from '%s' startup to login.", bVar.f36699b));
    }

    public void e0() {
        for (s4.a aVar : this.f33776s) {
            aVar.s();
            aVar.m();
        }
    }

    protected void f0(n nVar) {
        this.f33777t.remove(nVar);
        this.f33775r.P(nVar);
        nVar.L(false);
    }

    @Override // android.app.Activity
    public void finish() {
        g0.f34458c.h(new b());
    }

    public Set g0() {
        return this.f33776s;
    }

    public n i0() {
        return this.f33778u;
    }

    protected abstract boolean j0(com.genexus.android.core.activities.b bVar);

    protected void k0(n nVar, z2.a aVar, z2.b bVar, z2.d dVar, f3.b bVar2) {
        f3.h g10;
        this.f33777t.add(nVar);
        h1 p10 = p();
        if (bVar2 != null && bVar2 != f3.b.Inherit && !bVar2.equals(p10.h())) {
            p10 = new h1(p10, bVar2);
        }
        nVar.i0(p10.h(), this, (n) dVar.f36708b, this.f33775r.n(p10, nVar, aVar, bVar));
        d0 d0Var = dVar.f36709c;
        if (d0Var != null) {
            nVar.F(d0Var);
        }
        if (dVar.f36707a) {
            this.f33778u = nVar;
            v O = nVar.O();
            if (O != null && (g10 = O.g()) != f3.h.UNDEFINED) {
                if (g10 != g0.f34458c.e()) {
                    this.f33775r.C();
                    this.A = true;
                }
                this.B = g10;
                if (!O.x() && !this.C) {
                    ActivityHelper.Q(this, g10);
                }
            }
        }
        u0(nVar);
        if (dVar.f36707a) {
            nVar.L(true);
        }
    }

    @Override // com.genexus.android.core.activities.z
    public com.genexus.android.core.activities.m l() {
        return this.f33775r.q();
    }

    protected abstract boolean l0(com.genexus.android.core.activities.b bVar, Bundle bundle, p pVar);

    public boolean m0() {
        return this.f33780w;
    }

    @Override // com.genexus.android.core.activities.z
    public com.genexus.android.core.activities.b n() {
        return this.f33775r;
    }

    @Override // com.genexus.android.core.activities.z
    public void o(d4.n nVar) {
        this.f33775r.I(nVar);
    }

    public void o0(Bundle bundle) {
        l0(this.f33775r, bundle, this.f33781x);
        if (v() != null && !v().e()) {
            ActivityHelper.O(this, false);
        }
        ActivityHelper.d(this, v());
        g0.f34479x.f(this);
        this.f33783z = System.nanoTime();
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.f33775r.A(i10, i11, intent);
        ActivityHelper.s(this, i10, i11, intent);
        this.f33780w = false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        com.genexus.android.core.activities.b bVar = this.f33775r;
        if (bVar == null || !bVar.s()) {
            com.genexus.android.core.activities.b bVar2 = this.f33775r;
            boolean z10 = bVar2 != null && bVar2.l().getIntent().hasExtra("IsStartupActivity");
            if (g0.f34456a.n() && z10) {
                throw null;
            }
            super.onBackPressed();
        }
    }

    @Override // com.genexus.android.core.activities.y, androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f33779v = false;
        f3.h hVar = f3.h.UNDEFINED;
        this.B = hVar;
        this.C = false;
        ActivityHelper.E(this);
        super.onCreate(bundle);
        ActivityHelper.q(this, bundle);
        this.f33776s = new LinkedHashSet();
        this.f33777t = new LinkedHashSet();
        com.genexus.android.core.activities.b bVar = new com.genexus.android.core.activities.b(this);
        this.f33775r = bVar;
        if (!j0(bVar)) {
            setContentView(ActivityHelper.m(this));
            return;
        }
        if (y3.l.j()) {
            getWindow().setFlags(8192, 8192);
        }
        h0();
        p pVar = this.f33781x;
        if (pVar != null) {
            this.f33775r.Q(pVar);
            s0(this.f33781x);
        }
        if (K() != null) {
            v vVar = (v) n5.d.a(v.class, v());
            if (vVar != null) {
                f3.h g10 = vVar.g();
                this.B = g10;
                if (g10 != hVar && g10 != g0.f34458c.e() && !this.C) {
                    this.A = true;
                    ActivityHelper.Q(this, g10);
                    return;
                }
            }
            g0.f34465j.b(String.format("Starting '%s'...", K().getName()));
            x.a(this, null, K().getCaption());
        } else if (n0()) {
            f3.h e10 = x3.n.e();
            this.B = e10;
            if (e10 != hVar && e10 != g0.f34458c.e() && !this.C) {
                this.A = true;
                ActivityHelper.Q(this, e10);
                return;
            }
        }
        Pair p02 = p0(this.f33775r, bundle, this.f33781x);
        if (n0()) {
            o0(bundle);
            return;
        }
        f3.h e11 = g0.f34458c.e();
        if (y2.a.t(e11)) {
            o0(bundle);
        } else {
            View view = (View) p02.first;
            view.getViewTreeObserver().addOnGlobalLayoutListener(new a(view, e11, p02, bundle));
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        com.genexus.android.core.activities.b bVar = this.f33775r;
        if (bVar != null) {
            return bVar.B(menu);
        }
        return false;
    }

    @Override // com.genexus.android.core.activities.y, androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onDestroy() {
        com.genexus.android.core.activities.b bVar = this.f33775r;
        if (bVar != null) {
            bVar.C();
        }
        ActivityHelper.t(this);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ActivityHelper.v(this, intent);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return this.f33775r.D(menuItem);
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onPause() {
        ActivityHelper.w(this);
        this.f33775r.E();
        super.onPause();
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        this.f33775r.J(i10, strArr, iArr);
        ActivityHelper.x(i10, strArr, iArr);
    }

    @Override // com.genexus.android.core.activities.y, androidx.fragment.app.e, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (ActivityHelper.y(this)) {
            p pVar = this.f33781x;
            if (pVar != null && !this.f33782y) {
                t0(pVar);
                this.f33782y = true;
            }
            this.f33775r.K();
        }
    }

    @Override // androidx.activity.ComponentActivity
    public final Object onRetainCustomNonConfigurationInstance() {
        p pVar;
        if (this.A) {
            pVar = this.f33781x;
        } else {
            long nanoTime = (System.nanoTime() - this.f33783z) / 1000000;
            p pVar2 = this.f33781x;
            if (pVar2 != null && nanoTime < 800) {
                pVar = pVar2;
            } else if (this.f33779v) {
                pVar = null;
            } else {
                pVar = new p();
                com.genexus.android.core.activities.b bVar = this.f33775r;
                if (bVar != null) {
                    bVar.R(pVar);
                }
                v0(pVar);
                Iterator it = this.f33776s.iterator();
                while (it.hasNext()) {
                    pVar.f((s4.a) it.next());
                }
            }
        }
        if (pVar != null && b0()) {
            pVar.e("ActionBar::ThemeClass");
        }
        return pVar;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ActivityHelper.z(this, bundle);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.f33775r.L();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onStart() {
        ActivityHelper.A(this);
        this.f33775r.M();
        super.onStart();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    public void onStop() {
        g0.f34479x.i(this);
        ActivityHelper.B(this);
        this.f33775r.N();
        super.onStop();
    }

    public abstract h1 p();

    protected abstract Pair p0(com.genexus.android.core.activities.b bVar, Bundle bundle, p pVar);

    protected void q0(d dVar) {
        this.f33777t.add(dVar);
        dVar.L(true);
    }

    protected void r0(s4.a aVar) {
        this.f33776s.add(aVar);
    }

    protected void s0(p pVar) {
        this.C = pVar.a("::AllowUnrestrictedOrientationChange", false);
        this.B = (f3.h) pVar.b(f3.h.class, "::CurrentDesiredOrientation");
    }

    protected void t0(p pVar) {
        ActivityHelper.J(this, (p3.j) pVar.b(p3.j.class, "ActionBar::ThemeClass"));
        setTitle((CharSequence) pVar.b(String.class, "ActionBar::Title"));
    }

    protected void u0(s4.a aVar) {
        t d10;
        p pVar = this.f33781x;
        if (pVar == null || (d10 = pVar.d(aVar.y())) == null) {
            return;
        }
        if (aVar instanceof n) {
            n nVar = (n) aVar;
            if (d10.a() != null && !d10.a().isEmpty()) {
                d4.o a10 = d4.o.a(d10.a(), 2);
                ((d4.h) nVar.n()).E(a10);
                nVar.c(a10);
            }
        }
        aVar.A(d10);
    }

    @Override // s4.k
    public e0 v() {
        com.genexus.android.core.activities.b bVar = this.f33775r;
        if (bVar == null || bVar.q() == null || this.f33775r.q().c() == null) {
            return null;
        }
        d4.i c10 = this.f33775r.q().c();
        return c10.e() != null ? c10.e().d0(c10.f().f36700c) : c10.b().O();
    }

    protected void v0(p pVar) {
        pVar.g("ActionBar::ThemeClass", ActivityHelper.f(this));
        pVar.g("ActionBar::Title", getTitle());
        pVar.g("::AllowUnrestrictedOrientationChange", Boolean.valueOf(this.C));
        pVar.g("::CurrentDesiredOrientation", this.B);
    }

    protected void w0(s4.a aVar) {
        this.f33776s.remove(aVar);
    }

    @Override // com.genexus.android.core.activities.z
    public Iterable z(boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (j jVar : this.f33777t) {
            if (jVar.isActive() && (z10 || jVar.O() != null)) {
                arrayList.add(jVar);
            }
        }
        return arrayList;
    }
}
