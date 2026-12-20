package be;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
class v3 implements v1 {

    /* renamed from: a, reason: collision with root package name */
    private v0 f5637a;

    /* renamed from: b, reason: collision with root package name */
    private m1 f5638b;

    /* renamed from: c, reason: collision with root package name */
    private m1 f5639c;

    /* renamed from: d, reason: collision with root package name */
    private y1 f5640d;

    /* renamed from: e, reason: collision with root package name */
    private a f5641e;

    /* renamed from: f, reason: collision with root package name */
    private n2 f5642f;

    /* renamed from: g, reason: collision with root package name */
    private d0 f5643g;

    /* renamed from: h, reason: collision with root package name */
    private String f5644h;

    /* renamed from: i, reason: collision with root package name */
    private String f5645i;

    /* renamed from: j, reason: collision with root package name */
    private i1 f5646j;

    /* renamed from: k, reason: collision with root package name */
    private i1 f5647k;

    /* renamed from: l, reason: collision with root package name */
    private int f5648l;

    private static class a extends ArrayList {
    }

    public v3(n2 n2Var, d0 d0Var) {
        this(n2Var, d0Var, null, null, 1);
    }

    private v1 l(String str, String str2, int i10) {
        v3 v3Var = new v3(this.f5642f, this.f5643g, str, str2, i10);
        if (str != null) {
            this.f5640d.l(str, v3Var);
            this.f5641e.add(str);
        }
        return v3Var;
    }

