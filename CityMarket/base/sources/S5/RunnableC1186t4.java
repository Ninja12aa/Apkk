package S5;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C1743l7;
import com.google.android.gms.internal.measurement.InterfaceC1809p5;
import com.google.android.gms.internal.measurement.zzfg;
import java.util.Objects;

/* JADX INFO: renamed from: S5.t4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1186t4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1809p5 f7630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R4 f7631b;

    public RunnableC1186t4(R4 r10, InterfaceC1809p5 interfaceC1809p5) {
        this.f7630a = interfaceC1809p5;
        Objects.requireNonNull(r10);
        this.f7631b = r10;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        C1178s3 c1178s3;
        InterfaceC1809p5 interfaceC1809p5;
        R4 r10 = this.f7631b;
        C1743l7 c1743l7 = r10.f7124a.f7582h;
        C1178s3.l(c1743l7);
        C1178s3 c1178s4 = c1743l7.f7124a;
        C1042a3 c1042a3 = c1178s4.f7579e;
        C1178s3.k(c1042a3);
        if (c1042a3.n().j(zzfg.ANALYTICS_STORAGE)) {
            C1042a3 c1042a4 = c1178s4.f7579e;
            C1178s3.k(c1042a4);
            c1178s4.f7585k.getClass();
            if (!c1042a4.p(System.currentTimeMillis())) {
                X2 x10 = c1042a4.f7201p;
                if (x10.a() != 0) {
                    lValueOf = Long.valueOf(x10.a());
                }
            }
            c1178s3 = r10.f7124a;
            interfaceC1809p5 = this.f7630a;
            if (lValueOf == null) {
                z6 z6Var = c1178s3.f7583i;
                C1178s3.k(z6Var);
                z6Var.X(interfaceC1809p5, lValueOf.longValue());
            } else {
                try {
                    interfaceC1809p5.s(null);
                    return;
                } catch (RemoteException e10) {
                    N2 n10 = c1178s3.f7580f;
                    C1178s3.m(n10);
                    n10.f6995f.b(e10, "getSessionId failed with exception");
                    return;
                }
            }
        }
        N2 n11 = c1178s4.f7580f;
        C1178s3.m(n11);
        n11.f7000k.a("Analytics storage consent denied; will not get session id");
        lValueOf = null;
        c1178s3 = r10.f7124a;
        interfaceC1809p5 = this.f7630a;
        if (lValueOf == null) {
            interfaceC1809p5.s(null);
            return;
        }
        z6 z6Var2 = c1178s3.f7583i;
        C1178s3.k(z6Var2);
        z6Var2.X(interfaceC1809p5, lValueOf.longValue());
    }
}
