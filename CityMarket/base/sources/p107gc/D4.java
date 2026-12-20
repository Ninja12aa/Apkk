package p107gc;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes3.dex */
public class D4 extends A {
    public D4(boolean z10, int i10, InterfaceC2823u3 interfaceC2823u3) {
        super(z10, i10, interfaceC2823u3);
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        Enumeration enumerationElements;
        w10.c(160, this.f27612a);
        w10.b(128);
        boolean z10 = this.f27613b;
        InterfaceC2823u3 interfaceC2823u3 = this.f27614c;
        if (z10) {
            w10.e(interfaceC2823u3);
        } else {
            if (interfaceC2823u3 instanceof P4) {
                enumerationElements = interfaceC2823u3 instanceof K3 ? ((K3) interfaceC2823u3).v() : new K3(((P4) interfaceC2823u3).t()).v();
            } else if (interfaceC2823u3 instanceof AbstractC2730f) {
                enumerationElements = ((AbstractC2730f) interfaceC2823u3).v();
            } else {
                if (!(interfaceC2823u3 instanceof AbstractC2796q)) {
                    throw new R3("not implemented: ".concat(interfaceC2823u3.getClass().getName()));
                }
                enumerationElements = ((AbstractC2796q) interfaceC2823u3).f28378a.elements();
            }
            while (enumerationElements.hasMoreElements()) {
                w10.e((InterfaceC2823u3) enumerationElements.nextElement());
            }
        }
        w10.b(0);
        w10.b(0);
    }

    @Override // p107gc.o5
    public final int h() {
        int iH = this.f27614c.c().h();
        boolean z10 = this.f27613b;
        int i10 = this.f27612a;
        if (z10) {
            return C2849z.a(iH) + C2849z.c(i10) + iH;
        }
        return C2849z.c(i10) + (iH - 1);
    }

    @Override // p107gc.o5
    public final boolean i() {
        if (this.f27613b) {
            return true;
        }
        return this.f27614c.c().p().i();
    }
}