    private void s(Class cls) {
        for (K k10 : this.f5638b.keySet()) {
            if (((i1) this.f5638b.get(k10)) == null) {
                throw new c("Ordered attribute '%s' does not exist in %s", k10, cls);
            }
            v0 v0Var = this.f5637a;
            if (v0Var != null) {
                v0Var.b(k10);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void t(Class cls) {
        for (K k10 : this.f5639c.keySet()) {
            x1 x1Var = (x1) this.f5640d.get(k10);
            i1 i1Var = (i1) this.f5639c.get(k10);
            if (x1Var == null && i1Var == null) {
                throw new i0("Ordered element '%s' does not exist in %s", k10, cls);
            }
            if (x1Var != null && i1Var != null && !x1Var.isEmpty()) {
                throw new i0("Element '%s' is also a path name in %s", k10, cls);
            }
            v0 v0Var = this.f5637a;
            if (v0Var != null) {
                v0Var.k(k10);
            }
        }
    }

    private void u(i1 i1Var) {
        v0 c10 = i1Var.c();
        v0 v0Var = this.f5637a;
        if (v0Var == null) {
            this.f5637a = c10;
            return;
        }
        String path = v0Var.getPath();
        String path2 = c10.getPath();
        if (!path.equals(path2)) {
            throw new i2("Path '%s' does not match '%s' in %s", path, path2, this.f5643g);
        }
    }

    private void v(Class cls) {
        Iterator it = this.f5639c.iterator();
        while (it.hasNext()) {
            i1 i1Var = (i1) it.next();
            if (i1Var != null) {
                u(i1Var);
            }
        }
        Iterator it2 = this.f5638b.iterator();
        while (it2.hasNext()) {
            i1 i1Var2 = (i1) it2.next();
            if (i1Var2 != null) {
                u(i1Var2);
            }
        }
        i1 i1Var3 = this.f5646j;
        if (i1Var3 != null) {
            u(i1Var3);
        }
    }

    private void w(Class cls) {
        Iterator it = this.f5640d.iterator();
        while (it.hasNext()) {
            Iterator<E> it2 = ((x1) it.next()).iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                v1 v1Var = (v1) it2.next();
                if (v1Var != null) {
                    String name = v1Var.getName();
                    int h10 = v1Var.h();
                    int i11 = i10 + 1;
                    if (h10 != i10) {
                        throw new i0("Path section '%s[%s]' is out of sequence in %s", name, Integer.valueOf(h10), cls);
                    }
                    v1Var.I0(cls);
                    i10 = i11;
                }
            }
        }
    }

    private void x(Class cls) {
        if (this.f5646j != null) {
            if (!this.f5639c.isEmpty()) {
                throw new r3("Text annotation %s used with elements in %s", this.f5646j, cls);
            }
            if (N()) {
                throw new r3("Text annotation %s can not be used with paths in %s", this.f5646j, cls);
            }
        }
    }

    @Override // be.v1
    public boolean C0(String str) {
        return this.f5640d.containsKey(str);
    }

    @Override // be.v1
    public boolean E0(String str) {
        return this.f5639c.containsKey(str);
    }

    @Override // be.v1
    public void F(String str) {
        this.f5638b.put(str, null);
    }

    @Override // be.v1
    public void I0(Class cls) {
        v(cls);
        s(cls);
        t(cls);
        w(cls);
        x(cls);
    }

    @Override // be.v1
    public void K0(i1 i1Var) {
        if (i1Var.i()) {
            m(i1Var);
        } else if (i1Var.j()) {
            q(i1Var);
        } else {
            o(i1Var);
        }
    }

    @Override // be.v1
    public y1 L0() {
        return this.f5640d.L0();
    }

    @Override // be.v1
    public boolean N() {
        Iterator it = this.f5640d.iterator();
        while (it.hasNext()) {
            Iterator<E> it2 = ((x1) it.next()).iterator();
            while (it2.hasNext()) {
                v1 v1Var = (v1) it2.next();
                if (v1Var != null && !v1Var.isEmpty()) {
                    return true;
                }
            }
        }
        return !this.f5640d.isEmpty();
    }

    @Override // be.v1
    public boolean O(String str) {
        return this.f5638b.containsKey(str);
    }

    @Override // be.v1
    public v1 P(v0 v0Var) {
        v1 z02 = z0(v0Var.getFirst(), v0Var.h());
        if (v0Var.y0()) {
            v0 O0 = v0Var.O0(1, 0);
            if (z02 != null) {
                return z02.P(O0);
            }
        }
        return z02;
    }

    @Override // be.v1
    public v0 c() {
        return this.f5637a;
    }

    @Override // be.v1
    public m1 e() {
        return this.f5638b.m();
    }

    @Override // be.v1
    public i1 f() {
        i1 i1Var = this.f5647k;
        return i1Var != null ? i1Var : this.f5646j;
    }

    @Override // be.v1
    public String getName() {
        return this.f5644h;
    }

    @Override // be.v1
    public int h() {
        return this.f5648l;
    }

    @Override // be.v1
    public boolean isEmpty() {
        if (this.f5646j == null && this.f5639c.isEmpty() && this.f5638b.isEmpty()) {
            return !N();
        }
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = this.f5641e.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return arrayList.iterator();
    }

    public void m(i1 i1Var) {
        String name = i1Var.getName();
        if (this.f5638b.get(name) != 0) {
            throw new c("Duplicate annotation of name '%s' on %s", name, i1Var);
        }
        this.f5638b.put(name, i1Var);
    }

    @Override // be.v1
    public m1 n() {
        return this.f5639c.m();
    }

    public void o(i1 i1Var) {
        String name = i1Var.getName();
        if (this.f5639c.get(name) != 0) {
            throw new i0("Duplicate annotation of name '%s' on %s", name, i1Var);
        }
        if (!this.f5641e.contains(name)) {
            this.f5641e.add(name);
        }
        if (i1Var.r()) {
            this.f5647k = i1Var;
        }
        this.f5639c.put(name, i1Var);
    }

    @Override // be.v1
    public v1 p(String str, String str2, int i10) {
        v1 z02 = this.f5640d.z0(str, i10);
        return z02 == null ? l(str, str2, i10) : z02;
    }

    public void q(i1 i1Var) {
        if (this.f5646j != null) {
            throw new r3("Duplicate text annotation on %s", i1Var);
        }
        this.f5646j = i1Var;
    }

    public String toString() {
        return String.format("model '%s[%s]'", this.f5644h, Integer.valueOf(this.f5648l));
    }

    @Override // be.v1
    public v1 z0(String str, int i10) {
        return this.f5640d.z0(str, i10);
    }

    public v3(n2 n2Var, d0 d0Var, String str, String str2, int i10) {
        this.f5638b = new m1(n2Var);
        this.f5639c = new m1(n2Var);
        this.f5640d = new y1(d0Var);
        this.f5641e = new a();
        this.f5643g = d0Var;
        this.f5642f = n2Var;
        this.f5645i = str2;
        this.f5648l = i10;
        this.f5644h = str;
    }
}
