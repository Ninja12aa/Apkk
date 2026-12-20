package m6;

import com.google.android.gms.location.LocationRequest;
import h2.a0;
import h2.f0;
import h2.n0;
import h2.u0;
import java.sql.SQLException;
import v6.b0;

/* loaded from: classes.dex */
public abstract class i {
    public static void a(n0 n0Var, SQLException sQLException, u0 u0Var, int i10, m mVar, b bVar) {
        f0 f0Var = u0Var.f30175b;
        f0Var.f28477e = (byte) 2;
        if (bVar.f31101a == 103) {
            if ((bVar.f31105e & 16) > 0) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused) {
                }
                u0Var.f30175b.f28477e = (byte) 1;
            } else {
                f0Var.f28477e = (byte) 0;
            }
        }
        int i11 = bVar.f31101a;
        if (i11 == 600 && (bVar.f31105e & 32) > 0) {
            u0Var.f30175b.f28477e = (byte) 0;
        }
        if (i11 == 1) {
            u0Var.f30175b.f28477e = (byte) 0;
        }
        if (i11 == 2) {
            u0Var.f30175b.f28477e = (byte) 0;
        }
    }

    public static void b(n0 n0Var, SQLException sQLException, u0 u0Var, int i10, m mVar, b bVar) {
        int c10 = c(d.l().o(i10).f().f(mVar.c()).f31636n, sQLException);
        bVar.f31101a = c10;
        if (c10 != 1) {
            b0.b();
        }
        if (n0Var != null) {
            f0 f0Var = u0Var.f30175b;
            f0Var.f28482j = (short) bVar.f31101a;
            f0Var.f28474b = sQLException.getErrorCode();
            u0Var.f30175b.f28475c = sQLException.getMessage();
            n0Var.c();
        }
        if (u0Var.f30175b.f28477e == 3) {
            a(n0Var, sQLException, u0Var, i10, mVar, bVar);
        }
        if (u0Var.f30175b.f28477e != 2) {
            return;
        }
        h2.b.D(u0Var, i10, mVar.c(), null);
        System.err.println("SQL Error: " + ((int) u0Var.f30175b.f28482j) + u0Var.f30175b.f28474b + u0Var.f30175b.f28475c + sQLException.toString());
        throw new a0(sQLException);
    }

    private static int c(n6.f fVar, SQLException sQLException) {
        if (fVar.c(sQLException)) {
            return 103;
        }
        if (fVar.b(sQLException)) {
            return 101;
        }
        if (fVar.a(sQLException)) {
            return 1;
        }
        if (fVar.e(sQLException)) {
            return 600;
        }
        if (fVar.a(sQLException)) {
            return 1;
        }
        if (fVar.d(sQLException)) {
            return LocationRequest.PRIORITY_NO_POWER;
        }
        return 999;
    }
}
