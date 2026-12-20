package S5;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C1945x6;
import com.google.android.gms.internal.measurement.zzfg;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class K5 extends Z5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f6957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final X2 f6958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X2 f6959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final X2 f6960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final X2 f6961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final X2 f6962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final X2 f6963j;

    public K5(p6 p6Var) {
        super(p6Var);
        this.f6957d = new HashMap();
        C1042a3 c1042a3 = this.f7124a.f7579e;
        C1178s3.k(c1042a3);
        this.f6958e = new X2(c1042a3, "last_delete_stale", 0L);
        C1042a3 c1042a4 = this.f7124a.f7579e;
        C1178s3.k(c1042a4);
        this.f6959f = new X2(c1042a4, "last_delete_stale_batch", 0L);
        C1042a3 c1042a5 = this.f7124a.f7579e;
        C1178s3.k(c1042a5);
        this.f6960g = new X2(c1042a5, "backoff", 0L);
        C1042a3 c1042a6 = this.f7124a.f7579e;
        C1178s3.k(c1042a6);
        this.f6961h = new X2(c1042a6, "last_upload", 0L);
        C1042a3 c1042a7 = this.f7124a.f7579e;
        C1178s3.k(c1042a7);
        this.f6962i = new X2(c1042a7, "last_upload_attempt", 0L);
        C1042a3 c1042a8 = this.f7124a.f7579e;
        C1178s3.k(c1042a8);
        this.f6963j = new X2(c1042a8, "midnight_offset", 0L);
    }

    @Override // S5.Z5
    public final void k() {
    }

    public final Pair l(E6 e10, C1945x6 c1945x6) {
        String str = e10.f6838a;
        C3247p.e(str);
        return (c1945x6.j(zzfg.AD_STORAGE) && e10.f6851n) ? m(str) : new Pair("", Boolean.FALSE);
    }

    @Deprecated
    public final Pair m(String str) {
        p148j5.a.C0371a c0371aA;
        J5 j10;
        g();
        C1178s3 c1178s3 = this.f7124a;
        c1178s3.f7585k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.f6957d;
        J5 j11 = (J5) map.get(str);
        if (j11 != null && jElapsedRealtime < j11.f6934c) {
            return new Pair(j11.f6932a, Boolean.valueOf(j11.f6933b));
        }
        C1191u2 c1191u2 = C1198v2.f7717b;
        C1133m c1133m = c1178s3.f7578d;
        long jN = c1133m.n(str, c1191u2) + jElapsedRealtime;
        try {
            try {
                c0371aA = p148j5.a.a(c1178s3.f7575a);
            } catch (PackageManager.NameNotFoundException unused) {
                if (j11 != null && jElapsedRealtime < j11.f6934c + c1133m.n(str, C1198v2.f7720c)) {
                    return new Pair(j11.f6932a, Boolean.valueOf(j11.f6933b));
                }
                c0371aA = null;
            }
            if (c0371aA == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String str2 = c0371aA.f30541a;
            boolean z10 = c0371aA.f30542b;
            j10 = str2 != null ? new J5(str2, z10, jN) : new J5("", z10, jN);
            map.put(str, j10);
            return new Pair(j10.f6932a, Boolean.valueOf(j10.f6933b));
        } catch (Exception e10) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7002m.b(e10, "Unable to get advertising id");
            j10 = new J5("", false, jN);
        }
    }

    public final String n(E6 e10, C1945x6 c1945x6) {
        g();
        String str = e10.f6838a;
        C3247p.e(str);
        if (!c1945x6.j(zzfg.AD_STORAGE) || !e10.f6851n) {
            return "";
        }
        String str2 = (String) m(str).first;
        MessageDigest messageDigestB = z6.B();
        if (messageDigestB == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestB.digest(str2.getBytes())));
    }
}
