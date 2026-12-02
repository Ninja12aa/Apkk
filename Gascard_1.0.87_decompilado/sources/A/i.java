package A;

import B.F;
import B.t0;
import H.C0075g;
import H.C0090n0;
import H.C0099s0;
import H.C0101t0;
import H.InterfaceC0076g0;
import H.InterfaceC0088m0;
import H.U;
import H.V0;
import H.W0;
import H.Y0;
import L.l;
import java.util.UUID;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements F, V0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21a;

    /* renamed from: b, reason: collision with root package name */
    public final C0090n0 f22b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(int i6) {
        this(C0090n0.k());
        this.f21a = i6;
        switch (i6) {
            case 1:
                return;
            default:
                this.f22b = C0090n0.k();
                return;
        }
    }

    public static i d(U u6) {
        i iVar = new i(0);
        u6.g(new h(iVar, 0, u6));
        return iVar;
    }

    @Override // B.F
    public final InterfaceC0088m0 a() {
        switch (this.f21a) {
            case 0:
                throw null;
            default:
                return this.f22b;
        }
    }

    @Override // H.V0
    public W0 b() {
        return new C0101t0(C0099s0.c(this.f22b));
    }

    public j c() {
        return new j(0, C0099s0.c(this.f22b));
    }

    public i(C0090n0 c0090n0) {
        this.f21a = 1;
        this.f22b = c0090n0;
        C0075g c0075g = l.f1742N;
        Class cls = (Class) c0090n0.h(c0075g, null);
        if (cls != null && !cls.equals(t0.class)) {
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
        c0090n0.r(W0.f1240D, Y0.PREVIEW);
        c0090n0.r(c0075g, t0.class);
        C0075g c0075g2 = l.f1741K;
        if (c0090n0.h(c0075g2, null) == null) {
            c0090n0.r(c0075g2, t0.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
        C0075g c0075g3 = InterfaceC0076g0.f1318m;
        if (((Integer) c0090n0.h(c0075g3, -1)).intValue() == -1) {
            c0090n0.r(c0075g3, 2);
        }
    }
}
