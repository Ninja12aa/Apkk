package S5;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzhc;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: renamed from: S5.b6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1053b6 extends S5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f7231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f7232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Random f7233e;

    public C1053b6(p6 p6Var) {
        super(p6Var);
        this.f7231c = null;
        this.f7232d = null;
        this.f7233e = new Random();
    }

    public static final boolean l(String str) {
        String str2 = (String) C1198v2.f7766t.a(null);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String str3 : str2.split(",")) {
            if (str.equalsIgnoreCase(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x008b, code lost:
    
        if (java.lang.Math.abs(r4.hashCode() % 100) < r7.Q().y()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final S5.C1045a6 i(java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S5.C1053b6.i(java.lang.String):S5.a6");
    }

    public final boolean j(String str) {
        g();
        String str2 = (String) C1198v2.f7768u.a(null);
        if (TextUtils.isEmpty(str2)) {
            this.f7231c = null;
            this.f7232d = null;
            return false;
        }
        if (i(str).f7220c != zzhc.SGTM_CLIENT) {
            return false;
        }
        if (!str2.equals(this.f7232d)) {
            g();
            HashMap map = new HashMap();
            for (String str3 : str2.split(",")) {
                String[] strArrSplit = str3.split(":");
                int length = strArrSplit.length;
                C1178s3 c1178s3 = this.f7124a;
                if (length != 2) {
                    N2 n10 = c1178s3.f7580f;
                    C1178s3.m(n10);
                    n10.f6998i.b(str3, "[sgtm] Invalid format in sgtmRealtimeAppsList");
                } else {
                    String strTrim = strArrSplit[0].trim();
                    if (!strTrim.isEmpty()) {
                        try {
                            int i10 = Integer.parseInt(strArrSplit[1].trim());
                            if (i10 < 0 || i10 > 100) {
                                N2 n11 = c1178s3.f7580f;
                                C1178s3.m(n11);
                                n11.f6998i.b(str3, "[sgtm] Percentage out of range in sgtmRealtimeAppsList");
                            } else {
                                map.put(strTrim, Integer.valueOf(i10));
                            }
                        } catch (NumberFormatException unused) {
                            N2 n12 = c1178s3.f7580f;
                            C1178s3.m(n12);
                            n12.f6998i.b(strTrim, "[sgtm] Failed to parse realtime percentage for app");
                        }
                    }
                }
            }
            this.f7231c = map;
            this.f7232d = str2;
        }
        HashMap map2 = this.f7231c;
        if (map2 == null) {
            return false;
        }
        Integer num = (Integer) map2.get(str);
        if (num == null) {
            num = (Integer) this.f7231c.get("*");
        }
        return num != null && this.f7233e.nextInt(100) < num.intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String k(String str) {
        C1151o3 c1151o3 = this.f7088b.f7505a;
        p6.V(c1151o3);
        c1151o3.g();
        c1151o3.m(str);
        String str2 = (String) c1151o3.f7474m.get(str);
        if (TextUtils.isEmpty(str2)) {
            return (String) C1198v2.f7762r.a(null);
        }
        Uri uri = Uri.parse((String) C1198v2.f7762r.a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String authority = uri.getAuthority();
        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(authority).length());
        sb2.append(str2);
        sb2.append('.');
        sb2.append(authority);
        builderBuildUpon.authority(sb2.toString());
        return builderBuildUpon.build().toString();
    }
}
