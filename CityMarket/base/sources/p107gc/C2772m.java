package p107gc;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: renamed from: gc.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2772m extends AbstractC2796q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28336c;

    public C2772m() {
        this.f28336c = -1;
    }

    public C2772m(B3 b10, boolean z10) {
        super(b10, z10);
        this.f28336c = -1;
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        c5 c5VarA = w10.a();
        int iT = t();
        w10.b(49);
        w10.g(iT);
        Enumeration enumerationElements = this.f28378a.elements();
        while (enumerationElements.hasMoreElements()) {
            c5VarA.e((InterfaceC2823u3) enumerationElements.nextElement());
        }
    }

    @Override // p107gc.o5
    public final int h() {
        int iT = t();
        return C2849z.a(iT) + 1 + iT;
    }

    public final int t() {
        if (this.f28336c < 0) {
            Enumeration enumerationElements = this.f28378a.elements();
            int iH = 0;
            while (enumerationElements.hasMoreElements()) {
                iH += ((InterfaceC2823u3) enumerationElements.nextElement()).c().p().h();
            }
            this.f28336c = iH;
        }
        return this.f28336c;
    }
}
