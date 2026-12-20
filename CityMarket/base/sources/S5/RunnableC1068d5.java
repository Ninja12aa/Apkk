package S5;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC1809p5;
import com.google.android.gms.internal.measurement.zzfg;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.d5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1068d5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E6 f7265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1809p5 f7266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H5 f7267c;

    public RunnableC1068d5(H5 h10, E6 e10, InterfaceC1809p5 interfaceC1809p5) {
        this.f7265a = e10;
        this.f7266b = interfaceC1809p5;
        Objects.requireNonNull(h10);
        this.f7267c = h10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1809p5 interfaceC1809p5 = this.f7266b;
        H5 h10 = this.f7267c;
        String strU0 = null;
        try {
            try {
                C1178s3 c1178s3 = h10.f7124a;
                C1042a3 c1042a3 = c1178s3.f7579e;
                C1178s3.k(c1042a3);
                boolean zJ = c1042a3.n().j(zzfg.ANALYTICS_STORAGE);
                C1178s3 c1178s4 = h10.f7124a;
                C1042a3 c1042a4 = c1178s3.f7579e;
                N2 n10 = c1178s3.f7580f;
                if (zJ) {
                    InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
                    if (interfaceC1219y2 != null) {
                        E6 e10 = this.f7265a;
                        C3247p.h(e10);
                        strU0 = interfaceC1219y2.u0(e10);
                        if (strU0 != null) {
                            R4 r10 = c1178s4.f7587m;
                            C1178s3.l(r10);
                            r10.f7065g.set(strU0);
                            C1178s3.k(c1042a4);
                            c1042a4.f7192g.b(strU0);
                        }
                        h10.u();
                        z6 z6Var = h10.f7124a.f7583i;
                        C1178s3.k(z6Var);
                        z6Var.W(strU0, interfaceC1809p5);
                        return;
                    }
                    C1178s3.m(n10);
                    n10.f6995f.a("Failed to get app instance id");
                } else {
                    C1178s3.m(n10);
                    n10.f7000k.a("Analytics storage consent denied; will not get app instance id");
                    R4 r11 = c1178s4.f7587m;
                    C1178s3.l(r11);
                    r11.f7065g.set(null);
                    C1178s3.k(c1042a4);
                    c1042a4.f7192g.b(null);
                }
                z6 z6Var2 = c1178s3.f7583i;
                C1178s3.k(z6Var2);
                z6Var2.W(null, interfaceC1809p5);
            } catch (RemoteException e11) {
                N2 n11 = h10.f7124a.f7580f;
                C1178s3.m(n11);
                n11.f6995f.b(e11, "Failed to get app instance id");
            }
        } catch (Throwable th) {
            z6 z6Var3 = h10.f7124a.f7583i;
            C1178s3.k(z6Var3);
            z6Var3.W(null, interfaceC1809p5);
            throw th;
        }
    }
}
