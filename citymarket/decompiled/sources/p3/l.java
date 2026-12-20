package p3;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private final String f32598a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f32599b;

    /* renamed from: c, reason: collision with root package name */
    private final x3.l f32600c;

    /* renamed from: d, reason: collision with root package name */
    private final x3.l f32601d;

    /* renamed from: e, reason: collision with root package name */
    private final x3.l f32602e;

    /* renamed from: f, reason: collision with root package name */
    private final x3.l f32603f;

    /* renamed from: g, reason: collision with root package name */
    private final x3.l f32604g;

    /* renamed from: h, reason: collision with root package name */
    private final x3.l f32605h;

    /* renamed from: i, reason: collision with root package name */
    private l f32606i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f32607j;

    /* renamed from: k, reason: collision with root package name */
    private s f32608k;

    public l(String str, boolean z10) {
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        this.f32598a = str;
        this.f32599b = z10;
        this.f32600c = new x3.l();
        this.f32601d = new x3.l();
        this.f32602e = new x3.l();
        this.f32603f = new x3.l();
        this.f32604g = new x3.l();
        this.f32605h = new x3.l();
    }

    private final Collection b() {
        ArrayList arrayList = new ArrayList(this.f32605h.values());
        Iterator it = this.f32601d.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((l) it.next()).b());
        }
        return arrayList;
    }

    private final t d(x3.l lVar, int i10) {
        t tVar = null;
        for (V v10 : lVar.values()) {
            int N0 = v10.N0().N0();
            if (N0 > i10) {
                tVar = v10;
                i10 = N0;
            }
        }
        return tVar;
    }

    public final void a() {
        Iterator it = this.f32602e.values().iterator();
        while (it.hasNext()) {
            ((j) it.next()).N0();
        }
    }

    public final j c() {
        j e10 = e("Application");
        return e10 == null ? new j(this, null) : e10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final j e(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        String e10 = m.e(str);
        j jVar = (j) this.f32602e.get(e10);
        if (jVar == null) {
            if (m.d(e10)) {
                jVar = g.Y.c(e10, this);
            } else if (this.f32599b) {
                jVar = new j(this, null);
                jVar.setName(str);
                jVar.u2(true);
            }
            q(jVar);
        }
        return jVar;
    }

    public final l f() {
        return this.f32606i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final o g(String str) {
        aa.k.f(str, "id");
        o oVar = (o) this.f32604g.get(str);
        if (oVar == null) {
            Iterator it = h().iterator();
            while (it.hasNext() && (oVar = ((l) it.next()).g(str)) == null) {
            }
        }
        return oVar;
    }

    public final Collection h() {
        Collection<V> values = this.f32600c.values();
        aa.k.e(values, "importedStylesThemesMap.values");
        return values;
    }

    public final Collection i() {
        Collection<V> values = this.f32601d.values();
        aa.k.e(values, "importedTokensThemesMap.values");
        return values;
    }

    public final String j() {
        return this.f32598a;
    }

    public final Object k(String str) {
        Object a10;
        Object obj = null;
        int i10 = -1;
        for (t tVar : b()) {
            int N0 = tVar.N0().N0();
            if (N0 > i10 && (a10 = tVar.a(str)) != null) {
                obj = a10;
                i10 = N0;
            }
        }
        return obj;
    }

    public final String l() {
        t tVar;
        String str = this.f32598a;
        int i10 = -1;
        if (this.f32605h.values().isEmpty()) {
            Iterator it = i().iterator();
            t tVar2 = null;
            while (it.hasNext()) {
                t d10 = d(((l) it.next()).f32605h, i10);
                if (d10 != null) {
                    i10 = d10.N0().N0();
                    tVar2 = d10;
                }
            }
            tVar = tVar2;
        } else {
            tVar = d(this.f32605h, -1);
        }
        return str + (tVar != null ? tVar.O0() : "");
    }

    public final String m(String str) {
        String obj;
        Object k10 = k(str);
        return (k10 == null || (obj = k10.toString()) == null) ? "" : obj;
    }

    public final s n() {
        return this.f32608k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final v o(String str) {
        aa.k.f(str, "id");
        return (v) this.f32603f.get(str);
    }

    public final boolean p() {
        return this.f32607j;
    }

    public final void q(j jVar) {
        aa.k.f(jVar, "def");
        x3.l lVar = this.f32602e;
        String name = jVar.getName();
        aa.k.e(name, "def.name");
        lVar.put(m.e(name), jVar);
    }

    public final void r(o oVar) {
        aa.k.f(oVar, "font");
        this.f32604g.put(oVar.getName(), oVar);
    }

    public final void s(l lVar) {
        aa.k.f(lVar, "def");
        this.f32600c.put(lVar.f32598a, lVar);
    }

    public final void t(l lVar) {
        aa.k.f(lVar, "def");
        this.f32601d.put(lVar.f32598a, lVar);
    }

    public final void u(t tVar) {
        aa.k.f(tVar, "def");
        this.f32605h.put(tVar.O0(), tVar);
    }

    public final void v(v vVar) {
        aa.k.f(vVar, "transformation");
        this.f32603f.put(vVar.getName(), vVar);
    }

    public final void w() {
        this.f32607j = true;
    }

    public final void x(l lVar) {
        this.f32606i = lVar;
    }

    public final void y(s sVar) {
        this.f32608k = sVar;
    }
}
