package be;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
class z1 implements a3 {

    /* renamed from: a, reason: collision with root package name */
    private m1 f5671a;

    /* renamed from: b, reason: collision with root package name */
    private m1 f5672b;

    /* renamed from: c, reason: collision with root package name */
    private y1 f5673c;

    /* renamed from: d, reason: collision with root package name */
    private v1 f5674d;

    public z1(v1 v1Var) {
        this.f5674d = v1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // be.a3
    public a3 G(String str) {
        v1 q10;
        x1 x1Var = (x1) L0().get(str);
        if (x1Var == null || (q10 = x1Var.q()) == null) {
            return null;
        }
        return new z1(q10);
    }

    public y1 L0() {
        if (this.f5673c == null) {
            this.f5673c = this.f5674d.L0();
        }
        return this.f5673c;
    }

    @Override // be.a3
    public String b(String str) {
        v0 c10 = this.f5674d.c();
        return c10 == null ? str : c10.b(str);
    }

    @Override // be.a3
    public String d0(String str) {
        v0 c10 = this.f5674d.c();
        return c10 == null ? str : c10.k(str);
    }

    @Override // be.a3
    public m1 e() {
        if (this.f5671a == null) {
            this.f5671a = this.f5674d.e();
        }
        return this.f5671a;
    }

    @Override // be.a3
    public i1 f() {
        return this.f5674d.f();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f5674d.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return arrayList.iterator();
    }

    @Override // be.a3
    public m1 n() {
        if (this.f5672b == null) {
            this.f5672b = this.f5674d.n();
        }
        return this.f5672b;
    }
}
