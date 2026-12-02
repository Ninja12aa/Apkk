package u;

import H.C0090n0;
import H.InterfaceC0074f0;
import H.W0;
import H.Y0;
import java.util.UUID;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e0 implements W0 {

    /* renamed from: H, reason: collision with root package name */
    public final C0090n0 f13236H;

    public e0() {
        C0090n0 k6 = C0090n0.k();
        k6.r(W0.f1247v, new Object());
        k6.r(InterfaceC0074f0.f1310g, 34);
        k6.r(L.l.f1742N, f0.class);
        k6.r(L.l.f1741K, f0.class.getCanonicalName() + "-" + UUID.randomUUID());
        this.f13236H = k6;
    }

    @Override // H.W0
    public final Y0 m() {
        return Y0.METERING_REPEATING;
    }

    @Override // H.InterfaceC0113z0
    public final H.U x() {
        return this.f13236H;
    }
}
