package r3;

import e3.j0;
import e3.t0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import r3.b;
import u3.g0;

/* loaded from: classes.dex */
class i extends k {

    /* renamed from: h, reason: collision with root package name */
    private final t0 f33395h;

    /* renamed from: i, reason: collision with root package name */
    private final j0 f33396i;

    /* renamed from: k, reason: collision with root package name */
    private b.a f33398k;

    /* renamed from: l, reason: collision with root package name */
    private String f33399l;

    /* renamed from: g, reason: collision with root package name */
    private String f33394g = "";

    /* renamed from: j, reason: collision with root package name */
    private final Map f33397j = new TreeMap(String.CASE_INSENSITIVE_ORDER);

    /* renamed from: m, reason: collision with root package name */
    private boolean f33400m = false;

    /* renamed from: n, reason: collision with root package name */
    private final LinkedHashMap f33401n = new LinkedHashMap();

    /* renamed from: o, reason: collision with root package name */
    private final x3.l f33402o = new x3.l();

    /* renamed from: p, reason: collision with root package name */
    private final x3.l f33403p = new x3.l();

    i(t0 t0Var, j0 j0Var) {
        if (j0Var == null && t0Var != null) {
            j0Var = t0Var.f27214c;
        }
        this.f33395h = t0Var;
        this.f33396i = j0Var;
    }

    private void T0(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            e3.h hVar = (e3.h) it.next();
            if (N0(hVar.getName()) == null) {
                P0(hVar.getName(), hVar.R0());
            }
        }
    }

    public void K(String str, f fVar) {
        this.f33401n.put(str, fVar);
    }

    public e3.h N(String str) {
        String c10 = e3.i.c(str);
        e3.h k12 = this.f33396i.k1(c10);
        if (k12 != null) {
            return k12;
        }
        e3.h hVar = (e3.h) this.f33397j.get(c10);
        if (hVar != null) {
            return hVar;
        }
        j0 p12 = this.f33396i.p1(c10);
        if (p12 == null || !p12.q1()) {
            return null;
        }
        return p12;
    }

    Object N0(String str) {
        return super.a(str);
    }

    public void O(boolean z10) {
        if (g0.f34473r.i(this.f33399l)) {
            b(this.f33399l, Boolean.valueOf(z10));
        } else {
            this.f33400m = z10;
        }
    }

    Object O0(String str) {
        Object obj = this.f33401n.get(str);
        return obj != null ? obj : N0(str);
    }

    boolean P0(String str, Object obj) {
        return super.b(str, obj);
    }

    Set Q0() {
        return this.f33401n.entrySet();
    }

    boolean R0(String str) {
        return this.f33401n.containsKey(str);
    }

    public boolean S() {
        return g0.f34473r.i(this.f33399l) ? R(this.f33399l) : this.f33400m;
    }

    boolean S0(String str) {
        if (this.f33396i != null) {
            for (int i10 = 0; i10 < this.f33396i.f27143t.size(); i10++) {
                if (str.equalsIgnoreCase(((j0) this.f33396i.f27143t.get(i10)).getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public Object T(String str) {
        return this.f33402o.get(str);
    }

    public void V0(String str, Object obj, Object obj2) {
        b.a aVar = this.f33398k;
        if (aVar != null) {
            aVar.a(str, obj, obj2);
        }
    }

    public void Z(List list) {
        List o12 = this.f33395h.f27214c.o1();
        for (int i10 = 0; i10 < o12.size(); i10++) {
            e3.h hVar = (e3.h) o12.get(i10);
            if (list.size() > i10) {
                b(hVar.getName(), list.get(i10));
            }
        }
    }

    public t0 getDefinition() {
        return this.f33395h;
    }

    public List getKey() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f33395h.f27214c.o1().iterator();
        while (it.hasNext()) {
            arrayList.add((String) a(((e3.h) it.next()).getName()));
        }
        return arrayList;
    }

    public j0 getLevel() {
        return this.f33396i;
    }

    public Object i0(String str) {
        return this.f33403p.get(str);
    }

    public void initialize() {
        T0(this.f33396i.f27142s);
    }

    public boolean isEmpty() {
        return z0().size() == 0;
    }

    public void j0(String str, Object obj) {
        this.f33402o.put(str, obj);
    }

    public void m(List list) {
        this.f33397j.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e3.h hVar = (e3.h) it.next();
            this.f33397j.put(hVar.getName(), hVar);
        }
        T0(list);
    }

    public void p(String str, Object obj) {
        this.f33403p.put(str, obj);
    }

    public String q0() {
        String str = this.f33394g;
        if (str == null || str.length() == 0) {
            ArrayList arrayList = new ArrayList();
            j0 j0Var = this.f33396i;
            if (j0Var != null) {
                Iterator it = j0Var.o1().iterator();
                while (it.hasNext()) {
                    arrayList.add((String) a(((e3.h) it.next()).getName()));
                }
                this.f33394g = g0.f34473r.B(arrayList, ",");
            }
        }
        return this.f33394g;
    }

    public void r0(b.a aVar) {
        this.f33398k = aVar;
    }

    public void s0() {
        this.f33403p.clear();
        for (Object obj : b0()) {
            if (obj instanceof b) {
                ((b) obj).s0();
            } else if (obj instanceof Collection) {
                for (Object obj2 : (Collection) obj) {
                    if (obj2 instanceof b) {
                        ((b) obj2).s0();
                    }
                }
            }
        }
    }

    public f t0(String str) {
        return (f) this.f33401n.get(str);
    }

    public void x(String str) {
        this.f33399l = str;
    }
}
