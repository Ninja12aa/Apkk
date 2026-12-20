package S5;

import com.google.android.gms.internal.measurement.C1575b8;
import com.google.android.gms.internal.measurement.zzhc;
import com.google.android.gms.internal.measurement.zzkp;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1185t3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E6 f7628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U3 f7629b;

    public RunnableC1185t3(U3 u10, E6 e10) {
        this.f7628a = e10;
        Objects.requireNonNull(u10);
        this.f7629b = u10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        U3 u10 = this.f7629b;
        u10.f7108e.W();
        p6 p6Var = u10.f7108e;
        Dc.a.o(p6Var);
        E6 e10 = this.f7628a;
        C3247p.h(e10);
        String str = e10.f6838a;
        C3247p.e(str);
        if (((Boolean) C1198v2.f7731f1.a(null)).booleanValue()) {
            com.google.android.gms.internal.measurement.G6 g10 = p6Var.f7507c;
            p6.V(g10);
            g10.l(str, e10.f6836H);
        }
        if (p6Var.f0().q(null, C1198v2.f7775x0)) {
            p6Var.d().getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iO = p6Var.f0().o(null, C1198v2.f7763r0);
            p6Var.f0();
            long jLongValue = jCurrentTimeMillis - ((Long) C1198v2.f7726e.a(null)).longValue();
            for (int i10 = 0; i10 < iO && p6Var.H(jLongValue, null); i10++) {
            }
        } else {
            p6Var.f0();
            long jIntValue = ((Integer) C1198v2.f7747l.a(null)).intValue();
            for (int i11 = 0; i11 < jIntValue && p6Var.H(0L, str); i11++) {
            }
        }
        boolean zQ = p6Var.f0().q(str, C1198v2.f7686M);
        C1053b6 c1053b6 = p6Var.f7514j;
        if (zQ) {
            c1053b6.g();
            if (c1053b6.i(str).f7220c == zzhc.SGTM_CLIENT) {
                p6Var.c().f7003n.b(str, "[sgtm] Going background, trigger client side upload. appId");
                int iO2 = p6Var.f0().o(str, C1198v2.f7763r0);
                for (int i12 = 0; i12 < iO2 && p6Var.H(0L, str); i12++) {
                }
                p6Var.d().getClass();
                p6Var.s(System.currentTimeMillis(), str);
                return;
            }
            return;
        }
        zzkp zzkpVarZzb = zzkp.zzb(e10.f6833E);
        c1053b6.g();
        if (zzkpVarZzb != zzkp.CLIENT_UPLOAD_ELIGIBLE || C1053b6.l(str)) {
            return;
        }
        C1151o3 c1151o3 = c1053b6.f7088b.f7505a;
        p6.V(c1151o3);
        C1575b8 c1575b8S = c1151o3.s(str);
        if (c1575b8S == null || !c1575b8S.P() || c1575b8S.Q().z().isEmpty()) {
            return;
        }
        p6Var.c().f7003n.b(str, "[sgtm] Going background, trigger client side upload. appId");
        p6Var.d().getClass();
        p6Var.s(System.currentTimeMillis(), str);
    }
}
