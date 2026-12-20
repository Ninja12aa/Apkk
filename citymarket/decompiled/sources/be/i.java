package be;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
class i implements g1 {

    /* renamed from: a, reason: collision with root package name */
    private final List f5476a;

    /* renamed from: b, reason: collision with root package name */
    private final h2 f5477b;

    /* renamed from: c, reason: collision with root package name */
    private final y f5478c;

    /* renamed from: d, reason: collision with root package name */
    private final d0 f5479d;

    public i(List list, y yVar, h2 h2Var, d0 d0Var) {
        this.f5476a = list;
        this.f5477b = h2Var;
        this.f5478c = yVar;
        this.f5479d = d0Var;
    }

    private y d(z zVar) {
        y yVar = this.f5478c;
        double d10 = 0.0d;
        for (y yVar2 : this.f5476a) {
            double c10 = yVar2.c(zVar);
            if (c10 > d10) {
                yVar = yVar2;
                d10 = c10;
            }
        }
        return yVar;
    }

    @Override // be.g1
    public boolean a() {
        return this.f5476a.size() <= 1 && this.f5478c != null;
    }

    @Override // be.g1
    public Object b(z zVar) {
        y d10 = d(zVar);
        if (d10 != null) {
            return d10.b(zVar);
        }
        throw new l2("Constructor not matched for %s", this.f5479d);
    }

    @Override // be.g1
    public List c() {
        return new ArrayList(this.f5476a);
    }

    public String toString() {
        return String.format("creator for %s", this.f5479d);
    }
}
