package be;

import java.util.List;

/* loaded from: classes3.dex */
class g3 implements y {

    /* renamed from: a, reason: collision with root package name */
    private final List f5453a;

    /* renamed from: b, reason: collision with root package name */
    private final e3 f5454b;

    /* renamed from: c, reason: collision with root package name */
    private final Class f5455c;

    public g3(e3 e3Var) {
        this.f5455c = e3Var.t();
        this.f5453a = e3Var.s();
        this.f5454b = e3Var;
    }

    private double d(double d10) {
        return d10 > 0.0d ? (this.f5453a.size() / 1000.0d) + (d10 / this.f5453a.size()) : d10 / this.f5453a.size();
    }

    private double e(z zVar) {
        double d10 = 0.0d;
        for (f2 f2Var : this.f5453a) {
            if (zVar.get(f2Var.getKey()) != null) {
                d10 += 1.0d;
            } else if (f2Var.e() || f2Var.g()) {
                return -1.0d;
            }
        }
        return d(d10);
    }

    private Object f(z zVar, int i10) {
        z3 remove = zVar.remove(((f2) this.f5453a.get(i10)).getKey());
        if (remove != null) {
            return remove.b();
        }
        return null;
    }

    @Override // be.y
    public e3 a() {
        return this.f5454b;
    }

    @Override // be.y
    public Object b(z zVar) {
        Object[] array = this.f5453a.toArray();
        for (int i10 = 0; i10 < this.f5453a.size(); i10++) {
            array[i10] = f(zVar, i10);
        }
        return this.f5454b.o(array);
    }

    @Override // be.y
    public double c(z zVar) {
        e3 m10 = this.f5454b.m();
        for (Object obj : zVar) {
            f2 q10 = m10.q(obj);
            z3 z3Var = zVar.get(obj);
            t n10 = z3Var.n();
            if (q10 != null && !l3.o(z3Var.b().getClass(), q10.getType())) {
                return -1.0d;
            }
            if (n10.isReadOnly() && q10 == null) {
                return -1.0d;
            }
        }
        return e(zVar);
    }

    public String toString() {
        return this.f5454b.toString();
    }
}
