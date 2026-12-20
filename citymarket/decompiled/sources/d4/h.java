package d4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.genexus.android.core.activities.GenexusActivity;
import e3.b0;
import e3.c0;
import e3.k0;
import e3.q0;
import e3.t0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import u3.g0;
import x2.f0;
import x2.h1;
import x3.v;

/* loaded from: classes.dex */
public class h implements m {

    /* renamed from: l, reason: collision with root package name */
    private static int f26124l = 1;

    /* renamed from: b, reason: collision with root package name */
    private final z2.a f26126b;

    /* renamed from: c, reason: collision with root package name */
    private final i f26127c;

    /* renamed from: e, reason: collision with root package name */
    private com.genexus.android.core.activities.b f26129e;

    /* renamed from: f, reason: collision with root package name */
    private s4.j f26130f;

    /* renamed from: g, reason: collision with root package name */
    private HashMap f26131g;

    /* renamed from: h, reason: collision with root package name */
    private ArrayList f26132h;

    /* renamed from: j, reason: collision with root package name */
    private r3.b f26134j;

    /* renamed from: k, reason: collision with root package name */
    private HashMap f26135k;

    /* renamed from: a, reason: collision with root package name */
    private List f26125a = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    private a f26133i = a.NOT_STARTED;

    /* renamed from: d, reason: collision with root package name */
    private final int f26128d = e();

    enum a {
        NOT_STARTED,
        STARTING,
        STARTED
    }

    public h(com.genexus.android.core.activities.b bVar, z2.a aVar, i iVar, s4.j jVar) {
        this.f26129e = bVar;
        this.f26126b = aVar;
        this.f26127c = iVar;
        this.f26130f = jVar;
        s();
        r();
    }

    private void F() {
        Iterator it = this.f26132h.iterator();
        while (it.hasNext()) {
            ((l) it.next()).onResume();
        }
    }

    private boolean G() {
        e3.a s10 = this.f26127c.e().s();
        if (s10 != null) {
            this.f26133i = a.STARTING;
            q(x2.e.a(this.f26130f.p(), s10, new x2.g(this.f26134j), s10.W0()), s10);
            return true;
        }
        if (this.f26125a.size() <= 0) {
            return false;
        }
        this.f26133i = a.STARTING;
        return true;
    }

    private boolean I(String str, boolean z10) {
        if (e3.i.b(this.f26127c.e().E(), str) != null) {
            return true;
        }
        return (!z10 || this.f26127c.e().z() == null || e3.i.a(this.f26127c.e().z(), str, false) == null) ? false : true;
    }

    private void J() {
        if (this.f26134j != null) {
            Iterator it = this.f26132h.iterator();
            while (it.hasNext()) {
                K((l) it.next());
            }
        }
    }

    public static synchronized int e() {
        int i10;
        synchronized (h.class) {
            i10 = f26124l;
            f26124l = i10 + 1;
        }
        return i10;
    }

    private l g(j jVar) {
        b0 dataSource = jVar.getDataSource();
        if (dataSource != null) {
            l h10 = h(dataSource);
            if (h10 != null) {
                h10.l().g(jVar.getDataSourceRowsPerPage());
                h10.b(jVar);
                return h10;
            }
            g0.f34465j.d("No data controller found for view.");
        } else {
            Iterator it = this.f26132h.iterator();
            while (it.hasNext()) {
                l lVar = (l) it.next();
                if (lVar.getName().equalsIgnoreCase(jVar.getDataSourceId())) {
                    lVar.b(jVar);
                    return lVar;
                }
            }
        }
        return new d(this, jVar);
    }

    private l h(b0 b0Var) {
        return (l) this.f26131g.get(this.f26127c.c(b0Var));
    }

    private void r() {
        this.f26131g = new HashMap();
        this.f26132h = new ArrayList();
        t0 T0 = (f3.d.e(this.f26127c.f().f36700c) && (this.f26127c.e() instanceof q0)) ? ((q0) this.f26127c.e()).T0() : null;
        for (e eVar : this.f26127c.d()) {
            this.f26131g.put(eVar, (T0 == null || eVar.a() != eVar.a().getParent().z()) ? eVar.a().n() ? new b(this, eVar) : new d(this, eVar) : new c(this, eVar, T0));
        }
    }

    private void s() {
        t0 t0Var = t0.f27211e;
        if (this.f26127c.e().z() != null) {
            t0Var = this.f26127c.e().z().i();
        }
        r3.b f10 = r3.d.f(t0Var);
        f10.m(this.f26127c.g());
        t(f10, null, true);
        f3.d.f(f10, this.f26127c.f().f36700c);
        this.f26134j = f10;
    }

    private void t(r3.b bVar, e eVar, boolean z10) {
        if (eVar != null) {
            for (Map.Entry entry : eVar.e().h().entrySet()) {
                String str = (String) entry.getKey();
                if (I(str, z10)) {
                    bVar.b(str, entry.getValue());
                }
            }
            return;
        }
        for (int i10 = 0; i10 < this.f26127c.e().c().size(); i10++) {
            if (i10 < this.f26127c.f().f36701d.size()) {
                String name = ((k0) this.f26127c.e().c().get(i10)).getName();
                String str2 = (String) this.f26127c.f().f36701d.get(i10);
                if (I(name, z10)) {
                    bVar.b(name, str2);
                }
            }
        }
    }

