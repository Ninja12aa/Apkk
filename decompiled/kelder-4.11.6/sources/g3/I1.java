package g3;

import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class I1 extends C1 {
    public static final boolean F(String str) {
        String str2 = (String) G.f9154t.a(null);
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

    /* JADX WARN: Code restructure failed: missing block: B:48:0x008e, code lost:
    
        if (java.lang.Math.abs(r5.hashCode() % 100) < r8.I().t()) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final g3.H1 D(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.I1.D(java.lang.String):g3.H1");
    }

    public final String E(String str) {
        C1378k0 c1378k0 = this.f9019T.f9218S;
        N1.T(c1378k0);
        String P5 = c1378k0.P(str);
        if (TextUtils.isEmpty(P5)) {
            return (String) G.f9150r.a(null);
        }
        Uri parse = Uri.parse((String) G.f9150r.a(null));
        Uri.Builder buildUpon = parse.buildUpon();
        String authority = parse.getAuthority();
        StringBuilder sb = new StringBuilder(String.valueOf(P5).length() + 1 + String.valueOf(authority).length());
        sb.append(P5);
        sb.append(".");
        sb.append(authority);
        buildUpon.authority(sb.toString());
        return buildUpon.build().toString();
    }
}
