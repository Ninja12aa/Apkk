package cd;

import nc.a1;
import nc.s;
import nc.t;

/* loaded from: classes3.dex */
public class j extends nc.m {

    /* renamed from: a, reason: collision with root package name */
    private final nc.k f6006a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6007b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6008c;

    /* renamed from: d, reason: collision with root package name */
    private final tc.a f6009d;

    public j(int i10, int i11, tc.a aVar) {
        this.f6006a = new nc.k(0L);
        this.f6007b = i10;
        this.f6008c = i11;
        this.f6009d = aVar;
    }

    public static j v(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(t.C(obj));
        }
        return null;
    }

    @Override // nc.m, nc.d
    public s m() {
        nc.e eVar = new nc.e();
        eVar.a(this.f6006a);
        eVar.a(new nc.k(this.f6007b));
        eVar.a(new nc.k(this.f6008c));
        eVar.a(this.f6009d);
        return new a1(eVar);
    }

    public int u() {
        return this.f6007b;
    }

    public int w() {
        return this.f6008c;
    }

    public tc.a x() {
        return this.f6009d;
    }

    private j(t tVar) {
        this.f6006a = nc.k.C(tVar.D(0));
        this.f6007b = nc.k.C(tVar.D(1)).J();
        this.f6008c = nc.k.C(tVar.D(2)).J();
        this.f6009d = tc.a.v(tVar.D(3));
    }
}
