package S5;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.gms.internal.measurement.C1878t7;
import java.util.Objects;
import p174kotlin.Unit;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.c6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1061c6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p6 f7249a;

    public RunnableC1061c6(p6 p6Var, q6 q6Var) {
        Objects.requireNonNull(p6Var);
        this.f7249a = p6Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        p6 p6Var = this.f7249a;
        p6Var.e().g();
        p6Var.f7516l = new C1066d3(p6Var);
        com.google.android.gms.internal.measurement.G6 g10 = new com.google.android.gms.internal.measurement.G6(p6Var);
        g10.j();
        p6Var.f7507c = g10;
        C1133m c1133mF0 = p6Var.f0();
        C1151o3 c1151o3 = p6Var.f7505a;
        C3247p.h(c1151o3);
        c1133mF0.f7439d = c1151o3;
        K5 k10 = new K5(p6Var);
        k10.j();
        p6Var.f7513i = k10;
        C1070e c1070e = new C1070e(p6Var);
        c1070e.j();
        p6Var.f7510f = c1070e;
        X4 x10 = new X4(p6Var);
        x10.j();
        p6Var.f7512h = x10;
        C1878t7 c1878t7 = new C1878t7(p6Var);
        c1878t7.j();
        p6Var.f7509e = c1878t7;
        p6Var.f7508d = new U2(p6Var);
        if (p6Var.f7523s != p6Var.f7524t) {
            N2 n2C = p6Var.c();
            n2C.f6995f.c(Integer.valueOf(p6Var.f7523s), Integer.valueOf(p6Var.f7524t), "Not all upload components initialized");
        }
        p6Var.f7518n.set(true);
        p6Var.c().f7003n.a("UploadController is now fully initialized");
        p6Var.e().g();
        int iO = p6Var.f0().o(null, C1198v2.f7719b1);
        if (iO > 0) {
            C1151o3 c1151o4 = p6Var.f7505a;
            p6.V(c1151o4);
            c1151o4.g();
            C1090g3 c1090g3 = c1151o4.f7472k;
            if (iO <= 0) {
                c1090g3.getClass();
                throw new IllegalArgumentException("maxSize <= 0");
            }
            synchronized (c1090g3.f27208c) {
                c1090g3.f27206a = iO;
                Unit unit = Unit.f31176a;
            }
            c1090g3.e(iO);
        }
        com.google.android.gms.internal.measurement.G6 g11 = p6Var.f7507c;
        p6.V(g11);
        g11.u();
        com.google.android.gms.internal.measurement.G6 g12 = p6Var.f7507c;
        p6.V(g12);
        g12.g();
        g12.i();
        if (g12.V()) {
            C1191u2 c1191u2 = C1198v2.f7773w0;
            if (((Long) c1191u2.a(null)).longValue() != 0) {
                SQLiteDatabase sQLiteDatabaseZ = g12.Z();
                C1178s3 c1178s3 = g12.f7124a;
                c1178s3.f7585k.getClass();
                int iDelete = sQLiteDatabaseZ.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(c1191u2.a(null))});
                if (iDelete > 0) {
                    N2 n10 = c1178s3.f7580f;
                    C1178s3.m(n10);
                    n10.f7003n.b(Integer.valueOf(iDelete), "Deleted stale trigger uris. rowsDeleted");
                }
            }
        }
        if (p6Var.f7513i.f6961h.a() == 0) {
            X2 x11 = p6Var.f7513i.f6961h;
            p6Var.d().getClass();
            x11.b(System.currentTimeMillis());
        }
        p6Var.O();
    }
}
