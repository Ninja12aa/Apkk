package cd;

import nc.a1;
import nc.s;
import nc.t;

/* loaded from: classes3.dex */
public class i extends nc.m {

    /* renamed from: a, reason: collision with root package name */
    private final nc.k f6003a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6004b;

    /* renamed from: c, reason: collision with root package name */
    private final tc.a f6005c;

    public i(int i10, tc.a aVar) {
        this.f6003a = new nc.k(0L);
        this.f6004b = i10;
        this.f6005c = aVar;
    }

    public static i v(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(t.C(obj));
        }
        return null;
    }

    @Override // nc.m, nc.d
    public s m() {
        nc.e eVar = new nc.e();
        eVar.a(this.f6003a);
        eVar.a(new nc.k(this.f6004b));
        eVar.a(this.f6005c);
        return new a1(eVar);
    }

    public int u() {
        return this.f6004b;
    }

    public tc.a w() {
        return this.f6005c;
    }

    private i(t tVar) {
        this.f6003a = nc.k.C(tVar.D(0));
        this.f6004b = nc.k.C(tVar.D(1)).J();
        this.f6005c = tc.a.v(tVar.D(2));
    }
}
