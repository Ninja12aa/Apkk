package u;

import B.C0012g;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1757q implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13366H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ C1737A f13367L;

    public /* synthetic */ RunnableC1757q(C1737A c1737a, int i6) {
        this.f13366H = i6;
        this.f13367L = c1737a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13366H) {
            case 0:
                C1737A c1737a = this.f13367L;
                c1737a.u("Camera is removed. Updating state and cleaning up.", null);
                EnumC1763x enumC1763x = c1737a.f13093X;
                EnumC1763x enumC1763x2 = EnumC1763x.RELEASING;
                if (enumC1763x != enumC1763x2 && c1737a.f13093X != EnumC1763x.RELEASED) {
                    C0012g c0012g = new C0012g(8, null);
                    c1737a.f13095Z.B(H.D.CLOSED, c0012g);
                    c1737a.F(enumC1763x2, c0012g, true);
                    c1737a.f13097b0.a();
                    c1737a.f13088E0.p();
                    if (c1737a.f13099d0 != null) {
                        c1737a.r();
                        return;
                    } else {
                        c1737a.v();
                        return;
                    }
                }
                return;
            default:
                C1737A c1737a2 = this.f13367L;
                c1737a2.f13113s0 = false;
                c1737a2.f13112r0 = false;
                c1737a2.u("OpenCameraConfigAndClose is done, state: " + c1737a2.f13093X, null);
                int ordinal = c1737a2.f13093X.ordinal();
                if (ordinal != 1 && ordinal != 5) {
                    if (ordinal != 7) {
                        c1737a2.u("OpenCameraConfigAndClose finished while in state: " + c1737a2.f13093X, null);
                        return;
                    } else {
                        int i6 = c1737a2.f13100e0;
                        if (i6 != 0) {
                            c1737a2.u("OpenCameraConfigAndClose in error: ".concat(C1737A.w(i6)), null);
                            c1737a2.f13097b0.b();
                            return;
                        } else {
                            c1737a2.J(false);
                            return;
                        }
                    }
                }
                AbstractC1394c.f(null, c1737a2.f13104j0.isEmpty());
                c1737a2.v();
                return;
        }
    }
}
