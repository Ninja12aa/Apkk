package I0;

import S0.i0;
import java.util.Map;
import v0.C1340C;
import v0.C1369l;
import v0.C1371n;
import v0.C1372o;
import v0.InterfaceC1339B;

/* loaded from: classes.dex */
public final class q extends i0 {

    /* renamed from: H, reason: collision with root package name */
    public final Map f3132H;

    /* renamed from: I, reason: collision with root package name */
    public C1369l f3133I;

    public q(W0.e eVar, H0.j jVar, H0.f fVar, Map map) {
        super(eVar, jVar, fVar);
        this.f3132H = map;
    }

    @Override // S0.i0
    public final C1372o m(C1372o c1372o) {
        C1369l c1369l;
        C1369l c1369l2 = this.f3133I;
        if (c1369l2 == null) {
            c1369l2 = c1372o.f16974r;
        }
        if (c1369l2 != null && (c1369l = (C1369l) this.f3132H.get(c1369l2.f16903c)) != null) {
            c1369l2 = c1369l;
        }
        C1340C c1340c = c1372o.l;
        C1340C c1340c2 = null;
        if (c1340c != null) {
            InterfaceC1339B[] interfaceC1339BArr = c1340c.f16755a;
            int length = interfaceC1339BArr.length;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                }
                InterfaceC1339B interfaceC1339B = interfaceC1339BArr[i10];
                if ((interfaceC1339B instanceof o1.n) && "com.apple.streaming.transportStreamTimestamp".equals(((o1.n) interfaceC1339B).f14535b)) {
                    break;
                }
                i10++;
            }
            if (i10 != -1) {
                if (length != 1) {
                    InterfaceC1339B[] interfaceC1339BArr2 = new InterfaceC1339B[length - 1];
                    while (i9 < length) {
                        if (i9 != i10) {
                            interfaceC1339BArr2[i9 < i10 ? i9 : i9 - 1] = interfaceC1339BArr[i9];
                        }
                        i9++;
                    }
                    c1340c2 = new C1340C(interfaceC1339BArr2);
                }
            }
            if (c1369l2 == c1372o.f16974r || c1340c != c1372o.l) {
                C1371n a2 = c1372o.a();
                a2.f16934q = c1369l2;
                a2.f16930k = c1340c;
                c1372o = new C1372o(a2);
            }
            return super.m(c1372o);
        }
        c1340c = c1340c2;
        if (c1369l2 == c1372o.f16974r) {
        }
        C1371n a22 = c1372o.a();
        a22.f16934q = c1369l2;
        a22.f16930k = c1340c;
        c1372o = new C1372o(a22);
        return super.m(c1372o);
    }
}
