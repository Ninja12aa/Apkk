package tc;

import nc.a1;
import nc.d;
import nc.e;
import nc.m;
import nc.n;
import nc.s;
import nc.t;

/* loaded from: classes3.dex */
public class a extends m {

    /* renamed from: a, reason: collision with root package name */
    private n f34275a;

    /* renamed from: b, reason: collision with root package name */
    private d f34276b;

    public a(n nVar) {
        this.f34275a = nVar;
    }

    public static a v(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(t.C(obj));
        }
        return null;
    }

    @Override // nc.m, nc.d
    public s m() {
        e eVar = new e(2);
        eVar.a(this.f34275a);
        d dVar = this.f34276b;
        if (dVar != null) {
            eVar.a(dVar);
        }
        return new a1(eVar);
    }

    public n u() {
        return this.f34275a;
    }

    public d w() {
        return this.f34276b;
    }

    public a(n nVar, d dVar) {
        this.f34275a = nVar;
        this.f34276b = dVar;
    }

    private a(t tVar) {
        if (tVar.size() >= 1 && tVar.size() <= 2) {
            this.f34275a = n.J(tVar.D(0));
            this.f34276b = tVar.size() == 2 ? tVar.D(1) : null;
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + tVar.size());
        }
    }
}
