package com.genexus.android.core.activities;

import android.app.Activity;
import android.content.Intent;
import android.util.Pair;
import android.view.Menu;
import android.view.MenuItem;
import d3.a;
import d4.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import n5.p;
import x2.h1;
import y3.f1;

/* loaded from: classes.dex */
public class b extends x2.j {

    /* renamed from: b, reason: collision with root package name */
    private final m f6574b;

    /* renamed from: c, reason: collision with root package name */
    private final Activity f6575c;

    /* renamed from: d, reason: collision with root package name */
    private final LinkedHashMap f6576d;

    /* renamed from: e, reason: collision with root package name */
    private c f6577e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6578f;

    /* renamed from: g, reason: collision with root package name */
    private C0113b f6579g;

    /* renamed from: h, reason: collision with root package name */
    private final d4.a f6580h;

    /* renamed from: i, reason: collision with root package name */
    private d3.j f6581i;

    /* renamed from: j, reason: collision with root package name */
    private d3.k f6582j;

    /* renamed from: k, reason: collision with root package name */
    private d3.k f6583k;

    /* renamed from: l, reason: collision with root package name */
    private x2.b f6584l;

    /* renamed from: m, reason: collision with root package name */
    private b5.a f6585m;

    /* renamed from: n, reason: collision with root package name */
    private final l f6586n;

    /* renamed from: o, reason: collision with root package name */
    private final com.genexus.android.core.activities.a f6587o;

    class a extends p.a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f6588b;

        a(String str) {
            this.f6588b = str;
        }

