package x1;

import u7.C1300H;
import x4.AbstractC1451L;
import x4.C1447H;
import y0.InterfaceC1511f;

/* loaded from: classes.dex */
public interface l {
    void C(byte[] bArr, int i9, int i10, k kVar, InterfaceC1511f interfaceC1511f);

    default d l(byte[] bArr, int i9, int i10) {
        C1447H C8 = AbstractC1451L.C();
        C(bArr, 0, i10, k.f17463c, new C1300H(C8, 12));
        return new C1437b(C8.f());
    }

    int y();

    default void a() {
    }
}
