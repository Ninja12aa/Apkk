package p107gc;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes3.dex */
public class E0 extends AbstractC2796q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27685c;

    public E0() {
        this.f27685c = -1;
    }

    public E0(B3 b10) {
        super(b10, false);
        this.f27685c = -1;
    }

    public E0(InterfaceC2823u3 interfaceC2823u3) {
        super(interfaceC2823u3);
        this.f27685c = -1;
    }

    public E0(InterfaceC2823u3[] interfaceC2823u3Arr) {
        super(interfaceC2823u3Arr, false);
        this.f27685c = -1;
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        W4 w4F = w10.f();
        int iT = t();
        w10.b(49);
        w10.g(iT);
        Enumeration enumerationElements = this.f28378a.elements();
        while (enumerationElements.hasMoreElements()) {
            w4F.e((InterfaceC2823u3) enumerationElements.nextElement());
        }
    }

    @Override // p107gc.o5
    public final int h() {
        int iT = t();
        return C2849z.a(iT) + 1 + iT;
    }

    public final int t() {
        if (this.f27685c < 0) {
            Enumeration enumerationElements = this.f28378a.elements();
            int iH = 0;
            while (enumerationElements.hasMoreElements()) {
                iH += ((InterfaceC2823u3) enumerationElements.nextElement()).c().q().h();
            }
            this.f27685c = iH;
        }
        return this.f27685c;
    }
}
