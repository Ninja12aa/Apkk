package k3;

import com.genexus.android.websockets.WebSocketClient;
import e3.q0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import y3.i1;

/* loaded from: classes.dex */
public class v implements e3.e0, r, Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f30077a;

    /* renamed from: b, reason: collision with root package name */
    private String f30078b;

    /* renamed from: c, reason: collision with root package name */
    private String f30079c;

    /* renamed from: d, reason: collision with root package name */
    private String f30080d;

    /* renamed from: e, reason: collision with root package name */
    private f3.h f30081e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f30082f;

    /* renamed from: g, reason: collision with root package name */
    private final e3.c0 f30083g;

    /* renamed from: i, reason: collision with root package name */
    private a f30085i;

    /* renamed from: j, reason: collision with root package name */
    private ArrayList f30086j;

    /* renamed from: k, reason: collision with root package name */
    private o3.a f30087k;

    /* renamed from: l, reason: collision with root package name */
    private String f30088l;

    /* renamed from: m, reason: collision with root package name */
    private String f30089m;

    /* renamed from: n, reason: collision with root package name */
    private t3.b f30090n;

    /* renamed from: o, reason: collision with root package name */
    private z f30091o;

    /* renamed from: p, reason: collision with root package name */
    private y f30092p;

    /* renamed from: h, reason: collision with root package name */
    private final ArrayList f30084h = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    private ArrayList f30093q = null;

    public v(e3.c0 c0Var) {
        this.f30083g = c0Var;
    }

    private static void y(t3.b bVar, v vVar, ArrayList arrayList) {
        arrayList.clear();
        t3.b c10 = bVar.c("actionGroups");
        if (c10 != null) {
            Iterator it = c10.e("actionGroup").iterator();
            while (it.hasNext()) {
                arrayList.add(new d(vVar, (t3.b) it.next()));
            }
        }
    }

    public static void z(t3.b bVar, v vVar, w wVar) {
        for (String str : bVar.m()) {
            if (str.startsWith("@")) {
                if (wVar != null) {
                    wVar.b(str, bVar.getString(str));
                }
            } else if (x.a(vVar, wVar, str) != null) {
                t3.a e10 = bVar.e(str);
                for (int i10 = 0; i10 < e10.length(); i10++) {
                    t3.b M = e10.M(i10);
                    if (M != null) {
                        w a10 = x.a(vVar, wVar, str);
                        if (a10 == null) {
                            throw new IllegalStateException("layoutItem cannot be null if dummyLayoutItem wasn't!");
                        }
                        a10.K1(str);
                        a10.D1(M);
                        z(M, vVar, a10);
                        if (wVar != null) {
                            wVar.V0().add(a10);
                        } else {
                            vVar.f30084h.add(a10);
                        }
                    }
                }
            } else if (wVar != null) {
                wVar.b(str, bVar.getString(str));
            }
        }
    }

    public void A(f3.h hVar, boolean z10) {
        this.f30081e = hVar;
        this.f30082f = z10;
    }

    public void B(t3.b bVar) {
        this.f30090n = bVar;
    }

    @Override // k3.r
    public void L(s sVar) {
        if (this.f30084h.size() > 0) {
            ((w) this.f30084h.get(0)).L(sVar);
        }
    }

    public void a() {
        t3.b bVar = this.f30090n;
        if (bVar != null) {
            this.f30077a = bVar.i("@Type", "");
            this.f30078b = this.f30090n.i("@Platform", "");
            this.f30079c = this.f30090n.l("@Orientation");
            this.f30088l = this.f30090n.i("@class", "");
            this.f30080d = this.f30090n.i("@id", "");
            this.f30089m = l3.i.g(this.f30090n.l("@emptyDataSetBackground"));
            this.f30085i = new a(this, this.f30090n.c("actionBar"));
            ArrayList arrayList = new ArrayList();
            this.f30086j = arrayList;
            y(this.f30090n, this, arrayList);
            z(this.f30090n, this, null);
            if (u3.g0.f34456a.get().S() && o().M() && !(o() instanceof q0) && r() != null && !com.genexus.android.layout.b0.e(this)) {
                int k10 = u3.g0.f34458c.k(r().X1());
                w d10 = i1.d(this, r(), "\"table\": { \"@controlName\": \"GoogleAdsControl\", \"@width\": \"100%\",\"@height\": \"100%\",   \"@visible\": \"True\", \"@FixedHeightSum\": \"0\", \"@FixedWidthSum\": \"0\" }", String.valueOf(56) + "dpi", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, String.valueOf(k10), WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, "100", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, String.valueOf(56), "100", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
                if (d10 != null) {
                    r().V0().add(d10);
                    r().N1(u3.g0.f34458c.f(56));
                }
            }
            this.f30090n = null;
        }
        if (this.f30092p == null) {
            this.f30092p = new y(this);
        }
        if (this.f30091o == null) {
            this.f30091o = new z(this);
        }
    }

    @Override // e3.e0
    public boolean b() {
        if (r() != null) {
            return r().W1();
        }
        return false;
    }

    public a c() {
        return this.f30085i;
    }

    @Override // e3.e0
    public p3.j d() {
        return this.f30085i.g();
    }

    @Override // e3.e0
    public boolean e() {
        return this.f30085i.h();
    }

    public List f() {
        return this.f30086j;
    }

    public f3.h g() {
        f3.h hVar = this.f30081e;
        return hVar != null ? hVar : n();
    }

    @Override // e3.e0
    public p3.j h() {
        if (r() != null) {
            return u3.g0.f34475t.i(r().Y1());
        }
        return null;
    }

    List i() {
        if (this.f30093q == null) {
            this.f30093q = new ArrayList();
            ArrayList arrayList = new ArrayList();
            for (p pVar : c().b()) {
                if (pVar.G() != null && !arrayList.contains(pVar.G())) {
                    this.f30093q.add(pVar);
                    arrayList.add(pVar.G());
                }
            }
            if (r() != null) {
                for (p pVar2 : r().N0(t.class)) {
                    if (pVar2.G() != null && !arrayList.contains(pVar2.G())) {
                        this.f30093q.add(pVar2);
                    }
                }
            }
        }
        return this.f30093q;
    }

    public w j(String str) {
        return this.f30092p.c(str);
    }

    public w k(String str) {
        return this.f30092p.d(str);
    }

    public void l(w wVar, List list) {
        List V0 = wVar != null ? wVar.V0() : this.f30084h;
        for (int i10 = 0; i10 < V0.size(); i10++) {
            w wVar2 = (w) V0.get(i10);
            if (wVar2.getType().equalsIgnoreCase("Data")) {
                list.add(wVar2);
            } else {
                l(wVar2, list);
            }
        }
    }

    public e3.b0 m() {
        return o().z();
    }

    public f3.h n() {
        t3.b bVar;
        if (this.f30079c == null && (bVar = this.f30090n) != null) {
            this.f30079c = bVar.l("@Orientation");
        }
        String str = this.f30079c;
        if (str != null) {
            if (str.equalsIgnoreCase("Portrait")) {
                return f3.h.PORTRAIT;
            }
            if (this.f30079c.equalsIgnoreCase("Landscape")) {
                return f3.h.LANDSCAPE;
            }
        }
        return f3.h.UNDEFINED;
    }

    public e3.c0 o() {
        return this.f30083g;
    }

    public o3.a p() {
        if (this.f30087k == null) {
            t3.b bVar = this.f30090n;
            if (bVar != null) {
                this.f30078b = bVar.i("@Platform", "");
            }
            this.f30087k = u3.g0.f34456a.getDefinition().t().c(this.f30078b);
        }
        return this.f30087k;
    }

    z q() {
        return this.f30091o;
    }

    public g0 r() {
        if (this.f30084h.size() != 0) {
            return (g0) this.f30084h.get(0);
        }
        return null;
    }

    public p3.j s() {
        return u3.g0.f34475t.i(this.f30088l);
    }

    public String t() {
        t3.b bVar = this.f30090n;
        return bVar == null ? this.f30077a : bVar.i("@Type", "");
    }

    public String toString() {
        return String.format("[%s] %s (Orientation: %s)", t(), p(), n());
    }

    public boolean x() {
        return this.f30082f;
    }
}
