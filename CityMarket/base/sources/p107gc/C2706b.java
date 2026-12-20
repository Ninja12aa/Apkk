package p107gc;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: renamed from: gc.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2706b extends AbstractC2730f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28141b;

    public C2706b() {
        this.f28141b = -1;
    }

    public C2706b(B3 b10) {
        super(b10);
        this.f28141b = -1;
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        c5 c5VarA = w10.a();
        int iX = x();
        w10.b(48);
        w10.g(iX);
        Enumeration enumerationElements = this.f28229a.elements();
        while (enumerationElements.hasMoreElements()) {
            c5VarA.e((InterfaceC2823u3) enumerationElements.nextElement());
        }
    }

    @Override // p107gc.o5
    public final int h() {
        int iX = x();
        return C2849z.a(iX) + 1 + iX;
    }

    public final int x() {
        if (this.f28141b < 0) {
            Enumeration enumerationElements = this.f28229a.elements();
            int iH = 0;
            while (enumerationElements.hasMoreElements()) {
                iH += ((InterfaceC2823u3) enumerationElements.nextElement()).c().p().h();
            }
            this.f28141b = iH;
        }
        return this.f28141b;
    }
}
