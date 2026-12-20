package com.genexus.android.core.activities;

import android.content.DialogInterface;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.c;
import java.util.ArrayList;
import java.util.Iterator;
import y3.t2;

/* loaded from: classes.dex */
class l {

    /* renamed from: a, reason: collision with root package name */
    private final com.genexus.android.core.activities.b f6615a;

    /* renamed from: b, reason: collision with root package name */
    private final e4.b f6616b;

    /* renamed from: c, reason: collision with root package name */
    private ArrayList f6617c;

    /* renamed from: d, reason: collision with root package name */
    private e f6618d;

    /* renamed from: e, reason: collision with root package name */
    private com.genexus.android.core.controls.q0 f6619e;

    /* renamed from: f, reason: collision with root package name */
    private s4.j f6620f;

    /* renamed from: g, reason: collision with root package name */
    private final f f6621g = new c();

    /* renamed from: h, reason: collision with root package name */
    private final f f6622h = new d();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l lVar = l.this;
            lVar.m(lVar.f6621g);
        }
    }

    class b implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f6624a;

        b(f fVar) {
            this.f6624a = fVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            this.f6624a.a((d4.k) l.this.f6618d.f6628a.get(i10));
        }
    }

    class c implements f {
        c() {
        }

        @Override // com.genexus.android.core.activities.l.f
        public void a(d4.k kVar) {
            i0.d(kVar);
            if (l.this.f6619e != null) {
                l.this.f6619e.setQueryHint(kVar.getDefinition().getFilter().e().d());
            }
        }

        @Override // com.genexus.android.core.activities.l.f
        public boolean b(d4.k kVar) {
            return kVar.getDefinition().getFilter().e() != null;
        }

        @Override // com.genexus.android.core.activities.l.f
        public String getName() {
            return u3.g0.f34473r.q(i2.w.f29197s0);
        }
    }

    class d implements f {
        d() {
        }

        @Override // com.genexus.android.core.activities.l.f
        public void a(d4.k kVar) {
            k.h(l.this.f6615a.q().e(), kVar);
        }

        @Override // com.genexus.android.core.activities.l.f
        public boolean b(d4.k kVar) {
            return kVar.getDefinition().getFilter().f() || kVar.getDefinition().k().size() > 1;
        }

        @Override // com.genexus.android.core.activities.l.f
        public String getName() {
            return l.this.f6618d.c();
        }
    }

    private static class e {

        /* renamed from: a, reason: collision with root package name */
        private final ArrayList f6628a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private boolean f6629b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f6630c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f6631d;

        public e(Iterable iterable) {
            d4.j c10;
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                s4.j jVar = (s4.j) it.next();
                if (jVar.n() != null) {
                    for (d4.k kVar : jVar.n().j()) {
                        e3.b0 definition = kVar.getDefinition();
                        if (kVar.getDefinition().d() && (c10 = ((d4.l) kVar).c()) != null && c10.isActive()) {
                            this.f6628a.add(kVar);
                            this.f6629b = (definition.getFilter().e() != null) | this.f6629b;
                            this.f6630c |= definition.getFilter().f();
                            this.f6631d |= definition.k().size() > 1;
                        }
                    }
                }
            }
        }

        public String c() {
            u3.a0 a0Var;
            int i10;
            if (!d()) {
                return "";
            }
            boolean z10 = this.f6630c;
            if (!z10 && this.f6631d) {
                a0Var = u3.g0.f34473r;
                i10 = i2.w.H;
            } else if (!z10 || this.f6631d) {
                a0Var = u3.g0.f34473r;
                i10 = i2.w.f29186n;
            } else {
                a0Var = u3.g0.f34473r;
                i10 = i2.w.f29184m;
            }
            return a0Var.q(i10);
        }

        public boolean d() {
            return this.f6630c || this.f6631d;
        }
    }

    private interface f {
        void a(d4.k kVar);

        boolean b(d4.k kVar);

        String getName();
    }

    l(com.genexus.android.core.activities.b bVar, com.genexus.android.core.activities.a aVar) {
        this.f6615a = bVar;
        this.f6616b = aVar.b();
    }

    private void f(Menu menu) {
        this.f6616b.h(menu, this.f6617c);
    }

    private void g(Menu menu) {
        androidx.appcompat.app.a a10;
        MenuItem findItem = menu.findItem(i2.t.V);
        if (findItem != null) {
            t2.i(this.f6615a.l(), findItem, "Search");
            n(findItem, this.f6618d.f6629b, 2);
            if (this.f6618d.f6629b) {
                com.genexus.android.core.controls.q0 m02 = com.genexus.android.core.controls.q0.m0(this.f6615a.l(), findItem);
                this.f6619e = m02;
                m02.setOnSearchClickListener(new a());
                if (this.f6615a.q().e() != null && this.f6615a.q().e().h() == f3.b.Offline) {
                    com.genexus.android.core.controls.q0 q0Var = this.f6619e;
                    q0Var.setInputType(q0Var.getInputType() & (-589825));
                }
            }
        }
        MenuItem findItem2 = menu.findItem(i2.t.U);
        if (findItem2 != null) {
            findItem2.setTitle(this.f6618d.c());
            t2.i(this.f6615a.l(), findItem2, "Filter");
            n(findItem2, this.f6618d.d(), 1);
        }
        if (this.f6620f == null || (a10 = c4.a.a(this.f6615a.l())) == null) {
            return;
        }
        a10.x(true);
    }

    private void h(Menu menu) {
        if (menu.size() == 0) {
            this.f6615a.l().getMenuInflater().inflate(i2.v.f29158b, menu);
        }
    }

    private void l() {
        this.f6617c = new ArrayList();
        for (s4.j jVar : this.f6615a.p().z(false)) {
            if (jVar.N()) {
                this.f6617c.add(jVar);
            }
        }
        this.f6618d = new e(this.f6617c);
        Iterator it = this.f6617c.iterator();
        while (it.hasNext()) {
            s4.j jVar2 = (s4.j) it.next();
            if (jVar2.getDefinition().f("GxUp") != null) {
                this.f6620f = jVar2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(f fVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f6618d.f6628a.iterator();
        while (it.hasNext()) {
            d4.k kVar = (d4.k) it.next();
            if (fVar.b(kVar)) {
                arrayList.add(kVar);
            }
        }
        if (arrayList.size() == 0) {
            return;
        }
        if (arrayList.size() == 1) {
            fVar.a((d4.k) arrayList.get(0));
            return;
        }
        c.a aVar = new c.a(this.f6615a.l());
        aVar.setTitle(fVar.getName());
        String[] strArr = new String[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            strArr[i10] = ((d4.k) arrayList.get(i10)).getName();
        }
        aVar.setItems(strArr, new b(fVar));
        aVar.show();
    }

    private void n(MenuItem menuItem, boolean z10, int i10) {
        menuItem.setVisible(z10);
        if (ActivityHelper.o(this.f6615a.l())) {
            menuItem.setShowAsAction(i10);
        }
    }

    private void o() {
        m(this.f6622h);
    }

    public void i(Menu menu) {
        l();
        h(menu);
        g(menu);
        f(menu);
    }

    public boolean j(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            s4.j jVar = this.f6620f;
            if (jVar != null) {
                this.f6620f.a(jVar.getDefinition().f("GxUp"), d5.b.a(this.f6615a.l(), itemId));
            }
            return true;
        }
        if (itemId == i2.t.V) {
            u3.g0.f34465j.b("onOptionsItemSelected() called for R.id.menusearch: This should never happen.");
            return true;
        }
        if (itemId != i2.t.U) {
            return this.f6616b.i(itemId);
        }
        o();
        return true;
    }

    void k() {
        com.genexus.android.core.controls.q0 q0Var = this.f6619e;
        if (q0Var != null) {
            q0Var.o0();
        }
    }
}