    private boolean u() {
        if (this.f26129e.l() instanceof GenexusActivity) {
            return ((GenexusActivity) this.f26129e.l()).m0();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v() {
        this.f26133i = a.STARTED;
        J();
        com.genexus.android.core.activities.b bVar = this.f26129e;
        if (bVar == null || !bVar.y()) {
            return;
        }
        F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(f0.a aVar, f0 f0Var, boolean z10) {
        if (aVar != null) {
            aVar.a(f0Var, z10);
        }
        try {
            if (this.f26125a.contains(f0Var)) {
                this.f26125a.remove(f0Var);
            }
        } catch (ArrayIndexOutOfBoundsException e10) {
            g0.f34465j.d("Error ArrayIndexOutOfBoundsException removing event from Blocking Actions " + e10.toString() + " " + f0Var.toString());
        }
        if (this.f26125a.size() == 0) {
            g0.f34458c.h(new Runnable() { // from class: d4.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.this.v();
                }
            });
        }
    }

    private HashMap x(r3.b bVar, r3.b bVar2, HashMap hashMap) {
        HashSet hashSet = new HashSet(this.f26127c.e().E());
        t0 definition = bVar2.getDefinition();
        b0 z10 = this.f26127c.e().z();
        if (z10 != null) {
            for (e3.h hVar : definition.e()) {
                if (z10.p(hVar.getName())) {
                    hashSet.add(hVar);
                }
            }
        }
        if (hashMap == null) {
            for (e3.h hVar2 : definition.e()) {
                if (hVar2.n(bVar2.a(hVar2.getName()))) {
                    hashSet.add(hVar2);
                }
            }
        } else {
            for (e3.h hVar3 : definition.e()) {
                if (v.a(v.j(bVar2.a(hVar3.getName())), (String) hashMap.get(hVar3.getName()))) {
                    hashSet.add(hVar3);
                }
            }
        }
        HashMap hashMap2 = new HashMap();
        for (e3.h hVar4 : definition.e()) {
            hashMap2.put(hVar4.getName(), v.j(bVar2.a(hVar4.getName())));
        }
        bVar2.p0(bVar, hashSet);
        bVar2.s0();
        return hashMap2;
    }

    private void y(o oVar, o oVar2, ArrayList arrayList, boolean z10) {
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList.clear();
            for (int i10 = 0; i10 < oVar2.d(); i10++) {
                r3.b bVar = (r3.b) oVar2.f().get(i10);
                int i11 = -1;
                if (oVar != null) {
                    if (g0.f34473r.i(bVar.q0())) {
                        int i12 = 0;
                        while (i12 < oVar.d() && !((r3.b) oVar.f().get(i12)).q0().equals(bVar.q0())) {
                            i12++;
                        }
                        if (i12 != oVar.d()) {
                            i11 = i12;
                        }
                    } else if (z10 && i10 < oVar.d()) {
                        i11 = i10;
                    }
                }
                HashMap hashMap = null;
                r3.b bVar2 = i11 >= 0 ? (r3.b) oVar.f().get(i11) : null;
                if (i11 >= 0 && i11 < arrayList2.size()) {
                    hashMap = (HashMap) arrayList2.get(i11);
                }
                if (bVar2 != null) {
                    arrayList.add(x(bVar2, bVar, hashMap));
                }
            }
        }
    }

    public void A() {
        Iterator it = this.f26132h.iterator();
        while (it.hasNext()) {
            ((l) it.next()).onPause();
        }
    }

    public void B(l lVar, o oVar, o oVar2, ArrayList arrayList) {
        boolean z10;
        b0 definition = lVar.getDefinition();
        boolean z11 = false;
        if (definition == null || definition == this.f26127c.e().z()) {
            r3.b j10 = oVar2.j();
            if (j10 != null) {
                j10.m(this.f26127c.g());
                t(j10, lVar.l(), false);
                r3.b bVar = this.f26134j;
                if (bVar != null) {
                    this.f26135k = x(bVar, j10, this.f26135k);
                }
            }
            this.f26134j = j10;
            return;
        }
        String[] b10 = lVar.l().d().b();
        int length = b10.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                z10 = true;
                break;
            }
            if (lVar.getName().equals(b10[i10])) {
                z10 = false;
                break;
            }
            i10++;
        }
        String[] e10 = lVar.l().d().e();
        int length2 = e10.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length2) {
                break;
            }
            if (lVar.getName().equals(e10[i11])) {
                z11 = true;
                break;
            }
            i11++;
        }
        if (z10 && oVar != null) {
            y(oVar, oVar2, arrayList, z11);
        }
        r3.b bVar2 = this.f26134j;
        if (bVar2 != null) {
            oVar2.q(r3.g.g(bVar2));
        } else {
            g0.f34465j.d("DataViewController: Subordinated data arrived without previous root data?");
        }
    }

    public void C(n nVar) {
        J();
        Iterator it = this.f26132h.iterator();
        while (it.hasNext()) {
            ((l) it.next()).e(nVar);
        }
    }

    public void D() {
        if (this.f26133i == a.NOT_STARTED && !u() && !G()) {
            this.f26133i = a.STARTED;
        }
        if (this.f26133i == a.STARTED) {
            F();
        }
    }

    public void E(o oVar) {
        if (oVar != null) {
            this.f26134j = oVar.j();
            J();
            this.f26133i = a.STARTED;
        }
    }

    public void H(x2.b bVar, e3.a aVar) {
        this.f26129e.f(bVar, aVar);
    }

    void K(l lVar) {
        if (this.f26134j == null || lVar.l() == null) {
            return;
        }
        s3.a e10 = lVar.l().e();
        boolean z10 = false;
        for (k0 k0Var : e10.d().c()) {
            if (this.f26134j.N(k0Var.getName()) != null) {
                Object obj = e10.h().get(k0Var.getName());
                Object a10 = this.f26134j.a(k0Var.getName());
                if (a10 != null && !a10.equals(obj)) {
                    e10.t(k0Var.getName(), a10);
                    z10 = true;
                }
            }
        }
        if (z10) {
            lVar.l().h(e10);
        }
    }

    @Override // d4.m
    public void a(h1 h1Var, e3.a aVar, r3.b bVar) {
        this.f26129e.c(h1Var, aVar, bVar, false);
    }

    public void d(com.genexus.android.core.activities.b bVar, s4.j jVar) {
        this.f26129e = bVar;
        this.f26130f = jVar;
    }

    public void f() {
        this.f26129e = null;
        this.f26130f = null;
        Iterator it = this.f26132h.iterator();
        while (it.hasNext()) {
            ((l) it.next()).a();
        }
    }

    @Override // d4.m
    public c0 getDefinition() {
        return this.f26127c.e();
    }

    @Override // d4.m
    public r3.b getEntity() {
        return this.f26134j;
    }

    @Override // d4.m
    public z2.a getId() {
        return this.f26126b;
    }

    @Override // d4.m
    public com.genexus.android.core.activities.b getParent() {
        return this.f26129e;
    }

    public int i() {
        return this.f26128d;
    }

    @Override // d4.m
    public Iterable j() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f26131g.values());
        return arrayList;
    }

    @Override // d4.m
    public boolean k(r3.b bVar) {
        if (!this.f26129e.q().b()) {
            return false;
        }
        Intent intent = new Intent();
        t0 a10 = this.f26127c.f().f36699b instanceof c0 ? ((c0) this.f26127c.f().f36699b).g().a() : null;
        if (a10 != null) {
            intent.putExtra("MetaBCName", a10.getName());
            for (e3.h hVar : bVar.getLevel().f27142s) {
                intent.putExtra(hVar.getName(), bVar.k(hVar.getName()));
            }
        }
        this.f26129e.l().setResult(-1, intent);
        this.f26129e.l().finish();
        return true;
    }

    @Override // d4.m
    public i l() {
        return this.f26127c;
    }

    @Override // d4.m
    public k m(int i10) {
        for (k kVar : this.f26131g.values()) {
            if (kVar.getId() == i10) {
                return kVar;
            }
        }
        return null;
    }

    @Override // d4.m
    public void n(s4.j jVar) {
        if (this.f26129e.y() && this.f26133i == a.NOT_STARTED) {
            D();
        }
    }

    @Override // d4.m
    public z2.b o() {
        return this.f26127c.f();
    }

    @Override // d4.m
    public void p(j jVar) {
        l g10 = g(jVar);
        jVar.setController(g10);
        if (!this.f26132h.contains(g10)) {
            K(g10);
            this.f26132h.add(g10);
        }
        this.f26129e.Y(g10);
        if (this.f26133i == a.STARTED) {
            g10.onResume();
        }
    }

    @Override // d4.m
    public void q(f0 f0Var, e3.a aVar) {
        if (this.f26133i != a.STARTED) {
            this.f26125a.add(f0Var);
            final f0.a O = f0Var.O();
            f0Var.g0(new f0.a() { // from class: d4.f
                @Override // x2.f0.a
                public final void a(f0 f0Var2, boolean z10) {
                    h.this.w(O, f0Var2, z10);
                }
            });
        }
        H(f0Var, aVar);
    }

    public void z() {
        Context i10 = g0.f34456a.i();
        Intent intent = new Intent("com.artech.services.EntityService.DESTROY_SESSION");
        intent.setComponent(new ComponentName(i10, (Class<?>) g0.f34456a.h().b()));
        intent.putExtra("DataViewSession", i());
        try {
            g0.f34465j.b("startService AppEntityService ACTION_DESTROY_SESSION ");
            i10.startService(intent);
        } catch (IllegalStateException e10) {
            g0.f34465j.c("Failed startService ACTION_DESTROY_SESSION " + e10.getMessage());
        }
    }
}
