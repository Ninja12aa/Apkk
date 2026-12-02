package u;

import B.C0012g;
import H.D0;
import H.G0;
import O2.O0;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1760u implements K.c {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13394H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ U f13395L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ C1737A f13396M;

    public /* synthetic */ C1760u(C1737A c1737a, T t6, int i6) {
        this.f13394H = i6;
        this.f13396M = c1737a;
        this.f13395L = t6;
    }

    @Override // K.c
    public final void C(Throwable th) {
        switch (this.f13394H) {
            case 0:
                return;
            default:
                G0 g02 = null;
                if (th instanceof H.W) {
                    C1737A c1737a = this.f13396M;
                    H.Y y2 = ((H.W) th).f1236H;
                    Iterator it = c1737a.f13089H.E().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            G0 g03 = (G0) it.next();
                            if (g03.b().contains(y2)) {
                                g02 = g03;
                            }
                        }
                    }
                    if (g02 != null) {
                        C1737A c1737a2 = this.f13396M;
                        J.c d6 = O0.d();
                        D0 d02 = g02.f1166f;
                        if (d02 != null) {
                            c1737a2.u("Posting surface closed", new Throwable());
                            d6.execute(new U1.y(d02, 29, g02));
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (th instanceof CancellationException) {
                    this.f13396M.u("Unable to configure camera cancelled", null);
                    return;
                }
                EnumC1763x enumC1763x = this.f13396M.f13093X;
                EnumC1763x enumC1763x2 = EnumC1763x.OPENED;
                if (enumC1763x == enumC1763x2) {
                    this.f13396M.F(enumC1763x2, new C0012g(4, th), true);
                }
                E1.x.d("Camera2CameraImpl", "Unable to configure camera " + this.f13396M, th);
                C1737A c1737a3 = this.f13396M;
                if (c1737a3.f13101f0 == this.f13395L) {
                    c1737a3.D();
                    return;
                }
                return;
        }
    }

    @Override // K.c, b3.f
    public final void c(Object obj) {
        switch (this.f13394H) {
            case 0:
                this.f13396M.f13104j0.remove(this.f13395L);
                int ordinal = this.f13396M.f13093X.ordinal();
                if (ordinal != 1 && ordinal != 5) {
                    if (ordinal == 6 || (ordinal == 7 && this.f13396M.f13100e0 != 0)) {
                        this.f13396M.u("Camera reopen required. Checking if the current camera can be closed safely.", null);
                    } else {
                        return;
                    }
                }
                if (this.f13396M.f13104j0.isEmpty()) {
                    C1737A c1737a = this.f13396M;
                    if (c1737a.f13099d0 != null) {
                        c1737a.u("closing camera", null);
                        this.f13396M.f13099d0.close();
                        this.f13396M.f13099d0 = null;
                        return;
                    }
                    return;
                }
                return;
            default:
                if (this.f13396M.f13107m0.b() == 2 && this.f13396M.f13093X == EnumC1763x.OPENED) {
                    this.f13396M.E(EnumC1763x.CONFIGURED);
                    return;
                }
                return;
        }
    }

    private final void a(Throwable th) {
    }
}
