package p107gc;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class J0 extends A {
    public J0(boolean z10, int i10, InterfaceC2823u3 interfaceC2823u3) {
        super(z10, i10, interfaceC2823u3);
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        o5 o5VarQ = this.f27614c.c().q();
        boolean z10 = this.f27613b;
        int i10 = this.f27612a;
        if (!z10) {
            w10.c(o5VarQ.i() ? 160 : 128, i10);
            o5VarQ.f(new W4.a(w10, w10.f28076a));
        } else {
            w10.c(160, i10);
            w10.g(o5VarQ.h());
            w10.e(o5VarQ);
        }
    }

    @Override // p107gc.o5
    public final int h() {
        int iH = this.f27614c.c().q().h();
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
        return this.f27614c.c().q().i();
    }
}
