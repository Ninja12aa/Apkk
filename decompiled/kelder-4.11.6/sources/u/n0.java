package u;

import D.C0100p0;
import D.InterfaceC0082g0;
import D.a1;
import D.c1;
import java.util.UUID;

/* loaded from: classes.dex */
public final class n0 implements a1 {

    /* renamed from: S, reason: collision with root package name */
    public final C0100p0 f12057S;

    public n0() {
        C0100p0 s6 = C0100p0.s();
        s6.x(a1.f1051u, new U());
        s6.x(InterfaceC0082g0.f1112g, 34);
        s6.x(I.l.f2102F, o0.class);
        s6.x(I.l.f2101E, o0.class.getCanonicalName() + "-" + UUID.randomUUID());
        this.f12057S = s6;
    }

    @Override // D.a1
    public final c1 i() {
        return c1.f1069X;
    }

    @Override // D.F0
    public final D.S n() {
        return this.f12057S;
    }
}
