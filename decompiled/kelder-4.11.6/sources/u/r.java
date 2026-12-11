package u;

import B.C0016g;
import D.O0;
import D.Q0;
import X2.AbstractC0329u;
import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class r implements H.c {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f12080S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ e0 f12081T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C1785z f12082U;

    public /* synthetic */ r(C1785z c1785z, e0 e0Var, int i5) {
        this.f12080S = i5;
        this.f12082U = c1785z;
        this.f12081T = e0Var;
    }

    @Override // H.c
    public final void onSuccess(Object obj) {
        switch (this.f12080S) {
            case 0:
                this.f12082U.f12176e0.remove(this.f12081T);
                int j = AbstractC1781v.j(this.f12082U.f12194z0);
                if (j != 1 && j != 4) {
                    if (j == 5 || (j == 6 && this.f12082U.f12174c0 != 0)) {
                        this.f12082U.t("Camera reopen required. Checking if the current camera can be closed safely.", null);
                    }
                }
                if (this.f12082U.f12176e0.isEmpty()) {
                    C1785z c1785z = this.f12082U;
                    if (c1785z.f12173b0 != null) {
                        c1785z.t("closing camera", null);
                        this.f12082U.f12173b0.close();
                        this.f12082U.f12173b0 = null;
                        break;
                    }
                }
                break;
            default:
                C1785z c1785z2 = this.f12082U;
                if (c1785z2.f12179h0.f11189a == 2 && c1785z2.f12194z0 == 9) {
                    this.f12082U.E(10);
                    break;
                }
                break;
        }
    }

    @Override // H.c
    public final void q(Throwable th) {
        switch (this.f12080S) {
            case 0:
                break;
            default:
                Q0 q0 = null;
                if (!(th instanceof D.W)) {
                    if (!(th instanceof CancellationException)) {
                        if (this.f12082U.f12194z0 == 9) {
                            this.f12082U.F(9, new C0016g(4, th), true);
                        }
                        B5.a.d("Camera2CameraImpl", "Unable to configure camera " + this.f12082U, th);
                        C1785z c1785z = this.f12082U;
                        if (c1785z.f12175d0 == this.f12081T) {
                            c1785z.D();
                            break;
                        }
                    } else {
                        this.f12082U.t("Unable to configure camera cancelled", null);
                        break;
                    }
                } else {
                    C1785z c1785z2 = this.f12082U;
                    D.X x6 = ((D.W) th).f1007S;
                    Iterator it = c1785z2.f12164S.o().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Q0 q02 = (Q0) it.next();
                            if (q02.b().contains(x6)) {
                                q0 = q02;
                            }
                        }
                    }
                    if (q0 != null) {
                        C1785z c1785z3 = this.f12082U;
                        c1785z3.getClass();
                        G.e d4 = AbstractC0329u.d();
                        O0 o02 = q0.f975f;
                        if (o02 != null) {
                            c1785z3.t("Posting surface closed", new Throwable());
                            d4.execute(new e.c(18, o02, q0));
                            break;
                        }
                    }
                }
                break;
        }
    }

    private final void a(Throwable th) {
    }
}
