package u;

import g3.J1;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: u.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1780u implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f12113S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ J1 f12114T;

    public /* synthetic */ RunnableC1780u(J1 j12, int i5) {
        this.f12113S = i5;
        this.f12114T = j12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12113S) {
            case 0:
                J1 j12 = this.f12114T;
                if (!((AtomicBoolean) j12.f9191V).getAndSet(true)) {
                    ((C1785z) ((n2.g) j12.f9190U).f11325U).f12166U.execute(new RunnableC1780u(j12, 1));
                    break;
                }
                break;
            default:
                J1 j13 = this.f12114T;
                if (((C1785z) ((n2.g) j13.f9190U).f11325U).f12194z0 == 8) {
                    ((C1785z) ((n2.g) j13.f9190U).f11325U).t("Camera onError timeout, reopen it.", null);
                    ((C1785z) ((n2.g) j13.f9190U).f11325U).E(7);
                    ((C1785z) ((n2.g) j13.f9190U).f11325U).f12171Z.b();
                    break;
                } else {
                    C1785z c1785z = (C1785z) ((n2.g) j13.f9190U).f11325U;
                    c1785z.t("Camera skip reopen at state: ".concat(AbstractC1781v.k(c1785z.f12194z0)), null);
                    break;
                }
        }
    }
}
