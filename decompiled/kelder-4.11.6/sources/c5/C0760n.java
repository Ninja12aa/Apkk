package c5;

import X2.B2;

/* renamed from: c5.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0760n extends c0 implements InterfaceC0759m {
    public final Object T(K4.h hVar) {
        Object q2;
        int i5 = 2;
        while (true) {
            Object obj = c0.f6600S.get(this);
            if (obj instanceof P) {
                if (P(obj) >= 0) {
                    Z z2 = new Z(B2.b(hVar), this);
                    z2.r();
                    z2.t(new C0751e(2, AbstractC0767v.j(this, true, new C0756j(i5, z2))));
                    q2 = z2.q();
                    J4.a aVar = J4.a.f2168S;
                    break;
                }
            } else {
                if (obj instanceof C0762p) {
                    throw ((C0762p) obj).f6631a;
                }
                q2 = AbstractC0767v.q(obj);
            }
        }
        J4.a aVar2 = J4.a.f2168S;
        return q2;
    }
}
