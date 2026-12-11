package L;

import B.InterfaceC0017g0;
import B.InterfaceC0021i0;
import B2.q;
import D.EnumC0104s;
import D.EnumC0106t;
import D.EnumC0108u;
import D.InterfaceC0110v;

/* loaded from: classes.dex */
public final class c extends q {
    @Override // B2.q
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        throw null;
    }

    public final void f(InterfaceC0021i0 interfaceC0021i0) {
        InterfaceC0017g0 g2 = interfaceC0021i0.g();
        InterfaceC0110v interfaceC0110v = g2 instanceof I.c ? ((I.c) g2).f2064a : null;
        if ((interfaceC0110v.p() == EnumC0106t.f1173X || interfaceC0110v.p() == EnumC0106t.f1171V) && interfaceC0110v.i() == EnumC0104s.f1165W && interfaceC0110v.k() == EnumC0108u.f1179V) {
            super.b(interfaceC0021i0);
        } else {
            ((com.google.firebase.c) this.f376V).getClass();
            interfaceC0021i0.close();
        }
    }
}