        @Override // n5.p.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Void d() {
            e3.z zVar = u3.g0.f34456a.get();
            if (zVar.b0()) {
                zVar.A().u();
                return null;
            }
            x4.d.d();
            return null;
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void h(Void r22) {
            b.this.l().startActivity(d0.n(b.this.l(), this.f6588b));
        }
    }

    /* renamed from: com.genexus.android.core.activities.b$b, reason: collision with other inner class name */
    private class C0113b {

        /* renamed from: a, reason: collision with root package name */
        private final d4.m f6590a;

        /* renamed from: b, reason: collision with root package name */
        private final d4.k f6591b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f6592c;

        /* renamed from: d, reason: collision with root package name */
        private final d4.n f6593d;

        public C0113b(b bVar, d4.k kVar, d4.n nVar) {
            this(null, kVar, nVar, false);
        }

        public void a() {
            b.this.f6579g = null;
            ArrayList arrayList = new ArrayList();
            d4.k kVar = this.f6591b;
            if (kVar == null || !(kVar instanceof d4.b)) {
                d4.m mVar = this.f6590a;
                if (mVar == null || !(mVar instanceof d4.h)) {
                    arrayList = new ArrayList(b.this.f6576d.values());
                } else {
                    arrayList.add((d4.h) mVar);
                    if (this.f6592c) {
                        for (d4.h hVar : b.this.f6576d.values()) {
                            if (hVar.getId().a(this.f6590a.getId())) {
                                arrayList.add(hVar);
                            }
                        }
                    }
                }
            } else {
                ((d4.b) kVar).e(this.f6593d);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((d4.h) it.next()).C(this.f6593d);
            }
            Iterator it2 = b.this.p().z(false).iterator();
            while (it2.hasNext()) {
                b.this.a(((s4.j) it2.next()).p(), a.EnumC0187a.REFRESH);
            }
        }

        private C0113b(d4.m mVar, d4.k kVar, d4.n nVar, boolean z10) {
            this.f6590a = mVar;
            this.f6591b = kVar;
            this.f6592c = z10;
            this.f6593d = nVar;
        }

        public C0113b(b bVar, d4.m mVar, d4.n nVar, boolean z10) {
            this(mVar, null, nVar, z10);
        }

        public C0113b(b bVar, d4.n nVar) {
            this(null, null, nVar, true);
        }
    }

    public b(Activity activity) {
        super(activity);
        this.f6575c = activity;
        this.f6574b = new m();
        this.f6576d = new LinkedHashMap();
        com.genexus.android.core.activities.a aVar = new com.genexus.android.core.activities.a(activity);
        this.f6587o = aVar;
        this.f6586n = new l(this, aVar);
        this.f6580h = new d4.a(this);
    }

    private void F(C0113b c0113b) {
        if (this.f6578f) {
            c0113b.a();
        } else {
            this.f6579g = c0113b;
        }
    }

    private void O(Intent intent) {
        d4.k o10 = o(intent.getIntExtra("DataSourceId", 0));
        s3.a aVar = (s3.a) f1.d(intent, "GxUri", s3.a.class);
        if (o10 == null || aVar == null) {
            return;
        }
        o10.l().h(aVar);
        o10.l().f(intent.getStringExtra("FiltersFK"));
        G(o10, new d4.n(n.a.FILTER, false));
    }

    private void X(String str) {
        n5.p.f(new a(str));
    }

    private void j() {
        this.f6580h.e();
        Iterator it = this.f6576d.values().iterator();
        while (it.hasNext()) {
            ((d4.h) it.next()).A();
        }
        this.f6578f = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static b k(Activity activity) {
        if (activity instanceof z) {
            return ((z) activity).n();
        }
        return null;
    }

    private e3.a r(s4.j jVar) {
        e3.h0 definition = jVar.getDefinition();
        if (definition == null) {
            return null;
        }
        return definition.f("Back");
    }

    private boolean t(Iterable iterable) {
        if (v(iterable)) {
            return true;
        }
        return w(iterable);
    }

    private boolean v(Iterable iterable) {
        Iterator it = iterable.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            d4.m mVar = (d4.m) this.f6576d.get((s4.j) it.next());
            if (mVar != null) {
                boolean z11 = false;
                for (d4.k kVar : mVar.j()) {
                    s3.a e10 = kVar.l().e();
                    if (e10 != null && (e10.o() || e10.p())) {
                        kVar.l().h(e10);
                        z11 = true;
                    }
                }
                if (z11) {
                    H(mVar, new d4.n(n.a.RESET_SEARCH_OR_FILTER, false), false);
                }
                z10 |= z11;
            }
        }
        return z10;
    }

    private boolean w(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            s4.j jVar = (s4.j) it.next();
            e3.a r10 = r(jVar);
            if (r10 != null) {
                jVar.a(r10, null);
                return true;
            }
        }
        return false;
    }

    public void A(int i10, int i11, Intent intent) {
        String stringExtra;
        d3.j jVar = this.f6581i;
        if (jVar != null && jVar.k(i10, i11, intent)) {
            this.f6581i = null;
            return;
        }
        if (i11 == -1 || i10 == 31) {
            if (i10 == 150) {
                String str = y.f6654q;
                Iterator it = this.f6576d.keySet().iterator();
                while (it.hasNext()) {
                    List d10 = ((s4.j) it.next()).p().d(str);
                    if (d10.size() >= 1) {
                        ((com.genexus.android.core.controls.c1) d10.get(0)).setValueFromIntent(intent);
                    }
                }
            }
            if (i10 == 50 && intent != null) {
                O(intent);
                return;
            } else if (ActivityHelper.r(i10)) {
                if (x2.d.s(this.f6575c, i10, i11, intent) == x2.i.SUCCESS_CONTINUE_NO_REFRESH) {
                    return;
                }
            } else if (i10 == 60 && (stringExtra = intent.getStringExtra("ServerURL")) != null) {
                X(stringExtra);
            }
        } else if (ActivityHelper.r(i10)) {
            if (i11 == 1235234) {
                u3.g0.f34465j.b("return to . Continue pending current");
                x2.d.u(this.f6575c, i10, i11, intent);
            } else if (i11 == 1235235) {
                u3.g0.f34465j.b("return to others");
                x2.d.j(i10, i11, intent, this.f6575c);
            } else {
                x2.f0 H = x2.d.H();
                if (H == null || H.P() || H.V()) {
                    x2.d.h(i10, i11, intent, this.f6575c);
                } else {
                    H.f0(2, "");
                    x2.d.t(this.f6575c, i10, i11, intent, false);
                }
            }
        } else if (i10 == 40) {
            if (i11 == 1235234 || i11 == 1235235 || i11 == 1235236) {
                return;
            }
            boolean hasExtra = this.f6575c.getIntent().hasExtra("IsStartupActivity");
            if (u3.g0.f34456a.n() && hasExtra) {
                throw null;
            }
            this.f6575c.finish();
            return;
        }
        if (i10 == 150 || i10 == 30) {
            return;
        }
        I(d4.n.f26143c);
    }

    public boolean B(Menu menu) {
        this.f6586n.i(menu);
        return true;
    }

    public void C() {
        z(a.EnumC0187a.ACTIVITY_DESTROYED);
        j();
        this.f6587o.d();
        this.f6580h.d();
        Iterator it = this.f6576d.values().iterator();
        while (it.hasNext()) {
            ((d4.h) it.next()).z();
        }
        this.f6576d.clear();
    }

    public boolean D(MenuItem menuItem) {
        return this.f6586n.j(menuItem);
    }

    public void E() {
        z(a.EnumC0187a.ACTIVITY_PAUSED);
        j();
    }

    public void G(d4.k kVar, d4.n nVar) {
        F(new C0113b(this, kVar, nVar));
    }

    public void H(d4.m mVar, d4.n nVar, boolean z10) {
        F(new C0113b(this, mVar, nVar, z10));
    }

    public void I(d4.n nVar) {
        F(new C0113b(this, nVar));
    }

    public void J(int i10, String[] strArr, int[] iArr) {
        d3.k kVar = this.f6583k;
        if (kVar != null) {
            kVar.j(i10, strArr, iArr);
        }
        d3.k kVar2 = this.f6582j;
        if (kVar2 != null && kVar2.j(i10, strArr, iArr)) {
            this.f6582j = null;
        } else if (ActivityHelper.r(i10)) {
            x2.d.v(this.f6575c, i10, strArr, iArr, this.f6584l);
            this.f6584l = null;
        }
    }

    public void K() {
        z(a.EnumC0187a.ACTIVITY_RESUMED);
        Pair a10 = i0.a(this);
        if (a10 != null) {
            d4.k kVar = (d4.k) a10.first;
            kVar.l().h(kVar.l().e().v((String) a10.second));
            G(kVar, new d4.n(n.a.SEARCH, false));
        }
        this.f6578f = true;
        Iterator it = new ArrayList(this.f6576d.values()).iterator();
        while (it.hasNext()) {
            ((d4.h) it.next()).D();
        }
        C0113b c0113b = this.f6579g;
        if (c0113b != null) {
            c0113b.a();
        }
        this.f6580h.f();
    }

    public boolean L() {
        this.f6586n.k();
        return true;
    }

    public void M() {
        z(a.EnumC0187a.ACTIVITY_STARTED);
    }

    public void N() {
        z(a.EnumC0187a.ACTIVITY_STOPPED);
    }

    public void P(s4.j jVar) {
        d4.h hVar = (d4.h) this.f6576d.get(jVar);
        if (hVar != null) {
            hVar.A();
            this.f6580h.h(hVar.j());
            a(jVar.p(), a.EnumC0187a.ACTIVITY_PAUSED);
            a(jVar.p(), a.EnumC0187a.ACTIVITY_DESTROYED);
            hVar.z();
            this.f6576d.remove(jVar);
            this.f6587o.e(jVar);
        }
    }

    public void Q(s4.p pVar) {
        if (pVar != null) {
            this.f6577e = (c) pVar.c("ActivityController::DataViewControllers");
        }
    }

    public void R(s4.p pVar) {
        c cVar = new c();
        cVar.b(this.f6576d);
        pVar.g("ActivityController::DataViewControllers", cVar);
    }

    public void S(x2.b bVar) {
        this.f6584l = bVar;
    }

    public void T(d3.j jVar) {
        this.f6581i = jVar;
    }

    public void U(b5.a aVar) {
        this.f6585m = aVar;
    }

    public void V(d3.k kVar) {
        this.f6583k = kVar;
    }

    public void W(d3.k kVar) {
        this.f6582j = kVar;
    }

    public void Y(d4.k kVar) {
        this.f6580h.c(kVar);
    }

    public Activity l() {
        return this.f6575c;
    }

    public com.genexus.android.core.controls.b1 m(s4.j jVar, String str) {
        return this.f6587o.c(jVar, str);
    }

    public d4.m n(h1 h1Var, s4.j jVar, z2.a aVar, z2.b bVar) {
        d4.h hVar = (d4.h) this.f6576d.get(jVar);
        if (hVar == null) {
            c cVar = this.f6577e;
            if (cVar != null) {
                hVar = cVar.a(aVar, bVar, this, jVar);
            }
            if (hVar == null) {
                hVar = new d4.h(this, aVar, this.f6574b.a(h1Var, bVar), jVar);
            }
            this.f6576d.put(jVar, hVar);
            this.f6587o.a(jVar);
        }
        return hVar;
    }

    d4.k o(int i10) {
        Iterator it = this.f6576d.values().iterator();
        while (it.hasNext()) {
            d4.k m10 = ((d4.m) it.next()).m(i10);
            if (m10 != null) {
                return m10;
            }
        }
        return null;
    }

    public z p() {
        return (z) this.f6575c;
    }

    public m q() {
        return this.f6574b;
    }

    public boolean s() {
        return t(p().z(true));
    }

    public boolean u(s4.j jVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(jVar);
        return t(arrayList);
    }

    public boolean x(Intent intent) {
        return this.f6574b.f(this.f6575c, intent.getExtras());
    }

    public boolean y() {
        return this.f6578f;
    }

    public void z(a.EnumC0187a enumC0187a) {
        Iterator it = p().z(false).iterator();
        while (it.hasNext()) {
            a(((s4.j) it.next()).p(), enumC0187a);
        }
    }
}
