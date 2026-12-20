package cd;

import nc.a1;
import nc.s;
import nc.t;

/* loaded from: classes3.dex */
public class h extends nc.m {

    /* renamed from: a, reason: collision with root package name */
    private final nc.k f6001a;

    /* renamed from: b, reason: collision with root package name */
    private final tc.a f6002b;

    private h(t tVar) {
        this.f6001a = nc.k.C(tVar.D(0));
        this.f6002b = tc.a.v(tVar.D(1));
    }

    public static final h u(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(t.C(obj));
        }
        return null;
    }

    @Override // nc.m, nc.d
    public s m() {
        nc.e eVar = new nc.e();
        eVar.a(this.f6001a);
        eVar.a(this.f6002b);
        return new a1(eVar);
    }

    public tc.a v() {
        return this.f6002b;
    }

    public h(tc.a aVar) {
        this.f6001a = new nc.k(0L);
        this.f6002b = aVar;
    }
}
