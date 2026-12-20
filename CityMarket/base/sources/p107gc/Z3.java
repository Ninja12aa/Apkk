package p107gc;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes3.dex */
public class Z3 extends AbstractC2730f {
    public Z3() {
    }

    public Z3(B3 b10) {
        super(b10);
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.b(48);
        w10.b(128);
        Enumeration enumerationElements = this.f28229a.elements();
        while (enumerationElements.hasMoreElements()) {
            w10.e((InterfaceC2823u3) enumerationElements.nextElement());
        }
        w10.b(0);
        w10.b(0);
    }

    @Override // p107gc.o5
    public final int h() {
        Enumeration enumerationElements = this.f28229a.elements();
        int iH = 0;
        while (enumerationElements.hasMoreElements()) {
            iH += ((InterfaceC2823u3) enumerationElements.nextElement()).c().h();
        }
        return iH + 4;
    }
}
