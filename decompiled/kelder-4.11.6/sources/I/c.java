package I;

import B.InterfaceC0017g0;
import D.InterfaceC0110v;
import D.V0;

/* loaded from: classes.dex */
public final class c implements InterfaceC0017g0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0110v f2064a;

    public c(InterfaceC0110v interfaceC0110v) {
        this.f2064a = interfaceC0110v;
    }

    @Override // B.InterfaceC0017g0
    public final void a(F.m mVar) {
        this.f2064a.a(mVar);
    }

    @Override // B.InterfaceC0017g0
    public final V0 b() {
        return this.f2064a.b();
    }

    @Override // B.InterfaceC0017g0
    public final long c() {
        return this.f2064a.c();
    }

    @Override // B.InterfaceC0017g0
    public final int d() {
        return 0;
    }
}
