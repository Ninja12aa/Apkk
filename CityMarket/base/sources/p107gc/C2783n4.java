package p107gc;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: renamed from: gc.n4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2783n4 extends AbstractC2796q {
    public C2783n4() {
    }

    public C2783n4(B3 b10) {
        super(b10, false);
    }

    public C2783n4(InterfaceC2823u3 interfaceC2823u3) {
        super(interfaceC2823u3);
    }

    public C2783n4(InterfaceC2823u3[] interfaceC2823u3Arr) {
        super(interfaceC2823u3Arr, false);
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.b(49);
        w10.b(128);
        Enumeration enumerationElements = this.f28378a.elements();
        while (enumerationElements.hasMoreElements()) {
            w10.e((InterfaceC2823u3) enumerationElements.nextElement());
        }
        w10.b(0);
        w10.b(0);
    }

    @Override // p107gc.o5
    public final int h() {
        Enumeration enumerationElements = this.f28378a.elements();
        int iH = 0;
        while (enumerationElements.hasMoreElements()) {
            iH += ((InterfaceC2823u3) enumerationElements.nextElement()).c().h();
        }
        return iH + 4;
    }
}
